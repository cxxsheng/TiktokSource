package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.number.NumberFormatUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.model.PoiBackendType;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiSpuStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16Dp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20781416Dp extends RecyclerView.ViewHolder {
    public final DmtTextView A;
    public final DmtTextView B;
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final List<Integer> e;
    public final Function1<Integer, Unit> f;
    public final Function0<Unit> g;
    public final DmtTextView h;
    public final RelativeLayout i;
    public final RelativeLayout j;
    public final ImageView k;
    public final SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f4266m;
    public final LinearLayout n;
    public final LinearLayout o;
    public final View p;
    public final DmtTextView q;
    public final DmtTextView r;
    public final DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public final DmtTextView f4267t;
    public final DmtTextView u;
    public final ImageView v;
    public final DmtTextView w;
    public final RemoteImageView x;
    public final LinearLayout y;
    public final DmtTextView z;

    public final String h2(Long l) {
        if (l != null) {
            l.longValue();
            long j = 100;
            if (l.longValue() % j == 0) {
                return String.valueOf(l.longValue() / j);
            }
            if (l.longValue() % 10 == 0) {
                return NumberFormatUtilKt.LIZ(l.longValue() / 100, 1);
            }
            return NumberFormatUtilKt.LIZ(l.longValue() / 100, 2);
        }
        return "";
    }

    public final Map i2(String str, Aweme aweme, int i) {
        String str2;
        String code;
        PoiStruct poiStruct;
        String str3;
        String spuId;
        String serviceTypeBury;
        Long price;
        String aid;
        PoiBizStruct poiBizStruct;
        PoiSpuStruct poiSpuStruct;
        PoiBizStruct poiBizStruct2;
        PoiSpuStruct poiSpuStruct2;
        PoiBizStruct poiBizStruct3;
        PoiSpuStruct poiSpuStruct3;
        PoiStruct poiStruct2;
        PoiBackendType poiBackendType;
        PoiStruct poiStruct3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "dou_discount_video_page");
        String authorUid = null;
        if (aweme != null && (poiStruct3 = aweme.getPoiStruct()) != null) {
            str2 = poiStruct3.poiId;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str2);
        if (aweme == null || (poiStruct2 = aweme.getPoiStruct()) == null || (poiBackendType = poiStruct2.poiBackendType) == null || (code = poiBackendType.getCode()) == null) {
            code = "";
        }
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", code);
        if (aweme != null) {
            poiStruct = aweme.getPoiStruct();
        } else {
            poiStruct = null;
        }
        if (C160M.LIZIZ(poiStruct)) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("poi_device_samecity", str3);
        eventMapBuilderNewBuilder.appendParam("outer_group_id", this.b);
        if (aweme != null && (poiBizStruct3 = aweme.getPoiBizStruct()) != null && (poiSpuStruct3 = poiBizStruct3.getPoiSpuStruct()) != null) {
            spuId = poiSpuStruct3.getSpuId();
        } else {
            spuId = null;
        }
        eventMapBuilderNewBuilder.appendParam("product_id", spuId);
        if (aweme != null && (poiBizStruct2 = aweme.getPoiBizStruct()) != null && (poiSpuStruct2 = poiBizStruct2.getPoiSpuStruct()) != null) {
            serviceTypeBury = poiSpuStruct2.getServiceTypeBury();
        } else {
            serviceTypeBury = null;
        }
        eventMapBuilderNewBuilder.appendParam("service_type", serviceTypeBury);
        if (aweme != null && (poiBizStruct = aweme.getPoiBizStruct()) != null && (poiSpuStruct = poiBizStruct.getPoiSpuStruct()) != null) {
            price = poiSpuStruct.getPrice();
        } else {
            price = null;
        }
        eventMapBuilderNewBuilder.appendParam("actual_amount", h2(price));
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam("card_order", i);
        eventMapBuilderNewBuilder.appendParam("is_auto", this.c);
        eventMapBuilderNewBuilder.appendParam("outer_group_type", this.d);
        eventMapBuilderNewBuilder.appendParam("click_type", str);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        return mapBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C20781416Dp(View itemView, String str, String str2, String str3, String str4, List<Integer> hasMobList, Function1<? super Integer, Unit> function1, Function0<Unit> function0) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(hasMobList, "hasMobList");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = hasMobList;
        this.f = function1;
        this.g = function0;
        Intrinsics.checkNotNullExpressionValue(itemView.getContext(), "getContext(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.t63);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._03__res_0x7f0ab03a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.i = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wdg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.j = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._047_res_0x7f0ab05f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.k = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._04__res_0x7f0ab063);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.l = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._046_res_0x7f0ab05e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f4266m = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.po5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.n = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0g1_res_0x7f0aac81);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.o = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._04p_res_0x7f0ab04d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ts1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.q = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ts0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.r = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ts3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.s = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tzq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.f4267t = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b19);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.u = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.b1__res_0x7f0a115c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.v = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vle);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.w = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._04n_res_0x7f0ab04b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(...)");
        this.x = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jij);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(...)");
        this.y = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yv0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(...)");
        this.z = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._5ge_res_0x7f0acbfc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "findViewById(...)");
        this.A = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yvu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21, "findViewById(...)");
        this.B = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21;
    }
}
