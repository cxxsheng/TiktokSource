package com.bytedance.android.live.liveinteract.revenue.linkroomfight.api;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2560209tt;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.IRoomBattleRandomMatchReservationContent;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class RoomBattleRandomMatchReservationContent extends FlexModelBase<IRoomBattleRandomMatchReservationContent> implements IRoomBattleRandomMatchReservationContent, InterfaceC2508409lX, C07WH {
    public static final C2560209tt Companion = new Object() { // from class: X.09tt
    };
    public static final InterfaceC21248117ym<RoomBattleRandomMatchReservationContent> META;
    public static final InterfaceC21252217zR meta_is_reserve;
    public static final InterfaceC21252217zR meta_left_effective_text;
    public static final InterfaceC21252217zR meta_opening_time_title;
    public static final InterfaceC21252217zR meta_real_reserve_num;
    public static final InterfaceC21252217zR meta_show_reserve_num;
    public static final InterfaceC21252217zR meta_subtitle;

    @SerializedName("is_reserve")
    public boolean isReserve;

    @SerializedName("left_effective_text")
    public String leftEffectiveText;

    @SerializedName("opening_time_title")
    public String openingTimeTitle;

    @SerializedName("real_reserve_num")
    public String realReserveUserNum;

    @SerializedName("show_reserve_num")
    public String reserveUserNum;

    @SerializedName("subtitle")
    public String subtitle;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomBattleRandomMatchReservationContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IRoomBattleRandomMatchReservationContent
    public String getLeftEffectiveText() {
        return (String) getDataNode().get(meta_left_effective_text, null);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IRoomBattleRandomMatchReservationContent
    public String getOpeningTimeTitle() {
        return (String) getDataNode().get(meta_opening_time_title, null);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IRoomBattleRandomMatchReservationContent
    public String getRealReserveUserNum() {
        return (String) getDataNode().get(meta_real_reserve_num, null);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IRoomBattleRandomMatchReservationContent
    public String getReserveUserNum() {
        return (String) getDataNode().get(meta_show_reserve_num, null);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IRoomBattleRandomMatchReservationContent
    public String getSubtitle() {
        return (String) getDataNode().get(meta_subtitle, null);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IRoomBattleRandomMatchReservationContent
    public boolean isReserve() {
        return ((Boolean) getDataNode().get(meta_is_reserve, Boolean.FALSE)).booleanValue();
    }

    public void setLeftEffectiveText(String str) {
        getDataNode().set(meta_left_effective_text, str);
    }

    public void setOpeningTimeTitle(String str) {
        getDataNode().set(meta_opening_time_title, str);
    }

    public void setRealReserveUserNum(String str) {
        getDataNode().set(meta_real_reserve_num, str);
    }

    public void setReserve(boolean z) {
        getDataNode().set(meta_is_reserve, Boolean.valueOf(z));
    }

    public void setReserveUserNum(String str) {
        getDataNode().set(meta_show_reserve_num, str);
    }

    public void setSubtitle(String str) {
        getDataNode().set(meta_subtitle, str);
    }

    public RoomBattleRandomMatchReservationContent() {
        super(IRoomBattleRandomMatchReservationContent.class);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.09tt] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("subtitle", 1, c260390A2g, null);
        meta_subtitle = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("opening_time_title", 2, c260390A2g, null);
        meta_opening_time_title = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("show_reserve_num", 3, c260390A2g, null);
        meta_show_reserve_num = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("real_reserve_num", 4, c260390A2g, null);
        meta_real_reserve_num = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("is_reserve", 5, C260360A2d.LIZJ, null);
        meta_is_reserve = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("left_effective_text", 6, c260390A2g, null);
        meta_left_effective_text = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk6, c21247917yk, c21247917yk5, c21247917yk2, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomBattleRandomMatchReservationContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_profit.RoomBattleRandomMatchReservationContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        META = new C21247817yj(RoomBattleRandomMatchReservationContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
