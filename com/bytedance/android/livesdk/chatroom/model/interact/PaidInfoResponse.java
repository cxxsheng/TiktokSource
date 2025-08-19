package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2571809vl;
import X.C260380A2f;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.linkmic_profit.GetPaidInfoBeforeApplyResponse.ResponseData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class PaidInfoResponse extends FlexModelBase<IPaidInfoResponse> implements IPaidInfoResponse, InterfaceC2508409lX, C07WH {
    public static final C2571809vl Companion = new Object() { // from class: X.09vl
    };
    public static final InterfaceC21248117ym<PaidInfoResponse> META;
    public static final InterfaceC21252217zR meta_avg_grade;
    public static final InterfaceC21252217zR meta_limited_time;
    public static final InterfaceC21252217zR meta_num_of_link;
    public static final InterfaceC21252217zR meta_paid_count;
    public static final InterfaceC21252217zR meta_paid_desc;
    public static final InterfaceC21252217zR meta_paid_tags;

    @SerializedName("avg_grade")
    public Float avgGrade;

    @SerializedName("limited_time")
    public Long limitedTime;

    @SerializedName("num_of_link")
    public Long numOfLink;

    @SerializedName("paid_count")
    public Long paidCount;

    @SerializedName("paid_desc")
    public String paidDesc;

    @SerializedName("paid_tags")
    public List<PaidLinkmicTag> paidTags;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaidInfoResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPaidInfoResponse
    public Float getAvgGrade() {
        return (Float) getDataNode().get(meta_avg_grade, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPaidInfoResponse
    public Long getLimitedTime() {
        return (Long) getDataNode().get(meta_limited_time, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPaidInfoResponse
    public Long getNumOfLink() {
        return (Long) getDataNode().get(meta_num_of_link, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPaidInfoResponse
    public Long getPaidCount() {
        return (Long) getDataNode().get(meta_paid_count, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPaidInfoResponse
    public String getPaidDesc() {
        return (String) getDataNode().get(meta_paid_desc, null);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IPaidInfoResponse
    public List<PaidLinkmicTag> getPaidTags() {
        return (List) getDataNode().get(meta_paid_tags, new ArrayList());
    }

    public void setAvgGrade(Float f) {
        getDataNode().set(meta_avg_grade, f);
    }

    public void setLimitedTime(Long l) {
        getDataNode().set(meta_limited_time, l);
    }

    public void setNumOfLink(Long l) {
        getDataNode().set(meta_num_of_link, l);
    }

    public void setPaidCount(Long l) {
        getDataNode().set(meta_paid_count, l);
    }

    public void setPaidDesc(String str) {
        getDataNode().set(meta_paid_desc, str);
    }

    public void setPaidTags(List<PaidLinkmicTag> list) {
        getDataNode().set(meta_paid_tags, list);
    }

    public PaidInfoResponse() {
        super(IPaidInfoResponse.class);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09vl] */
    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("num_of_link", 1, c0a2z, null);
        meta_num_of_link = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("avg_grade", 2, C260380A2f.LIZJ, null);
        meta_avg_grade = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("paid_count", 3, c0a2z, null);
        meta_paid_count = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("limited_time", 4, c0a2z, null);
        meta_limited_time = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("paid_tags", 5, new C1607280rop(new C21247617yh("webcast.data.PaidLinkmicTag")), AFLambdaS301S0000000_5.get$arr$(950));
        meta_paid_tags = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("paid_desc", 6, C260390A2g.LIZJ, null);
        meta_paid_desc = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk4, c21247917yk6, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PaidInfoResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.GetPaidInfoBeforeApplyResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(PaidInfoResponse.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
