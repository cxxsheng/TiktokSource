package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.commodity.holder.optimize.recommend.RecommendListener;
import com.ss.android.ugc.aweme.discover.model.KOLInfo;
import com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YNO, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YNO implements C0YK6 {
    public final RecommendListener LIZ;
    public final boolean LIZIZ;
    public final Integer LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    @Override // X.C0YK6
    public final View getContainerView() {
        return LIZLLL();
    }

    public final ImageView LIZJ() {
        Object value = this.LJII.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final View LIZLLL() {
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    @Override // X.C0YK6
    public final boolean LIZ(ProductRecommendInfo recommendInfo) {
        Intrinsics.checkNotNullParameter(recommendInfo, "recommendInfo");
        if (recommendInfo.getKolInfo() != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0YK6
    public final void LIZIZ(ProductRecommendInfo recommendInfo, int i) {
        String text;
        Intrinsics.checkNotNullParameter(recommendInfo, "recommendInfo");
        Integer num = this.LIZJ;
        if (num != null) {
            int iIntValue = num.intValue();
            Object value = this.LJFF.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            TextView textView = (TextView) value;
            if (textView != null) {
                Object value2 = this.LJFF.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                Context context = ((View) value2).getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                textView.setTextColor(C1184560gp1.LIZIZ(context, R.color.__res_0x7f060198, iIntValue, false));
            }
            Object value3 = this.LJI.getValue();
            Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
            TextView textView2 = (TextView) value3;
            if (textView2 != null) {
                Object value4 = this.LJI.getValue();
                Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
                Context context2 = ((View) value4).getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                textView2.setTextColor(C1184560gp1.LIZIZ(context2, R.color.__res_0x7f060198, iIntValue, false));
            }
            ImageView imageViewLIZJ = LIZJ();
            if (imageViewLIZJ != null) {
                Context context3 = LIZJ().getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                imageViewLIZJ.setImageTintList(ColorStateList.valueOf(C1184560gp1.LIZIZ(context3, R.color.TextSecondary, iIntValue, false)));
            }
        }
        KOLInfo kolInfo = recommendInfo.getKolInfo();
        if (kolInfo == null || (kolInfo.getAvatar() == null && ((text = kolInfo.getText()) == null || text.length() == 0))) {
            LIZLLL().setVisibility(8);
            return;
        }
        LIZLLL().setVisibility(0);
        if (i < 3) {
            LIZLLL().setBackground(null);
        } else {
            Drawable drawable = ContextCompat.getDrawable(LIZLLL().getContext(), R.drawable.__res_0x7f085485);
            Integer num2 = this.LIZJ;
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                Context context4 = LIZLLL().getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                drawable = C1184560gp1.LIZJ(R.drawable.__res_0x7f085485, iIntValue2, context4);
            }
            if (drawable != null) {
                LIZLLL().setBackground(drawable);
            }
        }
        if (this.LIZIZ) {
            LIZJ().setVisibility(0);
        } else {
            LIZJ().setVisibility(8);
        }
        UrlModel avatar = kolInfo.getAvatar();
        if (avatar == null) {
            Object value5 = this.LJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
            ((ImageView) value5).setVisibility(8);
        } else {
            Object value6 = this.LJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
            ((ImageView) value6).setVisibility(0);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(avatar));
            lightenImageRequestBuilderLoad.callerId(C0YNO.class.getName());
            Object value7 = this.LJ.getValue();
            Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
            lightenImageRequestBuilderLoad.into((SmartImageView) value7);
            lightenImageRequestBuilderLoad.display();
        }
        Object value8 = this.LJFF.getValue();
        Intrinsics.checkNotNullExpressionValue(value8, "getValue(...)");
        Object value9 = this.LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value9, "getValue(...)");
        C302970BnQ.LIZ((TextView) value8, (TextView) value9, kolInfo.getText(), kolInfo.getTextSplitIndex());
    }

    public C0YNO(ViewGroup container, RecommendListener listener, boolean z, Integer num) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = z;
        this.LIZJ = num;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(container, 267));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 266));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 268));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 269));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 265));
    }
}
