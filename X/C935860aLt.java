package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livehostapi.foundation.depend.ITTNetNQEConfigHelper;
import com.bytedance.android.livesdkapi.service.LiveNetLevel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0aLt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C935860aLt {
    public static final Integer[] LIZ = {18, 4163};
    public static final Integer[] LIZIZ = {15, 3147};
    public static final Integer[] LIZJ = {98, 69286};
    public static final Integer[] LIZLLL = {36, 7596};
    public static final int LJ;
    public static final int LJFF;
    public static final int LJI;
    public static final int LJII;
    public static final Integer[] LJIIIIZZ;

    static {
        C935920aLz c935920aLz = C935920aLz.LIZ;
        LJ = c935920aLz.getValue().LJFF();
        LJFF = c935920aLz.getValue().LJI();
        LJI = c935920aLz.getValue().LJII();
        LJII = c935920aLz.getValue().LJIIIIZZ();
        LJIIIIZZ = new Integer[]{Integer.valueOf(c935920aLz.getValue().LJIIIZ()), Integer.valueOf(c935920aLz.getValue().LJIIJ()), Integer.valueOf(c935920aLz.getValue().LJIIJJI()), Integer.valueOf(c935920aLz.getValue().LJIIL())};
    }

    public static LiveNetLevel LIZ() {
        Object objCreateFailure;
        int iIntValue;
        Object objCreateFailure2;
        int iIntValue2;
        Object objCreateFailure3;
        int iIntValue3;
        Object objCreateFailure4;
        int iIntValue4;
        int i;
        int i2;
        int averageSpeedInKBps;
        int iIntValue5;
        int iIntValue6;
        int iIntValue7;
        try {
            objCreateFailure = Integer.valueOf(TTNetInit.getEffectiveConnectionType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.n.pre11.net16", "obtttnet1nqe", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Object obj = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int iIntValue8 = -1;
        if (iIntValue == -1) {
            return new LiveNetLevel.ExtremelyPoor(1);
        }
        try {
            objCreateFailure2 = Integer.valueOf(TTNetInit.getNetworkQuality().LIZIZ);
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.li.n.pre11.net16", "obthtrtt", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (Result.m1872isFailureimpl(objCreateFailure2)) {
            objCreateFailure2 = null;
        }
        Integer num2 = (Integer) objCreateFailure2;
        if (num2 != null && (iIntValue7 = num2.intValue()) != -1) {
            Integer[] numArr = LIZ;
            if (iIntValue7 < numArr[0].intValue()) {
                iIntValue7 = numArr[0].intValue();
            } else if (iIntValue7 > numArr[1].intValue()) {
                iIntValue7 = numArr[1].intValue();
            }
            iIntValue2 = 1000 - (((iIntValue7 - numArr[0].intValue()) * 1000) / (numArr[1].intValue() - numArr[0].intValue()));
        } else {
            iIntValue2 = -1;
        }
        try {
            objCreateFailure3 = Integer.valueOf(TTNetInit.getNetworkQuality().LIZ);
            Result.m1866constructorimpl(objCreateFailure3);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.a.li.n.pre11.net16", "obttra16rtt", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure3 = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure3);
        }
        if (Result.m1872isFailureimpl(objCreateFailure3)) {
            objCreateFailure3 = null;
        }
        Integer num3 = (Integer) objCreateFailure3;
        if (num3 != null && (iIntValue6 = num3.intValue()) != -1) {
            Integer[] numArr2 = LIZIZ;
            if (iIntValue6 < numArr2[0].intValue()) {
                iIntValue6 = numArr2[0].intValue();
            } else if (iIntValue6 > numArr2[1].intValue()) {
                iIntValue6 = numArr2[1].intValue();
            }
            iIntValue3 = 1000 - (((iIntValue6 - numArr2[0].intValue()) * 1000) / (numArr2[1].intValue() - numArr2[0].intValue()));
        } else {
            iIntValue3 = -1;
        }
        try {
            objCreateFailure4 = Integer.valueOf(TTNetInit.getNetworkQuality().LIZJ);
            Result.m1866constructorimpl(objCreateFailure4);
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.b.a.li.n.pre11.net16", "obtdow1str1thr4", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure4 = ResultKt.createFailure(th4);
            Result.m1866constructorimpl(objCreateFailure4);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure4)) {
            obj = objCreateFailure4;
        }
        Integer num4 = (Integer) obj;
        if (num4 != null && (iIntValue5 = num4.intValue()) != -1) {
            Integer[] numArr3 = LIZJ;
            if (iIntValue5 < numArr3[0].intValue()) {
                iIntValue5 = numArr3[0].intValue();
            } else if (iIntValue5 > numArr3[1].intValue()) {
                iIntValue5 = numArr3[1].intValue();
            }
            iIntValue4 = ((iIntValue5 - numArr3[0].intValue()) * 1000) / (numArr3[1].intValue() - numArr3[0].intValue());
        } else {
            iIntValue4 = -1;
        }
        ITTNetNQEConfigHelper tTNetNQEConfigHelper = ((IMiddlewareHostApp) ServiceManager.LJIIJ(IHostApp.class)).getTTNetNQEConfigHelper();
        if (tTNetNQEConfigHelper != null && (averageSpeedInKBps = tTNetNQEConfigHelper.getAverageSpeedInKBps()) != -1) {
            Integer[] numArr4 = LIZLLL;
            if (averageSpeedInKBps < numArr4[0].intValue()) {
                averageSpeedInKBps = numArr4[0].intValue();
            } else if (averageSpeedInKBps > numArr4[1].intValue()) {
                averageSpeedInKBps = numArr4[1].intValue();
            }
            iIntValue8 = ((averageSpeedInKBps - numArr4[0].intValue()) * 1000) / (numArr4[1].intValue() - numArr4[0].intValue());
        }
        if (iIntValue2 > 0) {
            i = LJ * iIntValue2;
            i2 = 1;
        } else {
            i = 0;
            i2 = 0;
        }
        if (iIntValue3 > 0) {
            i += LJFF * iIntValue3;
            i2++;
        }
        if (iIntValue4 > 0) {
            i += LJI * iIntValue4;
            i2++;
        }
        if (iIntValue8 > 0) {
            i += LJII * iIntValue8;
            i2++;
        }
        if (i2 == 0) {
            return LiveNetLevel.Unknown.INSTANCE;
        }
        int i3 = (i / i2) / 100;
        Integer[] numArr5 = LJIIIIZZ;
        if (i3 > numArr5[0].intValue()) {
            return new LiveNetLevel.Good(i3);
        }
        if (i3 > numArr5[1].intValue()) {
            return new LiveNetLevel.Normal(i3);
        }
        if (i3 > numArr5[2].intValue()) {
            return new LiveNetLevel.Poor(i3);
        }
        if (i3 > numArr5[3].intValue()) {
            return new LiveNetLevel.ExtremelyPoor(i3);
        }
        return LiveNetLevel.Unknown.INSTANCE;
    }
}
