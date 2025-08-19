package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2571909vm;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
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

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class NormalPaidLinkmicDescContent extends FlexModelBase<INormalPaidLinkmicDescContent> implements INormalPaidLinkmicDescContent, InterfaceC2508409lX, C07WH {
    public static final C2571909vm Companion = new C2571909vm();
    public static final InterfaceC21248117ym<NormalPaidLinkmicDescContent> META;
    public static final InterfaceC21252217zR meta_reviewed_desc;
    public static final InterfaceC21252217zR meta_saved_desc;
    public static final InterfaceC21252217zR meta_saved_tag_ids;
    public static final InterfaceC21252217zR meta_saved_tag_infos;

    @SerializedName("reviewed_desc")
    public String reviewedDesc;

    @SerializedName("saved_desc")
    public String savedDesc;

    @SerializedName("saved_tag_ids")
    public List<Long> savedTagIds;

    @SerializedName("saved_tag_infos")
    public List<? extends IPaidLinkmicTag> savedTagInfos;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NormalPaidLinkmicDescContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicDescContent
    public String getReviewedDesc() {
        return (String) getDataNode().get(meta_reviewed_desc, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicDescContent
    public String getSavedDesc() {
        return (String) getDataNode().get(meta_saved_desc, "");
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicDescContent
    public List<Long> getSavedTagIds() {
        return (List) getDataNode().get(meta_saved_tag_ids, new ArrayList());
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicDescContent
    public List<IPaidLinkmicTag> getSavedTagInfos() {
        return (List) getDataNode().get(meta_saved_tag_infos, new ArrayList());
    }

    public void setReviewedDesc(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_reviewed_desc, str);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicDescContent
    public void setSavedDesc(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        getDataNode().set(meta_saved_desc, str);
    }

    public void setSavedTagIds(List<Long> list) {
        getDataNode().set(meta_saved_tag_ids, list);
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicDescContent
    public void setSavedTagInfos(List<? extends IPaidLinkmicTag> list) {
        getDataNode().set(meta_saved_tag_infos, list);
    }

    public NormalPaidLinkmicDescContent() {
        super(INormalPaidLinkmicDescContent.class);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("saved_tag_ids", 1, new C1607280rop(C0A2Z.LIZJ), null);
        meta_saved_tag_ids = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("saved_tag_infos", 2, new C1607280rop(new C21247617yh("webcast.data.PaidLinkmicTag")), AFLambdaS301S0000000_5.get$arr$(946));
        meta_saved_tag_infos = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("saved_desc", 3, c260390A2g, null);
        meta_saved_desc = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("reviewed_desc", 4, c260390A2g, null);
        meta_reviewed_desc = c21247917yk4;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2, c21247917yk4, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(NormalPaidLinkmicDescContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.NormalPaidLinkmicDescContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        META = new C21247817yj(NormalPaidLinkmicDescContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
