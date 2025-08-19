package com.bytedance.android.live.liveinteract.plantform.linksecurity.rts.model;

import X.C07WH;
import X.C0A2Z;
import X.C0A95;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.ILinkmicRtsUpdateLinkStatusContent;
import com.bytedance.android.livesdk.multilink.base.model.ILinkmicRtsUpdateLinkStatusContentKt;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicRtsUpdateLinkStatusContent extends FlexModelBase<ILinkmicRtsUpdateLinkStatusContent> implements ILinkmicRtsUpdateLinkStatusContent, InterfaceC2508409lX, C07WH {
    public static final C0A95 Companion = new Object() { // from class: X.0A95
    };
    public static final InterfaceC21248117ym<LinkmicRtsUpdateLinkStatusContent> META;
    public static final InterfaceC21252217zR meta_ack_message;
    public static final InterfaceC21252217zR meta_force_resume_audio_stream;
    public static final InterfaceC21252217zR meta_force_resume_video_stream;
    public static final InterfaceC21252217zR meta_is_ktv;
    public static final InterfaceC21252217zR meta_link_type;
    public static final InterfaceC21252217zR meta_need_ack;
    public static final InterfaceC21252217zR meta_silence_status;
    public static final InterfaceC21252217zR meta_target_linkmic_id_str;
    public static final InterfaceC21252217zR meta_target_open_id;
    public static final InterfaceC21252217zR meta_target_user_id;

    @SerializedName("ack_message")
    public String ackMessage;

    @SerializedName("force_resume_audio_stream")
    public boolean forceResumeAudioStream;

    @SerializedName("force_resume_video_stream")
    public boolean forceResumeVideoStream;

    @SerializedName("is_ktv")
    public boolean isKtv;

    @SerializedName("link_type")
    public int linkType;

    @SerializedName("need_ack")
    public boolean needAck;

    @SerializedName("silence_status")
    public int silenceStatus;

    @SerializedName("target_user_id")
    public final long targetAwemeUid;

    @SerializedName("target_linkmic_id_str")
    public String targetLinkMicIdStr;

    @SerializedName("target_open_id")
    public final String targetOpenId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicRtsUpdateLinkStatusContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkmicRtsUpdateLinkStatusContent
    public String getAckMessage() {
        return (String) getDataNode().get(meta_ack_message, "");
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkmicRtsUpdateLinkStatusContent
    public boolean getForceResumeAudioStream() {
        return ((Boolean) getDataNode().get(meta_force_resume_audio_stream, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkmicRtsUpdateLinkStatusContent
    public boolean getForceResumeVideoStream() {
        return ((Boolean) getDataNode().get(meta_force_resume_video_stream, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkmicRtsUpdateLinkStatusContent
    public int getLinkType() {
        return ((Integer) getDataNode().get(meta_link_type, 2)).intValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkmicRtsUpdateLinkStatusContent
    public boolean getNeedAck() {
        return ((Boolean) getDataNode().get(meta_need_ack, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkmicRtsUpdateLinkStatusContent
    public int getSilenceStatus() {
        return ((Integer) getDataNode().get(meta_silence_status, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkmicRtsUpdateLinkStatusContent
    public long getTargetAwemeUid() {
        return ((Long) getDataNode().get(meta_target_user_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkmicRtsUpdateLinkStatusContent
    public String getTargetLinkMicIdStr() {
        return (String) getDataNode().get(meta_target_linkmic_id_str, "");
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkmicRtsUpdateLinkStatusContent
    public String getTargetOpenId() {
        return (String) getDataNode().get(meta_target_open_id, "");
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkmicRtsUpdateLinkStatusContent
    public boolean isKtv() {
        return ((Boolean) getDataNode().get(meta_is_ktv, Boolean.FALSE)).booleanValue();
    }

    public void setAckMessage(String str) {
        getDataNode().set(meta_ack_message, str);
    }

    public void setForceResumeAudioStream(boolean z) {
        getDataNode().set(meta_force_resume_audio_stream, Boolean.valueOf(z));
    }

    public void setForceResumeVideoStream(boolean z) {
        getDataNode().set(meta_force_resume_video_stream, Boolean.valueOf(z));
    }

    public void setKtv(boolean z) {
        getDataNode().set(meta_is_ktv, Boolean.valueOf(z));
    }

    public void setLinkType(int i) {
        getDataNode().set(meta_link_type, Integer.valueOf(i));
    }

    public void setNeedAck(boolean z) {
        getDataNode().set(meta_need_ack, Boolean.valueOf(z));
    }

    public void setSilenceStatus(int i) {
        getDataNode().set(meta_silence_status, Integer.valueOf(i));
    }

    public void setTargetLinkMicIdStr(String str) {
        getDataNode().set(meta_target_linkmic_id_str, str);
    }

    public LinkmicRtsUpdateLinkStatusContent() {
        super(ILinkmicRtsUpdateLinkStatusContent.class);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkmicRtsUpdateLinkStatusContent{targetLinkMicIdStr=");
        sb.append(getTargetLinkMicIdStr());
        sb.append(", targetUid=");
        sb.append(ILinkmicRtsUpdateLinkStatusContentKt.getTargetUid(this));
        sb.append(", linkType=");
        sb.append(getLinkType());
        sb.append(", silenceStatus=");
        sb.append(getSilenceStatus());
        sb.append(", isKtv=");
        sb.append(isKtv());
        sb.append(", needAck=");
        sb.append(getNeedAck());
        sb.append(", ackMessage=");
        sb.append(getAckMessage());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A95] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("target_linkmic_id_str", 1, c260390A2g, null);
        meta_target_linkmic_id_str = c21247917yk;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("link_type", 3, c260330A2a, null);
        meta_link_type = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("silence_status", 4, c260330A2a, null);
        meta_silence_status = c21247917yk3;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("is_ktv", 5, c260360A2d, null);
        meta_is_ktv = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("need_ack", 6, c260360A2d, null);
        meta_need_ack = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("ack_message", 7, c260390A2g, null);
        meta_ack_message = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("force_resume_video_stream", 8, c260360A2d, null);
        meta_force_resume_video_stream = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("force_resume_audio_stream", 9, c260360A2d, null);
        meta_force_resume_audio_stream = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("target_user_id", 2, C0A2Z.LIZJ, null);
        meta_target_user_id = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("target_open_id", 5000, c260390A2g, null);
        meta_target_open_id = c21247917yk10;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk6, c21247917yk3, c21247917yk8, c21247917yk4, c21247917yk10, c21247917yk7, c21247917yk9, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicRtsUpdateLinkStatusContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicRtsUpdateLinkStatusContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 10);
        META = new C21247817yj(LinkmicRtsUpdateLinkStatusContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
