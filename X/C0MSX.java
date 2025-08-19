package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.LruCache;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.StoryPicReadSendStatusController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.status.sendstatus.opt.UploadReadSendStatusUI;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.single.AbsSingleServiceCombineLogic;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMExchangeLocationSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMExcMediaShareExp;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangePictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.LongPictureLoadUtil;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0MSX, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MSX extends BasicViewHolder<C0MS4> {
    public final int M4;
    public final String N4;
    public SmartImageView O4;
    public LinearLayout P4;
    public DmtTextView Q4;
    public DmtTextView R4;
    public ExchangePictureContent S4;
    public CircleOptions T4;
    public final AbstractC1714740uc9 U4;
    public final AdapterController<Message> V4;
    public boolean W4;
    public FrameLayout X4;
    public View Y4;
    public DmtTextView Z4;
    public DmtTextView a5;
    public final C582130Mlc b5;
    public ViewOnAttachStateChangeListenerC579670Mhe c5;
    public ViewStub d5;
    public View e5;
    public TextView f5;
    public SimpleDraweeView g5;
    public LinearLayout h5;
    public ImageView i5;
    public DmtTextView j5;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean G3() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean R2(boolean z) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final C1702090uHk O2() {
        return new C0MT1();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean H3() {
        return !C539450Kyy.LIZJ(Z2());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void unbind() {
        super.unbind();
        ViewOnAttachStateChangeListenerC579670Mhe viewOnAttachStateChangeListenerC579670Mhe = this.c5;
        if (viewOnAttachStateChangeListenerC579670Mhe != null) {
            viewOnAttachStateChangeListenerC579670Mhe.LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r3() {
        C0MT1 c0mt1;
        if (j3() == null) {
            C1702090uHk c1702090uHkL3 = l3();
            ViewOnAttachStateChangeListenerC579670Mhe viewOnAttachStateChangeListenerC579670MheLJI = null;
            if ((c1702090uHkL3 instanceof C0MT1) && (c0mt1 = (C0MT1) c1702090uHkL3) != null) {
                View itemView = this.itemView;
                Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                viewOnAttachStateChangeListenerC579670MheLJI = C0MT1.LJI(c0mt1, itemView);
            }
            this.c5 = viewOnAttachStateChangeListenerC579670MheLJI;
            if (viewOnAttachStateChangeListenerC579670MheLJI != null) {
                viewOnAttachStateChangeListenerC579670MheLJI.g = l3();
                return;
            }
            return;
        }
        InterfaceC1702120uHn interfaceC1702120uHnJ3 = j3();
        if (interfaceC1702120uHnJ3 == null) {
            return;
        }
        interfaceC1702120uHnJ3.LIZJ(this, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        float dimensionPixelSize;
        View view;
        GradientDrawable gradientDrawable;
        Drawable background;
        super.s3();
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.LIZIZ = UIUtils.dip2Px(C1740710vI2.LIZJ(), 0.5f);
        builderNewBuilder.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f0600f2);
        if (ABIMExperienceOptPart1.LJFF()) {
            dimensionPixelSize = ABIMExperienceOptPart1.LJIIL();
        } else {
            dimensionPixelSize = C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070641);
        }
        builderNewBuilder.cornersRadius(dimensionPixelSize);
        this.T4 = builderNewBuilder.build();
        FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.d0e);
        Drawable drawableMutate = null;
        if (frameLayout != null) {
            Context context = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            if (ZoomUtils.LJIIIZ(context)) {
                ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                Context context2 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                layoutParams.width = ZoomUtils.LJI(context2, 148);
                ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
                Context context3 = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                layoutParams2.height = ZoomUtils.LJI(context3, 148);
                frameLayout.requestLayout();
            }
        } else {
            frameLayout = null;
        }
        this.X4 = frameLayout;
        this.O4 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tc8);
        this.P4 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._47t_res_0x7f0aca00);
        this.Q4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._470_res_0x7f0aca07);
        this.Z4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.h3g);
        this.a5 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.h3f);
        this.Y4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._47__res_0x7f0aca14);
        this.R4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.vcw);
        this.d5 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.pz2);
        String str = C1720520ulT.LIZ;
        C1720520ulT.LIZJ(this.v);
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            view = contentViewContainer.LIZ;
        } else {
            view = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("图片,");
        sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
        C1435805cv.LIZIZ(view, StringBuilderCache.release(sb));
        DmtTextView dmtTextView = this.Q4;
        if (dmtTextView != null) {
            dmtTextView.setShadowLayer(8.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8f000000"));
        }
        DmtTextView dmtTextView2 = this.R4;
        if (dmtTextView2 != null) {
            dmtTextView2.setShadowLayer(8.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#8f000000"));
        }
        C1703080uJL c1703080uJL = new C1703080uJL();
        if (this.x != null) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            c1703080uJL.LIZJ(itemView);
        }
        if (ABIMExperienceOptPart1.LJFF()) {
            DmtTextView dmtTextView3 = this.R4;
            if (dmtTextView3 != null && (background = dmtTextView3.getBackground()) != null) {
                drawableMutate = background.mutate();
            }
            if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                AhaUtil.Companion.getClass();
                gradientDrawable.setCornerRadius(C1865690yXc.LIZ(4.0f));
                DmtTextView dmtTextView4 = this.R4;
                if (dmtTextView4 != null) {
                    dmtTextView4.setBackground(gradientDrawable);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Object obj = C581660Mkr.LIZ;
        Z2();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void n4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        isWallpaperFinalSet();
        View view = this.Y4;
        if (view != null) {
            C1707880uR5.LIZLLL(view);
        }
        super.n4(msg);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MSX(View itemView) throws Resources.NotFoundException {
        int dimensionPixelSize;
        String str;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (ABIMExperienceOptPart1.LJFF()) {
            dimensionPixelSize = MathKt__MathJVMKt.roundToInt(ABIMExperienceOptPart1.LJIIL());
        } else {
            dimensionPixelSize = C1740710vI2.LIZJ().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070641);
        }
        this.M4 = dimensionPixelSize;
        if (this.g2) {
            str = "IMPictureSend";
        } else {
            str = "IMPictureRecv";
        }
        this.N4 = str;
        this.U4 = (AbstractC1714740uc9) InjectionViewModelKt.LIZJ(this, "message_model");
        RecyclerView recyclerView = (RecyclerView) InjectionViewModelKt.LIZJ(this, "recycler_view");
        this.b5 = (C582130Mlc) InjectionViewModelKt.LIZJ(this, "story_change_view_manager");
        new C1722340uoP(recyclerView, itemView, this.a5);
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.V4 = (AdapterController) InjectionViewModelKt.LIZIZ(context, "DelegateAdapter");
    }

    public static final void p4(C0MSX c0msx) {
        String poiName;
        ImageView imageView = c0msx.i5;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        TextView textView = c0msx.f5;
        if (textView != null) {
            textView.setVisibility(0);
        }
        LinearLayout linearLayout = c0msx.h5;
        if (linearLayout != null) {
            linearLayout.setBackground(ContextCompat.getDrawable(c0msx.itemView.getContext(), R.drawable.__res_0x7f0843e1));
        }
        LinearLayout linearLayout2 = c0msx.h5;
        if (linearLayout2 != null) {
            IMViewExtKt.setTopMargin(linearLayout2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 5.23d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        TextView textView2 = c0msx.f5;
        if (textView2 != null) {
            ExchangePictureContent exchangePictureContent = c0msx.S4;
            if (exchangePictureContent != null) {
                poiName = exchangePictureContent.getPoiName();
            } else {
                poiName = null;
            }
            textView2.setText(poiName);
        }
        DmtTextView dmtTextView = c0msx.j5;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC1702310uI6
    public final InterfaceC2170908Vs C(Message message, C2171008Vt stateContext) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
        return new StoryPicReadSendStatusController(this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.C0MT0
    public final C0MYI LLJ(BasicViewHolder<?> vh, C2171008Vt stateContext) {
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
        return new UploadReadSendStatusUI(vh, stateContext);
    }

    public static final void q4(C0MSX c0msx, int i) {
        ImageView imageView = c0msx.i5;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        TextView textView = c0msx.f5;
        if (textView != null) {
            textView.setVisibility(8);
        }
        LinearLayout linearLayout = c0msx.h5;
        if (linearLayout != null) {
            linearLayout.setBackground(null);
        }
        LinearLayout linearLayout2 = c0msx.h5;
        if (linearLayout2 != null) {
            IMViewExtKt.setTopMargin(linearLayout2, 0);
        }
        DmtTextView dmtTextView = c0msx.j5;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(0);
        }
        DmtTextView dmtTextView2 = c0msx.j5;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(c0msx.itemView.getContext().getString(i));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        final boolean z;
        Intrinsics.checkNotNullParameter(message, "message");
        if (!CommonExtKt.LJJJLL(message)) {
            Object obj = C581660Mkr.LIZ;
            z = true;
        } else {
            z = false;
        }
        final Context context = this.itemView.getContext();
        final boolean z2 = this.u2;
        return new C575070MaE(baseContent, z, this, context, z2) { // from class: X.0MSZ
            public final /* synthetic */ BaseContent LJIIJ;
            public final /* synthetic */ boolean LJIIJJI;
            public final /* synthetic */ C0MSX LJIIL;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILLIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                return this.LJIIJJI;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return this.LJIIJJI;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                if (this.LJIIIZ.isSelf() && this.LJIIJJI) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                StoryPictureContent storyPictureContent;
                if (IMExcMediaShareExp.LIZ() && (this.LJIIIZ.isSelf() || this.LJIIL.W4)) {
                    if (ABIMExchangeLocationSetting.LIZ()) {
                        C0MSX c0msx = this.LJIIL;
                        BaseContent baseContent2 = this.LJIIJ;
                        if (baseContent2 instanceof ExchangePictureContent) {
                            storyPictureContent = (StoryPictureContent) baseContent2;
                        } else {
                            storyPictureContent = null;
                        }
                        c0msx.getClass();
                        if (storyPictureContent == null || !storyPictureContent.isExchangeLocation()) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJJI() {
                StoryPictureContent storyPictureContent;
                if (CommonExtKt.LJIILIIL(this.LJIIIZ) && this.LJIIJJI) {
                    if (ABIMExchangeLocationSetting.LIZ()) {
                        C0MSX c0msx = this.LJIIL;
                        BaseContent baseContent2 = this.LJIIJ;
                        if (baseContent2 instanceof ExchangePictureContent) {
                            storyPictureContent = (StoryPictureContent) baseContent2;
                        } else {
                            storyPictureContent = null;
                        }
                        c0msx.getClass();
                        if (storyPictureContent == null || !storyPictureContent.isExchangeLocation()) {
                            return true;
                        }
                    } else {
                        return true;
                    }
                }
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, this.LJIIIZ, baseContent, z2);
                this.LJIIJ = baseContent;
                this.LJIIJJI = z;
                this.LJIIL = this;
                Intrinsics.checkNotNull(context);
            }
        };
    }

    public final UrlModel o4(Message message, String str) {
        UrlModel url;
        ExchangePictureContent exchangePictureContent = this.S4;
        String strLJIILJJIL = null;
        if (exchangePictureContent != null) {
            url = exchangePictureContent.getUrl(str);
        } else {
            url = null;
        }
        if (C558560Loh.LIZ()) {
            LruCache<String, String> lruCache = C0MGX.LIZ;
            strLJIILJJIL = C0MGX.LIZLLL(this.C1, message, true);
        } else {
            C0MS4 c0ms4 = (C0MS4) this.v2;
            if (c0ms4 != null) {
                strLJIILJJIL = c0ms4.LJIILJJIL(message);
            }
        }
        return C0MGX.LJ(url, strLJIILJJIL);
    }

    public final void r4(UrlModel urlModel, boolean z) {
        C1746200vQt c1746200vQt;
        List<C1746200vQt> listLJIIJJI;
        FrescoLoadParams frescoLoadParams = new FrescoLoadParams(this.O4);
        frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
        frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
        frescoLoadParams.setUrlModel(urlModel);
        frescoLoadParams.setCallerId(this.N4);
        frescoLoadParams.setConfig(Bitmap.Config.RGB_565);
        frescoLoadParams.setPostprocessor(C0MS6.LIZ(Z2(), this.W4));
        frescoLoadParams.LJJIIJ = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060040));
        C2143108La.LIZ(0.0f, this.O4, false);
        int i = this.M4;
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.LIZIZ = UIUtils.dip2Px(C1740710vI2.LIZJ(), 0.5f);
        builderNewBuilder.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f0600f2);
        float f = i;
        builderNewBuilder.LJFF = new C1892540zEv(f, f, f, f);
        CircleOptions circleOptionsBuild = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(circleOptionsBuild, "build(...)");
        frescoLoadParams.LJJ = circleOptionsBuild;
        String str = LongPictureLoadUtil.LIZ;
        if (LongPictureLoadUtil.LJIIIZ(this.C1)) {
            frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.FOCUS_CROP;
        }
        frescoLoadParams.setAutoPlayAnimations(true);
        frescoLoadParams.setFrescoDisplayListener(new BaseControllerListener<ImageInfo>() { // from class: X.0MSb
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str2, Object obj, Animatable animatable) {
                ExchangePictureContent exchangePictureContent;
                View view;
                if (ABIMExchangeLocationSetting.LIZ() && (exchangePictureContent = this.LIZ.S4) != null && exchangePictureContent.isExchangeLocation() && (view = this.LIZ.e5) != null) {
                    view.setVisibility(0);
                }
            }
        });
        C577040MdP c577040MdP = (C577040MdP) this.v2;
        if (c577040MdP != null && (listLJIIJJI = c577040MdP.LJIIJJI()) != null) {
            c1746200vQt = (C1746200vQt) CollectionsKt___CollectionsKt.firstOrNull((List) listLJIIJJI);
        } else {
            c1746200vQt = null;
        }
        if (z && c1746200vQt != null) {
            ImFrescoHelper.LJIIIZ(c1746200vQt, this.O4, frescoLoadParams, null, null, false);
        } else {
            ImFrescoHelper.loadFresco(frescoLoadParams);
        }
    }

    @Override // X.AbstractC577610MeK
    public final void i2(InterfaceC1702790uIs item, int i, List payloads) {
        AbsSingleServiceCombineLogic absSingleServiceCombineLogic;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.i2(item, i, payloads);
        Context context = this.itemView.getContext();
        if (context != null && (absSingleServiceCombineLogic = (AbsSingleServiceCombineLogic) RipsDslKt.getRipsService(context, AbsSingleServiceCombineLogic.class, RipsScene.ChatRoom)) != null) {
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Boolean boolShowReportWarningIfShould = absSingleServiceCombineLogic.showReportWarningIfShould(context2, Z2(), null);
            if (boolShowReportWarningIfShould != null && boolShowReportWarningIfShould.booleanValue() && !CommonExtKt.LJJJLL(Z2())) {
                Q3();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0376  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r12, int r13, java.util.List r14) {
        /*
            Method dump skipped, instructions count: 968
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0MSX.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }
}
