package X;

import Y.AConsumerS95S0100000_7;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.AccessibilityUtil;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.ec.model.GalleryModel;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.android.shopping.utils.CommentPagePreFetchPic;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPhotoDraweeView;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS61S0201000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DS0, reason: invalid class name */
/* loaded from: classes53.dex */
public class C0DS0 extends TransitionPagerAdapter<TransitionViewHolder> {
    public List<? extends GalleryModel> b;
    public int a = -1;
    public final LinkedList<C0DS1> c = new LinkedList<>();
    public final LinkedList<C15VD> d = new LinkedList<>();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<? extends GalleryModel> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter
    public void onDestroy() {
        super.onDestroy();
        Iterator<C0DS1> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().b.LJIIL();
        }
        Iterator<C15VD> it2 = this.d.iterator();
        while (it2.hasNext()) {
            it2.next().LJJJ();
        }
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onViewAttachedToWindow(RecyclerView.ViewHolder viewHolder) {
        onViewAttachedToWindow((C0DS0) viewHolder);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onViewDetachedFromWindow(RecyclerView.ViewHolder viewHolder) {
        onViewDetachedFromWindow((C0DS0) viewHolder);
    }

    public void LLLLLILLIL(TransitionViewHolder holder) {
        ECVideoPlayer eCVideoPlayer;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ECALogService eCALogService = ECALogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageUnSelected ");
        sb.append(holder.getLayoutPosition());
        eCALogService.logDebug("NewGalleryAdapter", StringBuilderCache.release(sb));
        if (holder instanceof C0DS1) {
            ((C0DS1) holder).b.LJIIJ();
        }
        if ((holder instanceof C15VD) && (eCVideoPlayer = ((C15VD) holder).c) != null) {
            eCVideoPlayer.LJIIJ();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        Integer numValueOf;
        GalleryModel galleryModel;
        List<? extends GalleryModel> list = this.b;
        if (list != null && (galleryModel = list.get(i)) != null) {
            numValueOf = Integer.valueOf(galleryModel.getType());
        } else {
            numValueOf = null;
        }
        if (numValueOf == null || numValueOf.intValue() == 1) {
            return 1;
        }
        int i2 = 2;
        if (numValueOf.intValue() != 2) {
            i2 = 3;
            if (numValueOf.intValue() != 3) {
                if (numValueOf.intValue() == 4) {
                    return 5;
                }
                if (numValueOf.intValue() != 6) {
                    return 1;
                }
                return 6;
            }
        }
        return i2;
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter
    public final void onViewAttachedToWindow(TransitionViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow((C0DS0) holder);
        ECALogService eCALogService = ECALogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewAttachedToWindow ");
        sb.append(holder.getLayoutPosition());
        eCALogService.logDebug("NewGalleryAdapter", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter
    public final void onViewDetachedFromWindow(TransitionViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow((C0DS0) holder);
        ECALogService eCALogService = ECALogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewDetachedFromWindow ");
        sb.append(holder.getLayoutPosition());
        eCALogService.logDebug("NewGalleryAdapter", StringBuilderCache.release(sb));
    }

    public final int LLLLIL(int i) {
        Integer numValueOf;
        GalleryModel galleryModel;
        List<? extends GalleryModel> list = this.b;
        if (list != null && (galleryModel = list.get(i)) != null) {
            numValueOf = Integer.valueOf(galleryModel.getType());
        } else {
            numValueOf = null;
        }
        List<? extends GalleryModel> list2 = this.b;
        if (list2 != null) {
            int i2 = 0;
            for (Object obj : list2) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                int type = ((GalleryModel) obj).getType();
                if (numValueOf != null && type == numValueOf.intValue()) {
                    return (i - i2) + 1;
                }
                i2 = i3;
            }
        }
        return i + 1;
    }

    public void LLLLLIL(TransitionViewHolder holder) {
        ECVideoPlayer eCVideoPlayer;
        String url;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ECALogService eCALogService = ECALogService.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected ");
        sb.append(holder.getLayoutPosition());
        eCALogService.logDebug("NewGalleryAdapter", StringBuilderCache.release(sb));
        if (holder instanceof C0DS1) {
            C0DS1 c0ds1 = (C0DS1) holder;
            GalleryMediaModel galleryMediaModel = c0ds1.c;
            if (galleryMediaModel != null && (url = galleryMediaModel.getUrl()) != null) {
                c0ds1.b.LJIIZILJ(url);
            }
            c0ds1.b.LJIIJJI();
        }
        if ((holder instanceof C15VD) && (eCVideoPlayer = ((C15VD) holder).c) != null) {
            eCVideoPlayer.LJIIJJI();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLL, reason: merged with bridge method [inline-methods] */
    public TransitionViewHolder onCreateViewHolder(int i, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0d41, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new C0DSC(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0d3e, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                C15VD c15vd = new C15VD(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                this.d.add(c15vd);
                return c15vd;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0d44, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
            C0DS1 c0ds1 = new C0DS1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            this.c.add(c0ds1);
            return c0ds1;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0d41, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflate(...)");
        return new C0DSC(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLJI, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(int i, TransitionViewHolder holder) {
        GalleryModel galleryModel;
        AbstractDraweeController abstractDraweeControllerBuild;
        String strLIZLLL;
        GalleryMediaModel galleryMediaModel;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<? extends GalleryModel> list = this.b;
        if (list != null && (galleryModel = list.get(i)) != null) {
            if (holder instanceof C0DSC) {
                if (CommentPagePreFetchPic.LIZ() && CommentPagePreFetchPic.LIZJ) {
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                    String thumbnail = null;
                    if ((galleryModel instanceof GalleryMediaModel) && (galleryMediaModel = (GalleryMediaModel) galleryModel) != null) {
                        thumbnail = galleryMediaModel.getThumbnail();
                    }
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setLowResImageRequest(ImageRequest.fromUri(thumbnail));
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
                    pipelineDraweeControllerBuilder.setUri(((GalleryMediaModel) galleryModel).getUrl());
                    pipelineDraweeControllerBuilder.setOldController(((C0DSC) holder).a.getController());
                    abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
                    Intrinsics.checkNotNull(abstractDraweeControllerBuild);
                } else {
                    PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder2 = Fresco.newDraweeControllerBuilder();
                    pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.setUri(((GalleryMediaModel) galleryModel).getUrl());
                    abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder2.build();
                    Intrinsics.checkNotNull(abstractDraweeControllerBuild);
                }
                C0DSC c0dsc = (C0DSC) holder;
                GalleryMediaModel galleryMediaModel2 = (GalleryMediaModel) galleryModel;
                c0dsc.c = galleryMediaModel2.getUrl();
                if (holder instanceof C333600Cvj) {
                    ((C333600Cvj) holder).i2(galleryMediaModel2.getFindSameGoodsSchema());
                }
                c0dsc.a.setController(abstractDraweeControllerBuild);
                if (galleryMediaModel2.getPlaceHolderDrawable() != null) {
                    c0dsc.a.getHierarchy().setImage(galleryMediaModel2.getPlaceHolderDrawable(), 1.0f, true);
                    c0dsc.a.requestLayout();
                }
                if (AccessibilityUtil.INSTANCE.isAccessibilityEnabled()) {
                    c0dsc.a.setImportantForAccessibility(1);
                    TransitionPhotoDraweeView transitionPhotoDraweeView = c0dsc.a;
                    int i2 = this.a;
                    if (i2 != 1) {
                        if (i2 != 2) {
                            strLIZLLL = "";
                        } else {
                            strLIZLLL = C333640Cvn.LIZLLL(R.string.__res_0x7f118280, Integer.valueOf(LLLLIL(i)));
                        }
                    } else {
                        strLIZLLL = C333640Cvn.LIZLLL(R.string.__res_0x7f118284, Integer.valueOf(LLLLIL(i)));
                    }
                    transitionPhotoDraweeView.setContentDescription(strLIZLLL);
                    if (galleryMediaModel2.getType() == 1) {
                        C0D3L c0d3l = C0D3L.LIZ;
                        ArrayList arrayList = new ArrayList();
                        String url = galleryMediaModel2.getUrl();
                        if (url != null) {
                            arrayList.add(url);
                        }
                        c0d3l.getClass();
                        C0D3L.LIZ(arrayList).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS61S0201000_7(holder, this, i, 3), 69), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(holder, 383), 69));
                        return;
                    }
                    c0dsc.a.setContentDescription(galleryMediaModel2.getContentDescription());
                    return;
                }
                return;
            }
            if (holder instanceof C0DS1) {
                ((C0DS1) holder).h2((GalleryMediaModel) galleryModel);
            } else {
                if (!(holder instanceof C15VD)) {
                    return;
                }
                ((C15VD) holder).d2((C15U7) galleryModel);
            }
        }
    }
}
