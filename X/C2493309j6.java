package X;

import com.bytedance.android.ec.adapter.api.message.wrapper.IWrapperMessage;
import com.bytedance.android.ec.adapter.api.messagev2.ILiveEcomGeneralMessage;
import com.bytedance.android.ec.adapter.api.messagev2.model.TraceTimeMetricV2;
import com.bytedance.android.livesdkapi.message.ExternalMessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.LiveEcomGeneralMessage")
/* renamed from: X.09j6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2493309j6 extends AbstractC2572609vt implements ILiveEcomGeneralMessage, IWrapperMessage {

    @SerializedName("content_type")
    public String a;

    @SerializedName("content_format")
    public String b;

    @SerializedName("logic_clock")
    public long c;

    @SerializedName("target_room_id")
    public long d;

    @SerializedName("trace_time_metric")
    public TraceTimeMetricV2 e;

    @SerializedName("data")
    public byte[] f;

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getIntType() {
        return 1003;
    }

    @Override // com.bytedance.android.ec.adapter.api.messagev2.ILiveEcomGeneralMessage
    public final byte[] getContent() {
        return this.f;
    }

    @Override // com.bytedance.android.ec.adapter.api.messagev2.ILiveEcomGeneralMessage
    public final String getContentFormat() {
        return this.b;
    }

    @Override // com.bytedance.android.ec.adapter.api.messagev2.ILiveEcomGeneralMessage
    public final String getContentType() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdkapi.message.IExternalLiveMessage
    public final ExternalMessageType getExternalMessageType() {
        return ExternalMessageType.EXTERNAL_SHOPPING;
    }

    @Override // com.bytedance.android.ec.adapter.api.messagev2.ILiveEcomGeneralMessage
    public final long getLogicClock() {
        return this.c;
    }

    @Override // com.bytedance.android.ec.adapter.api.messagev2.ILiveEcomGeneralMessage
    public final long getTargetRoomId() {
        return this.d;
    }

    @Override // com.bytedance.android.ec.adapter.api.messagev2.ILiveEcomGeneralMessage
    public final TraceTimeMetricV2 getTraceTimeMetric() {
        return this.e;
    }

    @Override // com.bytedance.android.ec.adapter.api.messagev2.ILiveEcomGeneralMessage
    public final String getOriginMessageId() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getMessageId());
        sb.append("");
        return StringBuilderCache.release(sb);
    }
}
