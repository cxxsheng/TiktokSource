package X;

import android.util.Base64;
import bytekn.foundation.io.file.ContentEncoding;
import bytekn.foundation.io.file.FileManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.CKResource;
import com.bytedance.ies.ckresource_combined_impl.gson.GsonUtils;
import com.bytedance.ies.ckresource_combined_impl.model.CKCommonResResponse;
import com.bytedance.ies.ckresource_combined_impl.model.CommonResourceData;
import com.bytedance.ies.ckresource_combined_impl.model.CommonResourceItem;
import com.bytedance.ies.ckresource_combined_impl.tasks.CKNetworkTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.android.ckresource.CKConfig;
import com.ss.ugc.android.ckresource.CkABConfig;
import com.ss.ugc.android.ckresource.network.BaseRequestModel;
import com.ss.ugc.android.ckresource.network.CKRequestUtil;
import com.ss.ugc.android.davinciresource.jni.CKDownloadInfo;
import com.ss.ugc.android.davinciresource.jni.CKHttpRequest;
import com.ss.ugc.android.davinciresource.jni.HttpMethod;
import com.ss.ugc.android.davinciresource.jni.ICKCacheManager;
import com.ss.ugc.android.davinciresource.jni.MapStringString;
import com.ss.ugc.android.davinciresource.jni.VecString;
import com.ss.ugc.effectplatform.listener.CallbackManager;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.1FhC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2317751FhC implements InterfaceC2317801FhH {
    @Override // X.InterfaceC2317801FhH
    public final void LIZ(final RunnableC2317781FhF runnableC2317781FhF) {
        Charset charset;
        String version;
        final String version2;
        C2317791FhG c2317791FhG = C2317791FhG.LJFF;
        CkABConfig.INSTANCE.getClass();
        if (!CkABConfig.LIZ) {
            C2318031Fhe.LIZ.getClass();
            C2318031Fhe.LIZLLL("JKL", "[CommonRes][Fetch][Not support]");
            return;
        }
        if (C2317791FhG.LIZIZ) {
            C2318031Fhe.LIZ.getClass();
            C2318031Fhe.LIZLLL("JKL", "[CommonRes][Fetch][Fetching][No need to request]");
            return;
        }
        if (C2317791FhG.LIZ) {
            C2318031Fhe.LIZ.getClass();
            C2318031Fhe.LIZLLL("JKL", "[CommonRes][Fetch][Updated Suc][No need to request]");
            return;
        }
        C2318031Fhe.LIZ.getClass();
        C2318031Fhe.LIZLLL("JKL", "[CommonRes][Fetch][Start]");
        synchronized (c2317791FhG) {
            if (!C2317791FhG.LIZJ) {
                C2318031Fhe.LIZLLL("JKL", "[CommonRes][Disk][Start]");
                C2317791FhG.LIZJ = true;
                if (C2317791FhG.LIZLLL != null) {
                    C2318031Fhe.LIZIZ("JKL", "[CommonRes][Disk][MemoryData is not null!!!]", null);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C2317791FhG.LJ);
                FileManager.LIZ.getClass();
                sb.append(FileManager.LJFF);
                sb.append("common_resource.json");
                String path = StringBuilderCache.release(sb);
                String str = C2317791FhG.LJ;
                if (str != null && str.length() != 0 && FileManager.LIZLLL(path)) {
                    try {
                        ContentEncoding encoding = ContentEncoding.Utf8;
                        Intrinsics.checkNotNullParameter(path, "path");
                        Intrinsics.checkNotNullParameter(encoding, "encoding");
                        File absoluteFile = new File(path).getAbsoluteFile();
                        if (C2315711Fdu.LIZ[encoding.ordinal()] == 1) {
                            charset = Charsets.US_ASCII;
                        } else {
                            charset = Charsets.UTF_8;
                        }
                        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(TextStreamsKt.readLines(new BufferedReader(new InputStreamReader(new FileInputStream(absoluteFile), charset))), "\n", null, null, 0, null, null, 62, null);
                        if (encoding == ContentEncoding.Base64) {
                            byte[] bArrDecode = Base64.decode(strJoinToString$default, 0);
                            Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(content, Base64.DEFAULT)");
                            strJoinToString$default = new String(bArrDecode, Charsets.UTF_8);
                        }
                        CommonResourceData commonResourceData = (CommonResourceData) GsonUtils.LIZIZ.getINSTANCE().fromJson(strJoinToString$default, CommonResourceData.class);
                        C2317791FhG.LIZLLL = commonResourceData;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[CommonRes][Disk][Suc][Version: ");
                        if (commonResourceData == null) {
                            version = null;
                        } else {
                            version = commonResourceData.getVersion();
                        }
                        sb2.append(version);
                        sb2.append(']');
                        C2318031Fhe.LIZLLL("JKL", StringBuilderCache.release(sb2));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.ckr.com.CommonResManager", "readDataFromDisk", "java/lang/Exception", ProfileManager.VERSION);
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        String str2 = "[CommonRes][Disk][Failed][" + e.getMessage() + ']';
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZIZ("JKL", str2, e);
                    }
                } else {
                    C2318031Fhe.LIZLLL("JKL", "[CommonRes][Disk][Failed][No Cache File]");
                }
            }
        }
        CKResource cKResource = CKResource.LJIIIIZZ;
        CommonResourceData commonResourceData2 = C2317791FhG.LIZLLL;
        if (commonResourceData2 == null || (version2 = commonResourceData2.getVersion()) == null) {
            version2 = "";
        }
        BaseRequestModel baseRequestModel = new BaseRequestModel(version2) { // from class: X.0GbW
            public final String LIZJ;

            public final int hashCode() {
                return Objects.hash(this.LIZJ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("CKCommonResRequest:%s", this.LIZJ);
            }

            {
                this.LIZJ = version2;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C422990GbW)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C422990GbW) obj).LIZJ}, new Object[]{this.LIZJ});
            }

            @Override // com.ss.ugc.android.ckresource.network.BaseRequestModel
            public final HashMap<String, Object> toParamsMap(CKConfig cKConfig, Map<String, ? extends Object> map, boolean z) {
                HashMap<String, Object> map2 = new HashMap<>();
                if (z && cKConfig != null) {
                    CKRequestUtil.LIZ.getClass();
                    CKRequestUtil.LIZ(map2, cKConfig);
                }
                map2.put("version", this.LIZJ);
                if (map != null) {
                    map2.putAll(map);
                }
                return map2;
            }
        };
        IEffectPlatformBaseListener<CommonResourceData> iEffectPlatformBaseListener = new IEffectPlatformBaseListener<CommonResourceData>() { // from class: X.1FhD
            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onSuccess(CommonResourceData commonResourceData3) {
                boolean z;
                CommonResourceData commonResourceData4 = commonResourceData3;
                C2317791FhG.LIZIZ = false;
                C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[CommonRes][Fetch][Suc][Data : ");
                sb3.append(commonResourceData4);
                sb3.append(']');
                String strRelease = StringBuilderCache.release(sb3);
                c2318031Fhe2.getClass();
                C2318031Fhe.LIZLLL("JKL", strRelease);
                if (Intrinsics.areEqual(commonResourceData4.getUpdated(), Boolean.TRUE)) {
                    C2317791FhG.LIZLLL = commonResourceData4;
                }
                CommonResourceData commonResourceData5 = C2317791FhG.LIZLLL;
                if (commonResourceData5 != null) {
                    List<String> url_prefix = commonResourceData5.getUrl_prefix();
                    if (url_prefix != null && !url_prefix.isEmpty()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        C2318031Fhe.LIZIZ("JKL", "[CommonRes][Fetch][Failed][URL Prefix is empty!!!]", null);
                    } else {
                        List<CommonResourceItem> item_list = commonResourceData5.getItem_list();
                        if (item_list != null) {
                            for (CommonResourceItem commonResourceItem : item_list) {
                                CKDownloadInfo cKDownloadInfo = new CKDownloadInfo();
                                MapStringString extraMap = cKDownloadInfo.getExtraMap();
                                Intrinsics.checkExpressionValueIsNotNull(extraMap, "info.extraMap");
                                extraMap.put((Object) "res_id", (Object) String.valueOf(commonResourceItem.getId()));
                                MapStringString extraMap2 = cKDownloadInfo.getExtraMap();
                                Intrinsics.checkExpressionValueIsNotNull(extraMap2, "info.extraMap");
                                extraMap2.put((Object) "res_name", (Object) commonResourceItem.getName());
                                MapStringString extraMap3 = cKDownloadInfo.getExtraMap();
                                Intrinsics.checkExpressionValueIsNotNull(extraMap3, "info.extraMap");
                                extraMap3.put((Object) "version", (Object) commonResourceItem.getVersion());
                                MapStringString extraMap4 = cKDownloadInfo.getExtraMap();
                                Intrinsics.checkExpressionValueIsNotNull(extraMap4, "info.extraMap");
                                extraMap4.put((Object) "res_type", (Object) commonResourceItem.getResource_type());
                                MapStringString extraMap5 = cKDownloadInfo.getExtraMap();
                                Intrinsics.checkExpressionValueIsNotNull(extraMap5, "info.extraMap");
                                extraMap5.put((Object) "compress_type", (Object) String.valueOf(commonResourceItem.getCompress_type()));
                                MapStringString extraMap6 = cKDownloadInfo.getExtraMap();
                                Intrinsics.checkExpressionValueIsNotNull(extraMap6, "info.extraMap");
                                String strValueOf = String.valueOf(commonResourceItem.getId());
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("urs://common_resource?id=");
                                sb4.append(strValueOf);
                                extraMap6.put((Object) "urs", (Object) StringBuilderCache.release(sb4));
                                cKDownloadInfo.setMd5(commonResourceItem.getFile_uri());
                                cKDownloadInfo.setFileSize(commonResourceItem.getFile_size());
                                ArrayList arrayList = new ArrayList();
                                List<String> url_prefix2 = commonResourceData5.getUrl_prefix();
                                if (url_prefix2 != null) {
                                    for (String str3 : url_prefix2) {
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append(str3);
                                        sb5.append(commonResourceItem.getFile_uri());
                                        arrayList.add(StringBuilderCache.release(sb5));
                                    }
                                }
                                cKDownloadInfo.setUrl((String) arrayList.get(0));
                                cKDownloadInfo.setBackupUrls(new VecString(arrayList));
                                CKResource.LJIIIIZZ.getClass();
                                ICKCacheManager iCKCacheManager = CKResource.LIZJ;
                                if (iCKCacheManager != null) {
                                    iCKCacheManager.saveDownloadInfoToMemory(cKDownloadInfo);
                                }
                            }
                        }
                        String json = GsonProtectorUtils.toJson(GsonUtils.LIZIZ.getINSTANCE(), commonResourceData5);
                        String str4 = C2317791FhG.LJ;
                        if (str4 != null && str4.length() != 0) {
                            C2318031Fhe c2318031Fhe3 = C2318031Fhe.LIZ;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("[CommonRes][Disk][Suc][Write][");
                            sb6.append(str4);
                            FileManager fileManager = FileManager.LIZ;
                            fileManager.getClass();
                            String str5 = FileManager.LJFF;
                            sb6.append(str5);
                            sb6.append("common_resource.json");
                            sb6.append(']');
                            String strRelease2 = StringBuilderCache.release(sb6);
                            c2318031Fhe3.getClass();
                            C2318031Fhe.LIZIZ("JKL", strRelease2, null);
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append(str4);
                            sb7.append(str5);
                            sb7.append("common_resource.json");
                            String strRelease3 = StringBuilderCache.release(sb7);
                            Intrinsics.checkExpressionValueIsNotNull(json, "json");
                            FileManager.LJIJJ(fileManager, strRelease3, json);
                        } else {
                            C2318031Fhe.LIZ.getClass();
                            C2318031Fhe.LIZIZ("JKL", "[CommonRes][Disk][Failed][Save Path null]", null);
                        }
                    }
                }
                C2317791FhG.LIZ = true;
            }

            @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
            public final void onFail(CommonResourceData commonResourceData3, ExceptionResult exceptionResult) {
                C2317791FhG.LIZIZ = false;
                C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[CommonRes][Fetch][Failed][Code : ");
                sb3.append(exceptionResult.LIZ);
                sb3.append("][Msg : ");
                sb3.append(exceptionResult.LIZIZ);
                sb3.append(']');
                String strRelease = StringBuilderCache.release(sb3);
                c2318031Fhe2.getClass();
                C2318031Fhe.LIZIZ("JKL", strRelease, null);
                Runnable runnable = runnableC2317781FhF;
                if (runnable != null) {
                    runnable.run();
                }
            }
        };
        cKResource.getClass();
        CKConfig cKConfig = CKResource.LIZ;
        if (cKConfig == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ckConfig");
        }
        if (cKConfig.getHost() == null) {
            iEffectPlatformBaseListener.onFail(null, new ExceptionResult(new IllegalArgumentException("CKConfig.host is null!")));
            return;
        }
        final CKHttpRequest cKHttpRequest = new CKHttpRequest();
        cKHttpRequest.setMethod(HttpMethod.kPost);
        CKRequestUtil cKRequestUtil = CKRequestUtil.LIZ;
        CKConfig cKConfig2 = CKResource.LIZ;
        if (cKConfig2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ckConfig");
        }
        String host = cKConfig2.getHost();
        if (host == null) {
            Intrinsics.throwNpe();
        }
        cKHttpRequest.setUrl(cKRequestUtil.concatUrl(host, "/templates/common_resource", baseRequestModel));
        Gson instance = GsonUtils.LIZIZ.getINSTANCE();
        CKConfig cKConfig3 = CKResource.LIZ;
        if (cKConfig3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ckConfig");
        }
        cKHttpRequest.setBody(GsonProtectorUtils.toJson(instance, BaseRequestModel.toParamsMap$default(baseRequestModel, cKConfig3, null, false, 4, null)));
        cKHttpRequest.setQueries(new MapStringString());
        CallbackManager callbackManagerLIZIZ = CKResource.LIZIZ();
        String signature = cKHttpRequest.getSignature();
        Intrinsics.checkExpressionValueIsNotNull(signature, "request.signature");
        callbackManagerLIZIZ.LIZIZ(signature, iEffectPlatformBaseListener);
        final CallbackManager callbackManagerLIZIZ2 = CKResource.LIZIZ();
        new CKNetworkTask<CommonResourceData, CKCommonResResponse>(cKHttpRequest, callbackManagerLIZIZ2) { // from class: X.0G8j
            /* JADX WARN: Type inference failed for: r0v3, types: [X.1FgY, com.bytedance.ies.ckresource_combined_impl.model.CKCommonResResponse] */
            @Override // com.bytedance.ies.ckresource_combined_impl.tasks.CKNetworkTask
            public final CKCommonResResponse LJIILIIL(String str3) {
                return (AbstractC2317351FgY) GsonProtectorUtils.fromJson(GsonUtils.LIZIZ.getINSTANCE(), str3, CKCommonResResponse.class);
            }

            {
                this.LIZJ = "fetchResCommon";
            }
        }.run();
    }
}
