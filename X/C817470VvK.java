package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.LunaColorKV;
import com.ss.ugc.aweme.MusicCardInfo;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VvK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817470VvK {
    public static final Integer LIZ(Aweme aweme, String str) {
        List<LunaColorKV> list;
        Object next;
        String strConcat;
        Object objCreateFailure;
        MusicCardInfo musicCardInfo = aweme.musicCardInfo;
        Object obj = null;
        if (musicCardInfo == null || (list = musicCardInfo.lunaColor) == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((LunaColorKV) next).key, str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        LunaColorKV lunaColorKV = (LunaColorKV) next;
        if (lunaColorKV == null || (strConcat = lunaColorKV.value) == null) {
            return null;
        }
        try {
            int length = strConcat.length();
            if (length != 6) {
                if (length != 8) {
                    throw new IllegalArgumentException("the length of color string is invalid");
                }
            } else {
                strConcat = "FF".concat(strConcat);
            }
            Locale ENGLISH = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            String upperCase = strConcat.toUpperCase(ENGLISH);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            objCreateFailure = O.C("#", upperCase);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.mu.car.mus39", "pafucol", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (objCreateFailure != null) {
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                try {
                    objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor((String) objCreateFailure));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.pla1.bu.mu.car.mus39", "pafucol", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                }
            } else {
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            return (Integer) obj;
        }
        throw new IllegalArgumentException("the color string is null");
    }
}
