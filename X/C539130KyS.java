package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS177S1200000_2;
import kotlin.jvm.internal.ALambdaS50S2200000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KyS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C539130KyS {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, String url, Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent("android.intent.action.VIEW", Uri.parse(url)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cla.cla2.t.ut.mat8", "shbbro2", "java/lang/Exception", ProfileManager.VERSION);
            if (function1 != null) {
                function1.invoke(e);
            }
        }
    }

    public static void LIZIZ(Context context, String title, String url, Function1 function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(url, "url");
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setFlags(268435457);
        try {
            Uri uriLIZ = C460830HvS.LIZ(context, new File(url));
            intent.putExtra("android.intent.extra.STREAM", uriLIZ);
            String type = context.getContentResolver().getType(uriLIZ);
            if (type == null || type.length() <= 0) {
                type = "*/*";
            }
            intent.setType(type);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, Intent.createChooser(intent, title));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cla.cla2.t.ut.mat8", "shbsys", "java/lang/Exception", ProfileManager.VERSION);
            if (function1 != null) {
                function1.invoke(e);
            }
        }
    }

    public static void LIZJ(FragmentActivity activity, String str, String str2, Function1 function1, Function1 function12) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((str == null || str.length() == 0) && (str2 == null || str2.length() == 0)) {
            return;
        }
        DuxActionSheet.Companion companion = DuxActionSheet.Companion;
        DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
        if (str != null && str.length() > 0) {
            duxActionSheetBuilder.addAction(activity.getString(R.string.__res_0x7f111403), null, new ALambdaS177S1200000_2(activity, (FragmentActivity) str, (String) function1, (Function1<? super Throwable, Unit>) 0));
        }
        if (str2 != null && str2.length() > 0) {
            duxActionSheetBuilder.addAction(activity.getString(R.string.__res_0x7f111404), null, new ALambdaS50S2200000_2(activity, (FragmentActivity) "文件分享", str2, (String) function12, (Function1<? super Throwable, Unit>) 0));
        }
        duxActionSheetBuilder.build().show(activity.getSupportFragmentManager(), (String) null);
    }
}
