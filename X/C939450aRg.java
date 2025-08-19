package X;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.ui.LiveImageView;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aRg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939450aRg {
    public final Activity LIZ;
    public LiveImageView LIZIZ;
    public View LIZJ;
    public boolean LIZLLL = true;
    public boolean LJ = true;
    public View LJFF;
    public DoubleColorBallAnimationView LJI;
    public long LJII;

    public final void LIZ() {
        this.LJ = false;
        UIUtils.setViewVisibility(this.LIZIZ, 8);
        UIUtils.setViewVisibility(this.LIZJ, 8);
        if (!this.LJ && !this.LIZLLL) {
            UIUtils.setViewVisibility(this.LJFF, 8);
        }
    }

    public final void LIZIZ() {
        this.LIZLLL = false;
        UIUtils.setViewVisibility(this.LJI, 8);
        if (!this.LJ && !this.LIZLLL) {
            UIUtils.setViewVisibility(this.LJFF, 8);
        }
        if (this.LJII > 0) {
            HashMap map = new HashMap();
            map.put("duration", String.valueOf(this.LJII));
            C912940Zkv.LIZ.getClass();
            C912940Zkv.LIZIZ().sendLog("livesdk_pre_loading_duration", map, new C274780Aj3(), Room.class);
            this.LJII = 0L;
        }
    }

    public final void LIZLLL() {
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra;
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.LJI;
        int i = 0;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(0);
        }
        View view = this.LJFF;
        if (!this.LIZLLL) {
            i = 8;
        }
        UIUtils.setViewVisibility(view, i);
        Activity activity = this.LIZ;
        if (activity != null && activity.getIntent() != null && (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(this.LIZ.getIntent(), "live_play_params")) != null) {
            long j = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getLong("live.intent.extra.LOADING_SHOW", 0L);
            if (j > 0) {
                bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.remove("live.intent.extra.LOADING_SHOW");
                this.LJII = SystemClock.elapsedRealtime() - j;
            }
        }
    }

    public final void LIZJ() {
        if (this.LJ && this.LIZ != null) {
            UIUtils.setViewVisibility(this.LIZIZ, 0);
            UIUtils.setViewVisibility(this.LIZJ, 0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("res://");
            sb.append(this.LIZ.getPackageName());
            sb.append("/");
            sb.append(R.drawable.__res_0x7f0843ad);
            String strRelease = StringBuilderCache.release(sb);
            LiveImageView liveImageView = this.LIZIZ;
            C1776360wDX c1776360wDX = new C1776360wDX(UIUtils.getScreenWidth(((InterfaceC939460aRh) C937420aOP.LIZIZ(InterfaceC939460aRh.class)).getContext()) / UIUtils.getScreenHeight(((InterfaceC939460aRh) C937420aOP.LIZIZ(InterfaceC939460aRh.class)).getContext()));
            if (liveImageView != null && !TextUtils.isEmpty(strRelease)) {
                ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(strRelease));
                imageRequestBuilderNewBuilderWithSource.setPostprocessor(c1776360wDX);
                ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(liveImageView.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(new ImageRequest[]{imageRequestBuild});
                liveImageView.setImageURI(imageRequestBuild.getSourceUri());
                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
                liveImageView.setController(abstractDraweeControllerBuild);
            }
        }
    }

    public C939450aRg(Activity activity) {
        ViewStub viewStub;
        this.LIZ = activity;
        if (activity != null && (viewStub = (ViewStub) activity.findViewById(R.id.mtc)) != null) {
            View viewInflate = viewStub.inflate();
            this.LJFF = viewInflate;
            if (viewInflate != null) {
                this.LIZIZ = (LiveImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.o1y);
                this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJFF, R.id.o1x);
                this.LJI = (DoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LJFF, R.id.o70);
            }
        }
    }
}
