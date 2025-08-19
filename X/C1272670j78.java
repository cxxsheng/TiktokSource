package X;

import Y.AConsumerS114S0100000_27;
import Y.ARunnableS155S0000000_27;
import Y.ARunnableS17S0110000_27;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.libcore.context.SAppContext;
import com.bytedance.libcore.dataappend.NlpReqData;
import com.bytedance.libcore.dataappend.NlpState;
import com.bytedance.libcore.dataappend.ScalpelDataAppend;
import com.bytedance.libcore.dataappend.UploadData;
import com.bytedance.libcore.datastore.FeedbackPerfDataConsumer;
import com.bytedance.libcore.network.IFeedbackApi;
import com.bytedance.lightleakcananry.LightLeakCanary;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.scalpel.protos.PerfData;
import com.bytedance.scalpel.protos.PerfDataRequest;
import com.bytedance.scalpel.protos.PerfDataResponse;
import com.google.gson.Gson;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okio.ByteString;

/* renamed from: X.0j78, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1272670j78 {
    public static C1273190j7y LIZ;
    public static final C1273480j8R LIZIZ = new C1273480j8R();
    public static volatile boolean LIZJ;
    public static volatile boolean LIZLLL;
    public static volatile boolean LJ;
    public static C1273510j8U LJFF;
    public static long LJI;
    public static long LJII;

    public static void LIZ() {
        if (!LIZJ) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - LJI < 30000) {
            return;
        }
        LJI = jCurrentTimeMillis;
        if (LIZIZ.LIZ) {
            C0ITO.LIZ.LIZ().post(new Runnable() { // from class: X.0j7F
                public final /* synthetic */ boolean a = true;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z = this.a;
                    try {
                        FeedbackPerfDataConsumer feedbackPerfDataConsumer = FeedbackPerfDataConsumer.LIZ;
                        FeedbackPerfDataConsumer.LIZLLL(z);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.lib.dat17.col19", "asksadat5", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            });
        }
    }

    public static void LJ(boolean z) {
        if (LIZLLL) {
            return;
        }
        LIZLLL = true;
        if (z) {
            C1272660j77.LIZ();
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ScalpelFeedback_initFeedbackUserEvent");
        transmitHandler.postDelayed(new ARunnableS155S0000000_27(91), 20000L);
    }

    public static void LJII(final int i) {
        final double d;
        if (LIZJ) {
            C1273480j8R c1273480j8R = LIZIZ;
            if (c1273480j8R.LIZ) {
                ARunnableS17S0110000_27 aRunnableS17S0110000_27 = new ARunnableS17S0110000_27(c1273480j8R, false, 4);
                C0ITO c0ito = C0ITO.LIZ;
                if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(c0ito.LIZ().getLooper()), ThreadMethodProxy.currentThread())) {
                    aRunnableS17S0110000_27.run();
                } else {
                    c0ito.LIZ().post(aRunnableS17S0110000_27);
                }
            }
        }
        if (LIZJ) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - LJII >= 1000) {
                LJII = jCurrentTimeMillis;
                if (LIZIZ.LIZ) {
                    C0ITO.LIZ.LIZ().post(new Runnable() { // from class: X.0j7G
                        @Override // java.lang.Runnable
                        public final void run() {
                            Float fValueOf;
                            FeedbackPerfDataConsumer feedbackPerfDataConsumer = FeedbackPerfDataConsumer.LIZ;
                            C1273100j7p.LIZ.log("Scalpel#DataStore", Intrinsics.stringPlus("upload data flag is: ", 1));
                            final ArrayList arrayList = new ArrayList();
                            for (Map.Entry entry : ((LinkedHashMap) FeedbackPerfDataConsumer.LJ).entrySet()) {
                                C1273100j7p c1273100j7p = C1273100j7p.LIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("data msg: type: ");
                                sb.append(((Number) entry.getKey()).intValue());
                                sb.append(", length: ");
                                sb.append(((ArrayList) ((C1273660j8j) entry.getValue()).LIZJ).size());
                                c1273100j7p.log("Scalpel#DataStore", StringBuilderCache.release(sb));
                                arrayList.addAll(((C1273660j8j) entry.getValue()).LIZJ);
                                C1273660j8j c1273660j8j = (C1273660j8j) entry.getValue();
                                ((ArrayList) c1273660j8j.LIZJ).clear();
                                c1273660j8j.LIZIZ = 0;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("after clear data msg: type: ");
                                sb2.append(((Number) entry.getKey()).intValue());
                                sb2.append(", length: ");
                                sb2.append(((ArrayList) ((C1273660j8j) entry.getValue()).LIZJ).size());
                                c1273100j7p.log("Scalpel#DataStore", StringBuilderCache.release(sb2));
                            }
                            C1273100j7p c1273100j7p2 = C1273100j7p.LIZ;
                            InterfaceC1273900j97 interfaceC1273900j97 = C1272820j7N.LIZ;
                            Integer numValueOf = null;
                            if (interfaceC1273900j97 == null) {
                                fValueOf = null;
                            } else {
                                fValueOf = Float.valueOf(interfaceC1273900j97.getFrameIntervalMillis());
                            }
                            c1273100j7p2.log("Scalpel#DataStore", Intrinsics.stringPlus("frameIntervalMillis: ", fValueOf));
                            InterfaceC1274990jAs interfaceC1274990jAs = new InterfaceC1274990jAs(arrayList) { // from class: X.0jAk
                                public final byte[] LIZ;

                                @Override // X.InterfaceC1274990jAs
                                public final C1273200j7z getRequestData() {
                                    C1273200j7z c1273200j7z = new C1273200j7z();
                                    c1273200j7z.LIZ = this.LIZ;
                                    return c1273200j7z;
                                }

                                @Override // X.InterfaceC1274990jAs
                                public final void onError(String str) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("PerfDataSession error: result=");
                                    sb3.append(-1);
                                    sb3.append(", message=");
                                    sb3.append((Object) str);
                                    C1273100j7p.LIZIZ(StringBuilderCache.release(sb3), "Scalpel");
                                }

                                @Override // X.InterfaceC1274990jAs
                                public final void LIZ(C1273200j7z response) {
                                    PerfDataResponse perfDataResponseDecode;
                                    Integer num;
                                    Intrinsics.checkNotNullParameter(response, "response");
                                    byte[] bArr = response.LIZ;
                                    if (bArr == null) {
                                        C1273100j7p.LIZIZ("PerfDataSession onResponse: empty data", "Scalpel");
                                        return;
                                    }
                                    String str = null;
                                    try {
                                        ProtoAdapter<PerfDataResponse> protoAdapter = PerfDataResponse.ADAPTER;
                                        Intrinsics.checkNotNull(bArr);
                                        perfDataResponseDecode = protoAdapter.decode(bArr);
                                    } catch (IOException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.lib.dat17.PerfDataSession", "onResponseData", "java/io/IOException", ProfileManager.VERSION);
                                        perfDataResponseDecode = null;
                                    }
                                    StringBuilder sb3 = new StringBuilder("PerfDataSession onResponse: code=");
                                    if (perfDataResponseDecode == null) {
                                        num = null;
                                    } else {
                                        num = perfDataResponseDecode.resCode;
                                    }
                                    sb3.append(num);
                                    sb3.append(", errmsg=");
                                    if (perfDataResponseDecode != null) {
                                        str = perfDataResponseDecode.errMsg;
                                    }
                                    sb3.append((Object) str);
                                    String msg = sb3.toString();
                                    Intrinsics.checkNotNullParameter(msg, "msg");
                                    SAppContext.LIZ.isDebug();
                                }

                                {
                                    ByteString byteStringOf$default;
                                    Intrinsics.checkNotNullParameter(arrayList, "dataList");
                                    PerfDataRequest.Builder builder = new PerfDataRequest.Builder();
                                    builder.build_time = Long.valueOf(SAppContext.LIZ.LIZLLL());
                                    for (AbstractC1273700j8n abstractC1273700j8n : arrayList) {
                                        PerfData.Builder builder2 = new PerfData.Builder();
                                        builder2.timestamp = Long.valueOf(abstractC1273700j8n.LIZ);
                                        builder2.data_type = Integer.valueOf(abstractC1273700j8n.LIZIZ().getValue());
                                        byte[] bArr = abstractC1273700j8n.LIZIZ;
                                        if (bArr == null || (byteStringOf$default = ByteString.Companion.of$default(ByteString.Companion, bArr, 0, 0, 3, null)) == null) {
                                            ByteString.Companion companion = ByteString.Companion;
                                            if (abstractC1273700j8n.LIZIZ == null) {
                                                abstractC1273700j8n.LIZIZ = abstractC1273700j8n.LIZ().encode();
                                            }
                                            byte[] bArr2 = abstractC1273700j8n.LIZIZ;
                                            Intrinsics.checkNotNull(bArr2);
                                            byteStringOf$default = ByteString.Companion.of$default(companion, bArr2, 0, 0, 3, null);
                                        }
                                        builder2.data = byteStringOf$default;
                                        builder.datas.add(builder2.build());
                                    }
                                    byte[] bArrEncode = builder.build().encode();
                                    Intrinsics.checkNotNullExpressionValue(bArrEncode, "requestBody.build().encode()");
                                    this.LIZ = bArrEncode;
                                }
                            };
                            IFeedbackApi.LIZ.getClass();
                            byte[] bArr = interfaceC1274990jAs.getRequestData().LIZ;
                            if (bArr != null) {
                                numValueOf = Integer.valueOf(bArr.length);
                            }
                            c1273100j7p2.log("ScalpelFeedbackNetwork", Intrinsics.stringPlus("start post ScalpelDataApi: dataSize=", numValueOf));
                            IFeedbackApi value = IFeedbackApi.Companion.LIZLLL.getValue();
                            if (value != null) {
                                value.post(new TypedByteArray("application/octet-stream", interfaceC1274990jAs.getRequestData().LIZ, new String[0]), 10485760, C1272790j7K.LIZ()).subscribe(new AConsumerS114S0100000_27(interfaceC1274990jAs, 7), new AConsumerS114S0100000_27(interfaceC1274990jAs, 8));
                            }
                        }
                    });
                }
            }
        }
        boolean z = LightLeakCanary.LIZ;
        float fLJFF = LightLeakCanary.LJFF();
        C1273190j7y c1273190j7y = LIZ;
        if (c1273190j7y == null) {
            d = 1.0d;
        } else {
            d = c1273190j7y.LJ;
        }
        if (fLJFF > d) {
            Single.just(1).observeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.0j7A
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
                    File file;
                    int i2 = i;
                    double d2 = d;
                    try {
                        SAppContext sAppContext = SAppContext.LIZ;
                        Context context = sAppContext.context();
                        if (context != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null)) != null && (file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, "scal_memory")) != null) {
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            File file2 = new File(file, "sHprof_" + i2 + '_' + jCurrentTimeMillis2 + '_' + sAppContext.LIZLLL() + "_scal_memory.zip");
                            C1272760j7H.LIZ(d2, jCurrentTimeMillis2, file, file2);
                            if (file2.exists()) {
                                C1273190j7y c1273190j7y2 = C1272670j78.LIZ;
                                C1272670j78.LJI(sAppContext.context(), true);
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.lib.sca18", "dummem2andupl3", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public static void LIZJ(int i, List list) {
        LIZLLL(i, list);
        Intrinsics.checkNotNullExpressionValue(C1263480isJ.LIZIZ().LIZ().LIZ, "getInstance().buffer.buffer");
        if (!r1.isEmpty()) {
            C1274950jAo.LIZ(Intrinsics.stringPlus("feedbackid:", Integer.valueOf(i)), C1263480isJ.LIZIZ().LIZ(), 0);
        }
    }

    public static void LIZIZ(int i, boolean z) throws Exception {
        if (!Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            try {
                NlpState nlpStateLJFF = LJFF(i, z);
                if ((nlpStateLJFF == null || nlpStateLJFF.code != 200) && !z) {
                    return;
                }
                if (LIZJ) {
                    C1273190j7y c1273190j7y = LIZ;
                    if (c1273190j7y != null && c1273190j7y.LIZ) {
                        LJII(i);
                    }
                    LIZJ(i, CollectionsKt__CollectionsKt.emptyList());
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lib.sca18", "fee", "java/lang/Exception", ProfileManager.VERSION);
                C1273100j7p.LIZ("ScalpelFeedback", "卡顿反馈采集内容出现问题 ");
                return;
            }
        }
        throw new Exception("feedback can't in main thread");
    }

    public static NlpState LJFF(int i, boolean z) {
        String strBody;
        Call<String> callRequestNlp;
        SsResponse<String> ssResponseExecute;
        NlpReqData nlpReqData = new NlpReqData();
        nlpReqData.setFeedback_id(String.valueOf(i));
        nlpReqData.set_hit_key(String.valueOf(z));
        IFeedbackApi.LIZ.getClass();
        try {
            MediaType mediaType = MediaType.parse("Content-Type, application/json");
            Gson gson = IFeedbackApi.Companion.LIZJ;
            RequestBody requestBodyCreate = RequestBody.create(mediaType, gson.toJson(nlpReqData));
            IFeedbackApi value = IFeedbackApi.Companion.LIZLLL.getValue();
            if (value == null || (callRequestNlp = value.requestNlp(requestBodyCreate, C1272790j7K.LIZ())) == null || (ssResponseExecute = callRequestNlp.execute()) == null || (strBody = ssResponseExecute.body()) == null) {
                strBody = "";
            }
            return (NlpState) gson.fromJson(strBody, NlpState.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lib.n.IFeedbackApi$Companion", "reqFeedBackNlp", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static void LIZLLL(int i, List types) {
        Call<String> callFeedback;
        SsResponse<String> ssResponseExecute;
        if (!LIZJ) {
            return;
        }
        Intrinsics.checkNotNullParameter(types, "types");
        long jCurrentTimeMillis = System.currentTimeMillis();
        UploadData uploadData = new UploadData();
        uploadData.setFeedbackID(i);
        uploadData.setStartingTime(SAppContext.LIZ.launchTime());
        uploadData.setFeedbackTime(jCurrentTimeMillis);
        uploadData.setColdLaunchNum(C1272660j77.LIZ);
        uploadData.setCanDataSalvageTypes(types);
        IFeedbackApi.LIZ.getClass();
        try {
            RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("Content-Type, application/json"), IFeedbackApi.Companion.LIZJ.toJson(uploadData));
            IFeedbackApi value = IFeedbackApi.Companion.LIZLLL.getValue();
            if (value != null && (callFeedback = value.feedback(requestBodyCreate, C1272790j7K.LIZ())) != null && (ssResponseExecute = callFeedback.execute()) != null) {
                ssResponseExecute.body();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lib.n.IFeedbackApi$Companion", "feedBack", "java/lang/Exception", ProfileManager.VERSION);
        }
        ScalpelDataAppend.LJII.getClass();
        ScalpelDataAppend value2 = ScalpelDataAppend.LJIIIIZZ.getValue();
        if (value2.LIZ != null) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            Keva keva = value2.LIZIZ;
            Intrinsics.checkNotNull(keva);
            keva.storeLong("feedback_last_time", jCurrentTimeMillis2);
            TransmitHandler transmitHandler = value2.LIZJ;
            Intrinsics.checkNotNull(transmitHandler);
            QmiHandler.removeCallbacks2(transmitHandler, value2.LJI);
            TransmitHandler transmitHandler2 = value2.LIZJ;
            Intrinsics.checkNotNull(transmitHandler2);
            transmitHandler2.postDelayed(value2.LJI, 600000L);
            TransmitHandler transmitHandler3 = value2.LIZJ;
            Intrinsics.checkNotNull(transmitHandler3);
            QmiHandler.removeCallbacks2(transmitHandler3, value2.LJFF);
            TransmitHandler transmitHandler4 = value2.LIZJ;
            Intrinsics.checkNotNull(transmitHandler4);
            transmitHandler4.postDelayed(value2.LJFF, 3600000L);
        }
    }

    public static void LJI(Context context, boolean z) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir;
        File file;
        File[] fileArrListFiles;
        long jLongValue;
        Long longOrNull;
        Long longOrNull2;
        Integer intOrNull = null;
        if (context != null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null)) != null && (file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, "scal_memory")) != null && (fileArrListFiles = file.listFiles()) != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isFile()) {
                    String name = file2.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "it.name");
                    if (StringsKt__StringsJVMKt.startsWith$default(name, "sHprof", false, 2, null)) {
                        String name2 = file2.getName();
                        Intrinsics.checkNotNullExpressionValue(name2, "it.name");
                        if (StringsKt__StringsJVMKt.endsWith$default(name2, "scal_memory.zip", false, 2, null)) {
                            if (file2 != null) {
                                String name3 = file2.getName();
                                Intrinsics.checkNotNullExpressionValue(name3, "targetZipFile.name");
                                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) name3, new String[]{"_"}, false, 0, 6, (Object) null);
                                long jLongValue2 = 0;
                                if (listSplit$default.size() == 6) {
                                    String str = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 1);
                                    if (str != null) {
                                        intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
                                    }
                                    String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 2);
                                    if (str2 != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                                        jLongValue = longOrNull2.longValue();
                                    } else {
                                        jLongValue = 0;
                                    }
                                    String str3 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, 3);
                                    if (str3 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str3)) != null) {
                                        jLongValue2 = longOrNull.longValue();
                                    }
                                    if (intOrNull != null) {
                                        C1272760j7H.LIZIZ(z, false, file2, intOrNull.intValue(), jLongValue, jLongValue2);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
    }
}
