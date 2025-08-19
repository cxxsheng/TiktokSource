package X;

import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.playlet.service.IPlayletTagUtilService;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import com.ss.android.ugc.aweme.playlet.service.PlayletTagUtilService;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0WY3, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WY3 extends C0XF0<C0WY4, C829190WXy> {
    public final InterfaceC828840WWp b;

    public C0WY3(InterfaceC828840WWp methodBridge) {
        Intrinsics.checkNotNullParameter(methodBridge, "methodBridge");
        this.b = methodBridge;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d15ad, parent, false);
        int itemWidth = this.b.getItemWidth() - DuxUnitExtensionKt.dp2px(6);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fcz);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        layoutParams.width = itemWidth - DuxUnitExtensionKt.dp2px(1);
        layoutParams.height = ((int) ((itemWidth * 4.0d) / 3.0d)) - DuxUnitExtensionKt.dp2px(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C829190WXy(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C0WY4 c0wy4) {
        boolean z;
        IPlayletTagUtilService iPlayletTagUtilServiceLIZIZ;
        DuxTextView duxTextView;
        C829190WXy p0 = (C829190WXy) viewHolder;
        C0WY4 p1 = c0wy4;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        p0.getClass();
        p0.f = p1;
        List<String> listLIZIZ = p1.LIZIZ();
        if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(ContextCompat.getDrawable(p0.b.getContext(), R.color.__res_0x7f06001d));
            Intrinsics.checkNotNullExpressionValue(lightenImageRequestBuilderLoad, "load(...)");
            C0WY7.LIZ(lightenImageRequestBuilderLoad, "PlayletCardViewBinder", p0.g.b.LIZ().LIZJ);
            lightenImageRequestBuilderLoad.into(p0.b);
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
            lightenImageRequestBuilderLoad.display();
        } else {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(new BaseImageUrlModel(p1.LIZIZ()));
            Intrinsics.checkNotNullExpressionValue(lightenImageRequestBuilderLoad2, "load(...)");
            C0WY7.LIZ(lightenImageRequestBuilderLoad2, "PlayletCardViewBinder", p0.g.b.LIZ().LIZJ);
            lightenImageRequestBuilderLoad2.into(p0.b);
            CircleOptions.Builder builderNewBuilder2 = CircleOptions.newBuilder();
            builderNewBuilder2.cornersRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            lightenImageRequestBuilderLoad2.circle(builderNewBuilder2.build());
            lightenImageRequestBuilderLoad2.display();
        }
        DuxTextView duxTextView2 = p0.d;
        if (duxTextView2 != null) {
            duxTextView2.setText(p1.LIZLLL());
        }
        if (TextUtils.isEmpty(p1.LJFF())) {
            DuxTextView duxTextView3 = p0.e;
            if (duxTextView3 != null) {
                duxTextView3.setVisibility(8);
            }
        } else {
            DuxTextView duxTextView4 = p0.e;
            if (duxTextView4 != null) {
                duxTextView4.setText(p1.LJFF());
            }
            DuxTextView duxTextView5 = p0.e;
            if (duxTextView5 != null) {
                duxTextView5.setVisibility(0);
            }
        }
        if (p1.LJI() == null && (duxTextView = p0.c) != null) {
            duxTextView.setVisibility(8);
        }
        C0WY5 c0wy5LJI = p1.LJI();
        if (c0wy5LJI != null) {
            PlayletServiceProvider.INSTANCE.getClass();
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPlayletTagUtilService.class, false);
            if (serviceFromMap != null) {
                iPlayletTagUtilServiceLIZIZ = (IPlayletTagUtilService) serviceFromMap;
            } else {
                iPlayletTagUtilServiceLIZIZ = PlayletTagUtilService.LIZIZ();
            }
            Intrinsics.checkNotNullExpressionValue(iPlayletTagUtilServiceLIZIZ, "getService(...)");
            iPlayletTagUtilServiceLIZIZ.LIZ(p0.c, c0wy5LJI.LIZ(), c0wy5LJI.LIZIZ(), p1.LIZ(), c0wy5LJI.LIZJ());
        }
    }
}
