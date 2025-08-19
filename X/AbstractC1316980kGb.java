package X;

import Y.ACallableS115S0200000_20;
import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.AntiAddictionNoticeComponent;
import com.ss.android.ugc.aweme.compliance.protection.antiaddiction.usagestatistic.core.UsageStatistic;
import com.ss.android.ugc.aweme.utils.ActivityStack;

/* renamed from: X.0kGb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1316980kGb extends Fragment implements SceneInterface {
    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/protection/antiaddiction/ui/AbsRemindFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "AbsRemindFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        AntiAddictionNoticeComponent.a.getClass();
        UsageStatistic usageStatistic = AntiAddictionNoticeComponent.h;
        if (usageStatistic.LIZLLL != null) {
            if (!usageStatistic.LIZJ.isRunning()) {
                usageStatistic.LIZJ.start();
            }
            usageStatistic.LJI();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        AntiAddictionNoticeComponent.a.getClass();
        UsageStatistic usageStatistic = AntiAddictionNoticeComponent.h;
        if (usageStatistic.LIZLLL != null) {
            if (usageStatistic.LIZJ.isRunning()) {
                usageStatistic.LIZJ.stop();
            }
            usageStatistic.LJI();
        }
    }

    public final void uV() {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Activity previousActivity = ActivityStack.getPreviousActivity();
        if (previousActivity != null && (window = previousActivity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = null;
            try {
                boolean zIsDrawingCacheEnabled = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.isDrawingCacheEnabled();
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setDrawingCacheEnabled(true);
                Bitmap drawingCache = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getDrawingCache();
                if (drawingCache != null) {
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(drawingCache);
                }
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setDrawingCacheEnabled(zIsDrawingCacheEnabled);
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap != null) {
                    Task.callInBackground(new ACallableS115S0200000_20(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, this, 1));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.pro1.ant.ui.abs117", "sypre4acba", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
