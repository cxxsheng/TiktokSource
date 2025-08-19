package X;

import android.net.Uri;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.google.gson.Gson;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Dtx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C357980Dtx {
    public static final C357980Dtx LIZ = new C357980Dtx();

    @JvmStatic
    public static final C358040Du3 LIZIZ(CommerceBaseResponse baseResponse) {
        Intrinsics.checkNotNullParameter(baseResponse, "baseResponse");
        C358040Du3 c358040Du3LIZ = null;
        if (baseResponse.getTtNetExtraInfo() == null) {
            return null;
        }
        try {
            c358040Du3LIZ = LIZ(baseResponse.getEcNetRequestEnd(), ECHybridGsonUtilKt.toJSONString(baseResponse.getTtNetExtraInfo()));
            return c358040Du3LIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.ect1", "gecnet1deti", "java/lang/Exception", ProfileManager.VERSION);
            return c358040Du3LIZ;
        }
    }

    @JvmStatic
    public static final C358050Du4 LJ(Object obj) {
        String strLJFF;
        if (obj == null) {
            return null;
        }
        try {
            Gson gson = new Gson();
            C358050Du4 c358050Du4 = (C358050Du4) gson.fromJson(ECHybridGsonUtilKt.toJSONString(obj), C358050Du4.class);
            if (c358050Du4 != null) {
                strLJFF = c358050Du4.LJFF();
            } else {
                strLJFF = null;
            }
            c358050Du4.LJIIIIZZ = (C358030Du2) gson.fromJson(strLJFF, C358030Du2.class);
            return c358050Du4;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.ect1", "gttnet1rei", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C358010Du0 LJFF(C358050Du4 requestInfo) {
        String strLIZIZ;
        String strLIZ;
        Integer numLIZ;
        Integer numLIZJ;
        Integer numLIZLLL;
        int iAreEqual;
        Integer numLIZIZ;
        Integer numLIZ2;
        String strLIZIZ2;
        Integer numLIZ3;
        String strLIZIZ3;
        String strLIZJ;
        Integer numLIZ4;
        Integer numLIZIZ2;
        Integer numLIZJ2;
        Integer numLJ;
        C358060Du5 c358060Du5LIZIZ;
        C358060Du5 c358060Du5LIZIZ2;
        C358060Du5 c358060Du5LIZIZ3;
        C358060Du5 c358060Du5LIZIZ4;
        C358060Du5 c358060Du5LIZIZ5;
        C358090Du8 c358090Du8LIZJ;
        C358090Du8 c358090Du8LIZJ2;
        C358070Du6 c358070Du6LIZLLL;
        C358110DuA c358110DuALJ;
        C358070Du6 c358070Du6LIZLLL2;
        C358070Du6 c358070Du6LIZLLL3;
        C358070Du6 c358070Du6LIZLLL4;
        C358100Du9 c358100Du9LIZ;
        C358100Du9 c358100Du9LIZ2;
        Intrinsics.checkNotNullParameter(requestInfo, "requestInfo");
        C358030Du2 c358030Du2 = requestInfo.LJIIIIZZ;
        if (c358030Du2 == null || (c358100Du9LIZ2 = c358030Du2.LIZ()) == null || (strLIZIZ = c358100Du9LIZ2.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        String path = Uri.parse(strLIZIZ).getPath();
        C358030Du2 c358030Du22 = requestInfo.LJIIIIZZ;
        Integer numLIZLLL2 = null;
        if (c358030Du22 != null && (c358100Du9LIZ = c358030Du22.LIZ()) != null) {
            strLIZ = c358100Du9LIZ.LIZ();
        } else {
            strLIZ = null;
        }
        C358030Du2 c358030Du23 = requestInfo.LJIIIIZZ;
        if (c358030Du23 != null && (c358070Du6LIZLLL4 = c358030Du23.LIZLLL()) != null) {
            numLIZ = c358070Du6LIZLLL4.LIZ();
        } else {
            numLIZ = null;
        }
        C358030Du2 c358030Du24 = requestInfo.LJIIIIZZ;
        if (c358030Du24 != null && (c358070Du6LIZLLL3 = c358030Du24.LIZLLL()) != null) {
            numLIZJ = c358070Du6LIZLLL3.LIZJ();
        } else {
            numLIZJ = null;
        }
        C358030Du2 c358030Du25 = requestInfo.LJIIIIZZ;
        if (c358030Du25 != null && (c358070Du6LIZLLL2 = c358030Du25.LIZLLL()) != null) {
            numLIZLLL = c358070Du6LIZLLL2.LIZLLL();
        } else {
            numLIZLLL = null;
        }
        C358030Du2 c358030Du26 = requestInfo.LJIIIIZZ;
        if (c358030Du26 != null && (c358110DuALJ = c358030Du26.LJ()) != null) {
            iAreEqual = Intrinsics.areEqual(c358110DuALJ.LIZ(), Boolean.TRUE);
        } else {
            iAreEqual = 0;
        }
        Integer numValueOf = Integer.valueOf(iAreEqual);
        C358030Du2 c358030Du27 = requestInfo.LJIIIIZZ;
        if (c358030Du27 != null && (c358070Du6LIZLLL = c358030Du27.LIZLLL()) != null) {
            numLIZIZ = c358070Du6LIZLLL.LIZIZ();
        } else {
            numLIZIZ = null;
        }
        C358030Du2 c358030Du28 = requestInfo.LJIIIIZZ;
        if (c358030Du28 != null && (c358090Du8LIZJ2 = c358030Du28.LIZJ()) != null) {
            numLIZ2 = c358090Du8LIZJ2.LIZ();
        } else {
            numLIZ2 = null;
        }
        C358030Du2 c358030Du29 = requestInfo.LJIIIIZZ;
        if (c358030Du29 != null && (c358090Du8LIZJ = c358030Du29.LIZJ()) != null) {
            strLIZIZ2 = c358090Du8LIZJ.LIZIZ();
        } else {
            strLIZIZ2 = null;
        }
        C358080Du7 c358080Du7LIZJ = requestInfo.LIZJ();
        if (c358080Du7LIZJ != null) {
            numLIZ3 = c358080Du7LIZJ.LIZ();
        } else {
            numLIZ3 = null;
        }
        C358080Du7 c358080Du7LIZJ2 = requestInfo.LIZJ();
        if (c358080Du7LIZJ2 != null) {
            strLIZIZ3 = c358080Du7LIZJ2.LIZIZ();
        } else {
            strLIZIZ3 = null;
        }
        C358080Du7 c358080Du7LIZJ3 = requestInfo.LIZJ();
        if (c358080Du7LIZJ3 != null) {
            strLIZJ = c358080Du7LIZJ3.LIZJ();
        } else {
            strLIZJ = null;
        }
        C358030Du2 c358030Du210 = requestInfo.LJIIIIZZ;
        if (c358030Du210 != null && (c358060Du5LIZIZ5 = c358030Du210.LIZIZ()) != null) {
            numLIZ4 = c358060Du5LIZIZ5.LIZ();
        } else {
            numLIZ4 = null;
        }
        C358030Du2 c358030Du211 = requestInfo.LJIIIIZZ;
        if (c358030Du211 != null && (c358060Du5LIZIZ4 = c358030Du211.LIZIZ()) != null) {
            numLIZIZ2 = c358060Du5LIZIZ4.LIZIZ();
        } else {
            numLIZIZ2 = null;
        }
        C358030Du2 c358030Du212 = requestInfo.LJIIIIZZ;
        if (c358030Du212 != null && (c358060Du5LIZIZ3 = c358030Du212.LIZIZ()) != null) {
            numLIZJ2 = c358060Du5LIZIZ3.LIZJ();
        } else {
            numLIZJ2 = null;
        }
        C358030Du2 c358030Du213 = requestInfo.LJIIIIZZ;
        if (c358030Du213 != null && (c358060Du5LIZIZ2 = c358030Du213.LIZIZ()) != null) {
            numLJ = c358060Du5LIZIZ2.LJ();
        } else {
            numLJ = null;
        }
        C358030Du2 c358030Du214 = requestInfo.LJIIIIZZ;
        if (c358030Du214 != null && (c358060Du5LIZIZ = c358030Du214.LIZIZ()) != null) {
            numLIZLLL2 = c358060Du5LIZIZ.LIZLLL();
        }
        return new C358010Du0(path, strLIZ, numLIZ, numLIZJ, numLIZLLL, numValueOf, numLIZIZ, numLIZ2, strLIZIZ2, numLIZ3, strLIZIZ3, strLIZJ, numLIZ4, numLIZIZ2, numLIZJ2, numLJ, numLIZLLL2);
    }

    public static JSONObject LJIIIIZZ(C358040Du3 c358040Du3) {
        Intrinsics.checkNotNullParameter(c358040Du3, "<this>");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, c358040Du3.LIZJ.LIZ);
            jSONObject.putOpt("method", c358040Du3.LIZJ.LIZIZ);
            jSONObject.putOpt("code", c358040Du3.LIZJ.LIZJ);
            jSONObject.putOpt("socket_reused", c358040Du3.LIZJ.LJFF);
            jSONObject.putOpt("connection_info", c358040Du3.LIZJ.LJI);
            jSONObject.putOpt("net_thread_priority", c358040Du3.LIZJ.LJII);
            jSONObject.putOpt("ttnet_version", c358040Du3.LIZJ.LJIIIIZZ);
            jSONObject.putOpt("priority_level", c358040Du3.LIZJ.LJIIIZ);
            jSONObject.putOpt("request_compress_type", c358040Du3.LIZJ.LJIIJ);
            jSONObject.putOpt("response_compress_type", c358040Du3.LIZJ.LJIIJJI);
            jSONObject.putOpt("effective_net_type", c358040Du3.LIZJ.LJIILIIL);
            jSONObject.putOpt("real_net_type", c358040Du3.LIZJ.LJIILLIIL);
            jSONObject.putOpt("before_stream", c358040Du3.LIZ.LIZ);
            jSONObject.putOpt("body_recv", c358040Du3.LIZ.LIZIZ);
            jSONObject.putOpt("connect_delay", c358040Du3.LIZ.LIZJ);
            jSONObject.putOpt("create_stream", c358040Du3.LIZ.LIZLLL);
            jSONObject.putOpt("dispatch", c358040Du3.LIZ.LJ);
            jSONObject.putOpt("dns", c358040Du3.LIZ.LJFF);
            jSONObject.putOpt("edge", c358040Du3.LIZ.LJI);
            jSONObject.putOpt("header_recv", c358040Du3.LIZ.LJII);
            jSONObject.putOpt("inner", c358040Du3.LIZ.LJIIIIZZ);
            jSONObject.putOpt("origin", c358040Du3.LIZ.LJIIIZ);
            jSONObject.putOpt("proxy", c358040Du3.LIZ.LJIIJ);
            jSONObject.putOpt("rtt", c358040Du3.LIZ.LJIIJJI);
            jSONObject.putOpt("security_callback", c358040Du3.LIZ.LJIIL);
            jSONObject.putOpt("send", c358040Du3.LIZ.LJIILIIL);
            jSONObject.putOpt("ssl", c358040Du3.LIZ.LJIILJJIL);
            jSONObject.putOpt("tcp", c358040Du3.LIZ.LJIILL);
            jSONObject.putOpt("ttfb", c358040Du3.LIZ.LJIILLIIL);
            jSONObject.putOpt("tt_agw", c358040Du3.LIZ.LJIIZILJ);
            jSONObject.putOpt("pre_request_duration", Long.valueOf(c358040Du3.LIZ.LJIJ));
            jSONObject.putOpt("net_total_duration", c358040Du3.LIZ.LJIJI);
            jSONObject.putOpt("after_request_duration", Long.valueOf(c358040Du3.LIZ.LJIJJ));
            jSONObject.putOpt("response_serializer_duration", Long.valueOf(c358040Du3.LIZ.LJIJJLI));
            jSONObject.putOpt("start_time", c358040Du3.LIZIZ.LIZ);
            jSONObject.putOpt("create_stream_start", c358040Du3.LIZIZ.LIZIZ);
            jSONObject.putOpt("create_stream_finish", c358040Du3.LIZIZ.LIZJ);
            jSONObject.putOpt("request_sent_time", c358040Du3.LIZIZ.LIZLLL);
            jSONObject.putOpt("response_recv_time", c358040Du3.LIZIZ.LJ);
            jSONObject.putOpt("end_time", c358040Du3.LIZIZ.LJFF);
            jSONObject.putOpt("ec_net_request_start", c358040Du3.LIZIZ.LJI);
            jSONObject.putOpt("ec_net_request_end", c358040Du3.LIZIZ.LJII);
            jSONObject.putOpt("app_level_request_start", c358040Du3.LIZIZ.LJIIIIZZ);
            jSONObject.putOpt("before_all_interceptors", c358040Du3.LIZIZ.LJIIIZ);
            jSONObject.putOpt("received_bytes", c358040Du3.LIZJ.LIZLLL);
            jSONObject.putOpt("sent_bytes", c358040Du3.LIZJ.LJ);
            jSONObject.putOpt("downlink_throughput", c358040Du3.LIZJ.LJIIL);
            jSONObject.putOpt("http_rtt", c358040Du3.LIZJ.LJIILJJIL);
            jSONObject.putOpt("tcp_rtt", c358040Du3.LIZJ.LJIILL);
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ut.ect1", "tjsonob", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    @JvmStatic
    public static final C358040Du3 LIZ(Long l, String info) {
        boolean z;
        String strLJFF;
        String strLJFF2;
        Intrinsics.checkNotNullParameter(info, "info");
        if (info.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        try {
            C358050Du4 c358050Du4 = (C358050Du4) new Gson().fromJson(info, C358050Du4.class);
            if (c358050Du4 == null || (strLJFF = c358050Du4.LJFF()) == null || strLJFF.length() == 0) {
                return null;
            }
            Gson gson = new Gson();
            if (c358050Du4 == null) {
                strLJFF2 = null;
            } else {
                strLJFF2 = c358050Du4.LJFF();
            }
            c358050Du4.LJIIIIZZ = (C358030Du2) gson.fromJson(strLJFF2, C358030Du2.class);
            LIZ.getClass();
            return new C358040Du3(LJI(c358050Du4, l), LJII(c358050Du4, l), LJFF(c358050Du4));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.ect1", "gecnet1detfjstr2", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return null;
        }
    }

    @JvmStatic
    public static final C358040Du3 LIZJ(SsResponse<?> retrofitResponse, long j) {
        String strLJFF;
        long jLongValue;
        Intrinsics.checkNotNullParameter(retrofitResponse, "retrofitResponse");
        if (retrofitResponse.raw().getExtraInfo() == null) {
            return null;
        }
        try {
            C358050Du4 c358050Du4 = (C358050Du4) new Gson().fromJson(ECHybridGsonUtilKt.toJSONString(retrofitResponse.raw().getExtraInfo()), C358050Du4.class);
            Gson gson = new Gson();
            if (c358050Du4 == null) {
                strLJFF = null;
            } else {
                strLJFF = c358050Du4.LJFF();
            }
            c358050Du4.LJIIIIZZ = (C358030Du2) gson.fromJson(strLJFF, C358030Du2.class);
            C357980Dtx c357980Dtx = LIZ;
            Intrinsics.checkNotNull(c358050Du4);
            c357980Dtx.getClass();
            C358000Dtz c358000DtzLJI = LJI(c358050Du4, null);
            Long lLJ = c358050Du4.LJ();
            if (lLJ != null) {
                jLongValue = Long.valueOf(j - lLJ.longValue()).longValue();
            } else {
                jLongValue = -1;
            }
            c358000DtzLJI.LJIJJ = jLongValue;
            C358020Du1 c358020Du1LJII = LJII(c358050Du4, null);
            return new C358040Du3(c358000DtzLJI, new C358020Du1(c358020Du1LJII.LIZ, c358020Du1LJII.LIZIZ, c358020Du1LJII.LIZJ, c358020Du1LJII.LIZLLL, c358020Du1LJII.LJ, c358020Du1LJII.LJFF, c358020Du1LJII.LJI, Long.valueOf(j), c358020Du1LJII.LJIIIIZZ, c358020Du1LJII.LJIIIZ), LJFF(c358050Du4));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.ect1", "gecnet1deti", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return null;
        }
    }

    public static C358020Du1 LJII(C358050Du4 requestInfo, Long l) {
        Long lValueOf;
        Long lValueOf2;
        Long lValueOf3;
        Long lValueOf4;
        C357970Dtw c357970DtwLJFF;
        C357960Dtv c357960DtvLIZIZ;
        Double dLJ;
        C357970Dtw c357970DtwLJFF2;
        C357960Dtv c357960DtvLIZIZ2;
        Double dLIZLLL;
        C357970Dtw c357970DtwLJFF3;
        C357960Dtv c357960DtvLIZIZ3;
        Double dLIZ;
        C357970Dtw c357970DtwLJFF4;
        C357960Dtv c357960DtvLIZIZ4;
        Double dLIZIZ;
        C357970Dtw c357970DtwLJFF5;
        C357960Dtv c357960DtvLIZIZ5;
        Double dLJFF;
        Intrinsics.checkNotNullParameter(requestInfo, "requestInfo");
        C358030Du2 c358030Du2 = requestInfo.LJIIIIZZ;
        Long lValueOf5 = null;
        if (c358030Du2 != null && (c357970DtwLJFF5 = c358030Du2.LJFF()) != null && (c357960DtvLIZIZ5 = c357970DtwLJFF5.LIZIZ()) != null && (dLJFF = c357960DtvLIZIZ5.LJFF()) != null) {
            lValueOf = Long.valueOf((long) (dLJFF.doubleValue() * 1000));
        } else {
            lValueOf = null;
        }
        C358030Du2 c358030Du22 = requestInfo.LJIIIIZZ;
        if (c358030Du22 != null && (c357970DtwLJFF4 = c358030Du22.LJFF()) != null && (c357960DtvLIZIZ4 = c357970DtwLJFF4.LIZIZ()) != null && (dLIZIZ = c357960DtvLIZIZ4.LIZIZ()) != null) {
            lValueOf2 = Long.valueOf((long) (dLIZIZ.doubleValue() * 1000));
        } else {
            lValueOf2 = null;
        }
        C358030Du2 c358030Du23 = requestInfo.LJIIIIZZ;
        if (c358030Du23 != null && (c357970DtwLJFF3 = c358030Du23.LJFF()) != null && (c357960DtvLIZIZ3 = c357970DtwLJFF3.LIZIZ()) != null && (dLIZ = c357960DtvLIZIZ3.LIZ()) != null) {
            lValueOf3 = Long.valueOf((long) (dLIZ.doubleValue() * 1000));
        } else {
            lValueOf3 = null;
        }
        C358030Du2 c358030Du24 = requestInfo.LJIIIIZZ;
        if (c358030Du24 != null && (c357970DtwLJFF2 = c358030Du24.LJFF()) != null && (c357960DtvLIZIZ2 = c357970DtwLJFF2.LIZIZ()) != null && (dLIZLLL = c357960DtvLIZIZ2.LIZLLL()) != null) {
            lValueOf4 = Long.valueOf((long) (dLIZLLL.doubleValue() * 1000));
        } else {
            lValueOf4 = null;
        }
        C358030Du2 c358030Du25 = requestInfo.LJIIIIZZ;
        if (c358030Du25 != null && (c357970DtwLJFF = c358030Du25.LJFF()) != null && (c357960DtvLIZIZ = c357970DtwLJFF.LIZIZ()) != null && (dLJ = c357960DtvLIZIZ.LJ()) != null) {
            lValueOf5 = Long.valueOf((long) (dLJ.doubleValue() * 1000));
        }
        return new C358020Du1(lValueOf, lValueOf2, lValueOf3, lValueOf4, lValueOf5, requestInfo.LJ(), requestInfo.LIZ(), l, requestInfo.LIZ(), requestInfo.LIZIZ());
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x020f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C358000Dtz LJI(X.C358050Du4 r30, java.lang.Long r31) {
        /*
            Method dump skipped, instructions count: 593
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C357980Dtx.LJI(X.0Du4, java.lang.Long):X.0Dtz");
    }

    public static Map LIZLLL(Object obj, C358050Du4 c358050Du4, int i) {
        C358030Du2 c358030Du2;
        C357940Dtt c357940DttLIZ;
        C357960Dtv c357960DtvLIZIZ;
        Long lLIZJ;
        Integer numLJIIZILJ;
        Integer numLJFF;
        Integer numLJIILL;
        Integer numLJIILJJIL;
        Integer numLJIILIIL;
        Integer numLJII;
        Integer numLIZIZ;
        Integer numLJI;
        Integer numLJIIIZ;
        Integer numLJIIIIZZ;
        Integer numLJIIJJI;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        long jLongValue;
        Long lLJ;
        Long lLIZLLL;
        Integer numLJIILJJIL2;
        Integer numLJIILL2;
        Integer numLJFF2;
        Integer numLJIIJ;
        Integer numLJ;
        Integer numLJIIL;
        C357970Dtw c357970DtwLJFF;
        C357970Dtw c357970DtwLJFF2;
        if ((i & 1) != 0) {
            obj = null;
        }
        if ((i & 2) != 0) {
            c358050Du4 = null;
        }
        if (obj == null && c358050Du4 == null) {
            return null;
        }
        if (c358050Du4 == null) {
            try {
                c358050Du4 = LJ(obj);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.ect1", "greip", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
                return null;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (c358050Du4 != null) {
            c358030Du2 = c358050Du4.LJIIIIZZ;
        } else {
            c358030Du2 = null;
        }
        if (c358030Du2 != null && c358050Du4.LIZJ() != null) {
            C358030Du2 c358030Du22 = c358050Du4.LJIIIIZZ;
            if (c358030Du22 != null && (c357970DtwLJFF2 = c358030Du22.LJFF()) != null) {
                c357940DttLIZ = c357970DtwLJFF2.LIZ();
            } else {
                c357940DttLIZ = null;
            }
            if (c358030Du22 == null || (c357970DtwLJFF = c358030Du22.LJFF()) == null) {
                c357960DtvLIZIZ = null;
            } else {
                c357960DtvLIZIZ = c357970DtwLJFF.LIZIZ();
            }
            C358080Du7 c358080Du7LIZJ = c358050Du4.LIZJ();
            if (c357960DtvLIZIZ != null) {
                lLIZJ = c357960DtvLIZIZ.LIZJ();
            } else {
                lLIZJ = null;
            }
            linkedHashMap.put("tt_total_duration", String.valueOf(lLIZJ));
            if (c357940DttLIZ != null) {
                numLJIIZILJ = c357940DttLIZ.LJIIZILJ();
            } else {
                numLJIIZILJ = null;
            }
            linkedHashMap.put("tt_net_duration", String.valueOf(numLJIIZILJ));
            if (c357940DttLIZ != null) {
                numLJFF = c357940DttLIZ.LJFF();
            } else {
                numLJFF = null;
            }
            linkedHashMap.put("tt_timing_dns", String.valueOf(numLJFF));
            if (c357940DttLIZ != null) {
                numLJIILL = c357940DttLIZ.LJIILL();
            } else {
                numLJIILL = null;
            }
            linkedHashMap.put("tt_timing_connect", String.valueOf(numLJIILL));
            if (c357940DttLIZ != null) {
                numLJIILJJIL = c357940DttLIZ.LJIILJJIL();
            } else {
                numLJIILJJIL = null;
            }
            linkedHashMap.put("tt_timing_ssl", String.valueOf(numLJIILJJIL));
            if (c357940DttLIZ != null) {
                numLJIILIIL = c357940DttLIZ.LJIILIIL();
            } else {
                numLJIILIIL = null;
            }
            linkedHashMap.put("tt_timing_send", String.valueOf(numLJIILIIL));
            if (c357940DttLIZ != null) {
                numLJII = c357940DttLIZ.LJII();
            } else {
                numLJII = null;
            }
            linkedHashMap.put("tt_timing_header_recv", String.valueOf(numLJII));
            if (c357940DttLIZ != null) {
                numLIZIZ = c357940DttLIZ.LIZIZ();
            } else {
                numLIZIZ = null;
            }
            linkedHashMap.put("tt_timing_body_recv", String.valueOf(numLIZIZ));
            if (c357940DttLIZ != null) {
                numLJI = c357940DttLIZ.LJI();
            } else {
                numLJI = null;
            }
            linkedHashMap.put("tt_timing_ttfb_edge", String.valueOf(numLJI));
            if (c357940DttLIZ != null) {
                numLJIIIZ = c357940DttLIZ.LJIIIZ();
            } else {
                numLJIIIZ = null;
            }
            linkedHashMap.put("tt_timing_ttfb_origin", String.valueOf(numLJIIIZ));
            if (c357940DttLIZ != null) {
                numLJIIIIZZ = c357940DttLIZ.LJIIIIZZ();
            } else {
                numLJIIIIZZ = null;
            }
            linkedHashMap.put("tt_timing_ttfb_inner", String.valueOf(numLJIIIIZZ));
            if (c357940DttLIZ != null) {
                numLJIIJJI = c357940DttLIZ.LJIIJJI();
            } else {
                numLJIIJJI = null;
            }
            linkedHashMap.put("tt_timing_ttfb_rtt", String.valueOf(numLJIIJJI));
            Long lLJI = c358050Du4.LJI();
            Long lLIZIZ = c358050Du4.LIZIZ();
            if (lLJI != null && lLIZIZ != null) {
                linkedHashMap.put("tt_timing_req_interceptor", String.valueOf(lLJI.longValue() - lLIZIZ.longValue()));
            }
            int iIntValue6 = 0;
            if (c357940DttLIZ != null && (numLJIIL = c357940DttLIZ.LJIIL()) != null) {
                iIntValue = numLJIIL.intValue();
            } else {
                iIntValue = 0;
            }
            if (c357940DttLIZ == null || (numLJ = c357940DttLIZ.LJ()) == null) {
                iIntValue2 = 0;
            } else {
                iIntValue2 = numLJ.intValue();
            }
            linkedHashMap.put("tt_timing_req_pre_process", String.valueOf(iIntValue + iIntValue2));
            if (c357940DttLIZ != null && (numLJIIJ = c357940DttLIZ.LJIIJ()) != null) {
                iIntValue3 = numLJIIJ.intValue();
            } else {
                iIntValue3 = 0;
            }
            if (c357940DttLIZ != null && (numLJFF2 = c357940DttLIZ.LJFF()) != null) {
                iIntValue4 = numLJFF2.intValue();
            } else {
                iIntValue4 = 0;
            }
            int i2 = iIntValue3 + iIntValue4;
            if (c357940DttLIZ != null && (numLJIILL2 = c357940DttLIZ.LJIILL()) != null) {
                iIntValue5 = numLJIILL2.intValue();
            } else {
                iIntValue5 = 0;
            }
            int i3 = i2 + iIntValue5;
            if (c357940DttLIZ != null && (numLJIILJJIL2 = c357940DttLIZ.LJIILJJIL()) != null) {
                iIntValue6 = numLJIILJJIL2.intValue();
            }
            linkedHashMap.put("tt_timing_req_create", String.valueOf(i3 + iIntValue6));
            long jLongValue2 = 0;
            if (c358080Du7LIZJ != null && (lLIZLLL = c358080Du7LIZJ.LIZLLL()) != null) {
                jLongValue = lLIZLLL.longValue();
            } else {
                jLongValue = 0;
            }
            if (c358080Du7LIZJ != null && (lLJ = c358080Du7LIZJ.LJ()) != null) {
                jLongValue2 = lLJ.longValue();
            }
            linkedHashMap.put("tt_timing_parse", String.valueOf(jLongValue - jLongValue2));
            linkedHashMap.put("tt_resp_body_size", String.valueOf(c358050Du4.LIZLLL()));
            linkedHashMap.put("tt_req_body_size", String.valueOf(c358050Du4.LJII()));
        }
        return linkedHashMap;
    }
}
