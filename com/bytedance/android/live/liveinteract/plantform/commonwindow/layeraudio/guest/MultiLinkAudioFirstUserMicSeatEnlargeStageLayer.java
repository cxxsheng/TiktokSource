package com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.guest;

import X.C0C3E;
import X.C0C8O;
import X.C0C8P;
import X.C0CHZ;
import X.C0CI6;
import X.C0CID;
import X.C0Q1Q;
import X.C292570BSa;
import X.C309430Bxq;
import X.C664340Puv;
import X.C664550PvG;
import X.C664690PvU;
import X.C667060PzJ;
import X.InterfaceC1162204Zt;
import X.InterfaceC664060PuT;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageLoadListenerAdapter;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.interact.utils.AvatarType;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.layer.base.MicSeatScene;
import com.bytedance.android.live.liveinteract.interactivesong.impl.InteractiveSongContext;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.guest.MultiLinkAudioFirstUserMicSeatEnlargeStageLayer;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.ui.BaseLiveBackground;
import com.bytedance.android.live.ui.FrescoCustomCacheUtilKt;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.event.ConfigurationChangedEvent;
import com.bytedance.android.livesdk.link.model.bridge.Linkmic2DAvatar;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class MultiLinkAudioFirstUserMicSeatEnlargeStageLayer extends C664690PvU {
    public ConstraintLayout A;
    public FrameLayout B;
    public View C;
    public Drawable D;
    public final CompositeDisposable E;
    public boolean F;
    public final LinkWindowLayoutConfig y;
    public int z;

    @Override // X.C664690PvU, X.AbstractC663290PtE
    public final int LJIILIIL() {
        return R.layout.__res_0x7f0d3de1;
    }

    @Override // X.C664690PvU, X.AbstractC663290PtE
    public final String LJIILL() {
        return "MultiLinkAudioCommonFirstUserEnlargeStageMicSeatBasicLayer";
    }

    @Override // X.C664690PvU, X.C664680PvT
    public final void LJJ() throws NumberFormatException {
        super.LJJ();
        TimonTransmit.android_view_View_post(LJIILLIIL(), new Runnable() { // from class: X.0Pvc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iLJIJJ;
                C0CI6 c0ci6;
                ViewGroup.LayoutParams layoutParams;
                ConstraintLayout.LayoutParams layoutParams2;
                ConstraintLayout.LayoutParams layoutParams3;
                Linkmic2DAvatar linkmic2DAvatar;
                IImageModel image;
                ViewGroup.LayoutParams layoutParams4;
                ViewGroup.LayoutParams layoutParams5;
                ConstraintLayout.LayoutParams layoutParams6;
                ConstraintLayout.LayoutParams layoutParams7;
                C0CI6 c0ci62;
                C0CI3 c0ci3;
                LinkWindowLayoutConfig linkWindowLayoutConfig = this.a.y;
                if (linkWindowLayoutConfig.LJIILJJIL) {
                    iLJIJJ = 0;
                } else {
                    iLJIJJ = linkWindowLayoutConfig.LJIJJ();
                }
                C0CID c0cid = InteractiveSongContext.x;
                C664550PvG c664550PvG = this.a.e;
                ViewGroup.LayoutParams layoutParams8 = null;
                view = null;
                view = null;
                View view = null;
                if (c664550PvG != null) {
                    c0ci6 = c664550PvG.LJIIJ;
                } else {
                    c0ci6 = null;
                }
                if (C0CID.LIZLLL(c0cid, c0ci6, iLJIJJ, false, 4)) {
                    MultiLinkAudioFirstUserMicSeatEnlargeStageLayer multiLinkAudioFirstUserMicSeatEnlargeStageLayer = this.a;
                    C664550PvG c664550PvG2 = multiLinkAudioFirstUserMicSeatEnlargeStageLayer.e;
                    if (c664550PvG2 != null && (c0ci62 = c664550PvG2.LJIIJ) != null && (c0ci3 = c0ci62.LIZIZ) != null) {
                        view = c0ci3.LIZIZ;
                    }
                    multiLinkAudioFirstUserMicSeatEnlargeStageLayer.LJJJJL(view, true);
                    HSImageView hSImageView = this.a.i;
                    if (hSImageView != null) {
                        hSImageView.setVisibility(8);
                    }
                    View view2 = this.a.C;
                    if (view2 != null) {
                        view2.setVisibility(8);
                        return;
                    }
                    return;
                }
                if (this.a.LJJIZ()) {
                    this.a.LJJJJL(null, false);
                    HSImageView hSImageView2 = this.a.i;
                    if (hSImageView2 != null) {
                        hSImageView2.setVisibility(8);
                    }
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLJJJ = this.a.LJJJ();
                    if (iLinkPlayerInfoBridgeLJJJ == null || (linkmic2DAvatar = iLinkPlayerInfoBridgeLJJJ.getLinkmic2DAvatar()) == null || (image = linkmic2DAvatar.getImage()) == null) {
                        return;
                    }
                    final MultiLinkAudioFirstUserMicSeatEnlargeStageLayer multiLinkAudioFirstUserMicSeatEnlargeStageLayer2 = this.a;
                    View view3 = multiLinkAudioFirstUserMicSeatEnlargeStageLayer2.u;
                    if (view3 != null) {
                        layoutParams4 = view3.getLayoutParams();
                    } else {
                        layoutParams4 = null;
                    }
                    if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (layoutParams7 = (ConstraintLayout.LayoutParams) layoutParams4) != null) {
                        layoutParams7.startToEnd = -1;
                        layoutParams7.endToStart = -1;
                        layoutParams7.bottomToBottom = 0;
                        layoutParams7.endToEnd = 0;
                        layoutParams7.startToStart = 0;
                        layoutParams7.topToTop = 0;
                        View view4 = multiLinkAudioFirstUserMicSeatEnlargeStageLayer2.u;
                        if (view4 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams7);
                        }
                    }
                    HSImageView hSImageView3 = multiLinkAudioFirstUserMicSeatEnlargeStageLayer2.h;
                    if (hSImageView3 != null) {
                        layoutParams5 = hSImageView3.getLayoutParams();
                    } else {
                        layoutParams5 = null;
                    }
                    if ((layoutParams5 instanceof ConstraintLayout.LayoutParams) && (layoutParams6 = (ConstraintLayout.LayoutParams) layoutParams5) != null) {
                        layoutParams6.bottomToBottom = 0;
                        layoutParams6.endToEnd = 0;
                        layoutParams6.startToStart = 0;
                        layoutParams6.topToTop = 0;
                        HSImageView hSImageView4 = multiLinkAudioFirstUserMicSeatEnlargeStageLayer2.h;
                        if (hSImageView4 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView4, layoutParams6);
                        }
                    }
                    View view5 = multiLinkAudioFirstUserMicSeatEnlargeStageLayer2.C;
                    if (view5 != null) {
                        view5.setVisibility(8);
                    }
                    HSImageView hSImageView5 = multiLinkAudioFirstUserMicSeatEnlargeStageLayer2.h;
                    if (hSImageView5 != null) {
                        hSImageView5.setBackground(null);
                    }
                    HSImageView hSImageView6 = multiLinkAudioFirstUserMicSeatEnlargeStageLayer2.h;
                    if (hSImageView6 == null) {
                        return;
                    }
                    FrescoCustomCacheUtilKt.showImage(hSImageView6, image, multiLinkAudioFirstUserMicSeatEnlargeStageLayer2.D, ImageView.ScaleType.FIT_XY, C1621630sBy.LIZJ(8.0f), new ImageLoadListenerAdapter() { // from class: X.0QA2
                        @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter, com.bytedance.android.live.core.utils.ImageLoadListener
                        public final void onImageInfo(ImageInfo imageInfo, boolean z) {
                            Bitmap underlyingBitmap;
                            if ((imageInfo instanceof CloseableStaticBitmap) && (underlyingBitmap = ((CloseableBitmap) imageInfo).getUnderlyingBitmap()) != null && !underlyingBitmap.isRecycled()) {
                                multiLinkAudioFirstUserMicSeatEnlargeStageLayer2.D = new BitmapDrawable(C1621630sBy.LJIJI(), underlyingBitmap.copy(underlyingBitmap.getConfig(), true));
                            }
                        }
                    });
                    return;
                }
                this.a.LJJJJL(null, false);
                HSImageView hSImageView7 = this.a.i;
                if (hSImageView7 != null) {
                    hSImageView7.setVisibility(0);
                }
                View view6 = this.a.u;
                if (view6 != null) {
                    layoutParams = view6.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams) != null) {
                    MultiLinkAudioFirstUserMicSeatEnlargeStageLayer multiLinkAudioFirstUserMicSeatEnlargeStageLayer3 = this.a;
                    layoutParams3.endToEnd = -1;
                    layoutParams3.startToStart = -1;
                    layoutParams3.topToTop = -1;
                    layoutParams3.startToEnd = R.id.kfr;
                    layoutParams3.endToStart = R.id.kfv;
                    layoutParams3.bottomToBottom = 0;
                    View view7 = multiLinkAudioFirstUserMicSeatEnlargeStageLayer3.u;
                    if (view7 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view7, layoutParams3);
                    }
                }
                HSImageView hSImageView8 = this.a.h;
                if (hSImageView8 != null) {
                    layoutParams8 = hSImageView8.getLayoutParams();
                }
                if ((layoutParams8 instanceof ConstraintLayout.LayoutParams) && (layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams8) != null) {
                    MultiLinkAudioFirstUserMicSeatEnlargeStageLayer multiLinkAudioFirstUserMicSeatEnlargeStageLayer4 = this.a;
                    layoutParams2.bottomToBottom = R.id.kc1;
                    layoutParams2.endToEnd = R.id.kc1;
                    layoutParams2.startToStart = R.id.kc1;
                    layoutParams2.topToTop = R.id.kc1;
                    HSImageView hSImageView9 = multiLinkAudioFirstUserMicSeatEnlargeStageLayer4.h;
                    if (hSImageView9 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView9, layoutParams2);
                    }
                }
                View view8 = this.a.C;
                if (view8 == null) {
                    return;
                }
                view8.setVisibility(0);
            }
        });
    }

    @Override // X.C664690PvU, X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void onDetach() {
        super.onDetach();
        this.E.clear();
    }

    public final void LJJJJLI() {
        List<C664340Puv> list;
        C664340Puv c664340Puv;
        ViewGroup.LayoutParams layoutParams;
        C667060PzJ c667060PzJ = this.y.LJIILL;
        if (c667060PzJ != null && (list = c667060PzJ.LIZLLL) != null && (c664340Puv = (C664340Puv) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            int i = c664340Puv.LJFF;
            ConstraintLayout constraintLayout = this.A;
            if (constraintLayout != null && (layoutParams = constraintLayout.getLayoutParams()) != null && layoutParams.height != i) {
                layoutParams.height = i;
                ConstraintLayout constraintLayout2 = this.A;
                if (constraintLayout2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, layoutParams);
                }
                LJIILLIIL().invalidate();
            }
        }
    }

    @Override // X.C664690PvU
    public final void LJJJI(IBaseUser curUser) {
        Intrinsics.checkNotNullParameter(curUser, "curUser");
        if (!LJJIZ()) {
            if (this.y.LJIJJ() == 24) {
                LiveImageUtils.LJJI(this.h, C309430Bxq.LJIIIZ(AvatarType.AVATAR_MEDIUM.getValue(), curUser));
            } else {
                LiveImageUtils.LJJI(this.h, C309430Bxq.LJIIIZ(AvatarType.AVATAR_LARGE.getValue(), curUser));
            }
        }
    }

    @Override // X.C664690PvU, X.C664680PvT, X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZ(Context context) {
        BehaviorSubject<List<C0CI6>> behaviorSubject;
        Observable observableLJ;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKl1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe2;
        InterfaceC1162204Zt<String> interfaceC1162204ZtHl1;
        Observable<String> observableOnValueChanged2;
        Disposable disposableSubscribe3;
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZ(context);
        this.A = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_w_res_0x7f0ab16c);
        this.B = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_z_res_0x7f0ab16f);
        this.C = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.kfy);
        Disposable disposableSubscribe4 = RxBus.LIZJ().LIZIZ(ConfigurationChangedEvent.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 213), 91));
        if (disposableSubscribe4 != null) {
            RxUtilKt.LIZIZ(disposableSubscribe4, this.E);
        }
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null && (interfaceC1162204ZtHl1 = interactiveSongContextLIZIZ.hl1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtHl1.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged2.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 214), 91))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.E);
        }
        InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ2 != null && (interfaceC1162204ZtKl1 = interactiveSongContextLIZIZ2.kl1()) != null && (observableOnValueChanged = interfaceC1162204ZtKl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 215), 91))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.E);
        }
        C0C8O.e.getClass();
        C0CHZ c0chzLIZIZ = C0C8P.LIZIZ();
        if (c0chzLIZIZ != null && (behaviorSubject = c0chzLIZIZ.LJI) != null && (observableLJ = RxUtilKt.LJ(behaviorSubject)) != null && (disposableSubscribe = observableLJ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 216), 91))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.E);
        }
    }

    @Override // X.C664690PvU, X.C664680PvT, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LIZIZ(C664550PvG c664550PvG, int i) {
        LIZIZ(i, c664550PvG);
    }

    @Override // X.C664690PvU, X.C664680PvT
    /* renamed from: LJJIIZI */
    public final void LIZIZ(int i, C664550PvG itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        this.z = i;
        super.LIZIZ(i, itemData);
        LJJJJLI();
    }

    public final void LJJJJL(View view, boolean z) {
        C0C3E c0c3eLIZ;
        BaseLiveBackground baseLiveBackgroundM;
        ViewGroup viewGroupLJIILLIIL;
        C0C3E c0c3eLIZ2;
        BaseLiveBackground baseLiveBackgroundM2;
        if (z) {
            if (!this.F) {
                this.F = true;
                if (view != null) {
                    viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(view);
                } else {
                    viewGroupLJIILLIIL = null;
                }
                if (!Intrinsics.areEqual(viewGroupLJIILLIIL, this.B) && view != null) {
                    ViewGroup viewGroupLJIILLIIL2 = UtilityKotlinExtentionsKt.LJIILLIIL(view);
                    if (viewGroupLJIILLIIL2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL2, view);
                    }
                    FrameLayout frameLayout = this.B;
                    if (frameLayout != null) {
                        frameLayout.addView(view);
                    }
                    FrameLayout frameLayout2 = this.B;
                    if (frameLayout2 != null) {
                        UtilityKotlinExtentionsKt.LJIL(frameLayout2);
                    }
                }
                HSImageView hSImageView = this.h;
                if (hSImageView != null) {
                    UtilityKotlinExtentionsKt.LJIJI(hSImageView);
                }
                InterfaceC664060PuT interfaceC664060PuTLJIILJJIL = LJIILJJIL();
                if (interfaceC664060PuTLJIILJJIL != null) {
                    interfaceC664060PuTLJIILJJIL.LJJLIIIJ();
                }
                if (new SSettingKey<C0Q1Q>() { // from class: X.0Pvz
                    {
                        new C0Q1Q();
                        new C0Q1Q();
                    }
                }.getValue().LJFF() && (c0c3eLIZ2 = C292570BSa.LIZ()) != null && (baseLiveBackgroundM2 = c0c3eLIZ2.m()) != null) {
                    baseLiveBackgroundM2.LIZLLL();
                    return;
                }
                return;
            }
            return;
        }
        if (!this.F) {
            return;
        }
        this.F = false;
        FrameLayout frameLayout3 = this.B;
        if (frameLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout3);
        }
        FrameLayout frameLayout4 = this.B;
        if (frameLayout4 != null) {
            UtilityKotlinExtentionsKt.LJIJI(frameLayout4);
        }
        HSImageView hSImageView2 = this.h;
        if (hSImageView2 != null) {
            UtilityKotlinExtentionsKt.LJIL(hSImageView2);
        }
        InterfaceC664060PuT interfaceC664060PuTLJIILJJIL2 = LJIILJJIL();
        if (interfaceC664060PuTLJIILJJIL2 != null) {
            interfaceC664060PuTLJIILJJIL2.LJJLIIIJ();
        }
        if (!new SSettingKey<C0Q1Q>() { // from class: X.0Pvz
            {
                new C0Q1Q();
                new C0Q1Q();
            }
        }.getValue().LJFF() || (c0c3eLIZ = C292570BSa.LIZ()) == null || (baseLiveBackgroundM = c0c3eLIZ.m()) == null) {
            return;
        }
        baseLiveBackgroundM.LJI();
    }

    @Override // X.C664690PvU, X.C664680PvT, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LJIIIZ(C664550PvG c664550PvG, int i, Bundle bundle) {
        LJIIIZ(c664550PvG, i, bundle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkAudioFirstUserMicSeatEnlargeStageLayer(MicSeatScene scene, LinkWindowLayoutConfig layoutConfig, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, layoutConfig, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        this.y = layoutConfig;
        this.E = new CompositeDisposable();
    }

    @Override // X.C664690PvU, X.C664680PvT
    /* renamed from: LJJIJ */
    public final void LJIIIZ(C664550PvG itemData, int i, Bundle payload) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        Intrinsics.checkNotNullParameter(payload, "payload");
        super.LJIIIZ(itemData, i, payload);
        LJJJJLI();
    }
}
