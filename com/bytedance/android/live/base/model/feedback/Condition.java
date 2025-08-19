package com.bytedance.android.live.base.model.feedback;

import X.C0A2Z;
import X.C0A9S;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.FeedbackCard.Condition")
/* loaded from: classes51.dex */
public final class Condition implements InterfaceC2508409lX {
    public static final C0A9S Companion = new C0A9S();
    public static final InterfaceC21248117ym<Condition> META;
    public static final InterfaceC21252217zR meta_action_ids;
    public static final InterfaceC21252217zR meta_action_type;
    public static final InterfaceC21252217zR meta_client_impression;
    public static final InterfaceC21252217zR meta_from_time;
    public static final InterfaceC21252217zR meta_pcu_lower_threshold;
    public static final InterfaceC21252217zR meta_preview_time;
    public static final InterfaceC21252217zR meta_to_time;

    @SerializedName("action_ids")
    public List<Long> actionIds;

    @SerializedName("action_type")
    public Long actionType;

    @IgnoreProtoFieldCheck
    @SerializedName("client_impression")
    public ClientImpression clientImpression;
    public transient FlexDataNode dataNode;

    @SerializedName("from_time")
    public Long fromTime;

    @IgnoreProtoFieldCheck
    @SerializedName("pcu_lower_threshold")
    public long pcuLowerThreshold;

    @IgnoreProtoFieldCheck
    @SerializedName("preview_time")
    public long previewTime;

    @SerializedName("to_time")
    public Long toTime;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Condition(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.dataNode = new ReflectiveFlexDataNode(this);
        getDataNode().initWith(reader, META);
        if (this.actionIds == null) {
            this.actionIds = new ArrayList();
        }
    }

    public static /* synthetic */ void getDataNode$annotations() {
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.dataNode;
    }

    public Condition() {
        this.dataNode = new ReflectiveFlexDataNode(this);
    }

    public String toString() {
        String string;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{fromTime:");
        sb.append(this.fromTime);
        sb.append(",toTime:");
        sb.append(this.toTime);
        sb.append(",actionIds:");
        List<Long> list = this.actionIds;
        if (list != null) {
            string = list.toString();
        } else {
            string = null;
        }
        sb.append(string);
        sb.append(",actionType:");
        sb.append(this.actionType);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("from_time", 1, c0a2z, null);
        meta_from_time = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("to_time", 2, c0a2z, null);
        meta_to_time = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("action_ids", 3, new C1607280rop(c0a2z), null);
        meta_action_ids = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("action_type", 4, c0a2z, null);
        meta_action_type = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("preview_time", 5, c0a2z, null);
        meta_preview_time = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("pcu_lower_threshold", 6, c0a2z, null);
        meta_pcu_lower_threshold = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("client_impression", 7, new C21247617yh("webcast.data.FeedbackCard.ClientImpression"), AFLambdaS301S0000000_5.get$arr$(208));
        meta_client_impression = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk5, c21247917yk4, c21247917yk3, c21247917yk7, c21247917yk2, c21247917yk6, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(Condition.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.FeedbackCard.Condition");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247717yi(Condition.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }
}
