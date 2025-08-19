package X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.RotatingDrawable;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.classroom.homework.model.UploadStatus;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0xa3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class ViewOnClickListenerC1828760xa3 extends RecyclerView.ViewHolder implements View.OnClickListener {
    public final Function1<C1831660xej, Unit> a;
    public final Function1<C1831660xej, Unit> b;
    public final int c;
    public final SimpleDraweeView d;
    public final ImageView e;
    public final TextView f;
    public final View g;
    public final View h;
    public C1831660xej i;

    public final void j2() {
        UploadStatus uploadStatus;
        C1831660xej c1831660xej = this.i;
        Drawable drawable = null;
        if (c1831660xej != null) {
            uploadStatus = c1831660xej.LIZLLL;
        } else {
            uploadStatus = null;
        }
        if (Intrinsics.areEqual(uploadStatus, C1828780xa5.LIZ)) {
            Drawable background = this.h.getBackground();
            if (background instanceof RotatingDrawable) {
                drawable = background;
            }
            RotatingDrawable rotatingDrawable = (RotatingDrawable) drawable;
            if (rotatingDrawable != null) {
                if (rotatingDrawable.isRunning()) {
                    return;
                }
            } else {
                rotatingDrawable = new RotatingDrawable(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f0816c3));
                this.h.setBackground(rotatingDrawable);
            }
            if (!rotatingDrawable.isRunning()) {
                rotatingDrawable.start();
            }
            View vMask = this.g;
            Intrinsics.checkNotNullExpressionValue(vMask, "vMask");
            vMask.setVisibility(0);
            View vProgress = this.h;
            Intrinsics.checkNotNullExpressionValue(vProgress, "vProgress");
            vProgress.setVisibility(0);
            return;
        }
        if (uploadStatus instanceof C1828800xa7) {
            this.h.setBackgroundResource(R.drawable.__res_0x7f0829e0);
            Drawable background2 = this.h.getBackground();
            if (background2 instanceof RotatingDrawable) {
                drawable = background2;
            }
            RotatingDrawable rotatingDrawable2 = (RotatingDrawable) drawable;
            if (rotatingDrawable2 != null) {
                rotatingDrawable2.stop();
            }
            View vMask2 = this.g;
            Intrinsics.checkNotNullExpressionValue(vMask2, "vMask");
            vMask2.setVisibility(0);
            View vProgress2 = this.h;
            Intrinsics.checkNotNullExpressionValue(vProgress2, "vProgress");
            vProgress2.setVisibility(0);
            return;
        }
        if (!Intrinsics.areEqual(uploadStatus, C1828790xa6.LIZ)) {
            return;
        }
        Drawable background3 = this.h.getBackground();
        if (background3 instanceof RotatingDrawable) {
            drawable = background3;
        }
        RotatingDrawable rotatingDrawable3 = (RotatingDrawable) drawable;
        if (rotatingDrawable3 != null) {
            rotatingDrawable3.stop();
        }
        View vMask3 = this.g;
        Intrinsics.checkNotNullExpressionValue(vMask3, "vMask");
        vMask3.setVisibility(8);
        View vProgress3 = this.h;
        Intrinsics.checkNotNullExpressionValue(vProgress3, "vProgress");
        vProgress3.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            h2(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1828760xa3.class.getName());
            h2(this, view);
        }
    }

    public final void i2(SimpleDraweeView simpleDraweeView, C1831660xej c1831660xej) {
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(c1831660xej.LIZ.LIZ()));
        imageRequestBuilderNewBuilderWithSource.enableResizedImageDiskCache(true);
        imageRequestBuilderNewBuilderWithSource.setMimeType(c1831660xej.LIZ.LIZJ());
        int i = this.c;
        imageRequestBuilderNewBuilderWithSource.setResizeOptions(new ResizeOptions(i, i));
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
        simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    public static void h2(ViewOnClickListenerC1828760xa3 viewOnClickListenerC1828760xa3, View v) {
        viewOnClickListenerC1828760xa3.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (Intrinsics.areEqual(v, viewOnClickListenerC1828760xa3.g)) {
            Function1<C1831660xej, Unit> function1 = viewOnClickListenerC1828760xa3.a;
            C1831660xej c1831660xej = viewOnClickListenerC1828760xa3.i;
            if (c1831660xej != null) {
                function1.invoke(c1831660xej);
            }
        } else if (Intrinsics.areEqual(v, viewOnClickListenerC1828760xa3.e)) {
            Function1<C1831660xej, Unit> function12 = viewOnClickListenerC1828760xa3.b;
            C1831660xej c1831660xej2 = viewOnClickListenerC1828760xa3.i;
            if (c1831660xej2 != null) {
                function12.invoke(c1831660xej2);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1828760xa3.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.hom52.vie.MediaViewHolder", "com_bytedance_ies_ugc_aweme_classroom_homework_viewholder_MediaViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ViewOnClickListenerC1828760xa3(View itemView, Function1<? super C1831660xej, Unit> onReUpload, Function1<? super C1831660xej, Unit> onDelete) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(onReUpload, "onReUpload");
        Intrinsics.checkNotNullParameter(onDelete, "onDelete");
        this.a = onReUpload;
        this.b = onDelete;
        this.c = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.d = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j7v);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j8__res_0x7f0a4559);
        this.e = imageView;
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yxz);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0zy_res_0x7f0aaf8e);
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._39w_res_0x7f0ac403);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
    }
}
