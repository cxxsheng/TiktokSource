package X;

import Y.ATListenerS626S0100000_20;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Animatable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.live.photoviewer.photoviewer.PVMediaModel;
import com.bytedance.live.photoviewer.photoviewer.PhotoViewerListener;
import com.bytedance.live.photoviewer.transition.TransitionLayout;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WhD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834200WhD extends AbstractC831000Wc3<RecyclerView.ViewHolder> {
    public final PhotoViewerListener e;
    public View f;
    public final ArrayList<PVMediaModel> g;
    public final ArrayList<C834210WhE> h = new ArrayList<>();
    public C834210WhE i;
    public final C834230WhG j;
    public final Context k;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.g.size();
    }

    @Override // X.AbstractC831000Wc3
    public final void onDestroy() {
        Iterator<C834210WhE> it = this.h.iterator();
        while (it.hasNext()) {
            C834210WhE next = it.next();
            next.b = false;
            next.n = false;
        }
        this.h.clear();
        this.i = null;
        Context context = this.k;
        if (context instanceof FragmentActivity) {
            ((ComponentActivity) context).getLifecycle().removeObserver(this.j);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.g.get(i).b;
    }

    @Override // X.AbstractC831000Wc3, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewDetachedFromWindow(viewHolder);
        if (viewHolder instanceof C834210WhE) {
            C834210WhE c834210WhE = (C834210WhE) viewHolder;
            if (c834210WhE.n) {
                c834210WhE.n = false;
                c834210WhE.i.setVisibility(0);
            }
        }
    }

    @Override // X.AbstractC831000Wc3
    public final void LLLLIL(Configuration configuration) {
        C834210WhE c834210WhE = this.i;
        if (c834210WhE != null) {
            if (configuration.orientation == 2) {
                ViewGroup.LayoutParams layoutParams = c834210WhE.k.getLayoutParams();
                if (layoutParams != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    Context context = c834210WhE.a.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context, "mItemView.context");
                    marginLayoutParams.leftMargin = C0WHQ.LIZ(90, context);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c834210WhE.k, marginLayoutParams);
                    ViewGroup.LayoutParams layoutParams2 = c834210WhE.g.getLayoutParams();
                    if (layoutParams2 != null) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                        Context context2 = c834210WhE.a.getContext();
                        Intrinsics.checkExpressionValueIsNotNull(context2, "mItemView.context");
                        marginLayoutParams2.rightMargin = C0WHQ.LIZ(90, context2);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c834210WhE.g, marginLayoutParams2);
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type android.support.constraint.ConstraintLayout.LayoutParams");
                }
                throw new TypeCastException("null cannot be cast to non-null type android.support.constraint.ConstraintLayout.LayoutParams");
            }
            ViewGroup.LayoutParams layoutParams3 = c834210WhE.k.getLayoutParams();
            if (layoutParams3 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) layoutParams3;
                Context context3 = c834210WhE.a.getContext();
                Intrinsics.checkExpressionValueIsNotNull(context3, "mItemView.context");
                marginLayoutParams3.leftMargin = C0WHQ.LIZ(20, context3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c834210WhE.k, marginLayoutParams3);
                ViewGroup.LayoutParams layoutParams4 = c834210WhE.g.getLayoutParams();
                if (layoutParams4 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) layoutParams4;
                    Context context4 = c834210WhE.a.getContext();
                    Intrinsics.checkExpressionValueIsNotNull(context4, "mItemView.context");
                    marginLayoutParams4.rightMargin = C0WHQ.LIZ(20, context4);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c834210WhE.g, marginLayoutParams4);
                    return;
                }
                throw new TypeCastException("null cannot be cast to non-null type android.support.constraint.ConstraintLayout.LayoutParams");
            }
            throw new TypeCastException("null cannot be cast to non-null type android.support.constraint.ConstraintLayout.LayoutParams");
        }
    }

    @Override // X.AbstractC831000Wc3, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        super.onViewAttachedToWindow(viewHolder);
        if (viewHolder instanceof C834210WhE) {
            C834210WhE c834210WhE = (C834210WhE) viewHolder;
            this.i = c834210WhE;
            Intrinsics.checkExpressionValueIsNotNull(this.g.get(c834210WhE.getPosition()), "mModelList[position]");
            if (!this.h.contains(viewHolder)) {
                this.h.add(viewHolder);
            }
            if (!c834210WhE.b) {
                c834210WhE.o = this.e;
                c834210WhE.b = true;
                c834210WhE.l = 0;
                c834210WhE.f2376m = 0;
                c834210WhE.g.setText(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                c834210WhE.f.setText(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                c834210WhE.e.setProgress(0);
                c834210WhE.d.setVisibility(0);
                c834210WhE.h.setVisibility(8);
                c834210WhE.i.setVisibility(8);
                c834210WhE.e.setOnSeekBarChangeListener(c834210WhE.p);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c834210WhE.e, new ATListenerS626S0100000_20(c834210WhE, 0));
            }
            View view = viewHolder.itemView;
            Intrinsics.checkExpressionValueIsNotNull(view, "holder.itemView");
            Context context = view.getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "holder.itemView.context");
            Resources resources = context.getResources();
            Intrinsics.checkExpressionValueIsNotNull(resources, "holder.itemView.context.resources");
            Configuration configuration = resources.getConfiguration();
            Intrinsics.checkExpressionValueIsNotNull(configuration, "holder.itemView.context.resources.configuration");
            LLLLIL(configuration);
            C834210WhE c834210WhE2 = (C834210WhE) viewHolder;
            if (!c834210WhE2.n) {
                c834210WhE2.n = true;
                c834210WhE2.i.setVisibility(8);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(final RecyclerView.ViewHolder viewHolder, int i) {
        PVMediaModel pVMediaModel = this.g.get(i);
        Intrinsics.checkExpressionValueIsNotNull(pVMediaModel, "mModelList[position]");
        PVMediaModel pVMediaModel2 = pVMediaModel;
        if (viewHolder instanceof C834030Wgw) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(pVMediaModel2.a);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<Object>() { // from class: X.0WhH
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onSubmit(String str, Object obj) {
                    ((C834030Wgw) viewHolder).b.setVisibility(0);
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    ((C834030Wgw) viewHolder).b.setVisibility(8);
                    ((C834030Wgw) viewHolder).a.setImageResource(R.drawable.__res_0x7f0843d4);
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    ((C834030Wgw) viewHolder).b.setVisibility(8);
                }
            });
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            Intrinsics.checkExpressionValueIsNotNull(abstractDraweeControllerBuild, "Fresco.newDraweeControll…\n                .build()");
            C834030Wgw c834030Wgw = (C834030Wgw) viewHolder;
            c834030Wgw.a.setController(abstractDraweeControllerBuild);
            c834030Wgw.a.setZoomingEnabled(true);
            c834030Wgw.a.setTranslationEnabled(true);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        if (i != 1) {
            if (i != 2) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.k), R.layout.__res_0x7f0d27b9, viewGroup, false);
                Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "LayoutInflater.from(mCon…item_view, parent, false)");
                this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                View view = this.f;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mConvertView");
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.live.photoviewer.transition.TransitionLayout");
                }
                return new C834030Wgw((TransitionLayout) view);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.k), R.layout.__res_0x7f0d4434, viewGroup, false);
            Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "LayoutInflater.from(mCon…item_view, parent, false)");
            this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
            View view2 = this.f;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mConvertView");
                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.live.photoviewer.transition.TransitionLayout");
            }
            return new C834210WhE((TransitionLayout) view2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.k), R.layout.__res_0x7f0d27b9, viewGroup, false);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "LayoutInflater.from(mCon…item_view, parent, false)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3;
        View view3 = this.f;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mConvertView");
            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.live.photoviewer.transition.TransitionLayout");
        }
        return new C834030Wgw((TransitionLayout) view3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0WhG, androidx.lifecycle.LifecycleObserver] */
    public C834200WhD(Context context, ArrayList<PVMediaModel> arrayList, PhotoViewerListener photoViewerListener) {
        this.k = context;
        this.g = arrayList;
        ?? r1 = new ByteXGenericLifecycleObserver() { // from class: X.0WhG
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_PAUSE) {
                    pauseVideo();
                } else if (event == Lifecycle.Event.ON_RESUME) {
                    resumeVideo();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void pauseVideo() {
                C834210WhE c834210WhE = this.a.i;
                if (c834210WhE != null && c834210WhE.n) {
                    c834210WhE.n = false;
                    c834210WhE.i.setVisibility(0);
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void resumeVideo() {
                C834210WhE c834210WhE = this.a.i;
                if (c834210WhE != null && !c834210WhE.n) {
                    c834210WhE.n = true;
                    c834210WhE.i.setVisibility(8);
                }
            }
        };
        this.j = r1;
        if (context instanceof FragmentActivity) {
            ((ComponentActivity) context).getLifecycle().addObserver(r1);
        }
        this.e = photoViewerListener;
    }
}
