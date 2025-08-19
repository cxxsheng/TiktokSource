package X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.GalleryMediaModel;
import com.bytedance.android.ec.model.GalleryModel;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionViewHolder;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dbq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C346750Dbq extends C0DS0 {
    public final boolean e;
    public InterfaceC346790Dbu i;
    public final boolean f = C0DS6.LIZ();
    public final SparseArray<TransitionViewHolder> g = new SparseArray<>();
    public int h = -1;
    public int j = -1;

    @Override // X.C0DS0, com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter
    public final void onDestroy() {
        InterfaceC346760Dbr interfaceC346760Dbr;
        super.onDestroy();
        ECLogService.INSTANCE.tag("NewCommentGalleryAdapter").i("onDestroy");
        int size = this.g.size();
        for (int i = 0; i < size; i++) {
            TransitionListener transitionListenerValueAt = this.g.valueAt(i);
            if ((transitionListenerValueAt instanceof InterfaceC346760Dbr) && (interfaceC346760Dbr = (InterfaceC346760Dbr) transitionListenerValueAt) != null) {
                interfaceC346760Dbr.LJJJ();
            }
        }
    }

    public C346750Dbq(boolean z) {
        this.e = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0DS0
    public final void LLLLLIL(TransitionViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LLLLLIL(holder);
        if (holder instanceof InterfaceC346760Dbr) {
            ((InterfaceC346760Dbr) holder).onViewSelected();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0DS0
    public final void LLLLLILLIL(TransitionViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LLLLLILLIL(holder);
        if (holder instanceof InterfaceC346760Dbr) {
            ((InterfaceC346760Dbr) holder).R();
        }
    }

    public final void onPageSelected(int i) {
        InterfaceC346820Dbx interfaceC346820Dbx;
        this.j = i;
        TransitionListener transitionListener = (TransitionViewHolder) this.g.get(i);
        if (transitionListener == null) {
            this.h = i;
        } else if ((transitionListener instanceof InterfaceC346820Dbx) && (interfaceC346820Dbx = (InterfaceC346820Dbx) transitionListener) != null) {
            interfaceC346820Dbx.onPageSelected(i);
        }
    }

    @Override // X.C0DS0, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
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
                i2 = 7;
                if (numValueOf.intValue() != 7) {
                    if (numValueOf.intValue() != 8) {
                        return 1;
                    }
                    return 8;
                }
            }
        }
        return i2;
    }

    @Override // X.C0DS0, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder(i, (TransitionViewHolder) viewHolder);
    }

    @Override // X.C0DS0, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return onCreateViewHolder(i, viewGroup);
    }

    @Override // X.C0DS0
    /* renamed from: LLLLL */
    public final TransitionViewHolder onCreateViewHolder(int i, ViewGroup parent) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 7) {
            if (i != 8) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0cf7, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C20577615Xf(parent, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.e);
            }
            if (!this.f) {
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                return new C15VC(PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0cf8, parent, false));
            }
            if (this.e) {
                i2 = R.layout.__res_0x7f0d0cfa;
            } else {
                i2 = R.layout.__res_0x7f0d0cf9;
            }
            Context context2 = parent.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            return new C15VB(PluginResourcesKt.inflate(context2, i2, parent, false), true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0cf7, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new C20577615Xf(parent, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0DS0
    /* renamed from: LLLLJI */
    public final void onBindViewHolder(int i, final TransitionViewHolder holder) {
        GalleryModel galleryModel;
        C15UE c15ue;
        InterfaceC346820Dbx interfaceC346820Dbx;
        ScalingUtils.ScaleType scaleType;
        C15UE c15ue2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<? extends GalleryModel> list = this.b;
        if (list != null && (galleryModel = list.get(i)) != null) {
            if (holder instanceof C20577615Xf) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                GalleryMediaModel galleryMediaModel = (GalleryMediaModel) galleryModel;
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(galleryMediaModel.getUrl());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new ControllerListener<ImageInfo>() { // from class: X.0Dbz
                    @Override // com.facebook.drawee.controller.ControllerListener
                    public final void onFailure(String str, Throwable th) {
                    }

                    @Override // com.facebook.drawee.controller.ControllerListener
                    public final void onIntermediateImageFailed(String str, Throwable th) {
                    }

                    @Override // com.facebook.drawee.controller.ControllerListener
                    public final void onRelease(String str) {
                    }

                    @Override // com.facebook.drawee.controller.ControllerListener
                    public final void onSubmit(String str, Object obj) {
                    }

                    @Override // com.facebook.drawee.controller.ControllerListener
                    public final /* bridge */ /* synthetic */ void onIntermediateImageSet(String str, ImageInfo imageInfo) {
                    }

                    @Override // com.facebook.drawee.controller.ControllerListener
                    public final void onFinalImageSet(String str, ImageInfo imageInfo, Animatable animatable) {
                        ImageInfo imageInfo2 = imageInfo;
                        if (imageInfo2 != null) {
                            ((C20577615Xf) holder).h2(imageInfo2.getWidth(), imageInfo2.getHeight());
                        }
                    }
                });
                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
                C20577615Xf c20577615Xf = (C20577615Xf) holder;
                GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(c20577615Xf.a.getResources());
                if (this.e) {
                    scaleType = ScalingUtils.ScaleType.FIT_CENTER;
                } else {
                    scaleType = ScalingUtils.ScaleType.CENTER_CROP;
                }
                genericDraweeHierarchyBuilder.setActualImageScaleType(scaleType);
                c20577615Xf.a.setHierarchy(genericDraweeHierarchyBuilder.build());
                c20577615Xf.c = galleryMediaModel.getUrl();
                c20577615Xf.a.setController(abstractDraweeControllerBuild);
                if (galleryMediaModel.getPlaceHolderDrawable() != null) {
                    c20577615Xf.a.getHierarchy().setImage(galleryMediaModel.getPlaceHolderDrawable(), 1.0f, true);
                    c20577615Xf.a.requestLayout();
                }
                if ((galleryModel instanceof C15UE) && (c15ue2 = (C15UE) galleryModel) != null) {
                    c20577615Xf.getClass();
                    c20577615Xf.k = c15ue2;
                }
            } else if (holder instanceof C0DS1) {
                ((C0DS1) holder).h2((GalleryMediaModel) galleryModel);
            } else if (holder instanceof C15VD) {
                ((C15VD) holder).d2((C15U7) galleryModel);
            } else if (holder instanceof InterfaceC346760Dbr) {
                if ((galleryModel instanceof C15UE) && (c15ue = (C15UE) galleryModel) != null) {
                    ((InterfaceC346760Dbr) holder).LLJZIJLIL(c15ue);
                }
                ((InterfaceC346760Dbr) holder).b0(new InterfaceC346790Dbu() { // from class: X.0Dbt
                    @Override // X.InterfaceC346790Dbu
                    public final void startTrackingTouch() {
                        InterfaceC346790Dbu interfaceC346790Dbu = this.LIZ.i;
                        if (interfaceC346790Dbu != null) {
                            interfaceC346790Dbu.startTrackingTouch();
                        }
                    }

                    @Override // X.InterfaceC346790Dbu
                    public final void stopTrackingTouch() {
                        InterfaceC346790Dbu interfaceC346790Dbu = this.LIZ.i;
                        if (interfaceC346790Dbu != null) {
                            interfaceC346790Dbu.stopTrackingTouch();
                        }
                    }
                });
            }
            this.g.put(i, holder);
            if (this.h == i) {
                if ((holder instanceof InterfaceC346820Dbx) && (interfaceC346820Dbx = (InterfaceC346820Dbx) holder) != null) {
                    interfaceC346820Dbx.onPageSelected(i);
                }
                this.h = -1;
            }
        }
    }
}
