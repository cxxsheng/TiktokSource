package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sdk.account.twice_verify.TwiceVerifyWebActivity;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.0Vl7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C811140Vl7 {
    public static volatile C811140Vl7 LJFF;
    public final TransmitHandler LIZ;
    public InterfaceC811170VlA LIZIZ;
    public InterfaceC303130Bng LIZJ;
    public C802840VUp LIZLLL;
    public List<String> LJ;

    public final void LIZ() {
        if (this.LIZIZ != null) {
        } else {
            throw new RuntimeException("please class TwiceVerifyManager.init(TwiceVerifyDepend twiceVerifyDepend) first");
        }
    }

    public C811140Vl7() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TwiceVerifyManager_<init>_mHandler");
        this.LIZ = transmitHandler;
    }

    public static C811140Vl7 LIZJ() {
        if (LJFF == null) {
            synchronized (C811140Vl7.class) {
                LJFF = new C811140Vl7();
            }
        }
        return LJFF;
    }

    public final void LIZIZ(Runnable runnable) {
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() == Looper.myLooper()) {
            runnable.run();
            return;
        }
        TransmitHandler transmitHandler = this.LIZ;
        if (transmitHandler != null) {
            transmitHandler.post(runnable);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0Vl9] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Vl8] */
    public final void LIZLLL(Activity activity, String str, HashMap<String, String> map, InterfaceC303130Bng interfaceC303130Bng) {
        LIZ();
        this.LIZJ = interfaceC303130Bng;
        if ("block-info_verify".equals(str)) {
            this.LIZIZ.LIZIZ(new InterfaceC801120VNz() { // from class: X.0Vl8
                @Override // X.InterfaceC801120VNz
                public final void LIZ() {
                    InterfaceC303130Bng interfaceC303130Bng2 = this.LIZ.LIZJ;
                    if (interfaceC303130Bng2 != null) {
                        interfaceC303130Bng2.onSuccess("");
                        C811140Vl7.LIZJ().LIZJ = null;
                    }
                }

                @Override // X.InterfaceC801120VNz
                public final void onFailed(int i, String str2) {
                    InterfaceC303130Bng interfaceC303130Bng2 = this.LIZ.LIZJ;
                    if (interfaceC303130Bng2 != null) {
                        interfaceC303130Bng2.onError(i, str2);
                        C811140Vl7.LIZJ().LIZJ = null;
                    }
                }
            });
            return;
        }
        if ("block-face".equals(str)) {
            this.LIZIZ.LIZ(new InterfaceC801120VNz() { // from class: X.0Vl9
                @Override // X.InterfaceC801120VNz
                public final void LIZ() {
                    InterfaceC303130Bng interfaceC303130Bng2 = this.LIZ.LIZJ;
                    if (interfaceC303130Bng2 != null) {
                        interfaceC303130Bng2.onSuccess("");
                        C811140Vl7.LIZJ().LIZJ = null;
                    }
                }

                @Override // X.InterfaceC801120VNz
                public final void onFailed(int i, String str2) {
                    InterfaceC303130Bng interfaceC303130Bng2 = this.LIZ.LIZJ;
                    if (interfaceC303130Bng2 != null) {
                        interfaceC303130Bng2.onError(i, str2);
                        C811140Vl7.LIZJ().LIZJ = null;
                    }
                }
            });
            return;
        }
        Intent intent = new Intent();
        intent.setClass(activity, TwiceVerifyWebActivity.class);
        intent.putExtra(MiPushMessage.KEY_EXTRA, map);
        intent.putExtra("decision_config", str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
    }
}
