package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ecom.pigeon.base.utils.TimeSyncHelper;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageBody;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONException;

/* renamed from: X.0edj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100680edj extends C1100720edn {
    public static final /* synthetic */ int LJII = 0;
    public Map<String, String> LJI;

    @Override // X.C1100720edn
    public final void LIZJ() throws JSONException {
        LIZLLL();
        super.LIZJ();
    }

    public final void LIZLLL() throws JSONException {
        Map<String, String> map = this.LJI;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pigeon_ext_");
                sb.append(entry.getKey());
                LIZIZ(StringsKt___StringsKt.take(entry.getValue(), 36), StringBuilderCache.release(sb));
            }
        }
    }

    public final void LJ(IMProxyMessage iMProxyMessage) throws JSONException {
        String str;
        if (iMProxyMessage == null) {
            return;
        }
        LIZIZ(String.valueOf(iMProxyMessage.getMsgId()), "message_id");
        LIZIZ(String.valueOf(iMProxyMessage.getMsgId()), "msg_id");
        LIZIZ(Integer.valueOf(iMProxyMessage.getMsgType()), "msg_type");
        LIZIZ(String.valueOf(TimeSyncHelper.INSTANCE.getServerTime()), "time");
        String str2 = iMProxyMessage.getExt().get("origin_service_message_id");
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        LIZIZ(str2, "origin_message_id");
        if (iMProxyMessage.isSelf()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        LIZIZ(str, "msg_sender");
        LIZIZ(iMProxyMessage.getConversationId(), "conversation_id");
        LIZIZ(Long.valueOf(iMProxyMessage.getConversationShortId()), "conversation_short_id");
        String str4 = iMProxyMessage.getExt().get("talk_id");
        if (str4 == null) {
            str4 = "";
        }
        LIZIZ(str4, "talk_id");
        String str5 = iMProxyMessage.getExt().get("s:client_message_id");
        if (str5 != null) {
            str3 = str5;
        }
        LIZIZ(str3, "client_message_id");
        this.LJI = iMProxyMessage.getExt();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1100680edj(InterfaceC1100100ecn depContext, String eventName) {
        super(depContext, eventName);
        Intrinsics.checkNotNullParameter(depContext, "depContext");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    public final void LJFF(IMProxyMessageBody iMProxyMessageBody, String currentUserId, int i) throws JSONException {
        String string;
        Object obj;
        String str;
        String str2;
        Integer numStatus;
        Intrinsics.checkNotNullParameter(currentUserId, "currentUserId");
        if (iMProxyMessageBody == null) {
            return;
        }
        LIZIZ(String.valueOf(iMProxyMessageBody.server_message_id()), "message_id");
        LIZIZ(String.valueOf(iMProxyMessageBody.server_message_id()), "msg_id");
        LIZIZ(String.valueOf(iMProxyMessageBody.message_type()), "msg_type");
        if (i != -1) {
            LIZIZ(String.valueOf(C1100970eeC.LIZ(i)), "msg_source");
        }
        LIZIZ(String.valueOf(TimeSyncHelper.INSTANCE.getServerTime()), "time");
        Long lSender = iMProxyMessageBody.sender();
        if (lSender != null) {
            string = lSender.toString();
        } else {
            string = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(currentUserId, string);
        String str3 = ProfileManager.VERSION;
        if (!zAreEqual) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        LIZIZ(obj, "msg_sender");
        LIZIZ(iMProxyMessageBody.conversation_id(), "conversation_id");
        LIZIZ(String.valueOf(iMProxyMessageBody.conversation_short_id()), "conversation_short_id");
        Map<String, String> mapExt = iMProxyMessageBody.ext();
        String str4 = "";
        if (mapExt == null || (str = mapExt.get("talk_id")) == null) {
            str = "";
        }
        LIZIZ(str, "talk_id");
        if (iMProxyMessageBody.status() != null && ((numStatus = iMProxyMessageBody.status()) == null || numStatus.intValue() != 0)) {
            str3 = "0";
        }
        LIZIZ(str3, "msg_enabled");
        Map<String, String> mapExt2 = iMProxyMessageBody.ext();
        if (mapExt2 != null && (str2 = mapExt2.get("s:client_message_id")) != null) {
            str4 = str2;
        }
        LIZIZ(str4, "client_message_id");
        this.LJI = iMProxyMessageBody.ext();
    }
}
