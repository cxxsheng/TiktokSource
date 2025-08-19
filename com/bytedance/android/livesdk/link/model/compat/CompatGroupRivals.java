package com.bytedance.android.livesdk.link.model.compat;

import X.C07WH;
import X.C0AWQ;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C267670AUg;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdk.link.model.IGroupRivals;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class CompatGroupRivals extends FlexModelBase<IGroupRivals> implements IGroupRivals, InterfaceC2508409lX, C07WH {
    public static final C267670AUg Companion = new C267670AUg();
    public static final InterfaceC21248117ym<CompatGroupRivals> META;
    public static final InterfaceC21252217zR meta_detail_type;
    public static final InterfaceC21252217zR meta_group_info;
    public static final InterfaceC21252217zR meta_group_name;
    public static final InterfaceC21252217zR meta_group_rivals_type;
    public static final InterfaceC21252217zR meta_has_select_button;
    public static final InterfaceC21252217zR meta_impr_id;
    public static final InterfaceC21252217zR meta_recommend_select_type;
    public static final InterfaceC21252217zR meta_recommend_status;
    public static final InterfaceC21252217zR meta_rivals;

    @SerializedName("detail_type")
    public final String detailType;

    @SerializedName("group_info")
    public final IText groupInfo;
    public NullableCachedModelProperty<IText> groupInfoDelegate;

    @SerializedName("group_name")
    public final String groupName;

    @SerializedName("group_rivals_type")
    public final int groupType;

    @SerializedName("has_select_button")
    public final boolean hasSelectButton;

    @SerializedName("impr_id")
    public final String imprId;

    @SerializedName("rivals")
    public List<? extends IBattleRival> rivals;

    @SerializedName("recommend_select_type")
    public final int selectType;
    public List<? extends IBattleRival> sortRivals;

    @SerializedName("recommend_status")
    public final int status;

    public static final Type meta_group_info$_anonymous_$0() {
        return C21247217yd.LIZJ(IText.class);
    }

    @Override // com.bytedance.android.livesdk.link.model.IGroupRivals
    public String getDetailType() {
        return (String) getDataNode().get(meta_detail_type, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IGroupRivals
    public IText getGroupInfo() {
        return this.groupInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IGroupRivals
    public String getGroupName() {
        return (String) getDataNode().get(meta_group_name, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IGroupRivals
    public int getGroupType() {
        return ((Integer) getDataNode().get(meta_group_rivals_type, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IGroupRivals
    public boolean getHasSelectButton() {
        return ((Boolean) getDataNode().get(meta_has_select_button, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IGroupRivals
    public String getImprId() {
        return (String) getDataNode().get(meta_impr_id, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IGroupRivals
    public List<IBattleRival> getRivals() {
        return (List) getDataNode().get(meta_rivals, new ArrayList());
    }

    @Override // com.bytedance.android.livesdk.link.model.IGroupRivals
    public int getSelectType() {
        return ((Integer) getDataNode().get(meta_recommend_select_type, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IGroupRivals
    public int getStatus() {
        return ((Integer) getDataNode().get(meta_recommend_status, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IGroupRivals
    public void setRivals(List<? extends IBattleRival> list) {
        getDataNode().set(meta_rivals, list);
    }

    @Override // com.bytedance.android.livesdk.link.model.IGroupRivals
    public List<IBattleRival> getSortRivals() {
        return this.sortRivals;
    }

    public static final Type meta_rivals$_anonymous_() {
        IBattleRival.Companion.getClass();
        return C0AWQ.LJIJJLI;
    }

    public CompatGroupRivals() {
        super(IGroupRivals.class);
        this.groupInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_group_info, null);
    }

    static {
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("group_rivals_type", 1, c260330A2a, null);
        meta_group_rivals_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("rivals", 2, new C1607280rop(new C21247617yh("webcast.data.BattleRival")), new AObjectS15S0000000_5(961));
        meta_rivals = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("impr_id", 3, c260390A2g, null);
        meta_impr_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("group_name", 4, c260390A2g, null);
        meta_group_name = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("group_info", 9, new C21247617yh("webcast.data.Text"), new AObjectS15S0000000_5(962));
        meta_group_info = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("detail_type", 5, c260390A2g, null);
        meta_detail_type = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("recommend_status", 6, c260330A2a, null);
        meta_recommend_status = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("has_select_button", 7, C260360A2d.LIZJ, null);
        meta_has_select_button = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("recommend_select_type", 8, c260330A2a, null);
        meta_recommend_select_type = c21247917yk9;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk9, c21247917yk5, c21247917yk4, c21247917yk6, c21247917yk7, c21247917yk3, c21247917yk2, c21247917yk8};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CompatGroupRivals.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.battle.RivalsRecommendResponse.GroupRivals");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        META = new C21247817yj(CompatGroupRivals.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    @Override // com.bytedance.android.livesdk.link.model.IGroupRivals
    public void setSortRivals(List<? extends IBattleRival> list) {
        this.sortRivals = list;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CompatGroupRivals(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.groupInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_group_info, null);
        getDataNode().initWith(reader, META);
    }
}
