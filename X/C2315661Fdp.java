package X;

import android.util.Base64;
import bytekn.foundation.io.file.ContentEncoding;
import bytekn.foundation.io.file.FileManager;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.common.ConcurrentHashSet;
import com.ss.android.ugc.effectmanager.effect.model.RemoteAssetData;
import com.ss.android.ugc.effectmanager.effect.model.RemoteAssetModel;
import com.ss.android.ugc.effectmanager.effect.model.RemoteAssetResponse;
import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.EpABConfig;
import com.ss.ugc.effectplatform.bridge.jsonconverter.IJsonConverter;
import com.ss.ugc.effectplatform.bridge.network.ByteReadStream;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.task.BaseNetworkTask;
import com.ss.ugc.effectplatform.util.EffectRequestUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.reflect.KClass;
import kotlin.text.Charsets;

/* renamed from: X.1Fdp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315661Fdp {
    public static volatile boolean LIZIZ;
    public static volatile boolean LIZJ;
    public static volatile boolean LIZLLL;
    public static EffectConfig LJI;
    public static String LJII;
    public static final C2315661Fdp LIZ = new C2315661Fdp();
    public static volatile String LJ = "";
    public static final C2316701FfV<String, RemoteAssetModel> LJFF = new C2316701FfV<>(true);
    public static final ConcurrentHashSet<Runnable> LJIIIIZZ = new ConcurrentHashSet<>();
    public static final C2316031FeQ LJIIIZ = new C2316031FeQ();

    public static void LIZ(boolean z) {
        LIZJ = false;
        LIZIZ = z;
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[RemoteAsset][Fetch][NotifyCallbacks][Count:");
        ConcurrentHashSet<Runnable> concurrentHashSet = LJIIIIZZ;
        sb.append(concurrentHashSet.size());
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZLLL("JKL", strRelease);
        Iterator<Runnable> it = concurrentHashSet.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        LJIIIIZZ.clear();
        C2316031FeQ c2316031FeQ = LJIIIZ;
        synchronized (c2316031FeQ.LIZ) {
            c2316031FeQ.LIZ.notifyAll();
        }
    }

    public static void LIZJ(RemoteAssetData remoteAssetData) {
        List<RemoteAssetModel> remote_asset_list;
        EffectConfig effectConfig = LJI;
        if (effectConfig == null) {
            return;
        }
        Intrinsics.checkNotNull(effectConfig);
        List<RemoteAssetModel> remote_asset_list2 = remoteAssetData.getRemote_asset_list();
        if (remote_asset_list2 != null) {
            C2314821FcT c2314821FcT = C2314821FcT.LIZ;
            String str = effectConfig.LJIIL;
            c2314821FcT.getClass();
            C2314821FcT.LJII(str, remote_asset_list2);
            List<String> url_prefix = remoteAssetData.getUrl_prefix();
            if (url_prefix != null && (remote_asset_list = remoteAssetData.getRemote_asset_list()) != null) {
                for (RemoteAssetModel remoteAssetModel : remote_asset_list) {
                    C2314821FcT c2314821FcT2 = C2314821FcT.LIZ;
                    String file_uri = remoteAssetModel.getFile_uri();
                    c2314821FcT2.getClass();
                    remoteAssetModel.setFile_url(C2314821FcT.LIZ(file_uri, url_prefix));
                }
            }
            for (RemoteAssetModel remoteAssetModel2 : remote_asset_list2) {
                LJFF.put(remoteAssetModel2.getId(), remoteAssetModel2);
            }
        }
    }

    public final void LIZIZ(final List list, final boolean z, final C2314421Fbp c2314421Fbp) {
        ContentEncoding encoding;
        Charset charset;
        String strJoinToString$default;
        RemoteAssetData remoteAssetData;
        EpABConfig.INSTANCE.getClass();
        if (!EpABConfig.LJIIL) {
            C2318031Fhe.LIZ.getClass();
            C2318031Fhe.LIZLLL("JKL", "[RemoteAsset][Fetch][Not support]");
            return;
        }
        final ArrayList arrayList = new ArrayList();
        final ConcurrentHashSet concurrentHashSet = new ConcurrentHashSet();
        Runnable runnable = new Runnable() { // from class: X.1Fdr
            /* JADX WARN: Type inference failed for: r5v0, types: [X.1Fds] */
            @Override // java.lang.Runnable
            public final void run() {
                List list2 = list;
                final List result = arrayList;
                final ConcurrentHashSet patchAssetIds = concurrentHashSet;
                final IEffectPlatformBaseListener iEffectPlatformBaseListener = c2314421Fbp;
                boolean z2 = z;
                Intrinsics.checkNotNullParameter(result, "$result");
                Intrinsics.checkNotNullParameter(patchAssetIds, "$patchAssetIds");
                if (list2 != null && !list2.isEmpty()) {
                    for (Object obj : list2) {
                        RemoteAssetModel remoteAssetModel = C2315661Fdp.LJFF.get(obj);
                        if (remoteAssetModel != null) {
                            result.add(remoteAssetModel);
                        } else {
                            patchAssetIds.add(obj);
                        }
                    }
                } else {
                    result.addAll(CollectionsKt___CollectionsKt.toList(C2315661Fdp.LJFF.values()));
                }
                if (patchAssetIds.isEmpty()) {
                    if (iEffectPlatformBaseListener != null) {
                        iEffectPlatformBaseListener.onSuccess(result);
                        return;
                    }
                    return;
                }
                final List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) patchAssetIds);
                final ?? r5 = new IEffectPlatformBaseListener<RemoteAssetData>() { // from class: X.1Fds
                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onSuccess(RemoteAssetData response) {
                        Intrinsics.checkNotNullParameter(response, "response");
                        Iterator<String> it = patchAssetIds.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "patchAssetIds.iterator()");
                        while (it.hasNext()) {
                            RemoteAssetModel remoteAssetModel2 = C2315661Fdp.LJFF.get(it.next());
                            if (remoteAssetModel2 != null) {
                                result.add(remoteAssetModel2);
                                it.remove();
                            }
                        }
                        if (patchAssetIds.isEmpty()) {
                            IEffectPlatformBaseListener<List<RemoteAssetModel>> iEffectPlatformBaseListener2 = iEffectPlatformBaseListener;
                            if (iEffectPlatformBaseListener2 != null) {
                                iEffectPlatformBaseListener2.onSuccess(result);
                                return;
                            }
                            return;
                        }
                        IEffectPlatformBaseListener<List<RemoteAssetModel>> iEffectPlatformBaseListener3 = iEffectPlatformBaseListener;
                        if (iEffectPlatformBaseListener3 == null) {
                            return;
                        }
                        iEffectPlatformBaseListener3.onFail(result, new ExceptionResult(CollectionsKt___CollectionsKt.joinToString$default(patchAssetIds, null, "[", "]", 0, null, null, 57, null)));
                    }

                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onFail(RemoteAssetData remoteAssetData2, ExceptionResult exception) {
                        List<RemoteAssetModel> remote_asset_list;
                        RemoteAssetData remoteAssetData3 = remoteAssetData2;
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        IEffectPlatformBaseListener<List<RemoteAssetModel>> iEffectPlatformBaseListener2 = iEffectPlatformBaseListener;
                        if (iEffectPlatformBaseListener2 != null) {
                            if (remoteAssetData3 == null) {
                                remote_asset_list = null;
                            } else {
                                remote_asset_list = remoteAssetData3.getRemote_asset_list();
                            }
                            iEffectPlatformBaseListener2.onFail(remote_asset_list, exception);
                        }
                    }
                };
                final EffectConfig effectConfig = C2315661Fdp.LJI;
                if (effectConfig == null) {
                    C2318031Fhe.LIZ.getClass();
                    C2318031Fhe.LIZIZ("JKL", "[RemoteAsset][Fetch][EffectConfig not set]", null);
                    return;
                }
                Intrinsics.checkNotNull(effectConfig);
                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[RemoteAsset][Fetch][Start][");
                sb.append(CollectionsKt___CollectionsKt.joinToString$default(mutableList, null, "[", "]", 0, null, null, 57, null));
                sb.append(']');
                String strRelease = StringBuilderCache.release(sb);
                c2318031Fhe.getClass();
                C2318031Fhe.LIZLLL("JKL", strRelease);
                final String strLIZ = C2316971Ffw.LIZ();
                effectConfig.LJJJ.LIZIZ(strLIZ, new IEffectPlatformBaseListener<RemoteAssetData>() { // from class: X.1Fdt
                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onSuccess(RemoteAssetData remoteAssetData2) {
                        RemoteAssetData data = remoteAssetData2;
                        Intrinsics.checkNotNullParameter(data, "data");
                        C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[RemoteAsset][Fetch][Suc][Data : ");
                        sb2.append(data);
                        sb2.append(']');
                        String strRelease2 = StringBuilderCache.release(sb2);
                        c2318031Fhe2.getClass();
                        C2318031Fhe.LIZLLL("JKL", strRelease2);
                        C2315661Fdp c2315661Fdp = C2315661Fdp.LIZ;
                        C2315661Fdp.LIZJ(data);
                        r5.onSuccess(data);
                    }

                    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                    public final void onFail(RemoteAssetData remoteAssetData2, ExceptionResult exception) {
                        Intrinsics.checkNotNullParameter(exception, "exception");
                        C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[RemoteAsset][Fetch][Failed][Code : ");
                        sb2.append(exception.LIZ);
                        sb2.append("][Msg : ");
                        sb2.append((Object) exception.LIZIZ);
                        sb2.append(']');
                        String strRelease2 = StringBuilderCache.release(sb2);
                        c2318031Fhe2.getClass();
                        C2318031Fhe.LIZIZ("JKL", strRelease2, null);
                        r5.onFail(remoteAssetData2, exception);
                    }
                });
                BaseNetworkTask<RemoteAssetData, RemoteAssetResponse> baseNetworkTask = new BaseNetworkTask<RemoteAssetData, RemoteAssetResponse>(effectConfig, strLIZ, mutableList) { // from class: X.1FgD
                    public final EffectConfig LJIILLIIL;
                    public final List<String> LJIIZILJ;
                    public final Map<String, String> LJIJ;

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final int LJIIJJI() {
                        return BuildConfig.VERSION_CODE;
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final int LJIIL() {
                        return this.LJIILLIIL.LJIJ;
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final NetRequest LJIIIZ() {
                        EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                        EffectConfig effectConfig2 = this.LJIILLIIL;
                        effectRequestUtil.getClass();
                        HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig2, true, true);
                        IJsonConverter iJsonConverter = this.LJIILLIIL.LJIJJLI;
                        if (iJsonConverter != null) {
                            String strConvertObjToJson = iJsonConverter.LIZ.convertObjToJson(this.LJIIZILJ);
                            if (strConvertObjToJson != null) {
                                mapLIZ.put("remote_asset_ids", strConvertObjToJson);
                            }
                        }
                        Map<String, String> map = this.LJIJ;
                        if (map != null) {
                            mapLIZ.putAll(map);
                        }
                        return new NetRequest(C423000GbX.LIZ(mapLIZ, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/remote_asset/list"), null, HTTPMethod.GET, null, null, null, null, 250);
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final AbstractC2317351FgY LJIJJLI(IJsonConverter jsonConverter, ByteReadStream stream) {
                        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                        Intrinsics.checkNotNullParameter(stream, "stream");
                        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(stream, RemoteAssetResponse.class);
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                        Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                        Intrinsics.checkNotNullParameter(responseString, "responseString");
                        return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, RemoteAssetResponse.class);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                        Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                        Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                        Intrinsics.checkNotNullParameter(mutableList, "remoteAssetIds");
                        this.LJIILLIIL = effectConfig;
                        this.LJIIZILJ = mutableList;
                        this.LJIJ = null;
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final void LJIJ(long j, long j2, long j3, String json, AbstractC2317351FgY abstractC2317351FgY) {
                        RemoteAssetResponse result2 = (RemoteAssetResponse) abstractC2317351FgY;
                        Intrinsics.checkNotNullParameter(json, "json");
                        Intrinsics.checkNotNullParameter(result2, "result");
                        if (result2.getData() != null) {
                            LJIJI(result2);
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            EffectConfig effectConfig2 = this.LJIILLIIL;
                            InterfaceC965670b7y interfaceC965670b7y = effectConfig2.LJJ.LIZ;
                            if (interfaceC965670b7y != null) {
                                C2314631FcA.LIZIZ(interfaceC965670b7y, true, "remote_asset", effectConfig2, MapsKt__MapsKt.mapOf(TuplesKt.to("is_full_fetch", Boolean.FALSE), TuplesKt.to("log_id", this.LJIILL), TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis - j)), TuplesKt.to("network_time", Long.valueOf(j2 - j)), TuplesKt.to("json_time", Long.valueOf(j3 - j2)), TuplesKt.to("io_time", Long.valueOf(jCurrentTimeMillis - j3)), TuplesKt.to("size", Integer.valueOf(json.length()))), "");
                            }
                        }
                    }

                    @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
                    public final void LJIILJJIL(long j, long j2, long j3, String str, String str2, ExceptionResult exceptionResult) {
                        Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                        C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                        String strStringPlus = Intrinsics.stringPlus("Failed: ", exceptionResult);
                        c2318031Fhe2.getClass();
                        C2318031Fhe.LIZIZ("JKL", strStringPlus, null);
                        exceptionResult.LIZ(str, this.LJIILLIIL.LJJIIZI, str2);
                        LJIILLIIL(exceptionResult);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        EffectConfig effectConfig2 = this.LJIILLIIL;
                        InterfaceC965670b7y interfaceC965670b7y = effectConfig2.LJJ.LIZ;
                        if (interfaceC965670b7y != null) {
                            C2314631FcA.LIZIZ(interfaceC965670b7y, false, "remote_asset", effectConfig2, MapsKt__MapsKt.mapOf(TuplesKt.to("is_full_fetch", Boolean.FALSE), TuplesKt.to("log_id", this.LJIILL), TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis - j)), TuplesKt.to("network_time", Long.valueOf(j2 - j)), TuplesKt.to("json_time", Long.valueOf(RangesKt___RangesKt.coerceAtLeast(j3 - j2, 0L))), TuplesKt.to("error_code", Integer.valueOf(exceptionResult.LIZ))), exceptionResult.LIZIZ);
                        }
                    }
                };
                if (z2) {
                    C2316561FfH c2316561FfH = effectConfig.LJJIIZ;
                    if (c2316561FfH == null) {
                        return;
                    }
                    c2316561FfH.LIZ(baseNetworkTask);
                    return;
                }
                baseNetworkTask.run();
            }
        };
        if (LIZIZ) {
            runnable.run();
            C2318031Fhe.LIZ.getClass();
            C2318031Fhe.LIZLLL("JKL", "[RemoteAsset][Fetch][Updated Suc][No need to request]");
            return;
        }
        if (LIZJ) {
            if (z) {
                LJIIIIZZ.add(runnable);
                C2318031Fhe.LIZ.getClass();
                C2318031Fhe.LIZLLL("JKL", "[RemoteAsset][Fetch][Fetching][No need to request][Async: " + z + "][Just return]");
                return;
            }
            C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[RemoteAsset][Fetch][Fetching][No need to request][Async: ");
            sb.append(z);
            sb.append("][Wait for notify]");
            String strRelease = StringBuilderCache.release(sb);
            c2318031Fhe.getClass();
            C2318031Fhe.LIZLLL("JKL", strRelease);
            LJIIIZ.LIZ();
            runnable.run();
            return;
        }
        final EffectConfig effectConfig = LJI;
        String version = null;
        if (effectConfig == null) {
            C2318031Fhe.LIZ.getClass();
            C2318031Fhe.LIZIZ("JKL", "[RemoteAsset][Fetch][EffectConfig not set]", null);
            return;
        }
        Intrinsics.checkNotNull(effectConfig);
        C2318031Fhe.LIZ.getClass();
        C2318031Fhe.LIZLLL("JKL", "[RemoteAsset][Fetch][Start]");
        synchronized (this) {
            EffectConfig effectConfig2 = LJI;
            if (effectConfig2 != null) {
                Intrinsics.checkNotNull(effectConfig2);
                if (!LIZLLL) {
                    C2318031Fhe.LIZLLL("JKL", "[RemoteAsset][Fetch][Disk][Start]");
                    LIZLLL = true;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append((Object) LJII);
                    FileManager.LIZ.getClass();
                    sb2.append(FileManager.LJFF);
                    sb2.append("remote_asset_data");
                    String path = StringBuilderCache.release(sb2);
                    String str = LJII;
                    if (str != null && str.length() != 0 && FileManager.LIZLLL(path)) {
                        try {
                            encoding = ContentEncoding.Utf8;
                            Intrinsics.checkNotNullParameter(path, "path");
                            Intrinsics.checkNotNullParameter(encoding, "encoding");
                            File absoluteFile = new File(path).getAbsoluteFile();
                            if (C2315711Fdu.LIZ[encoding.ordinal()] == 1) {
                                charset = Charsets.US_ASCII;
                            } else {
                                charset = Charsets.UTF_8;
                            }
                            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(TextStreamsKt.readLines(new BufferedReader(new InputStreamReader(new FileInputStream(absoluteFile), charset))), "\n", null, null, 0, null, null, 62, null);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.u.eff1.rem.RemoteAssetManager", "readDataFromDisk", "java/lang/Exception", ProfileManager.VERSION);
                            C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("[RemoteAsset][Fetch][Disk][Failed][");
                            sb3.append((Object) e.getMessage());
                            sb3.append(']');
                            String strRelease2 = StringBuilderCache.release(sb3);
                            c2318031Fhe2.getClass();
                            C2318031Fhe.LIZIZ("JKL", strRelease2, e);
                        }
                        if (encoding == ContentEncoding.Base64) {
                            byte[] bArrDecode = Base64.decode(strJoinToString$default, 0);
                            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(content, Base64.DEFAULT)");
                            strJoinToString$default = new String(bArrDecode, Charsets.UTF_8);
                        } else if (strJoinToString$default != null) {
                        }
                        if (strJoinToString$default.length() != 0) {
                            IJsonConverter iJsonConverter = effectConfig2.LJIJJLI;
                            if (iJsonConverter == null) {
                                remoteAssetData = null;
                            } else {
                                remoteAssetData = (RemoteAssetData) iJsonConverter.LIZ.convertJsonToObj(strJoinToString$default, RemoteAssetData.class);
                                if (remoteAssetData != null) {
                                    LIZJ(remoteAssetData);
                                    String version2 = remoteAssetData.getVersion();
                                    Intrinsics.checkNotNullParameter(version2, "<set-?>");
                                    LJ = version2;
                                }
                            }
                            StringBuilder sb4 = new StringBuilder("[RemoteAsset][Fetch][Disk][Suc][Version: ");
                            if (remoteAssetData != null) {
                                version = remoteAssetData.getVersion();
                            }
                            sb4.append((Object) version);
                            sb4.append(']');
                            C2318031Fhe.LIZLLL("JKL", sb4.toString());
                        }
                    } else {
                        C2318031Fhe.LIZLLL("JKL", "[RemoteAsset][Fetch][Disk][Failed][No Cache File]");
                    }
                }
            }
        }
        LJIIIIZZ.add(runnable);
        LIZJ = true;
        final String strLIZ = C2316971Ffw.LIZ();
        effectConfig.LJJJ.LIZIZ(strLIZ, new IEffectPlatformBaseListener<RemoteAssetData>() { // from class: X.1Fdq
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(RemoteAssetData remoteAssetData2) {
                boolean z2;
                String strConvertObjToJson;
                RemoteAssetData data = remoteAssetData2;
                Intrinsics.checkNotNullParameter(data, "data");
                C2318031Fhe c2318031Fhe3 = C2318031Fhe.LIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("[RemoteAsset][Fetch][Hot][Suc][Data : ");
                sb5.append(data);
                sb5.append(']');
                String strRelease3 = StringBuilderCache.release(sb5);
                c2318031Fhe3.getClass();
                C2318031Fhe.LIZLLL("JKL", strRelease3);
                if (Intrinsics.areEqual(data.getUpdated(), Boolean.TRUE)) {
                    C2315661Fdp c2315661Fdp = C2315661Fdp.LIZ;
                    C2315661Fdp.LIZJ(data);
                    EffectConfig effectConfig3 = C2315661Fdp.LJI;
                    if (effectConfig3 != null) {
                        Intrinsics.checkNotNull(effectConfig3);
                        List<String> url_prefix = data.getUrl_prefix();
                        if (url_prefix != null && !url_prefix.isEmpty()) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z2) {
                            C2318031Fhe.LIZIZ("JKL", "[RemoteAsset][Fetch][Failed][URL Prefix is empty!!!]", null);
                        } else {
                            IJsonConverter iJsonConverter2 = effectConfig3.LJIJJLI;
                            if (iJsonConverter2 == null) {
                                strConvertObjToJson = null;
                            } else {
                                KClass cls = Reflection.getOrCreateKotlinClass(RemoteAssetData.class);
                                Intrinsics.checkNotNullParameter(cls, "cls");
                                strConvertObjToJson = iJsonConverter2.LIZ.convertObjToJson(data);
                            }
                            String str2 = C2315661Fdp.LJII;
                            if (str2 != null && str2.length() != 0) {
                                if (strConvertObjToJson != null && strConvertObjToJson.length() != 0) {
                                    try {
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append("[RemoteAsset][Fetch][Disk][Suc][Write][");
                                        sb6.append((Object) str2);
                                        FileManager fileManager = FileManager.LIZ;
                                        fileManager.getClass();
                                        String str3 = FileManager.LJFF;
                                        sb6.append(str3);
                                        sb6.append("remote_asset_data");
                                        sb6.append(']');
                                        C2318031Fhe.LIZIZ("JKL", StringBuilderCache.release(sb6), null);
                                        StringBuilder sb7 = StringBuilderCache.get();
                                        sb7.append((Object) str2);
                                        sb7.append(str3);
                                        sb7.append("remote_asset_data");
                                        FileManager.LJIJJ(fileManager, StringBuilderCache.release(sb7), strConvertObjToJson);
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.s.u.eff1.rem.RemoteAssetManager", "updateDiskJsonData", "java/lang/Exception", ProfileManager.VERSION);
                                        C2318031Fhe c2318031Fhe4 = C2318031Fhe.LIZ;
                                        StringBuilder sb8 = StringBuilderCache.get();
                                        sb8.append("[RemoteAsset][Fetch][Disk][Failed][Write Failed][");
                                        sb8.append((Object) e2.getMessage());
                                        sb8.append(']');
                                        String strRelease4 = StringBuilderCache.release(sb8);
                                        c2318031Fhe4.getClass();
                                        C2318031Fhe.LIZIZ("JKL", strRelease4, e2);
                                    }
                                } else {
                                    C2318031Fhe.LIZIZ("JKL", "[RemoteAsset][Fetch][Disk][Failed][Json null]", null);
                                }
                            } else {
                                C2318031Fhe.LIZIZ("JKL", "[RemoteAsset][Fetch][Disk][Failed][Save Path null]", null);
                            }
                        }
                    }
                    C2315661Fdp c2315661Fdp2 = C2315661Fdp.LIZ;
                    String version3 = data.getVersion();
                    Intrinsics.checkNotNullParameter(version3, "<set-?>");
                    C2315661Fdp.LJ = version3;
                }
                C2315661Fdp c2315661Fdp3 = C2315661Fdp.LIZ;
                C2315661Fdp.LIZ(true);
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(RemoteAssetData remoteAssetData2, ExceptionResult exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                C2315661Fdp c2315661Fdp = C2315661Fdp.LIZ;
                C2315661Fdp.LIZ(false);
                C2318031Fhe c2318031Fhe3 = C2318031Fhe.LIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("[RemoteAsset][Fetch][Hot][Failed][Code : ");
                sb5.append(exception.LIZ);
                sb5.append("][Msg : ");
                sb5.append((Object) exception.LIZIZ);
                sb5.append(']');
                String strRelease3 = StringBuilderCache.release(sb5);
                c2318031Fhe3.getClass();
                C2318031Fhe.LIZIZ("JKL", strRelease3, null);
            }
        });
        final String str2 = LJ;
        BaseNetworkTask<RemoteAssetData, RemoteAssetResponse> baseNetworkTask = new BaseNetworkTask<RemoteAssetData, RemoteAssetResponse>(effectConfig, strLIZ, str2) { // from class: X.1FgE
            public final EffectConfig LJIILLIIL;
            public final String LJIIZILJ;
            public final Map<String, String> LJIJ;

            @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
            public final int LJIIJJI() {
                return BuildConfig.VERSION_CODE;
            }

            @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
            public final int LJIIL() {
                return this.LJIILLIIL.LJIJ;
            }

            @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
            public final NetRequest LJIIIZ() {
                EffectRequestUtil effectRequestUtil = EffectRequestUtil.INSTANCE;
                EffectConfig effectConfig3 = this.LJIILLIIL;
                effectRequestUtil.getClass();
                HashMap mapLIZ = EffectRequestUtil.LIZ(effectConfig3, true, true);
                String str3 = this.LJIIZILJ;
                if (str3 != null) {
                    mapLIZ.put("version", str3);
                }
                Map<String, String> map = this.LJIJ;
                if (map != null) {
                    mapLIZ.putAll(map);
                }
                return new NetRequest(C423000GbX.LIZ(mapLIZ, ((Object) this.LJIILLIIL.LJJIIZI) + ((Object) this.LJIILLIIL.LIZ) + "/remote_asset/hot"), null, HTTPMethod.GET, null, null, null, null, 250);
            }

            @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
            public final AbstractC2317351FgY LJIJJLI(IJsonConverter jsonConverter, ByteReadStream stream) {
                Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                Intrinsics.checkNotNullParameter(stream, "stream");
                return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(stream, RemoteAssetResponse.class);
            }

            @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
            public final AbstractC2317351FgY LJIL(IJsonConverter jsonConverter, String responseString) {
                Intrinsics.checkNotNullParameter(jsonConverter, "jsonConverter");
                Intrinsics.checkNotNullParameter(responseString, "responseString");
                return (AbstractC2317351FgY) jsonConverter.LIZ.convertJsonToObj(responseString, RemoteAssetResponse.class);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(effectConfig.LJIL.LIZ, effectConfig.LJIJJLI, effectConfig.LJJJ, strLIZ, effectConfig.LJJJIL);
                Intrinsics.checkNotNullParameter(effectConfig, "effectConfig");
                Intrinsics.checkNotNullParameter(strLIZ, "taskFlag");
                this.LJIILLIIL = effectConfig;
                this.LJIIZILJ = str2;
                this.LJIJ = null;
            }

            @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
            public final void LJIJ(long j, long j2, long j3, String json, AbstractC2317351FgY abstractC2317351FgY) {
                RemoteAssetResponse result = (RemoteAssetResponse) abstractC2317351FgY;
                Intrinsics.checkNotNullParameter(json, "json");
                Intrinsics.checkNotNullParameter(result, "result");
                if (result.getData() == null) {
                    String str3 = this.LJIIZILJ;
                    if (str3 == null) {
                        str3 = "";
                    }
                    result.setData(new RemoteAssetData(str3, null, null, null));
                }
                RemoteAssetData data = result.getData();
                if (data != null) {
                    data.setUpdated(result.getUpdated());
                }
                LJIJI(result);
                long jCurrentTimeMillis = System.currentTimeMillis();
                EffectConfig effectConfig3 = this.LJIILLIIL;
                InterfaceC965670b7y interfaceC965670b7y = effectConfig3.LJJ.LIZ;
                if (interfaceC965670b7y != null) {
                    C2314631FcA.LIZIZ(interfaceC965670b7y, true, "remote_asset", effectConfig3, MapsKt__MapsKt.mapOf(TuplesKt.to("is_full_fetch", Boolean.TRUE), TuplesKt.to("log_id", this.LJIILL), TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis - j)), TuplesKt.to("network_time", Long.valueOf(j2 - j)), TuplesKt.to("json_time", Long.valueOf(j3 - j2)), TuplesKt.to("io_time", Long.valueOf(jCurrentTimeMillis - j3)), TuplesKt.to("size", Integer.valueOf(json.length()))), "");
                }
            }

            @Override // com.ss.ugc.effectplatform.task.BaseNetworkTask
            public final void LJIILJJIL(long j, long j2, long j3, String str3, String str4, ExceptionResult exceptionResult) {
                Intrinsics.checkNotNullParameter(exceptionResult, "exceptionResult");
                C2318031Fhe c2318031Fhe3 = C2318031Fhe.LIZ;
                String strStringPlus = Intrinsics.stringPlus("Failed: ", exceptionResult);
                c2318031Fhe3.getClass();
                C2318031Fhe.LIZIZ("JKL", strStringPlus, null);
                exceptionResult.LIZ(str3, this.LJIILLIIL.LJJIIZI, str4);
                LJIILLIIL(exceptionResult);
                long jCurrentTimeMillis = System.currentTimeMillis();
                EffectConfig effectConfig3 = this.LJIILLIIL;
                InterfaceC965670b7y interfaceC965670b7y = effectConfig3.LJJ.LIZ;
                if (interfaceC965670b7y != null) {
                    C2314631FcA.LIZIZ(interfaceC965670b7y, false, "remote_asset", effectConfig3, MapsKt__MapsKt.mapOf(TuplesKt.to("is_full_fetch", Boolean.TRUE), TuplesKt.to("log_id", this.LJIILL), TuplesKt.to("duration", Long.valueOf(jCurrentTimeMillis - j)), TuplesKt.to("network_time", Long.valueOf(j2 - j)), TuplesKt.to("json_time", Long.valueOf(RangesKt___RangesKt.coerceAtLeast(j3 - j2, 0L))), TuplesKt.to("error_code", Integer.valueOf(exceptionResult.LIZ))), exceptionResult.LIZIZ);
                }
            }
        };
        if (z) {
            C2316561FfH c2316561FfH = effectConfig.LJJIIZ;
            if (c2316561FfH == null) {
                return;
            }
            c2316561FfH.LIZ(baseNetworkTask);
            return;
        }
        baseNetworkTask.run();
    }
}
