package X;

import Y.AConsumerS149S0300000_51;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.live.api.Api;
import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.locallife.live.goodsshelves.bean.LiveLocalLifeCardData;
import com.bytedance.locallife.live.goodsshelves.bean.TicketInfo;
import com.bytedance.locallife.live.goodsshelves.manager.ShelfDefaultTabManager;
import com.bytedance.locallife.live.goodsshelves.service.LiveLocalLifeGoodsDisplayService;
import com.bytedance.locallife.live.goodsshelves.view.ButtonBuy;
import com.bytedance.locallife.live.goodsshelves.view.FlashSaleView;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ggw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class ViewOnAttachStateChangeListenerC2343071Ggw extends RecyclerView.ViewHolder implements View.OnAttachStateChangeListener {
    public final LinearLayout A;
    public final DmtTextView B;
    public final DmtTextView C;
    public final LinearLayout D;
    public final DmtTextView E;
    public final DmtTextView F;
    public final DmtTextView G;
    public final DmtTextView H;
    public final LinearLayout I;

    /* renamed from: J, reason: collision with root package name */
    public final DmtTextView f4908J;
    public final ButtonBuy K;
    public LiveGoodsShelvesCard L;
    public LiveLocalLifeCardData M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public FragmentActivity f4909O;
    public Boolean P;
    public boolean Q;
    public int R;
    public C1GSS S;
    public final LiveGoodsShelvesViewModel a;
    public final LinearLayout b;
    public final ViewGroup c;
    public final SimpleDraweeView d;
    public final ViewGroup e;
    public final DmtTextView f;
    public final SmartImageView g;
    public final LinearLayout h;
    public final LottieAnimationView i;
    public final DmtTextView j;
    public final SimpleDraweeView k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public final DmtTextView f4910m;
    public final FlashSaleView n;
    public final TextView o;
    public final DmtTextView p;
    public final DmtTextView q;
    public final DmtTextView r;
    public final LinearLayout s;

    /* renamed from: t, reason: collision with root package name */
    public final DmtTextView f4911t;
    public final View u;
    public final DmtTextView v;
    public final DmtTextView w;
    public final LinearLayout x;
    public final DmtTextView y;
    public final DmtTextView z;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public final void l2() {
        int i = 0;
        this.itemView.measure(View.MeasureSpec.makeMeasureSpec(Math.min(C1555340qT3.LIZIZ(), C1555340qT3.LIZ()), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        if (this.I.getVisibility() != 8 && this.f4908J.getVisibility() != 8 && C2343111Gh0.LJIIIZ(this.I) > this.I.getMeasuredWidth()) {
            this.f4908J.setVisibility(8);
        }
        if (this.x.getVisibility() != 8 && this.G.getVisibility() != 8 && C2343111Gh0.LJIIIZ(this.x) > this.x.getMeasuredWidth()) {
            Iterator it = CollectionsKt__CollectionsKt.listOf((Object[]) new View[]{this.z, this.y, this.D, this.A}).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                View view = (View) next;
                if (view.getVisibility() != 8) {
                    view.setVisibility(8);
                    break;
                }
                i = i2;
            }
        }
        if (this.r.getPaint().measureText(this.r.getText().toString()) + this.r.getPaddingLeft() + this.r.getPaddingRight() > this.r.getMeasuredWidth()) {
            this.r.setVisibility(8);
        }
        if (this.q.getPaint().measureText(this.q.getText().toString()) > this.q.getMeasuredWidth()) {
            this.q.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2() {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnAttachStateChangeListenerC2343071Ggw.i2():void");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        LiveLocalLifeGoodsDisplayService.LIZ.addCurrentDisplayedGoods(this.L);
    }

    public final void m2(LiveGoodsShelvesCard liveGoodsShelvesCard) {
        LiveLocalLifeCardData card_data;
        List<TicketInfo> tickets;
        TicketInfo ticketInfo;
        Integer couponStatus;
        String str;
        if (liveGoodsShelvesCard != null && (card_data = liveGoodsShelvesCard.getCard_data()) != null && (tickets = card_data.getTickets()) != null && (ticketInfo = tickets.get(0)) != null) {
            if (Intrinsics.areEqual(ticketInfo.getSupportAutoCollect(), Boolean.TRUE)) {
                Api api = C2340201GcJ.LIZ;
                LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.a;
                if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.a) == null) {
                    str = "";
                }
                C2340201GcJ.LIZ(str, ticketInfo.getTicketMerchantId(), ticketInfo.getLaunchId(), ticketInfo.getAssignRecordId(), String.valueOf(ticketInfo.getCouponTypeNumber()), null, null, null, null, null, null, 2016).subscribe(new AConsumerS149S0300000_51(this, liveGoodsShelvesCard, ticketInfo, 0), new AConsumerS149S0300000_51(this, liveGoodsShelvesCard, ticketInfo, 1));
                return;
            }
            if (ticketInfo != null && (couponStatus = ticketInfo.getCouponStatus()) != null && couponStatus.intValue() == 2) {
                j2(liveGoodsShelvesCard, true);
                return;
            }
        }
        j2(liveGoodsShelvesCard, false);
    }

    public final HashMap<String, String> k2(LiveGoodsShelvesCard liveGoodsShelvesCard) {
        String str;
        String component_id;
        String str2;
        String request_id;
        String cli_extra;
        String str3;
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.a;
        if (liveGoodsShelvesViewModel == null || (str = liveGoodsShelvesViewModel.a) == null) {
            str = "";
        }
        String str4 = null;
        HashMap<String, String> mapLIZIZ = C2340451Gci.LIZIZ(str, null);
        if (liveGoodsShelvesCard == null || (component_id = liveGoodsShelvesCard.getComponent_id()) == null) {
            component_id = "";
        }
        mapLIZIZ.put("product_id", component_id);
        mapLIZIZ.put("detail_enter_page", "livebroadcasting");
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel2 = this.a;
        if (liveGoodsShelvesViewModel2 == null || (str2 = liveGoodsShelvesViewModel2.a) == null) {
            str2 = "";
        }
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "itemView.context");
        mapLIZIZ.put("detail_enter_method", C2343111Gh0.LJIIJJI(str2, context));
        mapLIZIZ.put("is_recommend_product", "0");
        if (liveGoodsShelvesCard == null || (request_id = liveGoodsShelvesCard.getRequest_id()) == null) {
            request_id = "";
        }
        mapLIZIZ.put("spu_rec_req_id", request_id);
        if (liveGoodsShelvesCard == null || (cli_extra = liveGoodsShelvesCard.getCli_extra()) == null) {
            cli_extra = "";
        }
        mapLIZIZ.put("server_parameter", cli_extra);
        LiveGoodsShelvesViewModel liveGoodsShelvesViewModel3 = this.a;
        if (liveGoodsShelvesViewModel3 == null || (str3 = liveGoodsShelvesViewModel3.a) == null) {
            str3 = "";
        }
        C1GSS c1gss = this.S;
        int i = this.R;
        C2343111Gh0.LIZJ(str3, liveGoodsShelvesCard, mapLIZIZ, c1gss, i, C2343111Gh0.LJIIZILJ(liveGoodsShelvesCard, i), null);
        C2343111Gh0.LJII(liveGoodsShelvesCard, mapLIZIZ);
        C1GSS c1gss2 = this.S;
        if (c1gss2 != null) {
            str4 = c1gss2.LIZ;
        }
        C2343111Gh0.LIZ(liveGoodsShelvesCard, mapLIZIZ, str4, true);
        return mapLIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0100 A[Catch: Exception -> 0x0187, TryCatch #0 {Exception -> 0x0187, blocks: (B:12:0x001d, B:18:0x002c, B:20:0x004a, B:23:0x004f, B:25:0x006c, B:28:0x0071, B:30:0x0085, B:31:0x0089, B:33:0x008f, B:34:0x0093, B:38:0x009c, B:41:0x00a4, B:44:0x00ac, B:49:0x00b7, B:50:0x00bb, B:52:0x00cc, B:61:0x00da, B:63:0x00e0, B:64:0x00e4, B:67:0x00ee, B:69:0x00f5, B:72:0x00fa, B:74:0x0100, B:75:0x0102, B:77:0x0106, B:82:0x010e, B:84:0x0114, B:86:0x0135, B:90:0x0140, B:91:0x014e, B:93:0x0154, B:96:0x0159, B:98:0x015d, B:99:0x0161, B:101:0x016d, B:103:0x0173, B:104:0x0176, B:66:0x00ea), top: B:109:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0114 A[Catch: Exception -> 0x0187, TryCatch #0 {Exception -> 0x0187, blocks: (B:12:0x001d, B:18:0x002c, B:20:0x004a, B:23:0x004f, B:25:0x006c, B:28:0x0071, B:30:0x0085, B:31:0x0089, B:33:0x008f, B:34:0x0093, B:38:0x009c, B:41:0x00a4, B:44:0x00ac, B:49:0x00b7, B:50:0x00bb, B:52:0x00cc, B:61:0x00da, B:63:0x00e0, B:64:0x00e4, B:67:0x00ee, B:69:0x00f5, B:72:0x00fa, B:74:0x0100, B:75:0x0102, B:77:0x0106, B:82:0x010e, B:84:0x0114, B:86:0x0135, B:90:0x0140, B:91:0x014e, B:93:0x0154, B:96:0x0159, B:98:0x015d, B:99:0x0161, B:101:0x016d, B:103:0x0173, B:104:0x0176, B:66:0x00ea), top: B:109:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x015d A[Catch: Exception -> 0x0187, TryCatch #0 {Exception -> 0x0187, blocks: (B:12:0x001d, B:18:0x002c, B:20:0x004a, B:23:0x004f, B:25:0x006c, B:28:0x0071, B:30:0x0085, B:31:0x0089, B:33:0x008f, B:34:0x0093, B:38:0x009c, B:41:0x00a4, B:44:0x00ac, B:49:0x00b7, B:50:0x00bb, B:52:0x00cc, B:61:0x00da, B:63:0x00e0, B:64:0x00e4, B:67:0x00ee, B:69:0x00f5, B:72:0x00fa, B:74:0x0100, B:75:0x0102, B:77:0x0106, B:82:0x010e, B:84:0x0114, B:86:0x0135, B:90:0x0140, B:91:0x014e, B:93:0x0154, B:96:0x0159, B:98:0x015d, B:99:0x0161, B:101:0x016d, B:103:0x0173, B:104:0x0176, B:66:0x00ea), top: B:109:0x001d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j2(com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnAttachStateChangeListenerC2343071Ggw.j2(com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard, boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnAttachStateChangeListenerC2343071Ggw(View itemView, boolean z, LiveGoodsShelvesViewModel liveGoodsShelvesViewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = liveGoodsShelvesViewModel;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c4v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "itemView.findViewById(R.id.card_explaining_area)");
        this.b = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "itemView.findViewById(R.id.card_label_layout)");
        this.c = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c5p), "itemView.findViewById(R.id.card_price_layout)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t5z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "itemView.findViewById(R.…live_goods_shelves_image)");
        this.d = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t53);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "itemView.findViewById(R.…ves_serial_number_layout)");
        this.e = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t52);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "itemView.findViewById(R.…ds_shelves_serial_number)");
        this.f = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t51);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "itemView.findViewById(R.…_goods_shelves_image_tag)");
        this.g = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.h3p);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "itemView.findViewById(R.id.explaining_layout)");
        this.h = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.h3q);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "itemView.findViewById(R.id.explaining_lottie)");
        this.i = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t54);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "itemView.findViewById(R.…ive_goods_shelves_status)");
        this.j = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c52);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "itemView.findViewById(R.…tle_execution_plan_image)");
        this.k = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c54);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "itemView.findViewById(R.id.card_title_text)");
        this.l = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.umt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "itemView.findViewById(R.id.price_scene_text)");
        this.f4910m = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i_d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "itemView.findViewById(R.id.flash_sale_view)");
        this.n = (FlashSaleView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ums);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "itemView.findViewById(R.id.price_real)");
        this.o = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2av_res_0x7f0ab82c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "itemView.findViewById(R.id.tv_frequency)");
        this.p = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.sqn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "itemView.findViewById(R.id.origin_price)");
        this.q = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f7u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "itemView.findViewById(R.id.discount_tag)");
        this.r = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y6__res_0x7f0aa407);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "itemView.findViewById(R.…nfo_new_non_click_layout)");
        this.s = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._30s_res_0x7f0ac295);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "itemView.findViewById(R.id.user_distance)");
        this.f4911t = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t_t_res_0x7f0a852c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "itemView.findViewById(R.id.split_line)");
        this.u = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t63);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21, "itemView.findViewById(R.id.poi_name)");
        this.v = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t_c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22, "itemView.findViewById(R.id.poi_store_number)");
        this.w = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xuv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23, "itemView.findViewById(R.…rvice_information_layout)");
        this.x = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xus);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24, "itemView.findViewById(R.id.service_info1)");
        this.y = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById24;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xut);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25, "itemView.findViewById(R.id.service_info2)");
        this.z = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById25;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0if_res_0x7f0aacbb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26, "itemView.findViewById(R.id.ticket_info_1_layout)");
        this.A = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById26;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_c_res_0x7f0a2699);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27, "itemView.findViewById(R.id.coupon_type_1)");
        this.B = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById27;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0ie_res_0x7f0aacba);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28, "itemView.findViewById(R.id.ticket_info_1)");
        this.C = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById28;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0ih_res_0x7f0aacbd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29, "itemView.findViewById(R.id.ticket_info_2_layout)");
        this.D = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById29;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e_d_res_0x7f0a269a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30, "itemView.findViewById(R.id.coupon_type_2)");
        this.E = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById30;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0ig_res_0x7f0aacbc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31, "itemView.findViewById(R.id.ticket_info_2)");
        this.F = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById31;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0io_res_0x7f0aacc4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32, "itemView.findViewById(R.id.tickets_sold_label)");
        this.G = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById32;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33, "itemView.findViewById(R.…el_non_flash_and_tickets)");
        this.H = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById33;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i_l_res_0x7f0a3f42);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34, "itemView.findViewById(R.id.flash_info_layout)");
        this.I = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById34;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById35 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.i_f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById35, "itemView.findViewById(R.id.flash_sold_label)");
        this.f4908J = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById35;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById36 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ce__res_0x7f0a1412);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById36, "itemView.findViewById(R.id.btn_buy)");
        this.K = (ButtonBuy) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById36;
        this.P = Boolean.FALSE;
        this.R = ShelfDefaultTabManager.LIZIZ();
        if (z) {
            itemView.addOnAttachStateChangeListener(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:181:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0524  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0773  */
    /* JADX WARN: Removed duplicated region for block: B:413:0x078a  */
    /* JADX WARN: Removed duplicated region for block: B:415:0x0790  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x084c A[Catch: Exception -> 0x0884, TryCatch #1 {Exception -> 0x0884, blocks: (B:457:0x084c, B:458:0x086f, B:454:0x0845), top: B:585:0x0845 }] */
    /* JADX WARN: Removed duplicated region for block: B:458:0x086f A[Catch: Exception -> 0x0884, TRY_LEAVE, TryCatch #1 {Exception -> 0x0884, blocks: (B:457:0x084c, B:458:0x086f, B:454:0x0845), top: B:585:0x0845 }] */
    /* JADX WARN: Removed duplicated region for block: B:501:0x092b  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x0936  */
    /* JADX WARN: Removed duplicated region for block: B:507:0x0979  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x09b1  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x09b9  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x09bb  */
    /* JADX WARN: Removed duplicated region for block: B:547:0x0a02  */
    /* JADX WARN: Removed duplicated region for block: B:548:0x0a05  */
    /* JADX WARN: Removed duplicated region for block: B:550:0x0a0d  */
    /* JADX WARN: Removed duplicated region for block: B:560:0x0a60  */
    /* JADX WARN: Removed duplicated region for block: B:563:0x0a69  */
    /* JADX WARN: Removed duplicated region for block: B:578:0x0aa5  */
    /* JADX WARN: Removed duplicated region for block: B:579:0x0aa7  */
    /* JADX WARN: Removed duplicated region for block: B:580:0x0aaa  */
    /* JADX WARN: Removed duplicated region for block: B:581:0x0ab6  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x0ab9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(int r23, int r24, int r25, androidx.fragment.app.FragmentActivity r26, com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard r27, X.C1GSS r28, java.lang.Boolean r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 2749
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnAttachStateChangeListenerC2343071Ggw.h2(int, int, int, androidx.fragment.app.FragmentActivity, com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard, X.1GSS, java.lang.Boolean, boolean):void");
    }
}
