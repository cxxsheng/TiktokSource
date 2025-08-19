package X;

import Y.ACListenerS7S0101000_2;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.photodraweeview.PhotoDraweeView;
import com.bytedance.photodraweeview.transition.TransitionLayout;
import com.bytedance.photodraweeview.transition.TransitionPagerAdapter;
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
import com.ss.android.ugc.aweme.gallery.AdTransitionPhotoDraweeView;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.165s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207609165s extends TransitionPagerAdapter<C207610165t> {
    public final List<String> k;
    public final Integer l;

    /* renamed from: m, reason: collision with root package name */
    public final Integer f4247m;
    public final String n;
    public final Boolean o;
    public final Function1<? super Integer, Unit> p;
    public final Map<Integer, WeakReference<C207610165t>> q;

    public C207609165s() {
        throw null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.k.size();
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionPagerAdapter, com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageSelected(int i) {
        RecyclerView.ViewHolder viewHolder;
        AdTransitionPhotoDraweeView adTransitionPhotoDraweeViewH2;
        super.onPageSelected(i);
        Reference reference = (Reference) ((LinkedHashMap) this.q).get(Integer.valueOf(i));
        if (reference != null && (viewHolder = (RecyclerView.ViewHolder) reference.get()) != null) {
            View view = viewHolder.itemView;
            if ((view instanceof TransitionLayout) && view != null && (adTransitionPhotoDraweeViewH2 = C207610165t.h2(view)) != null) {
                adTransitionPhotoDraweeViewH2.LJI();
            }
        }
    }

    @Override // com.bytedance.photodraweeview.transition.TransitionPagerAdapter, com.bytedance.photodraweeview.OnPageSelectedListener
    public final void onPageUnselected(int i) {
        RecyclerView.ViewHolder viewHolder;
        AdTransitionPhotoDraweeView adTransitionPhotoDraweeViewH2;
        super.onPageUnselected(i);
        Reference reference = (Reference) ((LinkedHashMap) this.q).get(Integer.valueOf(i));
        if (reference != null && (viewHolder = (RecyclerView.ViewHolder) reference.get()) != null) {
            View view = viewHolder.itemView;
            if ((view instanceof TransitionLayout) && view != null && (adTransitionPhotoDraweeViewH2 = C207610165t.h2(view)) != null) {
                adTransitionPhotoDraweeViewH2.f10315m = false;
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d01c5, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C207610165t(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        ResizeOptions resizeOptions;
        final C207610165t holder = (C207610165t) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.q.put(Integer.valueOf(i), new WeakReference<>(holder));
        final C1492350opS c1492350opS = new C1492350opS(this.k.get(i), this.n, this.l, this.f4247m, this.o);
        Function1<? super Integer, Unit> clickListener = this.p;
        holder.getClass();
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        holder.b.setVisibility(0);
        if (Intrinsics.areEqual(c1492350opS.LJ, Boolean.TRUE)) {
            resizeOptions = new ResizeOptions(UIUtils.getScreenWidth(UGFileUtilsKt.getContext()) / 2, UIUtils.getScreenHeight(UGFileUtilsKt.getContext()) / 2, 10240.0f);
        } else {
            resizeOptions = new ResizeOptions(UIUtils.getScreenWidth(UGFileUtilsKt.getContext()) / 2, UIUtils.getScreenHeight(UGFileUtilsKt.getContext()) / 2);
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(c1492350opS.LIZ));
        imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
        imageRequestBuilderNewBuilderWithSource.setHttpHeader(MapsKt__MapsKt.emptyMap());
        ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
        PhotoDraweeView photoDraweeView = holder.a;
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new BaseControllerListener<ImageInfo>() { // from class: X.0hpG
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                super.onFailure(str, th);
                holder.b.setVisibility(8);
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                ImageInfo imageInfo = (ImageInfo) obj;
                super.onFinalImageSet(str, imageInfo, animatable);
                C207610165t c207610165t = holder;
                Context context = UGFileUtilsKt.getContext();
                String str2 = c1492350opS.LIZIZ;
                int i2 = i;
                c207610165t.getClass();
                if (str2 != null && str2.length() > 0 && imageInfo != null) {
                    int width = imageInfo.getWidth();
                    int height = imageInfo.getHeight();
                    int screenWidth = UIUtils.getScreenWidth(context);
                    int screenHeight = UIUtils.getScreenHeight(context);
                    if (width != 0 && height != 0 && screenWidth != 0 && screenHeight != 0) {
                        int i3 = width * screenHeight;
                        int i4 = screenWidth * height;
                        if (i3 > i4) {
                            screenHeight = i4 / width;
                        } else {
                            screenWidth = i3 / height;
                        }
                        Event event = new Event("gallery_on_item_show_event", System.currentTimeMillis(), null);
                        event.setMapParams(MapsKt__MapsKt.mapOf(TuplesKt.to("index", Integer.valueOf(i2)), TuplesKt.to("uniqueId", str2), TuplesKt.to("pic_width", Integer.valueOf(DuxUnitExtensionKt.LIZ(Integer.valueOf(screenWidth)))), TuplesKt.to("pic_height", Integer.valueOf(DuxUnitExtensionKt.LIZ(Integer.valueOf(screenHeight))))));
                        EventCenter.enqueueEvent(event);
                    }
                }
                holder.b.setVisibility(8);
            }
        });
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
        photoDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        GenericDraweeHierarchy hierarchy = holder.a.getHierarchy();
        Integer num = c1492350opS.LIZJ;
        if (num != null) {
            hierarchy.setFailureImage(num.intValue(), ScalingUtils.ScaleType.CENTER);
        }
        Integer num2 = c1492350opS.LIZLLL;
        if (num2 != null) {
            hierarchy.setPlaceholderImage(num2.intValue(), ScalingUtils.ScaleType.CENTER);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS7S0101000_2(i, clickListener, 72));
    }

    public C207609165s(List itemList, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        this.k = itemList;
        this.l = null;
        this.f4247m = null;
        this.n = str;
        this.o = bool;
        this.p = AFLambdaS365S0000000_12.get$arr$(286);
        this.q = new LinkedHashMap();
    }
}
