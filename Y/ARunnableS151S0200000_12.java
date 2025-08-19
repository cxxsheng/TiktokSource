package Y;

import X.C0KX9;
import X.C502210Jg0;
import X.C543080LBn;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.base.runtime.depend.IChooseMediaResultCallback;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.dynamic.ui.DynamicRecordPermissionActivity;
import java.io.IOException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes5.dex */
public class ARunnableS151S0200000_12 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$3(ARunnableS151S0200000_12 aRunnableS151S0200000_12) {
        Function1 callback = (Function1) aRunnableS151S0200000_12.l0;
        Object obj = aRunnableS151S0200000_12.l1;
        Intrinsics.checkNotNullParameter(callback, "$callback");
        callback.invoke(obj);
    }

    public static final void run$0(ARunnableS151S0200000_12 aRunnableS151S0200000_12) {
        IChooseMediaResultCallback callback = (IChooseMediaResultCallback) aRunnableS151S0200000_12.l0;
        C502210Jg0 data = (C502210Jg0) aRunnableS151S0200000_12.l1;
        Intrinsics.checkNotNullParameter(callback, "$callback");
        Intrinsics.checkNotNullParameter(data, "$data");
        callback.onSuccess(data, "");
    }

    public static final void run$2(ARunnableS151S0200000_12 aRunnableS151S0200000_12) {
        DynamicRecordPermissionActivity dynamicRecordPermissionActivity = (DynamicRecordPermissionActivity) aRunnableS151S0200000_12.l0;
        Intent intent = (Intent) aRunnableS151S0200000_12.l1;
        dynamicRecordPermissionActivity.getClass();
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(dynamicRecordPermissionActivity, intent);
        dynamicRecordPermissionActivity.finish();
    }

    public static final void run$1(ARunnableS151S0200000_12 aRunnableS151S0200000_12) {
        C0KX9 this$0 = (C0KX9) aRunnableS151S0200000_12.l0;
        Activity activity = (Activity) aRunnableS151S0200000_12.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(activity, "$activity");
        Activity activity2 = this$0.LIZIZ.get();
        if (activity2 != null) {
            try {
                Uri uriLIZ = this$0.LIZ(activity2);
                if (uriLIZ != null) {
                    this$0.LIZJ = uriLIZ;
                    Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
                    if (Intrinsics.areEqual(this$0.LJ, "front")) {
                        C543080LBn.LIZ(intent);
                    }
                    intent.putExtra("output", uriLIZ);
                    intent.addFlags(3);
                    TimonTransmit.android_app_Activity_runOnUiThread(activity, new ARunnableS149S0200000_10(activity, intent, 0));
                    return;
                }
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sif.fea.XTakePhotoFeature", "executeTakePhotoTask$lambda$3", "java/io/IOException", ProfileManager.VERSION);
            }
        }
        this$0.LIZ.onFailed(0, "Sif Take photo failed");
    }

    public ARunnableS151S0200000_12(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
