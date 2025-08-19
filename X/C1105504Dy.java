package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.poi.model.feed.LifeCardDanmakuStruct;
import com.ss.android.ugc.aweme.poi.nearby.ui.PoiBarrageLayout;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.04Dy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1105504Dy extends AbstractC2309161FKd {
    public final Context LJIIIZ;
    public final ViewGroup LJIIJ;
    public final float LJIIJJI;
    public int LJIIL;
    public final List<LifeCardDanmakuStruct> LJIILIIL;
    public final int LJIILJJIL;
    public final int LJIILL;

    @Override // X.AbstractC2309161FKd
    public final int LIZIZ() {
        return this.LJIILL + this.LJIILJJIL;
    }

    @Override // X.AbstractC2309161FKd
    public final int LIZ() {
        return ((ArrayList) this.LJIILIIL).size();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1105504Dy(Context ctx, PoiBarrageLayout parent) {
        double d;
        int iRoundToInt;
        super(parent);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LJIIIZ = ctx;
        this.LJIIJ = parent;
        this.LJIIJJI = UnitUtils.dp2px(100.0d);
        this.LJIIL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ctx, R.color.__res_0x7f0615ab);
        this.LJIILIIL = new ArrayList();
        if (C03AM.LIZIZ()) {
            d = 16.0d;
        } else {
            d = 20.0d;
        }
        this.LJIILJJIL = UnitUtils.dp2px(d);
        if (C03AM.LIZIZ()) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(UnitUtils.dp2px(38.0d) * LargeFontModeService.LIZ().getCurrentFontScale());
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(UnitUtils.dp2px(45.0d) * LargeFontModeService.LIZ().getCurrentFontScale());
        }
        this.LJIILL = iRoundToInt;
    }

    @Override // X.AbstractC2309161FKd
    public final C1057503y6 LIZLLL(int i, View view, ViewGroup parent) {
        C1057503y6 c1057503y6;
        String string;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (!(view instanceof C1057503y6) || (c1057503y6 = (C1057503y6) view) == null) {
            c1057503y6 = new C1057503y6(this.LJIIIZ);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(this.LJIIJJI);
            gradientDrawable.setColor(this.LJIIL);
            c1057503y6.setBackground(gradientDrawable);
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, this.LJIILL);
            marginLayoutParams.bottomMargin = this.LJIILJJIL;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1057503y6, marginLayoutParams);
            View.OnClickListener onClickListener = this.LJIIIIZZ;
            if (onClickListener != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1057503y6, onClickListener);
            }
        }
        LifeCardDanmakuStruct lifeCardDanmakuStruct = (LifeCardDanmakuStruct) CollectionsKt___CollectionsKt.getOrNull(this.LJIILIIL, i);
        if (lifeCardDanmakuStruct != null) {
            c1057503y6.setTag(lifeCardDanmakuStruct.getId());
            UrlModel icon = lifeCardDanmakuStruct.getIcon();
            if (icon != null) {
                ImageView imageView = (ImageView) c1057503y6.LIZ(R.id.ncf);
                if (imageView != null) {
                    imageView.setVisibility(0);
                }
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(icon));
                lightenImageRequestBuilderLoad.into((ISmartImageView) c1057503y6.LIZ(R.id.ncf));
                lightenImageRequestBuilderLoad.callerId("PoiDetailCardBarrageView");
                lightenImageRequestBuilderLoad.display();
            } else {
                ImageView imageView2 = (ImageView) c1057503y6.LIZ(R.id.ncf);
                if (imageView2 != null) {
                    imageView2.setVisibility(8);
                }
            }
            ((TextView) c1057503y6.LIZ(R.id._2x2_res_0x7f0abbd3)).setText(lifeCardDanmakuStruct.getContent());
            if (C03AM.LIZIZ()) {
                ((AppCompatTextView) c1057503y6.LIZ(R.id._2x2_res_0x7f0abbd3)).setTextSize(2, 13.0f);
            }
            Integer type = lifeCardDanmakuStruct.getType();
            if (type == null || (string = type.toString()) == null) {
                string = "";
            }
            c1057503y6.b = string;
        }
        return c1057503y6;
    }
}
