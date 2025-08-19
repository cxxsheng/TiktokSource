package X;

import android.content.Context;
import com.bytedance.common.model.PushCommonConfiguration;
import com.bytedance.common.push.interfaze.IPushCommonEventSender;
import com.bytedance.common.support.PushCommonSupport;
import com.ss.android.message.log.PushLog;
import com.ss.android.message.util.ToolUtils;
import org.json.JSONObject;

/* renamed from: X.0HAt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C440960HAt implements IPushCommonEventSender {
    public final /* synthetic */ C0HWL LIZ;

    @Override // com.bytedance.common.push.interfaze.IPushCommonEventSender
    public void onEvent(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
    }

    public C440960HAt(C0HWL c0hwl) {
        this.LIZ = c0hwl;
    }

    @Override // com.bytedance.common.push.interfaze.IPushCommonEventSender
    public final void onEventV3(String str, JSONObject jSONObject) {
        IPushCommonEventSender iPushCommonEventSender;
        PushCommonConfiguration pushCommonConfiguration = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration();
        if (ToolUtils.LJJIFFI(this.LIZ.a) && pushCommonConfiguration != null && (iPushCommonEventSender = pushCommonConfiguration.mIPushCommonEventSender) != null) {
            iPushCommonEventSender.onEventV3(str, jSONObject);
        } else {
            PushLog.onEventV3(this.LIZ.a, str, jSONObject, true);
        }
    }
}
