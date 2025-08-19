package X;

import android.content.Context;
import android.net.Uri;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.live.photoviewer.photoviewer.PVMediaModel;
import com.bytedance.live.photoviewer.transition.TransitionLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0WhC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834190WhC extends AbstractC831000Wc3<RecyclerView.ViewHolder> {
    public final Context e;
    public final Function0<Unit> f;
    public View g;
    public final ArrayList<PVMediaModel> h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.h.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        PVMediaModel pVMediaModel = this.h.get(i);
        if (pVMediaModel != null) {
            return pVMediaModel.b;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        String strRelease;
        Intrinsics.checkNotNullParameter(holder, "holder");
        PVMediaModel pVMediaModel = this.h.get(i);
        Intrinsics.checkNotNullExpressionValue(pVMediaModel, "get(...)");
        PVMediaModel pVMediaModel2 = pVMediaModel;
        if (holder instanceof C834030Wgw) {
            String str = pVMediaModel2.a;
            if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "file://", false, 2, null)) {
                strRelease = pVMediaModel2.a;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file://");
                sb.append(pVMediaModel2.a);
                strRelease = StringBuilderCache.release(sb);
            }
            ImageRequest[] imageRequestArrLIZIZ = C1615710s2Q.LIZIZ(Uri.parse(strRelease), null, null, false);
            if (imageRequestArrLIZIZ != null && imageRequestArrLIZIZ.length != 0) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLIZIZ);
                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
                C834030Wgw c834030Wgw = (C834030Wgw) holder;
                c834030Wgw.a.setController(abstractDraweeControllerBuild);
                c834030Wgw.a.setZoomingEnabled(true);
                c834030Wgw.a.setTranslationEnabled(true);
                c834030Wgw.a.setTapListener(new GestureDetector.SimpleOnGestureListener() { // from class: X.0WcY
                    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
                    public final boolean onSingleTapConfirmed(MotionEvent e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        Function0<Unit> function0 = this.a.f;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        return super.onSingleTapConfirmed(e);
                    }
                });
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View view = null;
        if (i == 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.e), R.layout.__res_0x7f0d27b9, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            View view2 = this.g;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("convertView");
            } else {
                view = view2;
            }
            return new C834030Wgw((TransitionLayout) view);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.e), R.layout.__res_0x7f0d27b9, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
        View view3 = this.g;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("convertView");
        } else {
            view = view3;
        }
        return new C834030Wgw((TransitionLayout) view);
    }

    public C834190WhC(Context mContext, ArrayList<PVMediaModel> data, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(data, "data");
        this.e = mContext;
        this.f = function0;
        this.h = data;
    }
}
