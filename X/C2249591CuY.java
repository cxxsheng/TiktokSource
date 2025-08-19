package X;

import Y.ACListenerS84S0100000_48;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GetShopGuideInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.1CuY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249591CuY extends BasicViewHolder<C0MVV> {
    public final int M4;
    public final double N4;
    public final String O4;
    public final String P4;
    public final String Q4;
    public final String R4;
    public final String S4;
    public final String T4;
    public final String U4;
    public final String V4;
    public final String W4;
    public final String X4;
    public final String Y4;
    public final String Z4;
    public final String a5;
    public final String b5;
    public final String c5;
    public final String d5;
    public final String e5;
    public final String f5;
    public final String g5;
    public final String h5;
    public final String i5;
    public final String j5;
    public final String k5;
    public final String l5;
    public final String m5;
    public final String n5;
    public final String o5;
    public final String p5;
    public RemoteImageView q5;
    public DmtTextView r5;
    public DmtTextView s5;
    public LinearLayout t5;
    public ShareGoodContent u5;
    public final String v5;
    public final List<String> w5;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean v3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View view = this.y;
        if (view != null) {
            Intrinsics.checkNotNull(view);
            r4(view);
        } else {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            r4(itemView);
        }
        this.V1.LJIIL(this.x);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZLLL(new ACListenerS84S0100000_48(this, 40));
        }
    }

    public final String s4() {
        if (TextUtils.equals(PlatformAbility.LIZIZ.getAccount().getCurUser().getUid(), String.valueOf(Z2().getSender()))) {
            return "0";
        }
        return ProfileManager.VERSION;
    }

    public final String p4() {
        JSONObject jSONObject;
        String ecomShareTrackParams;
        if (this.u5 == null) {
            return null;
        }
        new JSONObject();
        try {
            ShareGoodContent shareGoodContent = this.u5;
            if (shareGoodContent == null || (ecomShareTrackParams = shareGoodContent.getEcomShareTrackParams()) == null || TextUtils.isEmpty(ecomShareTrackParams)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(ecomShareTrackParams);
            }
            o4(jSONObject);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.goo.sha26", "gecshtrap", "java/lang/Exception", ProfileManager.VERSION);
            ShareGoodContent shareGoodContent2 = this.u5;
            if (shareGoodContent2 == null) {
                return null;
            }
            return shareGoodContent2.getEcomShareTrackParams();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() {
        String str;
        String str2;
        super.onAttachedToWindow();
        if (!(this.C1 instanceof ShareGoodContent)) {
            return;
        }
        T t2 = this.v2;
        if (t2 != 0 && t2.LIZIZ != 0) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1849290y7A shopping = platformAbility.getShopping();
            String strP4 = p4();
            platformAbility.getShopping().LJJII();
            int conversationType = Z2().getConversationType();
            String conversationId = Z2().getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            shopping.LJJIIZ(conversationType, strP4, "product_detail", conversationId);
        }
        HashMap map = new HashMap();
        map.put(this.O4, this.P4);
        String str3 = this.Q4;
        if (x3(Z2())) {
            str = "group";
        } else {
            str = "private";
        }
        map.put(str3, str);
        map.put(this.R4, Z2().getConversationId());
        map.put(this.V4, String.valueOf(Z2().getSender()));
        map.put(this.W4, s4());
        String str4 = this.S4;
        BaseContent baseContent = this.C1;
        Intrinsics.checkNotNull(baseContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent");
        String promotionId = ((ShareGoodContent) baseContent).getPromotionId();
        String str5 = "";
        if (promotionId == null) {
            promotionId = "";
        }
        map.put(str4, promotionId);
        String str6 = this.T4;
        BaseContent baseContent2 = this.C1;
        Intrinsics.checkNotNull(baseContent2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent");
        String commodityType = ((ShareGoodContent) baseContent2).getCommodityType();
        if (commodityType == null) {
            commodityType = "";
        }
        map.put(str6, commodityType);
        String str7 = this.U4;
        BaseContent baseContent3 = this.C1;
        Intrinsics.checkNotNull(baseContent3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent");
        String productId = ((ShareGoodContent) baseContent3).getProductId();
        if (productId == null) {
            productId = "";
        }
        map.put(str7, productId);
        BaseContent baseContent4 = this.C1;
        Intrinsics.checkNotNull(baseContent4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent");
        if (C1748690vUu.LIZ(((ShareGoodContent) baseContent4).shopGuideId)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_from_shopping_guide", str2);
        BaseContent baseContent5 = this.C1;
        Intrinsics.checkNotNull(baseContent5, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent");
        String str8 = ((ShareGoodContent) baseContent5).shopGuideId;
        if (str8 != null) {
            str5 = str8;
        }
        map.put("shopping_guide_id", str5);
        C1866710yZG.LJFF("chat_product_share_show", map);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(msg.isSelf());
        if (c0mysLIZ != null) {
            ContentViewContainer contentViewContainer = this.x;
            if (contentViewContainer != null) {
                contentViewContainer.LIZIZ(c0mysLIZ.LJIIJ);
            }
            DmtTextView dmtTextView = this.r5;
            if (dmtTextView != null) {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LJIIJJI));
            }
            DmtTextView dmtTextView2 = this.s5;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), c0mysLIZ.LJIIL));
            }
        }
    }

    public final void o4(JSONObject jSONObject) {
        if (!TextUtils.isEmpty(this.v5)) {
            jSONObject.put("chat_product_price", this.v5);
        }
        if (C1748690vUu.LIZIZ(this.w5)) {
            jSONObject.put("chat_product_detail", this.w5.toString());
        }
    }

    public final void r4(View view) {
        this.q5 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon_iv);
        this.r5 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vz6);
        this.s5 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._30k_res_0x7f0ac28d);
        this.t5 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fvy);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.um2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.umx);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.umk);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_y);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wrz);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2249591CuY(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.M4 = 10000;
        this.N4 = 10000.0d;
        this.O4 = "data_type";
        this.P4 = "commerce_data";
        this.Q4 = "chat_type";
        this.R4 = "conversation_id";
        this.S4 = "commodity_id";
        this.T4 = "commodity_type";
        this.U4 = "product_id";
        this.V4 = "from_user_id";
        this.W4 = "is_receptor";
        this.X4 = "promotion_id";
        this.Y4 = "target_uid";
        this.Z4 = "sec_target_uid";
        this.a5 = "source_page";
        this.b5 = "flagshop_im";
        this.c5 = "entrance_info";
        this.d5 = "0.0";
        this.e5 = "w";
        this.f5 = "0";
        this.g5 = ".";
        this.h5 = "request_additions";
        this.i5 = "message";
        this.j5 = "click_message";
        this.k5 = "ad_item_id";
        this.l5 = "live_room_id";
        this.m5 = "enter_from";
        this.n5 = "meta_param";
        this.o5 = "channel_id";
        this.p5 = "channel_type";
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ZoomUtils.LJI(context, 4);
        Context context2 = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ZoomUtils.LJI(context2, 1);
        this.v5 = "";
        this.w5 = new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        return new DefaultLongClickHandler(message, baseContent, this, context) { // from class: X.0MX3
            public final /* synthetic */ C2249591CuY LJIIIZ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIJ(View v) {
                ShareGoodContent shareGoodContent;
                Intrinsics.checkNotNullParameter(v, "v");
                BaseContent baseContent2 = this.LJIIIZ.C1;
                if ((baseContent2 instanceof ShareGoodContent) && (shareGoodContent = (ShareGoodContent) baseContent2) != null) {
                    shareGoodContent.requestShopGuideId(new InterfaceC1745800vQF() { // from class: X.0MX2
                        @Override // X.InterfaceC1745800vQF
                        public final void LIZ(GetShopGuideInfoResponse getShopGuideInfoResponse, Integer num, Throwable th) {
                            String message2;
                            if (getShopGuideInfoResponse == null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("shopGuideInfoResponse is null!statusCode:");
                                sb.append(num);
                                sb.append(", throwable: ");
                                if (th != null) {
                                    message2 = th.getMessage();
                                } else {
                                    message2 = null;
                                }
                                sb.append(message2);
                                IMLog.LIZJ(StringBuilderCache.release(sb));
                                return;
                            }
                            if (!Intrinsics.areEqual(getShopGuideInfoResponse.isShopGuide(), Boolean.TRUE)) {
                                return;
                            }
                            C1745020vOz.LJIIIIZZ(ApplicationUtil.INSTANCE.getApplication(), "你是导购员，分享将被记录", 0, 12);
                        }
                    });
                }
                super.LJIIJ(v);
            }

            {
                Intrinsics.checkNotNull(context);
            }
        };
    }

    public final String q4(Message message, ShareGoodContent shareGoodContent) {
        if (message.getExt().get("saiyan_component_type") == null && message.getExt().get("a:saiyan_component_type") == null) {
            return "chat";
        }
        return this.b5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        List<C1746200vQt> listLJIIJJI;
        C1746200vQt c1746200vQt;
        GenericDraweeHierarchy hierarchy;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        Message message = item.LIZ;
        ShareGoodContent shareGoodContent = (ShareGoodContent) item.LIZIZ;
        if (shareGoodContent != null) {
            this.u5 = shareGoodContent;
            DmtTextView dmtTextView = this.r5;
            if (dmtTextView != null) {
                dmtTextView.setText(shareGoodContent.getTitle());
            }
            DmtTextView dmtTextView2 = this.s5;
            if (dmtTextView2 != null) {
                dmtTextView2.setVisibility(0);
            }
            LinearLayout linearLayout = this.t5;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
            }
            String strValueOf = String.valueOf(shareGoodContent.getUserCount());
            if (shareGoodContent.getUserCount() > 0) {
                if (shareGoodContent.getUserCount() >= this.M4) {
                    String strSubstring = new DecimalFormat(this.d5).format(shareGoodContent.getUserCount() / this.N4);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "format(...)");
                    if (StringsKt__StringsJVMKt.endsWith$default(strSubstring, this.f5, false, 2, null) && StringsKt__StringsKt.contains$default((CharSequence) strSubstring, (CharSequence) this.g5, false, 2, (Object) null)) {
                        strSubstring = strSubstring.substring(0, StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring, this.g5, 0, false, 6, (Object) null));
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strSubstring);
                    sb.append(this.e5);
                    strValueOf = StringBuilderCache.release(sb);
                }
                DmtTextView dmtTextView3 = this.s5;
                if (dmtTextView3 != null) {
                    Locale locale = Locale.getDefault();
                    String string = this.itemView.getContext().getString(R.string.__res_0x7f114060);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    String str = String.format(locale, string, Arrays.copyOf(new Object[]{strValueOf}, 1));
                    Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                    dmtTextView3.setText(str);
                }
                DmtTextView dmtTextView4 = this.s5;
                if (dmtTextView4 != null) {
                    dmtTextView4.setVisibility(0);
                }
            } else {
                DmtTextView dmtTextView5 = this.s5;
                if (dmtTextView5 != null) {
                    dmtTextView5.setVisibility(0);
                }
                DmtTextView dmtTextView6 = this.s5;
                if (dmtTextView6 != null) {
                    dmtTextView6.setText(R.string.__res_0x7f11405f);
                }
            }
            RemoteImageView remoteImageView = this.q5;
            if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null) {
                hierarchy.setPlaceholderImage(R.drawable.im_img_im_good_placeholder);
            }
            C577040MdP c577040MdP = (C577040MdP) this.v2;
            if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null && (c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI)) != null) {
                ImFrescoHelper.LJIIIZ(c1746200vQt, this.q5, null, null, null, false);
            } else {
                C555440Ljf c555440Ljf = new C555440Ljf(this.q5);
                c555440Ljf.LIZ.setUrlModel(shareGoodContent.getAvatar());
                c555440Ljf.LIZ("cause_ShareGoodsViewHolder");
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            }
            C571090MLg.LJII(message);
        }
    }
}
