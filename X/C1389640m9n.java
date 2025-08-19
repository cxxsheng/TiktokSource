package X;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m9n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1389640m9n {
    public static final void LIZ(FragmentManager manager, DialogFragment dialogFragment, String str) {
        Intrinsics.checkNotNullParameter(dialogFragment, "<this>");
        Intrinsics.checkNotNullParameter(manager, "manager");
        IMLog.i("DialogFragmentHelper", "showAllowingStateLoss");
        try {
            Field declaredField = DialogFragment.class.getDeclaredField("mDismissed");
            Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
            declaredField.setAccessible(true);
            declaredField.set(dialogFragment, Boolean.FALSE);
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ut.dia8", "sall1sta1los", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        } catch (NoSuchFieldException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.cha.ut.dia8", "sall1sta1los", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        try {
            Field declaredField2 = DialogFragment.class.getDeclaredField("mShownByMe");
            Intrinsics.checkNotNullExpressionValue(declaredField2, "getDeclaredField(...)");
            declaredField2.setAccessible(true);
            declaredField2.set(dialogFragment, Boolean.TRUE);
        } catch (IllegalAccessException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.i.sd.cha.ut.dia8", "sall1sta1los", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        } catch (NoSuchFieldException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.i.sd.cha.ut.dia8", "sall1sta1los", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = manager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.add(dialogFragment, str);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
