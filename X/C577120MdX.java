package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.TextAppearanceSpan;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.CouponStatusInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.FansGroupCouponApi;
import com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.MultiCouponStatusResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ProductDetail;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareFansCouponContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShopDetail;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MdX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C577120MdX {
    public static final C577120MdX LIZ = new C577120MdX();

    static {
        new HashMap();
    }

    public final void LJI(Message message, String str) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (C1748690vUu.LIZ(str) && this != null) {
            Map<String, String> localExt = message.getLocalExt();
            Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
            localExt.put("show_expire_time", str);
        }
    }

    public static String LJ(Message message, ShareFansCouponContent content) {
        boolean z;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(content, "content");
        String str = message.getLocalExt().get("show_expire_time");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            String showExpireTime = content.getShowExpireTime();
            if (showExpireTime == null) {
                return "";
            }
            return showExpireTime;
        }
        String showExpireTime2 = message.getLocalExt().get("show_expire_time");
        if (showExpireTime2 == null && (showExpireTime2 = content.getShowExpireTime()) == null) {
            return "";
        }
        return showExpireTime2;
    }

    public static void LJIIIIZZ(Context context, Integer num) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (num != null && (num.intValue() == 5 || num.intValue() == 1)) {
            return;
        }
        if (num != null) {
            if (num.intValue() == 3) {
                C1745020vOz.LJIIIIZZ(context, context.getResources().getString(R.string.__res_0x7f113f21), 0, 12);
                return;
            } else if (num.intValue() == 2) {
                C1745020vOz.LJIIIIZZ(context, context.getResources().getString(R.string.__res_0x7f113f1f), 0, 12);
                return;
            } else if (num.intValue() == 4) {
                C1745020vOz.LJIIIIZZ(context, context.getResources().getString(R.string.__res_0x7f113f23), 0, 12);
                return;
            }
        }
        C1745020vOz.LJIIIIZZ(context, context.getResources().getString(R.string.__res_0x7f113f1b), 0, 12);
    }

    public static void LIZIZ(DmtTextView dmtTextView, Integer num) {
        if (num != null) {
            num.intValue();
            if (dmtTextView != null) {
                dmtTextView.setVisibility(0);
                if (num.intValue() == 1) {
                    dmtTextView.setText(dmtTextView.getResources().getString(R.string.__res_0x7f113f1a));
                    dmtTextView.setClickable(true);
                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getResources(), R.color.__res_0x7f060156));
                    return;
                }
                if (num.intValue() == 2) {
                    dmtTextView.setText(dmtTextView.getResources().getString(R.string.__res_0x7f113f1e));
                    dmtTextView.setClickable(false);
                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getResources(), R.color.__res_0x7f060192));
                    return;
                }
                if (num.intValue() == 3) {
                    dmtTextView.setText(dmtTextView.getResources().getString(R.string.__res_0x7f113f20));
                    dmtTextView.setClickable(false);
                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getResources(), R.color.__res_0x7f060192));
                } else if (num.intValue() == 4) {
                    dmtTextView.setText(dmtTextView.getResources().getString(R.string.__res_0x7f113f22));
                    dmtTextView.setClickable(false);
                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getResources(), R.color.__res_0x7f060192));
                } else if (num.intValue() == 5) {
                    dmtTextView.setText(dmtTextView.getResources().getString(R.string.__res_0x7f113f19));
                    dmtTextView.setClickable(true);
                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getResources(), R.color.__res_0x7f060156));
                } else {
                    dmtTextView.setText(dmtTextView.getResources().getString(R.string.__res_0x7f113f24));
                    dmtTextView.setClickable(false);
                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView.getResources(), R.color.__res_0x7f060192));
                }
            }
        }
    }

    public static void LJFF(Message message, ShareFansCouponContent shareFansCouponContent, String str) {
        String productId;
        String shopId;
        String str2;
        String str3;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(message.getConversationId());
        ProductDetail productDetail = shareFansCouponContent.getProductDetail();
        String strLJJJLZIJ = "";
        if (productDetail == null || (productId = productDetail.getProductId()) == null) {
            productId = "";
        }
        ShopDetail shopDetail = shareFansCouponContent.getShopDetail();
        if (shopDetail == null || (shopId = shopDetail.getShopId()) == null) {
            shopId = "";
        }
        String strLJJJJZ = ConversationExtKt.LJJJJZ(conversationLJII);
        String couponMetaId = shareFansCouponContent.getCouponMetaId();
        if (couponMetaId == null) {
            couponMetaId = "";
        }
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        if (conversationLJII != null && conversationLJII.isSingleChat()) {
            str2 = "private";
        } else {
            str2 = "group";
        }
        if (conversationLJII != null && conversationLJII.isGroupChat()) {
            strLJJJLZIJ = ConversationExtKt.LJJJLZIJ(conversationLJII);
        }
        String strValueOf = String.valueOf(CommonExtKt.LJ(message));
        if (C577110MdW.LIZ(shareFansCouponContent.getCouponType())) {
            str3 = "product";
        } else {
            str3 = "shop";
        }
        C1848800y6N.LJJJJ(message.getMsgType(), shareFansCouponContent.getType(), str, productId, shopId, strLJJJJZ, couponMetaId, conversationId, str2, strLJJJLZIJ, "chat", strValueOf, str3);
    }

    @JvmStatic
    public static final void LIZLLL(int i, Context context, SpannableStringBuilder builder, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (str != null && str.length() != 0) {
            int length = builder.length();
            builder.append((CharSequence) str);
            builder.setSpan(new TextAppearanceSpan(context, i), length, str.length() + length, 33);
        }
    }

    public static void LJIIIZ(C577120MdX c577120MdX, Context context, final Message chatMessage, ShareFansCouponContent content) {
        c577120MdX.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        Intrinsics.checkNotNullParameter(content, "content");
        FansGroupCouponApi.LIZ.getClass();
        FansGroupCouponApi fansGroupCouponApiLIZ = FansGroupCouponApi.Companion.LIZ();
        long conversationShortId = chatMessage.getConversationShortId();
        C577130MdY c577130MdY = new C577130MdY();
        c577130MdY.LIZIZ(chatMessage.getMsgId());
        c577130MdY.LIZ(content.getCouponMetaId());
        final Function1 function1 = null;
        C1831510xeU.LIZJ(fansGroupCouponApiLIZ.getCouponStatus(conversationShortId, GsonUtil.LJIIJJI(CollectionsKt__CollectionsJVMKt.listOf(c577130MdY))), new ApiObserver<MultiCouponStatusResponse>() { // from class: X.1Cdu
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(MultiCouponStatusResponse multiCouponStatusResponse) {
                CouponStatusInfo[] couponStatusList;
                CouponStatusInfo couponStatusInfo;
                MultiCouponStatusResponse multiCouponStatusResponse2 = multiCouponStatusResponse;
                if (multiCouponStatusResponse2 != null) {
                    Message message = chatMessage;
                    Function1<MultiCouponStatusResponse, Void> function12 = function1;
                    if (multiCouponStatusResponse2.status_code == 0 && (couponStatusList = multiCouponStatusResponse2.getCouponStatusList()) != null && (couponStatusInfo = couponStatusList[0]) != null) {
                        if (couponStatusInfo.getCouponStatus() != CommonExtKt.LJ(message)) {
                            CommonExtKt.LJJLI(couponStatusInfo.getCouponStatus(), message);
                            C577120MdX.LIZ.LJI(message, couponStatusInfo.getShowExpireTime());
                            UpdateMessageParam.LJIIIIZZ.getClass();
                            CommonExtKt.LJJLIIIJ(message, UpdateMessageParam.LJIIJJI);
                        }
                        if (function12 != null) {
                            function12.invoke(multiCouponStatusResponse2);
                        }
                    }
                }
            }
        }, null);
    }

    @JvmStatic
    public static final SpannableStringBuilder LIZJ(Context context, String str, String count, String str2, List<Integer> styles) {
        Intrinsics.checkNotNullParameter(count, "count");
        Intrinsics.checkNotNullParameter(styles, "styles");
        if (context == null) {
            return null;
        }
        if (styles.size() < 3) {
            styles.clear();
            styles.add(Integer.valueOf(R.style.__res_0x7f1208b6));
            styles.add(Integer.valueOf(R.style.__res_0x7f1208af));
            styles.add(Integer.valueOf(R.style.__res_0x7f1208bc));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        LIZLLL(styles.get(0).intValue(), context, spannableStringBuilder, str);
        LIZLLL(styles.get(1).intValue(), context, spannableStringBuilder, count);
        LIZLLL(styles.get(2).intValue(), context, spannableStringBuilder, str2);
        return spannableStringBuilder;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.bytedance.ies.dmt.ui.widget.DmtTextView r8, int r9, float r10, int r11, java.util.List r12) {
        /*
            r0 = 21
            if (r9 == r0) goto Ld5
            r0 = 41
            if (r9 == r0) goto Ld5
            r0 = 0
        L9:
            r6 = 0
            if (r0 == 0) goto L42
            if (r8 == 0) goto L40
            android.content.Context r3 = r8.getContext()
        L12:
            java.lang.String r2 = java.lang.String.valueOf(r10)
            if (r8 == 0) goto L3e
            android.content.Context r0 = r8.getContext()
            if (r0 == 0) goto L3e
            android.content.res.Resources r1 = r0.getResources()
            if (r1 == 0) goto L3e
            r0 = 2131836700(0x7f113f1c, float:1.9306574E38)
            java.lang.String r0 = r1.getString(r0)
        L2b:
            if (r12 != 0) goto L32
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
        L32:
            android.text.SpannableStringBuilder r0 = LIZJ(r3, r6, r2, r0, r12)
        L36:
            if (r0 == 0) goto L3d
            if (r8 == 0) goto L3d
            r8.setText(r0)
        L3d:
            return
        L3e:
            r0 = r6
            goto L2b
        L40:
            r3 = r6
            goto L12
        L42:
            r0 = 22
            if (r9 == r0) goto L90
            r0 = 42
            if (r9 == r0) goto L90
            r0 = 0
        L4b:
            r1 = 2131836710(0x7f113f26, float:1.9306594E38)
            java.lang.String r5 = "toPlainString(...)"
            r7 = 100
            if (r0 == 0) goto L92
            if (r8 == 0) goto L8d
            android.content.Context r4 = r8.getContext()
            android.content.Context r0 = r8.getContext()
            if (r0 == 0) goto L8e
            android.content.res.Resources r0 = r0.getResources()
            if (r0 == 0) goto L8e
            java.lang.String r3 = r0.getString(r1)
        L6a:
            java.math.BigDecimal r2 = new java.math.BigDecimal
            float r1 = (float) r11
            float r0 = (float) r7
            float r1 = r1 / r0
            java.lang.String r0 = java.lang.String.valueOf(r1)
            r2.<init>(r0)
            java.math.BigDecimal r0 = r2.stripTrailingZeros()
            java.lang.String r0 = r0.toPlainString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            if (r12 != 0) goto L88
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
        L88:
            android.text.SpannableStringBuilder r0 = LIZJ(r4, r3, r0, r6, r12)
            goto L36
        L8d:
            r4 = r6
        L8e:
            r3 = r6
            goto L6a
        L90:
            r0 = 1
            goto L4b
        L92:
            boolean r0 = X.C577110MdW.LIZIZ(r9)
            if (r0 == 0) goto L3d
            if (r8 == 0) goto Ld2
            android.content.Context r4 = r8.getContext()
            android.content.Context r0 = r8.getContext()
            if (r0 == 0) goto Ld3
            android.content.res.Resources r0 = r0.getResources()
            if (r0 == 0) goto Ld3
            java.lang.String r3 = r0.getString(r1)
        Lae:
            java.math.BigDecimal r2 = new java.math.BigDecimal
            float r1 = (float) r11
            float r0 = (float) r7
            float r1 = r1 / r0
            java.lang.String r0 = java.lang.String.valueOf(r1)
            r2.<init>(r0)
            java.math.BigDecimal r0 = r2.stripTrailingZeros()
            java.lang.String r0 = r0.toPlainString()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            if (r12 != 0) goto Lcc
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
        Lcc:
            android.text.SpannableStringBuilder r0 = LIZJ(r4, r3, r0, r6, r12)
            goto L36
        Ld2:
            r4 = r6
        Ld3:
            r3 = r6
            goto Lae
        Ld5:
            r0 = 1
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C577120MdX.LIZ(com.bytedance.ies.dmt.ui.widget.DmtTextView, int, float, int, java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0092  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJII(final com.ss.android.ugc.aweme.im.sdk.chat.model.ShareFansCouponContent r9, final com.bytedance.im.core.model.Message r10, final android.content.Context r11, boolean r12, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r13) {
        /*
            java.lang.String r0 = "couponContent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "chatMessage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r1 = 5
            r7 = 1
            if (r12 == 0) goto L30
            int r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJ(r10)
            if (r0 == r7) goto Lcf
            int r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJ(r10)
            if (r0 == r1) goto Lcf
            X.0MdX r1 = X.C577120MdX.LIZ
            int r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJ(r10)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.getClass()
            LJIIIIZZ(r11, r0)
        L2f:
            return
        L30:
            X.0MdX r0 = X.C577120MdX.LIZ
            r0.getClass()
            X.07ss r0 = new X.07ss
            r0.<init>(r7)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
            int r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJ(r10)
            r5 = 0
            if (r0 != r1) goto L94
            com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.FansGroupCouponApi$Companion r0 = com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.FansGroupCouponApi.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.FansGroupCouponApi r6 = com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.FansGroupCouponApi.Companion.LIZ()
            long r2 = r10.getConversationShortId()
            X.0MdY r4 = new X.0MdY
            r4.<init>()
            long r0 = r10.getMsgId()
            r4.LIZIZ(r0)
            java.lang.String r0 = r9.getCouponMetaId()
            r4.LIZ(r0)
            java.lang.String r8 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJIIJJI(r4)
            if (r13 == 0) goto L92
            int r0 = r13.getType()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            if (r4 == 0) goto L92
            int r1 = r4.intValue()
            r0 = 8000(0x1f40, float:1.121E-41)
            if (r1 == r0) goto L85
            int r1 = r4.intValue()
            r0 = 8001(0x1f41, float:1.1212E-41)
            if (r1 != r0) goto L92
            r7 = 2
        L85:
            io.reactivex.Observable r1 = r6.applyCoupon(r2, r8, r7)
            X.1Cds r0 = new X.1Cds
            r0.<init>()
            X.C1831510xeU.LIZJ(r1, r0, r5)
            return
        L92:
            r7 = 0
            goto L85
        L94:
            int r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJ(r10)
            if (r0 != r7) goto L2f
            com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.FansGroupCouponApi$Companion r0 = com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.FansGroupCouponApi.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.FansGroupCouponApi r7 = com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api.FansGroupCouponApi.Companion.LIZ()
            long r1 = r10.getConversationShortId()
            X.0MdY r6 = new X.0MdY
            r6.<init>()
            long r3 = r10.getMsgId()
            r6.LIZIZ(r3)
            java.lang.String r0 = r9.getCouponMetaId()
            r6.LIZ(r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r6)
            java.lang.String r0 = com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil.LJIIJJI(r0)
            io.reactivex.Observable r1 = r7.getCouponStatus(r1, r0)
            X.1Cdt r0 = new X.1Cdt
            r0.<init>()
            X.C1831510xeU.LIZJ(r1, r0, r5)
            return
        Lcf:
            java.lang.String r1 = r9.getUrl()
            java.lang.String r0 = "share_fans_coupon"
            X.C1726060uuP.LIZIZ(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C577120MdX.LJII(com.ss.android.ugc.aweme.im.sdk.chat.model.ShareFansCouponContent, com.bytedance.im.core.model.Message, android.content.Context, boolean, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent):void");
    }
}
