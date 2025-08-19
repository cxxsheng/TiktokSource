package X;

import android.graphics.drawable.Animatable;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.interfaces.DraweeController;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PZY, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PZY extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int e = 0;
    public final HSImageView a;
    public final TextView b;
    public final TextView c;
    public long d;

    public final void h2() {
        this.c.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119f26));
        this.c.setClickable(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0PZY(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yda);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yo5);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dkc);
    }

    public final void i2(boolean z) {
        Animatable animatable;
        if (z) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri("asset://com.ss.android.ies.live.sdk/ttlive_ktv_singing.webp");
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(this.a.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
            this.a.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            this.a.setVisibility(0);
            LayoutParamExtensionsKt.LJIIL(this.b, C1621630sBy.LIZJ(8.0f));
            this.b.setMaxWidth(C1621630sBy.LIZJ(134.0f));
            return;
        }
        DraweeController controller = this.a.getController();
        if (controller != null && (animatable = controller.getAnimatable()) != null) {
            animatable.stop();
        }
        this.a.setVisibility(8);
        LayoutParamExtensionsKt.LJIIL(this.b, C1621630sBy.LIZJ(12.0f));
        this.b.setMaxWidth(C1621630sBy.LIZJ(158.0f));
    }
}
