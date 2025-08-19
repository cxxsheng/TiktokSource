package com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.guest;

import X.C0C3E;
import X.C0C58;
import X.C0C8O;
import X.C0C8P;
import X.C0CHZ;
import X.C0CI6;
import X.C0CID;
import X.C1621630sBy;
import X.C292570BSa;
import X.C309430Bxq;
import X.C311770C3w;
import X.C664550PvG;
import X.C664690PvU;
import X.C668970Q5s;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702306eo;
import X.InterfaceC644870PBa;
import X.InterfaceC664060PuT;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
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
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layeraudio.guest.MultiLinkAudioFirstUserMicSeatVirtualAvatarLayer;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.ui.BaseLiveBackground;
import com.bytedance.android.live.ui.FrescoCustomCacheUtilKt;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.common.AnchorPauseTipsView;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.Linkmic2DAvatar;
import com.bytedance.common.utility.UIUtils;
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
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class MultiLinkAudioFirstUserMicSeatVirtualAvatarLayer extends C664690PvU {
    public FrameLayout A;
    public HSImageView B;
    public View C;
    public ConstraintLayout D;
    public LinearLayout E;
    public ViewGroup F;
    public Drawable G;
    public ConstraintLayout H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final CompositeDisposable f5921J;
    public final LinkWindowLayoutConfig y;
    public int z;

    @Override // X.C664690PvU, X.AbstractC663290PtE
    public final int LJIILIIL() {
        return R.layout.__res_0x7f0d3dd9;
    }

    @Override // X.C664690PvU, X.AbstractC663290PtE
    public final String LJIILL() {
        return "MultiLinkAudioFirstUserVirtualAvatarMicSeatBasicLayer";
    }

    @Override // X.C664680PvT
    public final boolean LJJII() {
        return true;
    }

    @Override // X.C664690PvU, X.C664680PvT
    public final void LJJ() throws NumberFormatException {
        super.LJJ();
        TimonTransmit.android_view_View_post(LJIILLIIL(), new Runnable() { // from class: X.0Pvb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float height;
                float fLIZIZ;
                ViewGroup.LayoutParams layoutParams;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                int iLJIJJ;
                C0CI6 c0ci6;
                ViewGroup.LayoutParams layoutParams2;
                ConstraintLayout.LayoutParams layoutParams3;
                ViewGroup.LayoutParams layoutParams4;
                ConstraintLayout.LayoutParams layoutParams5;
                Linkmic2DAvatar linkmic2DAvatar;
                IImageModel image;
                ViewGroup.LayoutParams layoutParams6;
                ViewGroup.LayoutParams layoutParams7;
                ConstraintLayout.LayoutParams layoutParams8;
                ConstraintLayout.LayoutParams layoutParams9;
                View view;
                ViewGroup.LayoutParams layoutParams10;
                ConstraintLayout.LayoutParams layoutParams11;
                C0CI6 c0ci62;
                C0CI3 c0ci3;
                Number numberValueOf;
                RecyclerView micSeatRecyclerView;
                InterfaceC664060PuT interfaceC664060PuTLJIILJJIL = this.a.LJIILJJIL();
                if (interfaceC664060PuTLJIILJJIL != null && (micSeatRecyclerView = interfaceC664060PuTLJIILJJIL.getMicSeatRecyclerView()) != null) {
                    height = micSeatRecyclerView.getHeight();
                } else {
                    height = -1.0f;
                }
                C668650Q4m c668650Q4mLJ = this.a.y.LJ();
                if (c668650Q4mLJ != null) {
                    fLIZIZ = c668650Q4mLJ.LIZIZ();
                } else {
                    fLIZIZ = -1.0f;
                }
                int iLIZJ = C1621630sBy.LIZJ(110.0f);
                if (height != 0.0f && height != -1.0f && fLIZIZ != 0.0f && fLIZIZ != -1.0f) {
                    float fLJJIJ = C1621630sBy.LJJIJ((int) height);
                    C668650Q4m c668650Q4mLJ2 = this.a.y.LJ();
                    if (c668650Q4mLJ2 != null) {
                        numberValueOf = Integer.valueOf(c668650Q4mLJ2.LIZIZ());
                    } else {
                        numberValueOf = Float.valueOf(-1.0f);
                    }
                    iLIZJ = (int) ((fLJJIJ / numberValueOf.floatValue()) * C1621630sBy.LIZJ(110.0f));
                }
                UIUtils.updateLayout(this.a.u, iLIZJ, iLIZJ);
                float f = iLIZJ;
                int i = (int) ((0.165f * f) + f);
                UIUtils.updateLayout(this.a.C, i, i);
                ViewGroup viewGroup = this.a.F;
                if (viewGroup != null) {
                    viewGroup.setTranslationX(f / 2.0f);
                    viewGroup.setTranslationY((-iLIZJ) / 2.0f);
                }
                ConstraintLayout constraintLayout = this.a.H;
                View viewLLD = null;
                if (constraintLayout != null) {
                    layoutParams = constraintLayout.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                    marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                } else {
                    marginLayoutParams = null;
                }
                if (marginLayoutParams != null) {
                    MultiLinkAudioFirstUserMicSeatVirtualAvatarLayer multiLinkAudioFirstUserMicSeatVirtualAvatarLayer = this.a;
                    marginLayoutParams.leftMargin = i - UtilityKotlinExtentionsKt.LJIIJ(4);
                    ConstraintLayout constraintLayout2 = multiLinkAudioFirstUserMicSeatVirtualAvatarLayer.H;
                    if (constraintLayout2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, marginLayoutParams);
                    }
                }
                LinkWindowLayoutConfig linkWindowLayoutConfig = this.a.y;
                if (linkWindowLayoutConfig.LJIILJJIL) {
                    iLJIJJ = 0;
                } else {
                    iLJIJJ = linkWindowLayoutConfig.LJIJJ();
                }
                C0CID c0cid = InteractiveSongContext.x;
                C664550PvG c664550PvG = this.a.e;
                if (c664550PvG != null) {
                    c0ci6 = c664550PvG.LJIIJ;
                } else {
                    c0ci6 = null;
                }
                if (C0CID.LIZLLL(c0cid, c0ci6, iLJIJJ, false, 4)) {
                    MultiLinkAudioFirstUserMicSeatVirtualAvatarLayer multiLinkAudioFirstUserMicSeatVirtualAvatarLayer2 = this.a;
                    C664550PvG c664550PvG2 = multiLinkAudioFirstUserMicSeatVirtualAvatarLayer2.e;
                    if (c664550PvG2 != null && (c0ci62 = c664550PvG2.LJIIJ) != null && (c0ci3 = c0ci62.LIZIZ) != null) {
                        view = c0ci3.LIZIZ;
                    } else {
                        view = null;
                    }
                    multiLinkAudioFirstUserMicSeatVirtualAvatarLayer2.LJJJJL(view, true);
                    ViewGroup viewGroup2 = this.a.F;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(8);
                    }
                    View view2 = this.a.C;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                    HSImageView hSImageView = this.a.B;
                    if (hSImageView != null) {
                        layoutParams10 = hSImageView.getLayoutParams();
                    } else {
                        layoutParams10 = null;
                    }
                    if ((layoutParams10 instanceof ConstraintLayout.LayoutParams) && (layoutParams11 = (ConstraintLayout.LayoutParams) layoutParams10) != null) {
                        MultiLinkAudioFirstUserMicSeatVirtualAvatarLayer multiLinkAudioFirstUserMicSeatVirtualAvatarLayer3 = this.a;
                        ((ViewGroup.MarginLayoutParams) layoutParams11).rightMargin = C1621630sBy.LIZJ(8.0f);
                        ((ViewGroup.MarginLayoutParams) layoutParams11).bottomMargin = C1621630sBy.LIZJ(8.0f);
                        layoutParams11.bottomToBottom = 0;
                        layoutParams11.rightToRight = 0;
                        HSImageView hSImageView2 = multiLinkAudioFirstUserMicSeatVirtualAvatarLayer3.B;
                        if (hSImageView2 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView2, layoutParams11);
                        }
                    }
                    InterfaceC664060PuT interfaceC664060PuTLJIILJJIL2 = this.a.LJIILJJIL();
                    if (interfaceC664060PuTLJIILJJIL2 != null) {
                        viewLLD = interfaceC664060PuTLJIILJJIL2.LLD(this.a.z, R.id.v35);
                    }
                    UIUtils.updateLayout(viewLLD, iLIZJ, iLIZJ);
                    return;
                }
                if (this.a.LJJIZ()) {
                    this.a.LJJJJL(null, false);
                    ViewGroup viewGroup3 = this.a.F;
                    if (viewGroup3 != null) {
                        viewGroup3.setVisibility(8);
                    }
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridgeLJJJ = this.a.LJJJ();
                    if (iLinkPlayerInfoBridgeLJJJ == null || (linkmic2DAvatar = iLinkPlayerInfoBridgeLJJJ.getLinkmic2DAvatar()) == null || (image = linkmic2DAvatar.getImage()) == null) {
                        return;
                    }
                    final MultiLinkAudioFirstUserMicSeatVirtualAvatarLayer multiLinkAudioFirstUserMicSeatVirtualAvatarLayer4 = this.a;
                    HSImageView hSImageView3 = multiLinkAudioFirstUserMicSeatVirtualAvatarLayer4.h;
                    if (hSImageView3 != null) {
                        layoutParams6 = hSImageView3.getLayoutParams();
                    } else {
                        layoutParams6 = null;
                    }
                    if ((layoutParams6 instanceof ConstraintLayout.LayoutParams) && (layoutParams9 = (ConstraintLayout.LayoutParams) layoutParams6) != null) {
                        layoutParams9.bottomToBottom = 0;
                        layoutParams9.endToEnd = 0;
                        layoutParams9.startToStart = 0;
                        layoutParams9.topToTop = 0;
                        HSImageView hSImageView4 = multiLinkAudioFirstUserMicSeatVirtualAvatarLayer4.h;
                        if (hSImageView4 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView4, layoutParams9);
                        }
                    }
                    HSImageView hSImageView5 = multiLinkAudioFirstUserMicSeatVirtualAvatarLayer4.h;
                    if (hSImageView5 != null) {
                        hSImageView5.setBackground(null);
                    }
                    HSImageView hSImageView6 = multiLinkAudioFirstUserMicSeatVirtualAvatarLayer4.B;
                    if (hSImageView6 != null) {
                        layoutParams7 = hSImageView6.getLayoutParams();
                    } else {
                        layoutParams7 = null;
                    }
                    if ((layoutParams7 instanceof ConstraintLayout.LayoutParams) && (layoutParams8 = (ConstraintLayout.LayoutParams) layoutParams7) != null) {
                        ((ViewGroup.MarginLayoutParams) layoutParams8).rightMargin = C1621630sBy.LIZJ(8.0f);
                        ((ViewGroup.MarginLayoutParams) layoutParams8).bottomMargin = C1621630sBy.LIZJ(8.0f);
                        layoutParams8.bottomToBottom = 0;
                        layoutParams8.rightToRight = 0;
                        HSImageView hSImageView7 = multiLinkAudioFirstUserMicSeatVirtualAvatarLayer4.B;
                        if (hSImageView7 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView7, layoutParams8);
                        }
                    }
                    View view3 = multiLinkAudioFirstUserMicSeatVirtualAvatarLayer4.C;
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                    UIUtils.updateLayout(multiLinkAudioFirstUserMicSeatVirtualAvatarLayer4.D, iLIZJ, iLIZJ);
                    InterfaceC664060PuT interfaceC664060PuTLJIILJJIL3 = multiLinkAudioFirstUserMicSeatVirtualAvatarLayer4.LJIILJJIL();
                    if (interfaceC664060PuTLJIILJJIL3 != null) {
                        viewLLD = interfaceC664060PuTLJIILJJIL3.LLD(multiLinkAudioFirstUserMicSeatVirtualAvatarLayer4.z, R.id.v35);
                    }
                    UIUtils.updateLayout(viewLLD, iLIZJ, iLIZJ);
                    HSImageView hSImageView8 = multiLinkAudioFirstUserMicSeatVirtualAvatarLayer4.h;
                    if (hSImageView8 == null) {
                        return;
                    }
                    FrescoCustomCacheUtilKt.showImage(hSImageView8, image, multiLinkAudioFirstUserMicSeatVirtualAvatarLayer4.G, ImageView.ScaleType.FIT_XY, C1621630sBy.LIZJ(8.0f), new ImageLoadListenerAdapter() { // from class: X.0QA3
                        @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter, com.bytedance.android.live.core.utils.ImageLoadListener
                        public final void onImageInfo(ImageInfo imageInfo, boolean z) {
                            Bitmap underlyingBitmap;
                            if ((imageInfo instanceof CloseableStaticBitmap) && (underlyingBitmap = ((CloseableBitmap) imageInfo).getUnderlyingBitmap()) != null && !underlyingBitmap.isRecycled()) {
                                multiLinkAudioFirstUserMicSeatVirtualAvatarLayer4.G = new BitmapDrawable(C1621630sBy.LJIJI(), underlyingBitmap.copy(underlyingBitmap.getConfig(), true));
                            }
                        }
                    });
                    return;
                }
                this.a.LJJJJL(null, false);
                ViewGroup viewGroup4 = this.a.F;
                if (viewGroup4 != null) {
                    viewGroup4.setVisibility(0);
                }
                HSImageView hSImageView9 = this.a.h;
                if (hSImageView9 != null) {
                    layoutParams2 = hSImageView9.getLayoutParams();
                } else {
                    layoutParams2 = null;
                }
                if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
                    layoutParams3 = (ConstraintLayout.LayoutParams) layoutParams2;
                } else {
                    layoutParams3 = null;
                }
                if (layoutParams3 != null) {
                    MultiLinkAudioFirstUserMicSeatVirtualAvatarLayer multiLinkAudioFirstUserMicSeatVirtualAvatarLayer5 = this.a;
                    layoutParams3.bottomToBottom = R.id._0_x_res_0x7f0ab16d;
                    layoutParams3.endToEnd = R.id._0_x_res_0x7f0ab16d;
                    layoutParams3.startToStart = R.id._0_x_res_0x7f0ab16d;
                    layoutParams3.topToTop = R.id._0_x_res_0x7f0ab16d;
                    HSImageView hSImageView10 = multiLinkAudioFirstUserMicSeatVirtualAvatarLayer5.h;
                    if (hSImageView10 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView10, layoutParams3);
                    }
                }
                HSImageView hSImageView11 = this.a.B;
                if (hSImageView11 != null) {
                    layoutParams4 = hSImageView11.getLayoutParams();
                } else {
                    layoutParams4 = null;
                }
                if ((layoutParams4 instanceof ConstraintLayout.LayoutParams) && (layoutParams5 = (ConstraintLayout.LayoutParams) layoutParams4) != null) {
                    MultiLinkAudioFirstUserMicSeatVirtualAvatarLayer multiLinkAudioFirstUserMicSeatVirtualAvatarLayer6 = this.a;
                    ((ViewGroup.MarginLayoutParams) layoutParams5).rightMargin = C1621630sBy.LIZJ(8.0f);
                    ((ViewGroup.MarginLayoutParams) layoutParams5).bottomMargin = C1621630sBy.LIZJ(10.0f);
                    layoutParams5.bottomToBottom = R.id._0_x_res_0x7f0ab16d;
                    layoutParams5.rightToRight = R.id._0_x_res_0x7f0ab16d;
                    HSImageView hSImageView12 = multiLinkAudioFirstUserMicSeatVirtualAvatarLayer6.B;
                    if (hSImageView12 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView12, layoutParams5);
                    }
                }
                View view4 = this.a.C;
                if (view4 != null) {
                    view4.setVisibility(0);
                }
                UIUtils.updateLayout(this.a.D, iLIZJ, iLIZJ);
                InterfaceC664060PuT interfaceC664060PuTLJIILJJIL4 = this.a.LJIILJJIL();
                if (interfaceC664060PuTLJIILJJIL4 != null) {
                    viewLLD = interfaceC664060PuTLJIILJJIL4.LLD(this.a.z, R.id.v35);
                }
                UIUtils.updateLayout(viewLLD, iLIZJ, iLIZJ);
            }
        });
    }

    @Override // X.C664690PvU
    public final void LJJJJ() {
        int iLIZJ;
        super.LJJJJ();
        AnchorPauseTipsView anchorPauseTipsView = this.j;
        if (anchorPauseTipsView != null) {
            if (LJJIZ()) {
                iLIZJ = C1621630sBy.LIZJ(8.0f);
            } else {
                iLIZJ = 0;
            }
            anchorPauseTipsView.updateNeedRadiusAdjust(true, iLIZJ);
        }
        LJJJJLI();
        AnchorPauseTipsView anchorPauseTipsView2 = this.j;
        if (anchorPauseTipsView2 != null) {
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a1fa);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            anchorPauseTipsView2.showTitle(strLJJIII);
        }
    }

    public final void LJJJJLI() {
        ConstraintLayout.LayoutParams layoutParams;
        LinearLayout linearLayout = this.E;
        ViewGroup.LayoutParams layoutParams2 = null;
        if (linearLayout != null) {
            layoutParams2 = linearLayout.getLayoutParams();
        }
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.bottomToBottom = 0;
            layoutParams.endToEnd = 0;
            layoutParams.startToStart = 0;
            layoutParams.topToTop = 0;
            LinearLayout linearLayout2 = this.E;
            if (linearLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, layoutParams);
            }
        }
    }

    @Override // X.C664690PvU, X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void onDetach() {
        super.onDetach();
        this.f5921J.clear();
        InterfaceC644870PBa interfaceC644870PBaDl1 = null;
        LJJJJL(null, false);
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null) {
            interfaceC644870PBaDl1 = interactiveSongContextLIZIZ.dl1();
        }
        ConstraintLayout constraintLayout = this.H;
        if (constraintLayout != null && interfaceC644870PBaDl1 != null) {
            interfaceC644870PBaDl1.LJFF(constraintLayout);
        }
    }

    @Override // X.C664690PvU, X.C664680PvT, X.AbstractC663290PtE, X.InterfaceC663840Pu7
    public final void LIZJ(Context context) {
        LinearLayout linearLayout;
        int iLIZJ;
        Intrinsics.checkNotNullParameter(context, "context");
        super.LIZJ(context);
        AnchorPauseTipsView anchorPauseTipsView = this.j;
        if (anchorPauseTipsView != null) {
            if (LJJIZ()) {
                iLIZJ = C1621630sBy.LIZJ(8.0f);
            } else {
                iLIZJ = 0;
            }
            anchorPauseTipsView.updateNeedRadiusAdjust(true, iLIZJ);
        }
        AnchorPauseTipsView anchorPauseTipsView2 = this.j;
        if (anchorPauseTipsView2 != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(anchorPauseTipsView2, R.id.amp);
        } else {
            linearLayout = null;
        }
        this.E = linearLayout;
        LJJJJLI();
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

    @Override // X.C664690PvU, X.C664680PvT
    public final void LJJIL(int i) {
        int i2;
        int iIntValue;
        Map.Entry<Long, ? extends IRoomLinkerContentBridge> entry;
        IRoomLinkerContentBridge value;
        super.LJJIL(i);
        C664550PvG c664550PvG = this.e;
        if (c664550PvG != null) {
            i2 = c664550PvG.LIZ;
        } else {
            i2 = -1;
        }
        Integer numValueOf = Integer.valueOf(i2);
        Integer numLJI = C309430Bxq.LJI();
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = 0;
        }
        if (!C311770C3w.LIZ(iIntValue, numValueOf) && (entry = C0C58.LJIIL().LJIILL) != null && (value = entry.getValue()) != null && value.getRoomLinkSilenceStatus() == 1) {
            LiveImageUtils.LJIIJJI(this.B, R.drawable.__res_0x7f086c93);
            HSImageView hSImageView = this.B;
            if (hSImageView != null) {
                hSImageView.setVisibility(0);
                return;
            }
            return;
        }
        if (i != 0) {
            LiveImageUtils.LJIIJJI(this.B, R.drawable.__res_0x7f086d17);
            HSImageView hSImageView2 = this.B;
            if (hSImageView2 == null) {
                return;
            }
            hSImageView2.setVisibility(0);
            return;
        }
        HSImageView hSImageView3 = this.B;
        if (hSImageView3 == null) {
            return;
        }
        hSImageView3.setVisibility(8);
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_w_res_0x7f0ab16c);
        this.D = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._1gi_res_0x7f0ab2c6);
        this.A = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._0_z_res_0x7f0ab16f);
        this.B = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._1ax_res_0x7f0ab1e5);
        this.C = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.kfy);
        this.F = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id._08__res_0x7f0ab103);
        this.H = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIILLIIL(), R.id.yr1);
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null && (interfaceC1162204ZtHl1 = interactiveSongContextLIZIZ.hl1()) != null && (observableOnValueChanged2 = interfaceC1162204ZtHl1.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged2.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 217), 92))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe3, this.f5921J);
        }
        InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ2 != null && (interfaceC1162204ZtKl1 = interactiveSongContextLIZIZ2.kl1()) != null && (observableOnValueChanged = interfaceC1162204ZtKl1.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 218), 92))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.f5921J);
        }
        C0C8O.e.getClass();
        C0CHZ c0chzLIZIZ = C0C8P.LIZIZ();
        if (c0chzLIZIZ != null && (behaviorSubject = c0chzLIZIZ.LJI) != null && (observableLJ = RxUtilKt.LJ(behaviorSubject)) != null && (disposableSubscribe = observableLJ.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 219), 92))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.f5921J);
        }
    }

    @Override // X.C664690PvU, X.C664680PvT, X.InterfaceC663840Pu7
    public final /* bridge */ /* synthetic */ void LIZIZ(C664550PvG c664550PvG, int i) {
        LIZIZ(i, c664550PvG);
    }

    @Override // X.C664690PvU, X.C664680PvT
    /* renamed from: LJJIIZI */
    public final void LIZIZ(int i, C664550PvG itemData) {
        InterfaceC644870PBa interfaceC644870PBaDl1;
        boolean z;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIl1;
        ConstraintLayout constraintLayout;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        this.z = i;
        super.LIZIZ(i, itemData);
        InteractiveSongContext.x.getClass();
        InteractiveSongContext interactiveSongContextLIZIZ = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ != null) {
            interfaceC644870PBaDl1 = interactiveSongContextLIZIZ.dl1();
        } else {
            interfaceC644870PBaDl1 = null;
        }
        if (LJIIL() != 0) {
            z = true;
        } else {
            z = false;
        }
        InteractiveSongContext interactiveSongContextLIZIZ2 = C0CID.LIZIZ();
        if (interactiveSongContextLIZIZ2 != null && (interfaceC1702306eoIl1 = interactiveSongContextLIZIZ2.il1()) != null && z == interfaceC1702306eoIl1.getValue().booleanValue() && (constraintLayout = this.H) != null && interfaceC644870PBaDl1 != null) {
            Context context = constraintLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            interfaceC644870PBaDl1.LIZIZ(context, constraintLayout, z);
        }
    }

    public final void LJJJJL(View view, boolean z) {
        C0C3E c0c3eLIZ;
        BaseLiveBackground baseLiveBackgroundM;
        ViewGroup viewGroupLJIILLIIL;
        C0C3E c0c3eLIZ2;
        BaseLiveBackground baseLiveBackgroundM2;
        if (z) {
            if (!this.I) {
                this.I = true;
                if (view != null) {
                    viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(view);
                } else {
                    viewGroupLJIILLIIL = null;
                }
                if (!Intrinsics.areEqual(viewGroupLJIILLIIL, this.A) && view != null) {
                    ViewGroup viewGroupLJIILLIIL2 = UtilityKotlinExtentionsKt.LJIILLIIL(view);
                    if (viewGroupLJIILLIIL2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL2, view);
                    }
                    FrameLayout frameLayout = this.A;
                    if (frameLayout != null) {
                        frameLayout.addView(view);
                    }
                    FrameLayout frameLayout2 = this.A;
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
                if (C668970Q5s.LJJLI().LJFF() && (c0c3eLIZ2 = C292570BSa.LIZ()) != null && (baseLiveBackgroundM2 = c0c3eLIZ2.m()) != null) {
                    baseLiveBackgroundM2.LIZLLL();
                    return;
                }
                return;
            }
            return;
        }
        if (!this.I) {
            return;
        }
        this.I = false;
        FrameLayout frameLayout3 = this.A;
        if (frameLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout3);
        }
        FrameLayout frameLayout4 = this.A;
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
        if (!C668970Q5s.LJJLI().LJFF() || (c0c3eLIZ = C292570BSa.LIZ()) == null || (baseLiveBackgroundM = c0c3eLIZ.m()) == null) {
            return;
        }
        baseLiveBackgroundM.LJI();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiLinkAudioFirstUserMicSeatVirtualAvatarLayer(MicSeatScene scene, LinkWindowLayoutConfig layoutConfig, InterfaceC664060PuT linkSeatAbilityProvider) {
        super(scene, layoutConfig, linkSeatAbilityProvider);
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(linkSeatAbilityProvider, "linkSeatAbilityProvider");
        this.y = layoutConfig;
        this.f5921J = new CompositeDisposable();
    }
}
