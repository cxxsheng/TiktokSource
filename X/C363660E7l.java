package X;

import com.bytedance.android.ec.yata.common.expr.YataExprResult;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.patch.PatchInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0E7l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363660E7l {
    public boolean LJIIIZ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public long LJIILIIL;
    public Throwable LJIILL;
    public final int LJIILLIIL;
    public final String LJIIZILJ;
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public String LJFF = "";
    public String LJI = "";
    public String LJII = "";
    public final Map<String, String> LJIIIIZZ = new LinkedHashMap();
    public String LJIIJ = "";
    public String LJIILJJIL = "p1";

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LJIILLIIL), this.LJIIZILJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C363660E7l) {
            return CheckNpe.checkEqual(((C363660E7l) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("YataErrorCodeModel:%s,%s", LIZIZ());
    }

    public final void LIZJ() {
        this.LJIILJJIL = "p0";
        this.LJIIIIZZ.put("error_level", "p0");
    }

    public final Map<String, Object> LIZLLL() {
        Object objCreateFailure;
        Pair[] pairArr = new Pair[11];
        pairArr[0] = TuplesKt.to("code", Integer.valueOf(this.LJIILLIIL));
        pairArr[1] = TuplesKt.to("message", this.LJIIZILJ);
        pairArr[2] = TuplesKt.to("trigger", this.LIZ);
        pairArr[3] = TuplesKt.to("origin_trigger", this.LIZIZ);
        pairArr[4] = TuplesKt.to("node_name", this.LIZLLL);
        pairArr[5] = TuplesKt.to("detail", this.LJFF);
        pairArr[6] = TuplesKt.to("origin_detail", this.LJI);
        pairArr[7] = TuplesKt.to("yata_version", "1.21.0");
        pairArr[8] = TuplesKt.to("error_trace", this.LJII);
        pairArr[9] = TuplesKt.to("error_level", this.LJIILJJIL);
        try {
            objCreateFailure = C363130E5k.LIZ().toJson(this.LJIIIIZZ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.y.com.er.YataErrorCodeModel", "toEventParamsMap", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        if (objCreateFailure == null) {
            objCreateFailure = "";
        }
        pairArr[10] = TuplesKt.to("params", objCreateFailure);
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public final void LJI(String str) {
        if (!StringsKt__StringsKt.isBlank(str) && (!Intrinsics.areEqual(str, "null"))) {
            this.LJ = str;
        }
        LJIIIIZZ("key", str);
    }

    public final void LJII(String str) {
        this.LIZLLL = String.valueOf(str);
        this.LJIIIIZZ.put("name", String.valueOf(str));
    }

    public final void LJFF(YataExprResult yataExprResult) {
        if (yataExprResult.LIZ) {
            this.LJIIIIZZ.put("expr_code", String.valueOf(yataExprResult.LJFF));
            this.LJIIIIZZ.put("origin_expr", yataExprResult.LIZIZ);
            this.LJIIIIZZ.put("error_expr", String.valueOf(yataExprResult.LIZLLL));
            LJ(yataExprResult.LJ);
        }
    }

    public final void LJIIIZ(PatchInfo patchInfo) {
        String op;
        String from;
        Map<String, String> map = this.LJIIIIZZ;
        String path = null;
        if (patchInfo != null) {
            op = patchInfo.getOp();
        } else {
            op = null;
        }
        map.put("op", String.valueOf(op));
        Map<String, String> map2 = this.LJIIIIZZ;
        if (patchInfo != null) {
            from = patchInfo.getFrom();
        } else {
            from = null;
        }
        map2.put("from", String.valueOf(from));
        Map<String, String> map3 = this.LJIIIIZZ;
        if (patchInfo != null) {
            path = patchInfo.getPath();
        }
        map3.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, String.valueOf(path));
    }

    public final void LIZ(String str) {
        if (str != null) {
            String strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsKt.trim((CharSequence) str).toString(), " ", "_", false, 4, (Object) null), "\n", "_", false, 4, (Object) null);
            if (strReplace$default.length() > 255 || !new Regex("^[aa-zA-Z0-9-._/:%]+$").matches(strReplace$default)) {
                strReplace$default = "NotMatchMetricsStandard";
            }
            this.LJFF = strReplace$default;
            this.LJI = str;
            this.LJIIIIZZ.put("origin_detail", str);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
    }

    public final void LJ(Throwable th) {
        String strRelease;
        if (th != null) {
            this.LJIILL = th;
            try {
                strRelease = C440240H7z.LIZIZ(th);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.y.com.er.YataErrorCodeModel", "withException", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("yataStackTraceToString Crash ");
                sb.append(e.getMessage());
                strRelease = StringBuilderCache.release(sb);
            }
            this.LJII = strRelease;
            YaTaLog yaTaLog = YaTaLog.INSTANCE;
            ALambdaS838S0100000_7 aLambdaS838S0100000_7 = new ALambdaS838S0100000_7(this, 76);
            yaTaLog.getClass();
            YaTaLog.LIZLLL("YataErrorCodeModel", aLambdaS838S0100000_7, th);
            LJIIIIZZ(BgAudioManagerClient.API_CALLBACK_EXCEPTION, th.getMessage());
        }
    }

    public final void LJIIJ(String str) {
        String strReplace;
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsKt.trim((CharSequence) String.valueOf(str)).toString(), " ", "_", false, 4, (Object) null), "\n", "_", false, 4, (Object) null);
        if (strReplace$default.length() <= 255 && new Regex("^[aa-zA-Z0-9-._/:%]+$").matches(strReplace$default)) {
            strReplace = new Regex("\\d+").replace(strReplace$default, "0");
        } else {
            strReplace = "NotMatchMetricsStandard";
        }
        this.LIZ = strReplace;
        this.LIZIZ = String.valueOf(str);
        this.LJIIIIZZ.put("trigger", String.valueOf(str));
    }

    public final void LJIIIIZZ(String str, String str2) {
        this.LJIIIIZZ.put(str, String.valueOf(str2));
    }

    public C363660E7l(int i, String str) {
        this.LJIILLIIL = i;
        this.LJIIZILJ = str;
    }
}
