package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Avk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282650Avk {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0Avl
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZ = value.booleanValue();
        Boolean value2 = new SSettingKey<Boolean>() { // from class: X.0Avm
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        LIZIZ = value2.booleanValue();
    }

    public static boolean LIZ(int i, Context context, boolean z) {
        boolean z2;
        Activity activity;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (z) {
            z2 = LIZIZ;
        } else {
            z2 = LIZ;
        }
        if (z2) {
            try {
                if ((context instanceof Activity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, i) != null && i > 0) {
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    return true;
                }
                return false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.dis10.ut.LiveExternalFixSwitch", "isViewValid", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return true;
            }
        }
        return true;
    }
}
