package X;

import com.bytedance.im.core.proto.MessageBody;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageBody;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14lD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20399614lD implements IMProxyMessageBody {
    public final MessageBody LIZ;

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageBody
    public final String conversation_id() {
        return this.LIZ.conversation_id;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageBody
    public final Long conversation_short_id() {
        return this.LIZ.conversation_short_id;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageBody
    public final Integer conversation_type() {
        return this.LIZ.conversation_type;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageBody
    public final Map<String, String> ext() {
        return this.LIZ.ext;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageBody
    public final Integer message_type() {
        return this.LIZ.message_type;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageBody
    public final Long sender() {
        return this.LIZ.sender;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageBody
    public final Long server_message_id() {
        return this.LIZ.server_message_id;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageBody
    public final Integer status() {
        return this.LIZ.status;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageBody
    public final Long sub_conversation_short_id() {
        Long l = this.LIZ.sub_conversation_short_id;
        if (l == null) {
            return null;
        }
        return l;
    }

    public C20399614lD(MessageBody msgBody) {
        Intrinsics.checkNotNullParameter(msgBody, "msgBody");
        this.LIZ = msgBody;
    }
}
