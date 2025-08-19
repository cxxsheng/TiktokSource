package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelPerfOpt1;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0abB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC945340abB extends C2ItemViewHolder {
    public final C0M4N h;

    public abstract SmartImageView getCoverView();

    public abstract void k2(InterfaceC945350abC interfaceC945350abC);

    public abstract void l2(InterfaceC945350abC interfaceC945350abC);

    public abstract SmartImageView m2();

    public abstract DuxTextView o2();

    public abstract DuxTextView p2();

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder, com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final String getDisplayItemKey() {
        InterfaceC945320ab9 interfaceC945320ab9;
        String strLJIIL;
        C2Model mCurrentData = getMCurrentData();
        if (!(mCurrentData instanceof InterfaceC945330abA) || (interfaceC945320ab9 = (InterfaceC945320ab9) mCurrentData) == null || (strLJIIL = interfaceC945320ab9.LJIIL()) == null) {
            return "";
        }
        return strLJIIL;
    }

    public void q2(InterfaceC945350abC model) {
        Aweme aweme;
        C0M4N c0m4n;
        Intrinsics.checkNotNullParameter(model, "model");
        if ((model instanceof InterfaceC942300aWH) && (aweme = model.getAweme()) != null && (c0m4n = this.h) != null) {
            Integer numValueOf = Integer.valueOf(getAdapterPosition());
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c0m4n.Ej0(new C1688600tvz(aweme, numValueOf, context, null, getCoverView(), false, null, 208), false);
        }
    }

    public void j2(InterfaceC945350abC model) {
        ImagePiplinePriority imagePiplinePriority;
        Intrinsics.checkNotNullParameter(model, "model");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS16S0200000_2(this, model, 806));
        SmartImageView coverView = getCoverView();
        Pair pair = new Pair(Integer.valueOf(AnonymousClass0976.LJ()), Integer.valueOf((int) (AnonymousClass0976.LJ() * 0.75f)));
        if (coverView != null) {
            ViewGroup.LayoutParams layoutParams = coverView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = ((Number) pair.getFirst()).intValue();
                layoutParams.height = ((Number) pair.getSecond()).intValue();
            }
            if (coverView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(coverView, layoutParams);
            }
        }
        if (coverView != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(model.LJI());
            if (MLChannelPerfOpt1.LIZ().LIZIZ() == 1) {
                imagePiplinePriority = ImagePiplinePriority.HIGH;
            } else {
                imagePiplinePriority = ImagePiplinePriority.MEDIUM;
            }
            lightenImageRequestBuilderLoad.LJJIIJZLJL = imagePiplinePriority;
            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
            lightenImageRequestBuilderLoad.LJJJ = true;
            lightenImageRequestBuilderLoad.callerId("ml_video_channel");
            lightenImageRequestBuilderLoad.into(coverView);
            lightenImageRequestBuilderLoad.display();
        }
        DuxTextView duxTextViewP2 = p2();
        String strLIZJ = model.LIZJ();
        if (TextUtils.isEmpty(strLIZJ)) {
            if (duxTextViewP2 != null) {
                duxTextViewP2.setVisibility(8);
            }
        } else if (duxTextViewP2 != null) {
            duxTextViewP2.setText(strLIZJ);
            duxTextViewP2.setVisibility(0);
        }
        DuxTextView duxTextViewO2 = o2();
        String strLJIIJJI = model.LJIIJJI();
        if (TextUtils.isEmpty(strLJIIJJI)) {
            if (duxTextViewO2 != null) {
                duxTextViewO2.setVisibility(8);
            }
        } else if (duxTextViewO2 != null) {
            duxTextViewO2.setText(strLJIIJJI);
            duxTextViewO2.setVisibility(0);
        }
        SmartImageView smartImageViewM2 = m2();
        if (smartImageViewM2 != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(model.LJIIIIZZ());
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.roundAsCircle(true);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(smartImageViewM2.getContext(), R.color.__res_0x7f0600f2);
            float fApplyDimension = TypedValue.applyDimension(1, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            builderNewBuilder.LIZJ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            builderNewBuilder.LIZIZ = fApplyDimension;
            lightenImageRequestBuilderLoad2.circle(builderNewBuilder.build());
            lightenImageRequestBuilderLoad2.LJIIZILJ = ContextCompat.getDrawable(smartImageViewM2.getContext(), R.drawable.__res_0x7f080a52);
            lightenImageRequestBuilderLoad2.resize(smartImageViewM2.getWidth(), smartImageViewM2.getHeight());
            lightenImageRequestBuilderLoad2.into(smartImageViewM2);
            lightenImageRequestBuilderLoad2.display();
        }
        l2(model);
        k2(model);
    }

    public static void r2(int i, DuxTextView duxTextView) {
        ViewGroup.LayoutParams layoutParams = duxTextView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC945340abB(View itemView, Fragment fragment, C0M4N c0m4n, IC2DisplayListener mDisplayListener) {
        super(itemView, mDisplayListener);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.h = c0m4n;
    }
}
