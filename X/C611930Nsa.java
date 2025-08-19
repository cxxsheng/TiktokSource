package X;

import Y.AObjectS152S0100000_14;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nsa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611930Nsa extends AbstractC609590Noo {
    public SimpleDraweeView h;
    public View i;
    public View j;
    public int k;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.h = (SimpleDraweeView) getQuery().find(R.id.hbp).view();
        this.i = getQuery().find(R.id.hbr).view();
        this.j = getQuery().find(R.id.hbu).view();
        a0().k.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 314), false);
        a0().k.LIZIZ(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, 313), false);
    }

    public final void k0(C0NP7 c0np7) {
        View viewInflate;
        String str;
        ViewGroup viewGroup = (ViewGroup) getQuery().find(R.id.g27).view();
        boolean z = true;
        if (C597630NPi.LJII() != 1) {
            z = false;
        }
        if (z) {
            viewInflate = LayoutInflater.from(getQContext().context()).inflate(R.layout.__res_0x7f0d0f08, (ViewGroup) null);
        } else {
            viewInflate = LayoutInflater.from(getQContext().context()).inflate(R.layout.__res_0x7f0d0f07, (ViewGroup) null);
        }
        viewGroup.addView(viewInflate);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hbo);
        DraweeView draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hay);
        if (z) {
            ImageRequest imageRequestBuild = ImageRequestBuilder.newBuilderWithResourceId(R.drawable.__res_0x7f081b4c).build();
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(draweeView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
            draweeView.setController(abstractDraweeControllerBuild);
        }
        C609660Nov c609660Nov = c0np7.LIZJ;
        if (c609660Nov != null && (str = c609660Nov.LJIIIIZZ) != null) {
            int[] iArrLIZ = C612320NtD.LIZ(str);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            GradientDrawable gradientDrawable = new GradientDrawable();
            C612510NtW.LJ(gradientDrawable, (int[]) iArrLIZ.clone());
            C612510NtW.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, gradientDrawable);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            Intrinsics.checkNotNull(draweeView);
            draweeView.setVisibility(0);
        }
    }
}
