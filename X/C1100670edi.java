package X;

import com.GlobalProxyLancet;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.ecom.pigeon.base.utils.PigeonUtils;
import com.ss.android.ecom.pigeon.base.utils.TimeSyncHelper;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageBody;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0edi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100670edi extends C1100720edn {
    public final long LJI;
    public final JSONObject LJII;

    @Override // X.C1100720edn
    public final void LIZJ() throws JSONException {
        LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LJII), "extJson");
        LIZIZ(String.valueOf(this.LJI), "monitor_no");
        super.LIZJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1100670edi(InterfaceC1100100ecn depContext, long j) {
        super(depContext, "troubleshoot_pigeon");
        Intrinsics.checkNotNullParameter(depContext, "depContext");
        this.LJI = j;
        this.LJII = new JSONObject();
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x01a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.ss.android.ecom.pigeon.conv.model.IConversationModel r13, int r14, com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage r15, int r16) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1100670edi.LIZLLL(com.ss.android.ecom.pigeon.conv.model.IConversationModel, int, com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage, int):void");
    }

    public final void LJ(String uid, String shopID, int i, IMProxyMessageBody msgBody, int i2) throws JSONException {
        String str;
        boolean z;
        String str2;
        String string;
        long jLongValue;
        String str3;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(shopID, "shopID");
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("uid", String.valueOf(msgBody.sender()));
        jSONObject.put("cid", uid);
        jSONObject.put("shop_id", shopID);
        jSONObject.put("conversation_id", msgBody.conversation_id());
        jSONObject2.put(PushMessageHelper.MESSAGE_TYPE, String.valueOf(msgBody.message_type()));
        jSONObject2.put("conversation_short_id", String.valueOf(msgBody.conversation_short_id()));
        jSONObject2.put("server_message_id", String.valueOf(msgBody.server_message_id()));
        jSONObject2.put("sub_conversation_short_id", String.valueOf(msgBody.sub_conversation_short_id()));
        Map<String, String> mapExt = msgBody.ext();
        if (mapExt != null) {
            str = mapExt.get("s:client_message_id");
        } else {
            str = null;
        }
        PigeonUtils pigeonUtils = PigeonUtils.INSTANCE;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        boolean z2 = true ^ z;
        pigeonUtils.getClass();
        if (z2) {
            str2 = str;
        } else {
            str2 = "";
        }
        PigeonUtils.LIZJ(msgBody.ext(), this.LJII);
        JSONObject jSONObject3 = this.LJII;
        Integer numConversation_type = msgBody.conversation_type();
        if (numConversation_type == null || (string = numConversation_type.toString()) == null) {
            string = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        jSONObject3.put("conversation_type", string);
        this.LJII.put("message_client_id", str);
        this.LJII.put("sub_conversation_short_id", msgBody.sub_conversation_short_id());
        if (i2 != -1) {
            this.LJII.put("msg_source", String.valueOf(C1100970eeC.LIZ(i2)));
        }
        LIZIZ(String.valueOf(TimeSyncHelper.INSTANCE.getServerTime()), "current_timestamp");
        LIZIZ(str2, "client_message_id");
        LIZIZ(str2, "message_client_id");
        LIZIZ(String.valueOf(msgBody.sender()), "sender_id");
        LIZIZ(String.valueOf(msgBody.server_message_id()), "server_message_id");
        LIZIZ(String.valueOf(msgBody.conversation_short_id()), "conversation_short_id");
        LIZIZ(String.valueOf(msgBody.message_type()), PushMessageHelper.MESSAGE_TYPE);
        Map<String, String> mapExt2 = msgBody.ext();
        if (mapExt2 != null && (str3 = mapExt2.get("src_create_time")) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str3)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        LIZIZ(String.valueOf(jLongValue), "src_create_time");
        LIZIZ(Integer.valueOf(i), Constants.APP_ID);
        LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "pigeon_info");
        LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), "imcloud_info");
        LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LJII), "extJson");
    }
}
