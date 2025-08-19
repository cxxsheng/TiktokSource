package com.bytedance.android.live.liveinteract.plantform.linksecurity.rts.model;

import X.C07WH;
import X.C0A94;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.ILinkmicRtsKickOutContent;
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
public final class LinkmicRtsKickOutContent extends FlexModelBase<ILinkmicRtsKickOutContent> implements ILinkmicRtsKickOutContent, InterfaceC2508409lX, C07WH {
    public static final C0A94 Companion = new Object() { // from class: X.0A94
    };
    public static final InterfaceC21248117ym<LinkmicRtsKickOutContent> META;
    public static final InterfaceC21252217zR meta_ack_message;
    public static final InterfaceC21252217zR meta_linkmic_id_str;
    public static final InterfaceC21252217zR meta_need_ack;
    public static final InterfaceC21252217zR meta_toast;

    @SerializedName("ack_message")
    public String ackMessage;

    @SerializedName("linkmic_id_str")
    public String linkMicIdStr;

    @SerializedName("need_ack")
    public boolean needAck;

    @SerializedName("toast")
    public String toastStr;
    public long userId;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicRtsKickOutContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkmicRtsKickOutContent
    public String getAckMessage() {
        return (String) getDataNode().get(meta_ack_message, "");
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkmicRtsKickOutContent
    public String getLinkMicIdStr() {
        return (String) getDataNode().get(meta_linkmic_id_str, "");
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkmicRtsKickOutContent
    public boolean getNeedAck() {
        return ((Boolean) getDataNode().get(meta_need_ack, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkmicRtsKickOutContent
    public String getToastStr() {
        return (String) getDataNode().get(meta_toast, "");
    }

    public void setAckMessage(String str) {
        getDataNode().set(meta_ack_message, str);
    }

    public void setLinkMicIdStr(String str) {
        getDataNode().set(meta_linkmic_id_str, str);
    }

    public void setNeedAck(boolean z) {
        getDataNode().set(meta_need_ack, Boolean.valueOf(z));
    }

    public void setToastStr(String str) {
        getDataNode().set(meta_toast, str);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.ILinkmicRtsKickOutContent
    public long getUserId() {
        return this.userId;
    }

    public LinkmicRtsKickOutContent() {
        super(ILinkmicRtsKickOutContent.class);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A94] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("linkmic_id_str", 1, c260390A2g, null);
        meta_linkmic_id_str = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("toast", 3, c260390A2g, null);
        meta_toast = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("need_ack", 4, C260360A2d.LIZJ, null);
        meta_need_ack = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("ack_message", 5, c260390A2g, null);
        meta_ack_message = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk4, c21247917yk3, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicRtsKickOutContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicRtsKickOutContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(LinkmicRtsKickOutContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkmicRtsKickOutContent{linkMicIdStr=");
        sb.append(getLinkMicIdStr());
        sb.append(", userId=");
        sb.append(getUserId());
        sb.append(", toastStr=");
        sb.append(getToastStr());
        sb.append(", needAck=");
        sb.append(getNeedAck());
        sb.append(", ackMessage=");
        sb.append(getAckMessage());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setUserId(long j) {
        this.userId = j;
    }
}
