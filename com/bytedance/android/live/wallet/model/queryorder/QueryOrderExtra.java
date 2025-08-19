package com.bytedance.android.live.wallet.model.queryorder;

import X.C0A2Z;
import X.C0A4U;
import X.C0A4W;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.wallet.model.WalletCouponDetailBean__ProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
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
public final class QueryOrderExtra extends Extra implements FlexModel.Delegated<IQueryOrderExtra>, IQueryOrderExtra {
    public static final C0A4U Companion = new Object() { // from class: X.0A4U
    };
    public static final InterfaceC21248117ym<QueryOrderExtra> META;
    public static final InterfaceC21252217zR meta_coupon;
    public static final InterfaceC21252217zR meta_coupon_description;
    public static final InterfaceC21252217zR meta_coupon_detail;
    public static final InterfaceC21252217zR meta_deduct_amount;
    public static final InterfaceC21252217zR meta_rebate_amount;
    public static final InterfaceC21252217zR meta_rebate_message;
    public static final InterfaceC21252217zR meta_status;

    @SerializedName("coupon")
    public String _coupon;

    @SerializedName("coupon_description")
    public String _couponDescription;

    @SerializedName("coupon_detail")
    public List<? extends C0A4W> _couponDetail;

    @SerializedName("deduct_amount")
    public long _deductAmount;

    @SerializedName("rebate_amount")
    public long _rebateAmount;

    @SerializedName("rebate_message")
    public String _rebateMessage;

    @SerializedName("status")
    public int _status;
    public final transient FlexModelDelegate<IQueryOrderExtra> delegate;

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public String getCoupon() {
        return this._coupon;
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public String getCouponDescription() {
        return this._couponDescription;
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public List<C0A4W> getCouponDetail() {
        return this._couponDetail;
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public long getDeductAmount() {
        return this._deductAmount;
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public long getRebateAmount() {
        return this._rebateAmount;
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public String getRebateMessage() {
        return this._rebateMessage;
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public int getStatus() {
        return this._status;
    }

    public final String get_coupon() {
        return this._coupon;
    }

    public final String get_couponDescription() {
        return this._couponDescription;
    }

    public final List<C0A4W> get_couponDetail() {
        return this._couponDetail;
    }

    public final long get_deductAmount() {
        return this._deductAmount;
    }

    public final long get_rebateAmount() {
        return this._rebateAmount;
    }

    public final String get_rebateMessage() {
        return this._rebateMessage;
    }

    public final int get_status() {
        return this._status;
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public void setCoupon(String str) {
        this._coupon = str;
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public void setCouponDescription(String str) {
        this._couponDescription = str;
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public void setCouponDetail(List<? extends C0A4W> list) {
        this._couponDetail = list;
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public void setDeductAmount(long j) {
        this._deductAmount = j;
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public void setRebateAmount(long j) {
        this._rebateAmount = j;
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public void setRebateMessage(String str) {
        this._rebateMessage = str;
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public void setStatus(int i) {
        this._status = i;
    }

    public final void set_coupon(String str) {
        this._coupon = str;
    }

    public final void set_couponDescription(String str) {
        this._couponDescription = str;
    }

    public final void set_couponDetail(List<? extends C0A4W> list) {
        this._couponDetail = list;
    }

    public final void set_deductAmount(long j) {
        this._deductAmount = j;
    }

    public final void set_rebateAmount(long j) {
        this._rebateAmount = j;
    }

    public final void set_rebateMessage(String str) {
        this._rebateMessage = str;
    }

    public final void set_status(int i) {
        this._status = i;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IQueryOrderExtra> getDelegate() {
        return this.delegate;
    }

    public static final Type meta_coupon_detail$_anonymous_() {
        WalletCouponDetailBean__ProtoDecoder.Companion.getClass();
        return WalletCouponDetailBean__ProtoDecoder.META;
    }

    public QueryOrderExtra() {
        this.delegate = new FlexModelDelegate<>(IQueryOrderExtra.class, this);
    }

    @Override // com.bytedance.android.live.wallet.model.queryorder.IQueryOrderExtra
    public IMainQueryOrderExtra asMain() {
        return (IMainQueryOrderExtra) castToOrNull(IMainQueryOrderExtra.class);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A4U] */
    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("coupon", 2, c260390A2g, null);
        meta_coupon = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("coupon_description", 3, c260390A2g, null);
        meta_coupon_description = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("coupon_detail", 4, new C1607280rop(new C21247617yh("webcast.api.wallet.QueryOrderResult.CouponDetailData")), new AObjectS15S0000000_5(1060));
        meta_coupon_detail = c21247917yk3;
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("rebate_amount", 5, c0a2z, null);
        meta_rebate_amount = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("deduct_amount", 7, c0a2z, null);
        meta_deduct_amount = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("rebate_message", 6, c260390A2g, null);
        meta_rebate_message = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("status", 8, c0a2z, null);
        meta_status = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk5, c21247917yk, c21247917yk4, c21247917yk3, c21247917yk6, c21247917yk7};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(QueryOrderExtra.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.wallet.QueryOrderResult.ChargeOrderExtra");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(QueryOrderExtra.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IQueryOrderExtra>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IQueryOrderExtra>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public QueryOrderExtra(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.delegate = new FlexModelDelegate<>(IQueryOrderExtra.class, this);
        getDelegate().getDataNode().initWith(reader, META);
        if (this._couponDetail == null) {
            this._couponDetail = new ArrayList();
        }
    }
}
