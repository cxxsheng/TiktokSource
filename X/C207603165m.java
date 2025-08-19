package X;

import Y.ACListenerS7S0101000_2;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.photodraweeview.transition.TransitionPhotoDraweeView;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.165m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207603165m extends TransitionPagerAdapter<C207607165q> {
    public final List<C0L27> k;
    public final Integer l;

    /* renamed from: m, reason: collision with root package name */
    public final Integer f4246m;
    public final Boolean n;
    public final Function1<? super Integer, Unit> o;
    public final Map<Integer, WeakReference<C207607165q>> p;
    public int q;

    public C207603165m() {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.k.size();
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionPagerAdapter
    public final void onDestroy() {
        Iterator it = ((LinkedHashMap) this.p).values().iterator();
        while (it.hasNext()) {
            ((Reference) it.next()).get();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (this.k.size() > i) {
            return this.k.get(i).LIZ;
        }
        return 0;
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionPagerAdapter, com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageSelected(int i) {
        this.q = i;
        Reference reference = (Reference) ((LinkedHashMap) this.p).get(Integer.valueOf(i));
        if (reference != null) {
            reference.get();
        }
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionPagerAdapter, com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageUnselected(int i) {
        Reference reference = (Reference) ((LinkedHashMap) this.p).get(Integer.valueOf(i));
        if (reference != null) {
            reference.get();
        }
    }

    public C207603165m(List itemList, Boolean bool) {
        Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f082a82);
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        this.k = itemList;
        this.l = numValueOf;
        this.f4246m = null;
        this.n = bool;
        this.o = AFLambdaS365S0000000_12.get$arr$(231);
        this.p = new LinkedHashMap();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2f96, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C207604165n(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.n, this.l, this.f4246m);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        ResizeOptions resizeOptions;
        C207607165q holder = (C207607165q) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.p.put(Integer.valueOf(i), new WeakReference<>(holder));
        if (holder instanceof C207604165n) {
            final C207604165n c207604165n = (C207604165n) holder;
            final String url = this.k.get(i).LIZIZ;
            Function1<? super Integer, Unit> clickListener = this.o;
            c207604165n.getClass();
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(clickListener, "clickListener");
            c207604165n.e.setVisibility(0);
            if (Intrinsics.areEqual(c207604165n.a, Boolean.TRUE)) {
                resizeOptions = new ResizeOptions(UIUtils.getScreenWidth(UGFileUtilsKt.getContext()) / 2, UIUtils.getScreenHeight(UGFileUtilsKt.getContext()) / 2, 10240.0f);
            } else {
                resizeOptions = new ResizeOptions(UIUtils.getScreenWidth(UGFileUtilsKt.getContext()) / 2, UIUtils.getScreenHeight(UGFileUtilsKt.getContext()) / 2);
            }
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(url));
            imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
            ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
            TransitionPhotoDraweeView transitionPhotoDraweeView = c207604165n.d;
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.165o
                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFailure(String str, Throwable th) {
                    super.onFailure(str, th);
                    c207604165n.e.setVisibility(8);
                }

                @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                    super.onFinalImageSet(str, obj, animatable);
                    c207604165n.e.setVisibility(8);
                }
            });
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
            transitionPhotoDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            GenericDraweeHierarchy hierarchy = c207604165n.d.getHierarchy();
            Integer num = c207604165n.b;
            if (num != null) {
                hierarchy.setFailureImage(num.intValue(), ScalingUtils.ScaleType.CENTER);
            }
            Integer num2 = c207604165n.c;
            if (num2 != null) {
                hierarchy.setPlaceholderImage(num2.intValue(), ScalingUtils.ScaleType.CENTER);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c207604165n.d, new ACListenerS7S0101000_2(i, clickListener, 20));
            c207604165n.d.setTapListener(new GestureDetector.SimpleOnGestureListener(url, i) { // from class: X.165p
                @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
                public final void onLongPress(MotionEvent e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onLongPress(e);
                }
            });
        }
    }
}
