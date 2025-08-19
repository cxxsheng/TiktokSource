package Y;

import X.AbstractC1260350inG;
import X.C1258090ijc;
import X.C1260360inH;
import X.C1261580ipF;
import X.C1261760ipX;
import X.C1262440iqd;
import X.C1262450iqe;
import X.C1262850irI;
import X.C1262920irP;
import X.C1263840ist;
import X.C1690370tyq;
import X.C20234613zh;
import X.C444910HPy;
import X.InterfaceC1260370inI;
import X.InterfaceC1262480iqh;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Process;
import android.os.Trace;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.common.JarvisClock;
import com.bytedance.jarvis.core.Jarvis;
import com.bytedance.jarvis.experiencemap.config.Config;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.DeepLinkImpl;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ElseTabPreloadDurationExp;
import com.ss.android.ugc.aweme.experiment.ElseTabPreloadExp;
import com.ss.android.ugc.aweme.feed.adapter.AbstractFeedAdapter;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.follow.preload.FollowColdStartOptManager;
import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class ARunnableS83S0300000_27 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    public static final void run$1(ARunnableS83S0300000_27 aRunnableS83S0300000_27) {
        ((DeepLinkImpl) aRunnableS83S0300000_27.l0).lambda$startActivityWithOptions$11((Intent) aRunnableS83S0300000_27.l1, (Bundle) aRunnableS83S0300000_27.l2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$3(ARunnableS83S0300000_27 aRunnableS83S0300000_27) {
        C1690370tyq c1690370tyq = (C1690370tyq) aRunnableS83S0300000_27.l0;
        Aweme aweme = (Aweme) aRunnableS83S0300000_27.l1;
        IFeedViewHolder iFeedViewHolder = (IFeedViewHolder) aRunnableS83S0300000_27.l2;
        if (c1690370tyq.LJJIFFI != null) {
            c1690370tyq.LJJJJLI(iFeedViewHolder, aweme);
        }
    }

    public static final void run$5(ARunnableS83S0300000_27 aRunnableS83S0300000_27) {
        C1262440iqd c1262440iqd = (C1262440iqd) aRunnableS83S0300000_27.l0;
        InterfaceC1262480iqh interfaceC1262480iqh = (InterfaceC1262480iqh) aRunnableS83S0300000_27.l1;
        C1262450iqe c1262450iqe = (C1262450iqe) aRunnableS83S0300000_27.l2;
        c1262440iqd.getClass();
        try {
            try {
                interfaceC1262480iqh.LIZ(c1262450iqe);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ja.exp2.met5.ta.tas13", "lambda$triggerTask$1", "java/lang/Exception", ProfileManager.VERSION);
                C1262440iqd.LIZ(e, c1262450iqe);
            }
        } finally {
            c1262450iqe.LIZIZ = System.currentTimeMillis();
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.io.File, java.lang.Object] */
    public static final void run$0(ARunnableS83S0300000_27 aRunnableS83S0300000_27) {
        Context context = (Context) aRunnableS83S0300000_27.l0;
        Ref.ObjectRef infoFile = (Ref.ObjectRef) aRunnableS83S0300000_27.l1;
        Map map = (Map) aRunnableS83S0300000_27.l2;
        Intrinsics.checkNotNullParameter(context, "$context");
        Intrinsics.checkNotNullParameter(infoFile, "$infoFile");
        try {
            File fileLIZIZ = C1262920irP.LIZIZ(context, "meminfo");
            Unit unit = null;
            if (fileLIZIZ != null) {
                ?? file = new File(fileLIZIZ, "mem_info.json");
                infoFile.element = file;
                Intrinsics.checkNotNull(file);
                String absolutePath = file.getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath, "infoFile!!.absolutePath");
                C1263840ist.LIZ(context, absolutePath);
                String infoJson = C1261760ipX.LIZ.toJson(C1262850irI.LIZ(context, map));
                String absolutePath2 = C1262920irP.LJ(fileLIZIZ).getAbsolutePath();
                Intrinsics.checkNotNullExpressionValue(absolutePath2, "MemoryFileUtils.parseInfoFile(it).absolutePath");
                File fileLIZ = C444910HPy.LIZ(absolutePath2, true);
                if (fileLIZ != null) {
                    Intrinsics.checkNotNullExpressionValue(infoJson, "infoJson");
                    FilesKt__FileReadWriteKt.writeText$default(fileLIZ, infoJson, null, 2, null);
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sw.t.collector.MemoryInfoCollector", "dump$lambda-4", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static final void run$2(ARunnableS83S0300000_27 aRunnableS83S0300000_27) {
        long jLongValue;
        C20234613zh c20234613zh = (C20234613zh) aRunnableS83S0300000_27.l0;
        AbstractFeedAdapter abstractFeedAdapter = (AbstractFeedAdapter) aRunnableS83S0300000_27.l1;
        Handler handler = (Handler) aRunnableS83S0300000_27.l2;
        c20234613zh.getClass();
        if (ElseTabPreloadExp.LIZ()) {
            FollowColdStartOptManager.LIZ.getClass();
            boolean zLJIIIIZZ = FollowColdStartOptManager.LJIIIIZZ();
            if (zLJIIIIZZ) {
                Trace.beginSection("preloadViewHolder:Follow cache");
            } else {
                Trace.beginSection("preloadViewHolder:Follow");
            }
            ARunnableS160S0200000_27 aRunnableS160S0200000_27 = new ARunnableS160S0200000_27(c20234613zh, abstractFeedAdapter, 12);
            if (zLJIIIIZZ) {
                jLongValue = 0;
            } else {
                jLongValue = ((Number) ElseTabPreloadDurationExp.LIZ.getValue()).longValue();
            }
            handler.postDelayed(aRunnableS160S0200000_27, jLongValue);
            Trace.endSection();
            return;
        }
        abstractFeedAdapter.LJJLIIIJLJLI(0);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0inF, X.0inG] */
    public static final void run$4(ARunnableS83S0300000_27 aRunnableS83S0300000_27) {
        InterfaceC1260370inI interfaceC1260370inI = (InterfaceC1260370inI) aRunnableS83S0300000_27.l0;
        List list = (List) aRunnableS83S0300000_27.l1;
        JSONObject jSONObject = (JSONObject) aRunnableS83S0300000_27.l2;
        C1260360inH c1260360inH = (C1260360inH) interfaceC1260370inI;
        c1260360inH.getClass();
        if (list != null && !list.isEmpty()) {
            final C1258090ijc c1258090ijc = c1260360inH.LIZ;
            ?? r3 = new AbstractC1260350inG<List<C1261580ipF>>(c1258090ijc) { // from class: X.0inF
                public static final AtomicLong LIZIZ = new AtomicLong(0);
                public static final AtomicLong LIZJ = new AtomicLong(0);

                public final JSONArray LIZ(long j, Object obj, JSONObject jSONObject2) {
                    int iOptInt;
                    int reportMode;
                    String str;
                    List list2 = (List) obj;
                    if (list2.isEmpty()) {
                        return null;
                    }
                    long andIncrement = LIZJ.getAndIncrement();
                    JSONArray jSONArray = new JSONArray();
                    int i = 32;
                    int size = ((list2.size() - 1) / 32) + 1;
                    int size2 = list2.size();
                    int i2 = 0;
                    int i3 = 0;
                    while (i3 < size) {
                        int i4 = i3 * 32;
                        int iMin = Math.min(i, size2);
                        List<C1261580ipF> listSubList = list2.subList(i4, i4 + iMin);
                        if (jSONObject2 != null) {
                            iOptInt = jSONObject2.optInt("isEnd", i2);
                        } else {
                            iOptInt = 0;
                        }
                        JSONArray jSONArray2 = new JSONArray();
                        for (C1261580ipF c1261580ipF : listSubList) {
                            if (c1261580ipF != null) {
                                jSONArray2.put(c1261580ipF.LIZ());
                            }
                        }
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("data", jSONArray2);
                        jSONObject3.put("version", 6);
                        if (Jarvis.LIZIZ()) {
                            jSONObject3.put("localDiffTimeMs", JarvisClock.getAnchorTime());
                        }
                        jSONObject3.put("processId", Process.myPid());
                        jSONObject3.put("currentTimeMs", j);
                        jSONObject3.put("index", LIZIZ.getAndIncrement());
                        jSONObject3.put("batchSize", size);
                        jSONObject3.put("batchIndex", andIncrement);
                        jSONObject3.put("batchEnd", iOptInt);
                        Config config = C1261340ior.LJIIJ.LJII;
                        if (config != null) {
                            reportMode = config.getReportMode();
                        } else {
                            reportMode = 0;
                        }
                        jSONObject3.put("reportMode", reportMode);
                        C1258090ijc c1258090ijc2 = this.LIZ;
                        if (c1258090ijc2 != null) {
                            jSONObject3.put("appBootTimeMs", c1258090ijc2.LIZ);
                            InterfaceC1258260ijt interfaceC1258260ijt = this.LIZ.LIZLLL;
                            if (interfaceC1258260ijt != null) {
                                jSONObject3.put("buildTime", ((C1260310inC) interfaceC1258260ijt).LIZ("buildTime"));
                                jSONObject3.put("session", ((C1260310inC) this.LIZ.LIZLLL).LIZ("session"));
                                jSONObject3.put("cpuCore", ((C1260310inC) this.LIZ.LIZLLL).LIZ("cpuCore"));
                                jSONObject3.put("cpuHw", ((C1260310inC) this.LIZ.LIZLLL).LIZ("cpuHw"));
                            }
                            if (this.LIZ.LIZJ == 64) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            jSONObject3.put("is64Apk", str);
                            jSONObject3.put("updateVersionCode", this.LIZ.LIZIZ);
                        }
                        jSONArray.put(jSONObject3);
                        size2 -= iMin;
                        i3++;
                        i = 32;
                        i2 = 0;
                    }
                    return jSONArray;
                }
            };
            try {
                JSONArray jSONArrayLIZ = r3.LIZ(System.currentTimeMillis(), list, jSONObject);
                if (jSONArrayLIZ != null) {
                    for (int i = 0; i < jSONArrayLIZ.length(); i++) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayLIZ.optJSONObject(i);
                        if (jSONObjectOptJSONObject != null) {
                            r3.LIZ.LJ.getClass();
                            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("cprf_jarvis_user_events_raw", jSONObjectOptJSONObject, "com.ss.android.ugc.aweme.application.AwemeApplicationImpl", "com.ss.android.ugc.aweme.application.AwemeApplicationImpl", "lambda$semisugar$onEventV3$0", "(Ljava/lang/String;Lorg/json/JSONObject;)V", ProfileManager.VERSION);
                        }
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ja.ext2.app1.deliver.BaseDeliver", "deliver", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public ARunnableS83S0300000_27(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }

    public ARunnableS83S0300000_27(C1690370tyq c1690370tyq, Aweme aweme, IFeedViewHolder iFeedViewHolder, long j, int i) {
        this.$t = i;
        this.l0 = c1690370tyq;
        this.l1 = aweme;
        this.l2 = iFeedViewHolder;
    }
}
