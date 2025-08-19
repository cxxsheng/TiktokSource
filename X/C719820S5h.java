package X;

import Y.AObjectS155S0100000_17;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageStickerItemModel;
import com.ss.android.ugc.aweme.location.model.AVLocationBundle;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.helper.SaveLocalExtendedKt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.gamora.editor.image.ImageEditItemScene;
import com.ss.android.ugc.gamora.editor.image.task.ImagePreviewCoverTask;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarLocalPosition;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.text.v2.ui.TextStickerViewV2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0S5h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719820S5h extends AbsToolbarItemConfiguration {
    public static final /* synthetic */ KProperty<Object>[] y;

    /* renamed from: m, reason: collision with root package name */
    public final ObjectContainer f2142m;
    public final AbstractC2274651Dts n;
    public final C680150QfK o;
    public final C680150QfK p;
    public final C680160QfL q;
    public final C680160QfL r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final OptimizeEditToolbarLocalPosition f2143t;
    public final AObjectS155S0100000_17 u;
    public final AObjectS155S0100000_17 v;
    public final AObjectS155S0100000_17 w;
    public final AObjectS155S0100000_17 x;

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJIILL() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final String LJJIJL() {
        return "lottie/save_local_success_lottie_animation.json";
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final C0RDW LJJIJIL() {
        return this.f2143t;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.f2142m;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIIZI() {
        return LJJJJIZL();
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJJ() {
        return LJJJJIZL();
    }

    public final InterfaceC716300RwX LJJJJ() {
        return (InterfaceC716300RwX) this.p.getValue(this, y[1]);
    }

    public final VideoPublishEditModel LJJJJI() {
        return (VideoPublishEditModel) this.o.getValue(this, y[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJFF() {
        Pair pair = (Pair) LJJJJ().r4().getValue();
        if (pair != null && ((Boolean) pair.getFirst()).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final Float LJJIIJZLJL() {
        OptimizeEditToolbarLocalPosition type = this.f2143t;
        VideoPublishEditModel model = LJJJJI();
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(model, "model");
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.SAVE_LOCAL;
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJ() {
        Pair pair = (Pair) LJJJJ().Be().getValue();
        if (pair == null) {
            pair = new Pair(Boolean.FALSE, 1);
        }
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        if (zBooleanValue) {
            if (iIntValue == 1 || iIntValue == 8 || iIntValue == 6) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final boolean LJJIJLIJ() {
        Pair pair = (Pair) LJJJJ().Xf().getValue();
        if (pair == null) {
            pair = new Pair(Boolean.FALSE, 1);
        }
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        if (zBooleanValue && iIntValue == 1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int LJJJJIZL() {
        Object first;
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = this.f2143t;
        if (optimizeEditToolbarLocalPosition != OptimizeEditToolbarLocalPosition.SAVE_DRAFT) {
            if (optimizeEditToolbarLocalPosition == OptimizeEditToolbarLocalPosition.SAVE_LOCAL) {
                Pair pair = (Pair) LJJJJ().cJ0().getValue();
                if (pair != null) {
                    first = pair.getFirst();
                } else {
                    first = null;
                }
                if (Intrinsics.areEqual(first, Boolean.TRUE)) {
                    return R.string.__res_0x7f117760;
                }
                return R.string.__res_0x7f112a37;
            }
            if (optimizeEditToolbarLocalPosition == OptimizeEditToolbarLocalPosition.PUBLISH_PRIVATE) {
                return R.string.__res_0x7f112a34;
            }
            return R.string.__res_0x7f112a35;
        }
        return R.string.__res_0x7f112a35;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C719820S5h.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C719820S5h.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/gamora/editor/preview/AwemeEditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C719820S5h.class, "imageSceneAdapter", "getImageSceneAdapter()Lcom/ss/android/ugc/gamora/editor/image/adapter/ImageScenePagerAdapter;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C719820S5h.class, "editShareApi", "getEditShareApi()Lcom/ss/android/ugc/gamora/editor/share/EditShareApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        y = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIIL() {
        MutableLiveData mutableLiveDataCJ0;
        MutableLiveData mutableLiveDataBe;
        MutableLiveData mutableLiveDataR4;
        MutableLiveData mutableLiveDataXf;
        MutableLiveData mutableLiveDataBd1 = LJIIJ().bd1(this.f2143t);
        if (mutableLiveDataBd1 != null) {
            mutableLiveDataBd1.observe(this.n, this.u);
        }
        MutableLiveData mutableLiveDataBf1 = LJIIJ().Bf1(this.f2143t);
        if (mutableLiveDataBf1 != null) {
            mutableLiveDataBf1.observe(this.n, this.x);
        }
        InterfaceC716300RwX interfaceC716300RwXLJJJJ = LJJJJ();
        if (interfaceC716300RwXLJJJJ != null && (mutableLiveDataXf = interfaceC716300RwXLJJJJ.Xf()) != null) {
            mutableLiveDataXf.observe(this.n, this.v);
        }
        InterfaceC716300RwX interfaceC716300RwXLJJJJ2 = LJJJJ();
        if (interfaceC716300RwXLJJJJ2 != null && (mutableLiveDataR4 = interfaceC716300RwXLJJJJ2.r4()) != null) {
            mutableLiveDataR4.observe(this.n, this.v);
        }
        InterfaceC716300RwX interfaceC716300RwXLJJJJ3 = LJJJJ();
        if (interfaceC716300RwXLJJJJ3 != null && (mutableLiveDataBe = interfaceC716300RwXLJJJJ3.Be()) != null) {
            mutableLiveDataBe.observe(this.n, this.v);
        }
        InterfaceC716300RwX interfaceC716300RwXLJJJJ4 = LJJJJ();
        if (interfaceC716300RwXLJJJJ4 != null && (mutableLiveDataCJ0 = interfaceC716300RwXLJJJJ4.cJ0()) != null) {
            mutableLiveDataCJ0.observe(this.n, this.w);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final int LJJIJIIJI() {
        Pair pair = (Pair) LJJJJ().Xf().getValue();
        if (pair == null) {
            pair = new Pair(Boolean.FALSE, 1);
        }
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        if (zBooleanValue && iIntValue == 1) {
            return R.drawable.__res_0x7f08303d;
        }
        Pair pair2 = (Pair) LJJJJ().r4().getValue();
        if (pair2 == null) {
            pair2 = new Pair(Boolean.FALSE, 1);
        }
        boolean zBooleanValue2 = ((Boolean) pair2.getFirst()).booleanValue();
        int iIntValue2 = ((Number) pair2.getSecond()).intValue();
        if (zBooleanValue2 && iIntValue2 == 1) {
            return R.drawable.__res_0x7f083323;
        }
        return R.drawable.__res_0x7f083322;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJJI() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.LJJJJI()
            boolean r0 = X.C751820TUj.LIZJ(r0)
            r3 = 0
            if (r0 == 0) goto L51
            boolean r0 = com.ss.android.ugc.aweme.property.EditToolBarDisableQuickSaveInNonImScene.LIZ()
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r0 = r4.LJJJJI()
            boolean r0 = com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt.LJJIL(r0)
            if (r0 != 0) goto L32
            com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r1 = r4.LJJJJI()
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel r0 = r1.getEditReportModel()
            java.lang.String r0 = r0.getShootWay()
            boolean r0 = X.C701330RWe.LJJIJIL(r0)
            if (r0 == 0) goto L51
        L32:
            boolean r0 = r4.s
            if (r0 == 0) goto L51
            boolean r0 = com.ss.android.ugc.aweme.property.EditToolbarSupportShareMsg.LIZ()
            if (r0 == 0) goto L52
            X.0QfL r2 = r4.r
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C719820S5h.y
            r0 = 3
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r4, r0)
            X.0Rwr r0 = (X.InterfaceC716500Rwr) r0
            if (r0 == 0) goto L52
            boolean r0 = r0.eK0()
            if (r0 != 0) goto L52
        L51:
            return r3
        L52:
            r3 = 1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C719820S5h.LJJJI():boolean");
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIJJLI(View view) {
        MutableLiveData mutableLiveDataXf;
        if (view != null) {
            view.clearAnimation();
            view.startAnimation(SaveLocalExtendedKt.LIZ());
            InterfaceC716300RwX interfaceC716300RwXLJJJJ = LJJJJ();
            if (interfaceC716300RwXLJJJJ != null && (mutableLiveDataXf = interfaceC716300RwXLJJJJ.Xf()) != null) {
                mutableLiveDataXf.observe(this.n, new C0GZS(new ALambdaS885S0100000_1(view, 336)));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void onClick(View view) {
        AVLocationBundle aVLocationBundleLIZIZ;
        boolean zIsLogin;
        Pair pair;
        InterfaceC497690JWy accountService;
        FragmentActivity fragmentActivityLJI;
        Map<Integer, AbstractC2274651Dts> map;
        super.onClick(view);
        Integer num = (Integer) this.b.getValue();
        if (num != null && num.intValue() == 0) {
            return;
        }
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = this.f2143t;
        int i = 2;
        AttributeSet attributeSet = null;
        if (optimizeEditToolbarLocalPosition == OptimizeEditToolbarLocalPosition.SAVE_DRAFT) {
            if (LJJJJI().isImageEditMode()) {
                LJJJJI().setQuickSaveDraft();
                VideoEditPageMobHelper.LJJZZI(LJJJJI(), DraftSaveFrom.IMAGE_EDIT_CLICK_SAVE);
                ALambdaS840S0100000_9 aLambdaS840S0100000_9 = new ALambdaS840S0100000_9(this, 509);
                C719830S5i c719830S5i = (C719830S5i) this.q.getValue(this, y[2]);
                if (c719830S5i != null && (map = c719830S5i.g) != null) {
                    Iterator it = ((LinkedHashMap) map).entrySet().iterator();
                    while (it.hasNext()) {
                        AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) ((Map.Entry) it.next()).getValue();
                        if (abstractC2274651Dts instanceof ImageEditItemScene) {
                            ((ImageEditItemScene) abstractC2274651Dts).LLLLLLLLLL();
                        }
                    }
                }
                int i2 = 0;
                for (Object obj : LJJJJI().getImageAlbumData().getImageAlbumItems()) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ImageEditBean imageEditBean = (ImageEditBean) obj;
                    Iterator<ImageStickerItemModel> it2 = imageEditBean.getStickerInfo().getStickers().iterator();
                    int i4 = 0;
                    while (it2.hasNext()) {
                        ImageStickerItemModel next = it2.next();
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        ImageStickerItemModel imageStickerItemModel = next;
                        if (imageStickerItemModel.getType() == i && (fragmentActivityLJI = LJI()) != null) {
                            TextStickerViewV2 textStickerViewV2 = new TextStickerViewV2(fragmentActivityLJI, new C0SFP(new C733290Siq(imageStickerItemModel.getOffsetX(), imageStickerItemModel.getOffsetY(), 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false, null, null, false, 0L, false, false, false, false, 0, -4, 2047), C734120SkB.LJI(imageStickerItemModel)), new C734710Sl8(new StickerContainer(fragmentActivityLJI, attributeSet, 6, 0)));
                            String strLIZ = C727590SZe.LIZ(i4, C2268221DjV.LIZ().LJJIJL().LIZIZ(LJJJJI().getEditContextModel().getCreationId(), DraftResourceType.STICKER));
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(C727590SZe.LIZIZ(textStickerViewV2, this.n.getView().getWidth(), this.n.getView().getHeight(), this.n.getView().getWidth(), this.n.getView().getHeight()), 0, (int) ((this.n.getView().getHeight() - imageEditBean.getHeight()) * 0.5f), imageEditBean.getWidth(), imageEditBean.getHeight());
                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                            C727590SZe.LIZJ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, strLIZ);
                            imageStickerItemModel.setFilePath(strLIZ);
                        }
                        i4 = i5;
                        i = 2;
                    }
                    if (i2 == LJJJJI().getCoverPublishModel().getImageCurrentIndex() && LJI() != null) {
                        new ImagePreviewCoverTask(LJJJJI(), imageEditBean, i2).run();
                    }
                    i2 = i3;
                }
                aLambdaS840S0100000_9.invoke();
                return;
            }
            LJJJJI().setQuickSaveDraft();
            LJJJJ().fv(null);
            return;
        }
        if (optimizeEditToolbarLocalPosition == OptimizeEditToolbarLocalPosition.SAVE_LOCAL) {
            InterfaceC765020Tsv interfaceC765020TsvLIZ = C2268221DjV.LIZ();
            if (interfaceC765020TsvLIZ != null && (accountService = interfaceC765020TsvLIZ.getAccountService()) != null) {
                zIsLogin = accountService.isLogin();
            } else {
                zIsLogin = false;
            }
            C420420GTt c420420GTt = new C420420GTt(zIsLogin);
            if (!zIsLogin) {
                CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ(c420420GTt, new C430240GnD(LJI(), "video_edit_page", (String) null, 12)), new ALambdaS848S0100000_17(this, 1056));
                return;
            }
            Pair pair2 = (Pair) LJJJJ().Xf().getValue();
            if ((pair2 != null && ((Boolean) pair2.getFirst()).booleanValue()) || ((pair = (Pair) LJJJJ().cJ0().getValue()) != null && ((Boolean) pair.getFirst()).booleanValue())) {
                Pair pair3 = (Pair) LJJJJ().cJ0().getValue();
                if (pair3 != null && ((Boolean) pair3.getFirst()).booleanValue()) {
                    return;
                }
                CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), "保存中");
                return;
            }
            LJJJJI().setQuickSaveLocal();
            if (LJJJJI().isImageEditMode()) {
                LJJJJ().HQ(null);
                return;
            } else {
                LJJJJ().vT0(null);
                return;
            }
        }
        if (optimizeEditToolbarLocalPosition == OptimizeEditToolbarLocalPosition.PUBLISH_PRIVATE) {
            FragmentActivity fragmentActivityLJI2 = LJI();
            if (fragmentActivityLJI2 != null && (aVLocationBundleLIZIZ = C1GAI.LIZIZ(2, fragmentActivityLJI2)) != null) {
                LJJJJI().latitude = String.valueOf(aVLocationBundleLIZIZ.getLatitude());
                LJJJJI().longitude = String.valueOf(aVLocationBundleLIZIZ.getLongitude());
            }
            LJJJJI().setQuickSavePrivate();
            LJJJJ().c11();
        }
    }

    public C719820S5h(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.f2142m = diContainer;
        this.n = parentScene;
        this.o = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.p = C680170QfM.LIZ(diContainer, InterfaceC716300RwX.class);
        this.q = C680170QfM.LIZIZ(diContainer, C719830S5i.class);
        this.r = C680170QfM.LIZIZ(diContainer, InterfaceC716500Rwr.class);
        this.s = true;
        this.f2143t = OptimizeEditToolbarLocalPosition.SAVE_LOCAL;
        this.u = new AObjectS155S0100000_17(this, 134);
        this.v = new AObjectS155S0100000_17(this, 135);
        this.w = new AObjectS155S0100000_17(this, 136);
        this.x = new AObjectS155S0100000_17(this, 137);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJIL(final LottieAnimationView lottieAnimationView, final SmartImageView smartImageView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.setAnimation("lottie/save_local_success_lottie_animation.json");
        }
        if (lottieAnimationView != null) {
            lottieAnimationView.setClickable(false);
        }
        Pair pair = (Pair) LJJJJ().r4().getValue();
        if (pair == null) {
            pair = new Pair(Boolean.FALSE, 1);
        }
        boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        if (zBooleanValue) {
            if (iIntValue == 1 || iIntValue == 8 || iIntValue == 6) {
                if (lottieAnimationView != null) {
                    lottieAnimationView.setVisibility(0);
                }
                if (smartImageView != null) {
                    smartImageView.setVisibility(8);
                }
                if (lottieAnimationView != null) {
                    lottieAnimationView.playAnimation();
                    lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.0S3n
                        public DelegateAnimatorListener _d_p;

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            C719820S5h c719820S5h = this.a;
                            LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                            View view = smartImageView;
                            Pair pair2 = (Pair) c719820S5h.LJJJJ().Be().getValue();
                            if (pair2 == null) {
                                pair2 = new Pair(Boolean.FALSE, 1);
                            }
                            boolean zBooleanValue2 = ((Boolean) pair2.getFirst()).booleanValue();
                            int iIntValue2 = ((Number) pair2.getSecond()).intValue();
                            if (zBooleanValue2) {
                                c719820S5h.LJJJJ().kd0(iIntValue2, false);
                            }
                            if (lottieAnimationView2 != null) {
                                lottieAnimationView2.setVisibility(8);
                            }
                            if (view != null) {
                                view.setVisibility(0);
                            }
                            lottieAnimationView.removeAnimatorListener(this);
                        }
                    });
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration
    public final void LJJJIL(SmartImageView smartImageView, View view, View view2, View view3) {
        OptimizeEditToolbarLocalPosition type = this.f2143t;
        VideoPublishEditModel model = LJJJJI();
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(model, "model");
        OptimizeEditToolbarLocalPosition optimizeEditToolbarLocalPosition = OptimizeEditToolbarLocalPosition.SAVE_LOCAL;
    }
}
