package X;

import com.bytedance.android.livesdkapi.depend.model.ChargeDeal__ProtoDecoder;

/* renamed from: X.0API, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0API {
    public static InterfaceC21248117ym LIZIZ() {
        return ChargeDeal__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.depend.model.ChargeDeal LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.depend.model.ChargeDeal r2 = new com.bytedance.android.livesdkapi.depend.model.ChargeDeal
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate r0 = r2.getDelegate()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r0.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0API r0 = com.bytedance.android.livesdkapi.depend.model.ChargeDeal__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.ChargeDeal__ProtoDecoder.meta_currency_price
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lfd
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L2a:
            r2.mCurrencyPrice = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.ChargeDeal__ProtoDecoder.meta_giving_count
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L40
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.mRewardDiamondCount = r0
        L40:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.ChargeDeal__ProtoDecoder.meta_diamond_for_create_order
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L50
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.mDiamondSignInfo = r0
        L50:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.ChargeDeal__ProtoDecoder.meta_iap_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L60
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.mIapProductId = r0
        L60:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.ChargeDeal__ProtoDecoder.meta_price
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L74
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.mPrice = r0
        L74:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.ChargeDeal__ProtoDecoder.meta_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L88
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.mId = r0
        L88:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.ChargeDeal__ProtoDecoder.meta_is_customized_diamond
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L9c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.mIsCustomizedDiamond = r0
        L9c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.ChargeDeal__ProtoDecoder.meta_describe
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lac
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.mDescribe = r0
        Lac:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.ChargeDeal__ProtoDecoder.meta_discount_price
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lc0
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.mDiscountPrice = r0
        Lc0:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.ChargeDeal__ProtoDecoder.meta_diamond_count
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ld4
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.mDiamondCount = r0
        Ld4:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.ChargeDeal__ProtoDecoder.meta_hide_giving_count
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Le8
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.mHideGivingCount = r0
        Le8:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.ChargeDeal__ProtoDecoder.meta_exchange_price
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lfc
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.mExchangePrice = r0
        Lfc:
            return r2
        Lfd:
            java.util.List<com.bytedance.android.livesdkapi.depend.model.ChargeDeal$CurrencyPrice> r0 = r2.mCurrencyPrice
            if (r0 != 0) goto L2c
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0API.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.depend.model.ChargeDeal");
    }
}
