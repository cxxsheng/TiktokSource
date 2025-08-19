package com.bytedance.android.live.liveinteract.plantform.model;

import X.C07WH;
import X.C0A2Z;
import X.C0ALZ;
import X.C1607280rop;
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
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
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
public final class WaitingListResponse extends FlexModelBase<IWaitingListResponse> implements IWaitingListResponse, InterfaceC2508409lX, C07WH {
    public static final C0ALZ Companion = new C0ALZ();
    public static final InterfaceC21248117ym<WaitingListResponse> META;
    public static final InterfaceC21252217zR meta_add_price_audience_num;
    public static final InterfaceC21252217zR meta_display_text;
    public static final InterfaceC21252217zR meta_has_more;
    public static final InterfaceC21252217zR meta_has_prepare_apply;
    public static final InterfaceC21252217zR meta_next_cursor;
    public static final InterfaceC21252217zR meta_normal_list_total_count;
    public static final InterfaceC21252217zR meta_now;
    public static final InterfaceC21252217zR meta_open_paid_queue;
    public static final InterfaceC21252217zR meta_paid_list_total_count;
    public static final InterfaceC21252217zR meta_show_paid_linkmic_guide;
    public static final InterfaceC21252217zR meta_show_paid_list_tab;
    public static final InterfaceC21252217zR meta_sort_strategy;
    public static final InterfaceC21252217zR meta_total_count;
    public static final InterfaceC21252217zR meta_type;
    public static final InterfaceC21252217zR meta_user;
    public static final InterfaceC21252217zR meta_waiting_user;

    @SerializedName("add_price_audience_num")
    public long addPriceAudienceNum;

    @SerializedName("display_text")
    public Text displayText;
    public NullableCachedModelProperty<Text> displayTextDelegate;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("has_prepare_apply")
    public boolean hasPreApply;

    @SerializedName("user")
    public List<WaitingListUser> mWaitingUserInfo;

    @SerializedName("next_cursor")
    public String nextCursor;

    @SerializedName("normal_list_total_count")
    public long normalListTotalCount;

    @SerializedName("now")
    public long now;

    @SerializedName("open_paid_queue")
    public boolean openPaidQueue;

    @SerializedName("paid_list_total_count")
    public long paidListTotalCount;

    @SerializedName("show_paid_linkmic_guide")
    public boolean showPaidLinkGuide;

    @SerializedName("show_paid_list_tab")
    public boolean showPaidListTab;

    @SerializedName("sort_strategy")
    public int sortStrategy;

    @SerializedName("total_count")
    public long totalCount;

    @SerializedName("type")
    public int waitingListType;

    @SerializedName("waiting_user")
    public WaitingListUser waitingUser;
    public NullableCachedModelProperty<WaitingListUser> waitingUserDelegate;

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse
    public long getAddPriceAudienceNum() {
        return ((Long) getDataNode().get(meta_add_price_audience_num, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse
    public Text getDisplayText() {
        return this.displayTextDelegate.getValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse
    public boolean getHasMore() {
        return ((Boolean) getDataNode().get(meta_has_more, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse
    public boolean getHasPreApply() {
        return ((Boolean) getDataNode().get(meta_has_prepare_apply, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse
    public String getNextCursor() {
        return (String) getDataNode().get(meta_next_cursor, "");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse
    public long getNormalListTotalCount() {
        return ((Long) getDataNode().get(meta_normal_list_total_count, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse
    public long getNow() {
        return ((Long) getDataNode().get(meta_now, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse
    public boolean getOpenPaidQueue() {
        return ((Boolean) getDataNode().get(meta_open_paid_queue, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse
    public long getPaidListTotalCount() {
        return ((Long) getDataNode().get(meta_paid_list_total_count, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse
    public boolean getShowPaidLinkGuide() {
        return ((Boolean) getDataNode().get(meta_show_paid_linkmic_guide, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse
    public boolean getShowPaidListTab() {
        return ((Boolean) getDataNode().get(meta_show_paid_list_tab, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse
    public int getSortStrategy() {
        return ((Integer) getDataNode().get(meta_sort_strategy, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse
    public long getTotalCount() {
        return ((Long) getDataNode().get(meta_total_count, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse
    public WaitingListUser getWaitingUser() {
        return this.waitingUserDelegate.getValue();
    }

    public void setAddPriceAudienceNum(long j) {
        getDataNode().set(meta_add_price_audience_num, Long.valueOf(j));
    }

    public void setDisplayText(Text text) {
        this.displayTextDelegate.setValue(text);
    }

    public void setHasMore(boolean z) {
        getDataNode().set(meta_has_more, Boolean.valueOf(z));
    }

    public void setHasPreApply(boolean z) {
        getDataNode().set(meta_has_prepare_apply, Boolean.valueOf(z));
    }

    public void setMWaitingUserInfo(List<WaitingListUser> list) {
        getDataNode().set(meta_user, list);
    }

    public void setNextCursor(String str) {
        getDataNode().set(meta_next_cursor, str);
    }

    public void setNormalListTotalCount(long j) {
        getDataNode().set(meta_normal_list_total_count, Long.valueOf(j));
    }

    public void setNow(long j) {
        getDataNode().set(meta_now, Long.valueOf(j));
    }

    public void setOpenPaidQueue(boolean z) {
        getDataNode().set(meta_open_paid_queue, Boolean.valueOf(z));
    }

    public void setPaidListTotalCount(long j) {
        getDataNode().set(meta_paid_list_total_count, Long.valueOf(j));
    }

    public void setShowPaidLinkGuide(boolean z) {
        getDataNode().set(meta_show_paid_linkmic_guide, Boolean.valueOf(z));
    }

    public void setShowPaidListTab(boolean z) {
        getDataNode().set(meta_show_paid_list_tab, Boolean.valueOf(z));
    }

    public void setSortStrategy(int i) {
        getDataNode().set(meta_sort_strategy, Integer.valueOf(i));
    }

    public void setTotalCount(long j) {
        getDataNode().set(meta_total_count, Long.valueOf(j));
    }

    public void setWaitingListType(int i) {
        getDataNode().set(meta_type, Integer.valueOf(i));
    }

    public void setWaitingUser(WaitingListUser waitingListUser) {
        this.waitingUserDelegate.setValue(waitingListUser);
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse
    public List<WaitingListUser> getMWaitingUserInfo() {
        return (List) getDataNode().get(meta_user, new ArrayList());
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.model.IWaitingListResponse
    public int getWaitingListType() {
        return ((Integer) getDataNode().get(meta_type, Integer.valueOf(WaitingListType.NORMAL.ordinal()))).intValue();
    }

    public WaitingListResponse() {
        super(IWaitingListResponse.class);
        this.displayTextDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_display_text, null);
        this.waitingUserDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_waiting_user, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("user", 1, new C1607280rop(new C21247617yh("webcast.data.WaitingListUser")), AFLambdaS301S0000000_5.get$arr$(634));
        meta_user = c21247917yk;
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("has_more", 2, c260360A2d, null);
        meta_has_more = c21247917yk2;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("total_count", 3, c0a2z, null);
        meta_total_count = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("next_cursor", 4, C260390A2g.LIZJ, null);
        meta_next_cursor = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("display_text", 5, new C21247617yh("webcast.data.Text"), AFLambdaS301S0000000_5.get$arr$(633));
        meta_display_text = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("waiting_user", 6, new C21247617yh("webcast.data.WaitingListUser"), AFLambdaS301S0000000_5.get$arr$(635));
        meta_waiting_user = c21247917yk6;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("sort_strategy", 7, c260330A2a, null);
        meta_sort_strategy = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("now", 8, c0a2z, null);
        meta_now = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("add_price_audience_num", 9, c0a2z, null);
        meta_add_price_audience_num = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("show_paid_linkmic_guide", 15, c260360A2d, null);
        meta_show_paid_linkmic_guide = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("has_prepare_apply", 10, c260360A2d, null);
        meta_has_prepare_apply = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("type", 11, c260330A2a, null);
        meta_type = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("show_paid_list_tab", 12, c260360A2d, null);
        meta_show_paid_list_tab = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("paid_list_total_count", 13, c0a2z, null);
        meta_paid_list_total_count = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("open_paid_queue", 14, c260360A2d, null);
        meta_open_paid_queue = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("normal_list_total_count", 16, c0a2z, null);
        meta_normal_list_total_count = c21247917yk16;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk7, c21247917yk3, c21247917yk15, c21247917yk6, c21247917yk14, c21247917yk12, c21247917yk5, c21247917yk11, c21247917yk13, c21247917yk10, c21247917yk9, c21247917yk8, c21247917yk16, c21247917yk2, c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(WaitingListResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.WaitingListResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 16);
        META = new C21247817yj(WaitingListResponse.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WaitingListResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.displayTextDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_display_text, null);
        this.waitingUserDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_waiting_user, null);
        getDataNode().initWith(reader, META);
    }
}
