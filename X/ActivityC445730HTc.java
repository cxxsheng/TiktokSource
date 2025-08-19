package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.alliance.base.component.BaseProvider;
import com.bytedance.alliance.bean.PassData;
import com.bytedance.alliance.bean.WakeUpLog;
import com.bytedance.alliance.bean.WakeupComponentType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0HTc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class ActivityC445730HTc extends Activity {
    public long a = -1;

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ba.com3.bas183", "com_bytedance_alliance_base_component_BaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        final Context applicationContext = getApplicationContext();
        C443700HLh.LIZ.LJIILL(applicationContext);
        this.a = ToolUtils.LJFF();
        final boolean andSetFirstProcess = BaseProvider.getAndSetFirstProcess();
        super.onCreate(bundle);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, getResources().getConfiguration());
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.all.ba.com3.bas183", "INVOKESPECIAL_com_bytedance_alliance_base_component_BaseActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HW2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Bundle extras;
                Intent intent = this.c.getIntent();
                if (intent != null) {
                    extras = intent.getExtras();
                } else {
                    extras = null;
                }
                if (extras == null) {
                    C0HTH.LIZIZ("BDAlliance", "activity onCreate bundle is null");
                    this.c.finish();
                    return;
                }
                String string = extras.getString("md5");
                if (string != null && string.equals(DigestUtils.md5Hex("com.bytedance.push.alliance"))) {
                    PassData passData = new PassData(extras);
                    WakeUpLog wakeUpLog = new WakeUpLog();
                    wakeUpLog.b = extras.getString("source_app_package");
                    wakeUpLog.c = extras.getString("source_app_name");
                    wakeUpLog.a = "start_activity";
                    wakeUpLog.d = passData.c;
                    wakeUpLog.e = C0HW2.class.getName();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("extra_on_create_timestamp", this.c.a);
                        jSONObject.put("initiative_alliance_sdk_version_name", passData.e);
                        jSONObject.put("initiative_alliance_sdk_version_code", passData.d);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.all.ba.com3.BaseActivity$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    ((C446540HWf) C443700HLh.LIZ.LJIILIIL()).LJIILIIL(applicationContext, passData, wakeUpLog, andSetFirstProcess, jSONObject, WakeupComponentType.ACTIVITY);
                    return;
                }
                C0HTH.LIZIZ("BDAlliance", "activity onCreate md5 check not pass");
                this.c.finish();
            }
        });
        finish();
    }
}
