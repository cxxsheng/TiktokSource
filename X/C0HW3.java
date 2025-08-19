package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.alliance.base.component.BaseProvider;
import com.bytedance.alliance.bean.PassData;
import com.bytedance.alliance.bean.WakeUpLog;
import com.bytedance.alliance.bean.WakeupComponentType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.util.ToolUtils;
import org.json.JSONObject;

/* renamed from: X.0HW3, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HW3 implements C0HW7 {
    public static volatile C0HW3 b;
    public long a = -1;

    @Override // X.C0HW7
    public final void LJ(Context context, Bundle bundle) {
        C0HTH.LIZ("AllianceInstrumentation", "on Alliance InstrumentationStart");
        C443700HLh.LIZ.LJIILL(context);
        this.a = ToolUtils.LJFF();
        boolean andSetFirstProcess = BaseProvider.getAndSetFirstProcess();
        String string = bundle.getString("md5");
        if (string != null && string.equals(DigestUtils.md5Hex("com.bytedance.push.alliance"))) {
            PassData passData = new PassData(bundle);
            WakeUpLog wakeUpLog = new WakeUpLog();
            wakeUpLog.b = bundle.getString("source_app_package");
            wakeUpLog.c = bundle.getString("source_app_name");
            wakeUpLog.a = "start_instrumentation";
            wakeUpLog.d = passData.c;
            wakeUpLog.e = C0HW3.class.getName();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("extra_on_create_timestamp", this.a);
                jSONObject.put("initiative_alliance_sdk_version_name", passData.e);
                jSONObject.put("initiative_alliance_sdk_version_code", passData.d);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.all.ba.com3.AllianceInstrumentation", "onInstrumentationCreate", "java/lang/Throwable", ProfileManager.VERSION);
            }
            ((C446540HWf) C443700HLh.LIZ.LJIILIIL()).LJIILIIL(context, passData, wakeUpLog, andSetFirstProcess, jSONObject, WakeupComponentType.INSTRUMENTATION);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("instrumentation callApplicationOnCreate md5 check not pass, md5 is ");
        sb.append(string);
        C0HTH.LIZIZ("AllianceInstrumentation", StringBuilderCache.release(sb));
    }
}
