package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.message.IRemindMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;

@ProtoMessage("webcast.im.NoticeMessage")
/* renamed from: X.0oXq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1481430oXq extends BaseLiveMessage implements IRemindMessage {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String a;

    @SerializedName("notice_type")
    public int b;

    @SerializedName("version")
    public int c;

    @SerializedName("popup_window_url")
    public String d;

    @SerializedName("popup_window_extra")
    public String e;

    @SerializedName("style")
    public String f;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public Text g;

    @SerializedName("top_icon_url")
    public String h;

    @SerializedName("violation_reason")
    public Text i;

    @SerializedName("display_text")
    public Text j;

    @SerializedName("tips_title")
    public Text k;

    @SerializedName("tips_url")
    public String l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("notice_title")
    public Text f3393m;

    @SerializedName("notice_content")
    public Text n;

    @SerializedName("notice_time")
    public int o;

    @SerializedName("limit_notice_key")
    public String p;

    @SerializedName("button_confirm")
    public Text q;

    @SerializedName("button_cancel")
    public Text r;

    @SerializedName("event_name")
    public String s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("decoration_audited_content")
    public String f3394t;

    @SerializedName("punish_time")
    public long u;

    @SerializedName("countdown_time")
    public long v;

    @SerializedName("education_url")
    public String w;

    @SerializedName("education_task_record_id")
    public long x;

    @SerializedName("log_extra")
    public String y;
    public Map<String, String> z;

    @Override // com.bytedance.android.live.base.model.message.IRemindMessage
    public final String getContent() {
        return this.a;
    }

    @Override // com.bytedance.android.live.base.model.message.IRemindMessage
    public final IText getNoticeContent() {
        return this.n;
    }

    @Override // com.bytedance.android.live.base.model.message.IRemindMessage
    public final int getNoticeType() {
        return this.b;
    }

    public C1481430oXq() {
        this.type = MessageType.REMIND;
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean supportDisplayText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText()) {
            return true;
        }
        return false;
    }

    public final Map<String, String> LJIILJJIL() {
        if (this.z == null) {
            this.z = new HashMap();
            String str = this.y;
            if (str != null && str.length() > 0) {
                try {
                    for (Map.Entry entry : ((HashMap) GsonHelper.get().fromJson(this.y, new TypeToken<HashMap<String, Object>>() { // from class: X.01kv
                    }.getType())).entrySet()) {
                        ((HashMap) this.z).put((String) entry.getKey(), entry.getValue().toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.mes.mo.rem27", "glexma", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return this.z;
    }

    @Override // com.bytedance.android.live.base.model.message.IRemindMessage
    public final void setContent(String str) {
        this.a = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IRemindMessage
    public final void setNoticeType(int i) {
        this.b = i;
    }
}
