package X;

import android.app.Activity;
import com.bytedance.bdinstall.oaid.Oaid;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.apt.sharedpref.HomeSpManager;
import com.ss.android.ugc.aweme.main.MainTabPreferences;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;

/* renamed from: X.0g9U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1158810g9U {
    public static boolean LIZIZ() {
        boolean shouldShowPrivacyPolicyDialog = true;
        try {
            shouldShowPrivacyPolicyDialog = true ^ ((MainTabPreferences) HomeSpManager.getSP(AppContextManager.INSTANCE.getApplicationContext(), MainTabPreferences.class)).getShouldShowPrivacyPolicyDialog(true);
            return shouldShowPrivacyPolicyDialog;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awe1.pol6", "hasho7pri4di", "java/lang/Exception", ProfileManager.VERSION);
            return shouldShowPrivacyPolicyDialog;
        }
    }

    public static void LIZ(Activity activity) {
        if (LIZIZ()) {
            C1147990fs2.LIZ("PolicyDialogObserver", "addPrivacyDialogShowListener() 隐私弹窗已经同意");
            C1157360g79.LIZ().onPrivacyOk();
            Oaid.instance(AppContextManager.INSTANCE.getApplicationContext()).LIZJ();
        } else {
            C1147990fs2.LIZ("PolicyDialogObserver", "addPrivacyDialogShowListener() 隐私弹窗还未同意，注册监听");
            DialogShowingManager.Companion.getInstance(activity).setOnPrivacyDialogStateChangeListener(new DialogShowingManager.OnGuideShowingListener() { // from class: X.0g9g
                @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
                public final void onGuideShow() {
                    C1147990fs2.LIZ("PolicyDialogObserver", "addPrivacyDialogShowListener() 隐私弹窗展示");
                }

                @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
                public final void onGuideHide() {
                    C1157360g79.LIZ().onPrivacyOk();
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    Oaid.instance(appContextManager.getApplicationContext()).LIZJ();
                    C0H53.LIZ.LIZJ(appContextManager.getApplicationContext());
                    C1147990fs2.LIZ("PolicyDialogObserver", "addPrivacyDialogShowListener() 隐私弹窗关闭，同意");
                }
            });
        }
    }
}
