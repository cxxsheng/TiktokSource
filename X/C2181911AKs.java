package X;

import Y.ACListenerS57S0200000_46;
import android.graphics.Outline;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.util.Locale;

/* renamed from: X.1AKs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2181911AKs extends RecyclerView.ViewHolder {
    public final SimpleDraweeView a;
    public VideoSegment b;
    public final RelativeLayout c;
    public final TextView d;
    public final /* synthetic */ C2181861AKn e;

    public void i2(C2181911AKs c2181911AKs) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS57S0200000_46(this, c2181911AKs, 16));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2181911AKs(C2181861AKn c2181861AKn, ViewGroup viewGroup) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1ea5, viewGroup, false));
        this.e = c2181861AKn;
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.zd_);
        this.a = simpleDraweeView;
        this.c = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.root_view);
        int i = C2182331AMi.LIZ;
        simpleDraweeView.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0MAJ
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), (int) UIUtils.dip2Px(CukaieManifest.LIZ(), 2.0f));
            }
        });
        simpleDraweeView.setClipToOutline(true);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xnh);
    }

    public final void h2(C1AKN c1akn, C2181911AKs c2181911AKs) {
        String strLJI;
        VideoSegment videoSegment = c1akn.LIZIZ;
        this.b = videoSegment;
        if (TextUtils.isEmpty(videoSegment.i)) {
            strLJI = c1akn.LIZIZ.LJI(false);
        } else {
            strLJI = c1akn.LIZIZ.i;
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(FileAdapterUtils.LJII(strLJI));
        imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(C423810Gcq.LIZ(48.0d), C423810Gcq.LIZ(48.0d)));
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(c2181911AKs.a.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
        c2181911AKs.a.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        c2181911AKs.a.getHierarchy().setPlaceholderImage(C674970QSu.LIZIZ(637534207, 637534207, 0, 0));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(String.format(Locale.getDefault(), "%.1f", Float.valueOf((c1akn.LIZIZ.LJ() - c1akn.LIZIZ.LJIIIIZZ()) / (c1akn.LIZIZ.LJII() * 1000.0f))));
        sb.append("s");
        c2181911AKs.d.setText(StringBuilderCache.release(sb));
        c2181911AKs.d.setShadowLayer(6.0f, 0.0f, 4.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f06176a));
        i2(c2181911AKs);
    }
}
