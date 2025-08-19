package X;

import android.content.Context;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import android.os.Parcel;
import android.os.ServiceManager;
import android.view.Display;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity;
import com.bytedance.android.push.permission.boot.component.GoogleTstSysActivity;
import com.bytedance.common.device.DeviceKeyReceiver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.settings.LocalSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;
import t.TimonTransmit;

/* renamed from: X.0Hhz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractActivityC452480Hhz extends GoogleNotificationPermissionRequestActivity {
    public IBinder n;
    public IBinder o;
    public boolean p;
    public LinearLayout q;
    public View r;

    @Override // com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity
    public void LJI(String str, boolean z) {
    }

    public abstract void LJIIJ();

    public abstract void LJIIJJI(InterfaceC452670HiI interfaceC452670HiI);

    @Override // com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity, android.app.Activity
    public void finish() {
        C0HZA.LIZIZ(LJFF(), "[finish]removeHandlerCallback");
        super.finish();
    }

    @Override // com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        C0HZA.LIZIZ(LJFF(), "[onStop]");
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.pus.per.boo2.com3.BaseTstDialogActivity", "com_bytedance_android_push_permission_boot_component_BaseTstDialogActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void LJIIL() throws SecurityException {
        this.n = ServiceManager.getService("notification");
        final GoogleTstSysActivity googleTstSysActivity = (GoogleTstSysActivity) this;
        DeviceKeyReceiver.registerMultiTaskListener(new DeviceKeyReceiver.IMultiTaskListener() { // from class: X.0Hhy
            @Override // com.bytedance.common.device.DeviceKeyReceiver.IMultiTaskListener
            public final void enterMultiTask() {
                C0HZA.LIZIZ(googleTstSysActivity.LJFF(), "[enterMultiTask]");
                DeviceKeyReceiver.unregisterMultiTaskListener(this);
                AbstractActivityC452480Hhz abstractActivityC452480Hhz = googleTstSysActivity;
                String strLJFF = abstractActivityC452480Hhz.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[onUserClickHome]homeReason:");
                sb.append("user_click_multi_task");
                C0HZA.LIZIZ(strLJFF, StringBuilderCache.release(sb));
                abstractActivityC452480Hhz.LJI("user_click_multi_task", false);
            }

            @Override // com.bytedance.common.device.DeviceKeyReceiver.IMultiTaskListener
            public final void onPressHomeKey() {
                C0HZA.LIZIZ(googleTstSysActivity.LJFF(), "[onPressHomeKey]");
                DeviceKeyReceiver.unregisterMultiTaskListener(this);
                AbstractActivityC452480Hhz abstractActivityC452480Hhz = googleTstSysActivity;
                String strLJFF = abstractActivityC452480Hhz.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[onUserClickHome]homeReason:");
                sb.append("user_click_home");
                C0HZA.LIZIZ(strLJFF, StringBuilderCache.release(sb));
                abstractActivityC452480Hhz.LJI("user_click_home", false);
            }
        });
        Binder binder = new Binder();
        Method methodLJ = C02ZK.LJ(Context.class, "isUiContext", new Class[0]);
        Method methodLJ2 = C02ZK.LJ(Context.class, "getDisplay", new Class[0]);
        Method methodLJ3 = C02ZK.LJ(Display.class, "getDisplayId", new Class[0]);
        String strLJFF = LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[showToastDialog]topActivity:");
        sb.append(this);
        C0HZA.LIZIZ(strLJFF, StringBuilderCache.release(sb));
        String packageName = getPackageName();
        BinderC452500Hi1 binderC452500Hi1 = new BinderC452500Hi1(googleTstSysActivity);
        boolean zBooleanValue = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLJ, this, new Object[0])).booleanValue();
        int iIntValue = ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLJ3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLJ2, this, new Object[0]), new Object[0])).intValue();
        String strLJFF2 = LJFF();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[enqueueWithAPI34]pkg:");
        sb2.append(packageName);
        C0HZA.LIZIZ(strLJFF2, StringBuilderCache.release(sb2));
        int iIntValue2 = ((Integer) C02ZK.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.app.INotificationManager$Stub"), "TRANSACTION_enqueueToast").get(null)).intValue();
        String strLJFF3 = LJFF();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[enqueueWithAPI34]transactionCode:");
        sb3.append(iIntValue2);
        C0HZA.LIZIZ(strLJFF3, StringBuilderCache.release(sb3));
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("android.app.INotificationManager");
            parcelObtain.writeString(packageName);
            parcelObtain.writeStrongBinder(binder);
            parcelObtain.writeStrongBinder(binderC452500Hi1);
            parcelObtain.writeInt(1000);
            if (Build.VERSION.SDK_INT >= 34) {
                parcelObtain.writeBoolean(zBooleanValue);
            }
            parcelObtain.writeInt(iIntValue);
            this.n.transact(iIntValue2, parcelObtain, parcelObtain2, 0);
        } finally {
            parcelObtain2.recycle();
            parcelObtain.recycle();
        }
    }

    @Override // com.bytedance.android.push.permission.boot.component.GoogleNotificationPermissionRequestActivity
    public final void LJII(boolean z, String str) {
        if (z) {
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HdU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((LocalSettings) C0HTK.LIZ(this, LocalSettings.class)).LJZL(System.currentTimeMillis());
                }
            });
            String strLJFF = LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onShowResult]close dialog after ");
            sb.append(this.i.LJIIL);
            sb.append(" activity:");
            sb.append(this);
            C0HZA.LJI(strLJFF, StringBuilderCache.release(sb));
            TimonTransmit.android_view_View_postDelayed(this.q, new Runnable() { // from class: X.0Hi9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strLJFF2 = this.a.LJFF();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[onShowResult]close dialog now because toastDialogMaxShowTime:");
                    sb2.append(this.a);
                    C0HZA.LJI(strLJFF2, StringBuilderCache.release(sb2));
                    this.a.LJI("to_max_time", false);
                }
            }, this.i.LJIIL);
        }
        super.LJII(z, str);
        if (!z) {
            LJI(str, false);
        }
    }
}
