package X;

import android.app.AlertDialog;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.livedetect.LiveDetectService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import t.TimonTransmit;

/* renamed from: X.0WLs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class ActivityC826010WLs extends AppCompatActivity {
    public C0WM7 a;
    public ImageView b;
    public AlertDialog c;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        X3();
        TimonTransmit.android_app_Activity_runOnUiThread(this, new C0WJR(this));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bdt.liv283.TuringBaseLiveDetectActivity", "com_bytedance_bdturing_livedetect_TuringBaseLiveDetectActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void X3() {
        try {
            AlertDialog alertDialog = this.c;
            if (alertDialog != null && alertDialog.isShowing()) {
                this.c.findViewById(R.id.loading).clearAnimation();
                this.c.dismiss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.TuringBaseLiveDetectActivity", "dismissLoadingDlg", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void W3(C0WM7 c0wm7) {
        this.a = c0wm7;
        if (ContextCompat.checkSelfPermission(this, "android.permission.CAMERA") == 0) {
            if (c0wm7 != null) {
                c0wm7.LLILIL(1);
            }
        } else {
            if (!ActivityCompat.shouldShowRequestPermissionRationale(this, "android.permission.CAMERA") && !LiveDetectService.getInstance().isRequestCameraPermissionFirstTime()) {
                C0WM7 c0wm72 = this.a;
                if (c0wm72 == null) {
                    return;
                }
                c0wm72.l3();
                return;
            }
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.CAMERA"}, 1);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        if (LocationStateOptAB.isCacheEnable()) {
            LocationStateHelper.dispatchStateChanged("permission-activity");
        }
        int i2 = 1;
        if (i == 1) {
            LiveDetectService.getInstance().updatePermissionState();
            if (iArr.length > 0 && iArr[0] == 0) {
                C0WM7 c0wm7 = this.a;
                if (c0wm7 != null) {
                    c0wm7.LLILIL(2);
                    return;
                }
                return;
            }
            if (!ActivityCompat.shouldShowRequestPermissionRationale(this, "android.permission.CAMERA")) {
                i2 = 2;
            }
            C0WM7 c0wm72 = this.a;
            if (c0wm72 == null) {
                return;
            }
            c0wm72.onDenied(i2);
        }
    }
}
