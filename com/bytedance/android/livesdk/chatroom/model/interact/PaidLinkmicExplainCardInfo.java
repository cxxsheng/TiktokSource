package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2571609vj;
import X.C260380A2f;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class PaidLinkmicExplainCardInfo extends FlexModelBase<IPaidLinkmicExplainCardInfo> implements IPaidLinkmicExplainCardInfo, InterfaceC2508409lX, C07WH {
    public static final C2571609vj Companion = new C2571609vj();
    public static final InterfaceC21248117ym<PaidLinkmicExplainCardInfo> META;
    public static final InterfaceC21252217zR meta_avg_grade;
    public static final InterfaceC21252217zR meta_num_of_link;
    public static final InterfaceC21252217zR meta_tag;

    @SerializedName("avg_grade")
    public float avgGrade;

    @SerializedName("num_of_link")
    public long numOfLink;

    @SerializedName("tag")
    public IPaidLinkmicTag tag;
    public NullableCachedModelProperty<IPaidLinkmicTag> tagDelegate;

    public static final Type meta_tag$_anonymous_() {
        return C21247217yd.LIZJ(IPaidLinkmicTag.class);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPaidLinkmicExplainCardInfo
    public float getAvgGrade() {
        return ((Float) getDataNode().get(meta_avg_grade, Float.valueOf(0.0f))).floatValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPaidLinkmicExplainCardInfo
    public long getNumOfLink() {
        return ((Long) getDataNode().get(meta_num_of_link, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPaidLinkmicExplainCardInfo
    public IPaidLinkmicTag getTag() {
        return this.tagDelegate.getValue();
    }

    public void setAvgGrade(float f) {
        getDataNode().set(meta_avg_grade, Float.valueOf(f));
    }

    public void setNumOfLink(long j) {
        getDataNode().set(meta_num_of_link, Long.valueOf(j));
    }

    public void setTag(IPaidLinkmicTag iPaidLinkmicTag) {
        this.tagDelegate.setValue(iPaidLinkmicTag);
    }

    public PaidLinkmicExplainCardInfo() {
        super(IPaidLinkmicExplainCardInfo.class);
        this.tagDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_tag, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("num_of_link", 1, C0A2Z.LIZJ, null);
        meta_num_of_link = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("avg_grade", 2, C260380A2f.LIZJ, null);
        meta_avg_grade = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("tag", 3, new C21247617yh("webcast.data.PaidLinkmicTag"), new AObjectS15S0000000_5(111));
        meta_tag = c21247917yk3;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PaidLinkmicExplainCardInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.PaidLinkmicExplainCardInfo");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 3);
        META = new C21247817yj(PaidLinkmicExplainCardInfo.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaidLinkmicExplainCardInfo(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.tagDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_tag, null);
        getDataNode().initWith(reader, META);
    }
}
