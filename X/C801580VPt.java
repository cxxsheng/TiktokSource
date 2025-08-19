package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.aweme.account.business.logout.LogoutDialogActivity;
import com.ss.android.ugc.aweme.account.experiment.AccountKickLogoutWhenDialogShowSettings;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VPt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C801580VPt {
    public static Drawable LIZ() {
        try {
            AhaUtil.Companion.getClass();
            return C2293861Ejl.LIZ(ScreenUtils.captureScreenshot());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.log9.LogoutDialogActivity$Companion", "getPrevActivityDecorDrawable", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @JvmStatic
    public static void LIZIZ(Context context, String str, String str2, ArrayList arrayList, C801630VPy c801630VPy, C0VQI c0vqi) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C0VMC.LIZ()) {
            return;
        }
        if (AccountKickLogoutWhenDialogShowSettings.LIZ()) {
            LogoutDialogActivity.i = new WeakReference<>(LIZ());
        }
        Intent intent = new Intent(context, (Class<?>) LogoutDialogActivity.class);
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("message", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            intent.putExtra("url", str2);
        }
        if (arrayList != null && (!arrayList.isEmpty())) {
            intent.putExtra("headers", arrayList);
        }
        if (c801630VPy != null) {
            intent.putExtra("session_drop_message", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c801630VPy.LIZ));
        }
        if (c0vqi != null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            intent.putExtra(UserBox.TYPE, string);
            LogoutDialogActivity.h.put(string, c0vqi);
        }
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        C0VMC.LIZIZ(true);
    }
}
