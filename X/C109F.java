package X;

import android.graphics.Bitmap;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tag.DuxTagNew;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.model.PadVideoCollectRepository;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardDataType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardTagType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.SectionInteractType;
import com.ss.android.ugc.aweme.pad_impl.channel.utils.PadChannelToolUtils;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.109F, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C109F extends AbstractC19245310Au {
    public final Function0<C10BG> j;
    public final Lazy k;
    public final DmtTextView l;

    public abstract float o2();

    public abstract C109M p2(BreakPointClass breakPointClass);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC19245310Au
    public void l2(C192426109t holderData) {
        Intrinsics.checkNotNullParameter(holderData, "holderData");
        super.l2(holderData);
        View view = this.itemView;
        DmtTextView dmtTextView = this.l;
        if (dmtTextView != null) {
            int i = C19245610Ax.LIZ;
            dmtTextView.setText(C19245610Ax.LJ(holderData.LIZ, 0, holderData.LIZLLL));
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv6);
        if (textView != null) {
            PadChannelSectionType padChannelSectionType = holderData.LIZLLL;
            if (padChannelSectionType == PadChannelSectionType.HISTORY) {
                int i2 = C19245610Ax.LIZ;
                textView.setText(C19245610Ax.LJ(holderData.LIZ, 3, padChannelSectionType));
            } else {
                int i3 = C19245610Ax.LIZ;
                String strLJ = C19245610Ax.LJ(holderData.LIZ, 1, padChannelSectionType);
                if (StringUtilsKt.isNonNullOrEmpty(strLJ)) {
                    textView.setText(strLJ);
                } else {
                    textView.setVisibility(8);
                }
            }
        }
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv7);
        if (imageView != null) {
            Pair pairLIZJ = PadChannelToolUtils.LIZJ(holderData.LIZ);
            if (pairLIZJ == null) {
                imageView.setVisibility(8);
            } else {
                imageView.setVisibility(0);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(pairLIZJ.getFirst());
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
                CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                builderNewBuilder.cornersRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                lightenImageRequestBuilderLoad.intoImageView(imageView);
                lightenImageRequestBuilderLoad.display();
            }
        }
        DmtTextView dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sv1);
        if (dmtTextView2 != null) {
            int i4 = C19245610Ax.LIZ;
            dmtTextView2.setText(C19245610Ax.LJ(holderData.LIZ, 4, holderData.LIZLLL));
            CharSequence text = dmtTextView2.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (text.length() > 0) {
                dmtTextView2.setVisibility(0);
            } else {
                dmtTextView2.setVisibility(8);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.svx);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            int i5 = C19245610Ax.LIZ;
            String strLJ2 = C19245610Ax.LJ(holderData.LIZ, 5, holderData.LIZLLL);
            if (strLJ2.length() > 0) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.svz);
                if (textView2 != null) {
                    textView2.setText(strLJ2);
                }
                AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.svy);
                if (appCompatImageView != null) {
                    if (holderData.LIZ.LJII() == PadChannelCardDataType.AWEME.getValue()) {
                        appCompatImageView.setImageResource(R.drawable.__res_0x7f082d00);
                    } else {
                        appCompatImageView.setImageResource(R.drawable.__res_0x7f082e2e);
                    }
                }
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            }
        }
        DuxTagNew duxTagNew = (DuxTagNew) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.swe);
        if (duxTagNew != null) {
            C10CE c10ce = C10CE.LIZ;
            C19244810Ap c19244810Ap = holderData.LIZ;
            c10ce.getClass();
            C10CE.LIZIZ(duxTagNew, (PadChannelCardTagType) C10CE.LJFF(c19244810Ap).getFirst());
        }
        DuxImageView duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.swc);
        if (duxImageView != null) {
            if (!PadChannelToolUtils.LJFF(holderData.LIZ)) {
                duxImageView.setVisibility(8);
                return;
            }
            ViewExtensionsKt.expandTouchArea(duxImageView, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            C19244810Ap c19244810Ap2 = (C19244810Ap) this.a;
            C192424109r c192424109r = this.g;
            PadVideoCollectRepository padVideoCollectRepository = (PadVideoCollectRepository) this.k.getValue();
            C192424109r c192424109r2 = this.g;
            PadChannelToolUtils.LJI(duxImageView, holderData, c19244810Ap2, c192424109r, padVideoCollectRepository, C10CL.LIZ(c192424109r2.LJ, c192424109r2.LJFF), duxImageView);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C109F(int i, ViewGroup parent, Function0 function0) {
        super(i, parent, function0);
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.j = function0;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 461));
        this.l = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sv5);
    }

    @Override // X.AbstractC19245310Au
    public final void m2(C19244810Ap data, C19245410Av c19245410Av, SectionInteractType interactType) {
        TextView textView;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(interactType, "interactType");
        DuxWindowAdaptManager.INSTANCE.getClass();
        BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
        C109M c109mP2 = p2(breakPointClassLJIIIZ);
        float fLJFF = DuxWindowAdaptManager.LJFF(null);
        int iLIZIZ = c109mP2.LIZIZ();
        int i = (((int) fLJFF) * iLIZIZ) + ((iLIZIZ - 1) * breakPointClassLJIIIZ.LIZIZ.LIZIZ);
        int iO2 = (int) (i * o2());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sv3);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ConstraintLayout.LayoutParams(i, iO2));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sv4);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ConstraintLayout.LayoutParams(i, -2));
        }
        if (c109mP2 instanceof C1758750vl8) {
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sv5);
            if (textView2 != null) {
                textView2.setTextSize(((C1758750vl8) c109mP2).LIZ);
            }
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sv6);
            if (textView3 != null) {
                textView3.setTextSize(((C1758750vl8) c109mP2).LIZIZ);
                return;
            }
            return;
        }
        if (!(c109mP2 instanceof C1758760vl9) || (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.sv5)) == null) {
            return;
        }
        textView.setTextSize(((C1758760vl9) c109mP2).LIZ);
    }
}
