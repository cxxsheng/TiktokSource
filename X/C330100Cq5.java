package X;

import Y.ACListenerS20S0200000_7;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.anchorv3.PdpTaskManager;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayAbilityUtil;
import com.bytedance.android.shopping.anchorv3.detail.widget.playerblock.PlayerViewScene;
import com.bytedance.android.shopping.anchorv4.dto.base.VideoModel;
import com.bytedance.android.shopping.anchorv4.dto.business.HeadMoreVideo;
import com.bytedance.android.shopping.anchorv4.dto.business.VideoHolderItem;
import com.bytedance.android.shopping.anchorv4.video.base.BasePdVideoView;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.api.video.ECPlayerOptions;
import com.bytedance.android.shopping.api.video.ScaleType;
import com.bytedance.android.shopping.legacy.DragRelativeLayout;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Cq5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C330100Cq5 extends AbstractC333690Cvs implements InterfaceC329780CpZ {
    public final AnchorV4VM c;
    public final FrameLayout d;
    public boolean e;
    public C330090Cq4 f;

    @Override // X.InterfaceC329780CpZ
    public final boolean isShow() {
        if (this.f != null) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC333690Cvs, X.InterfaceC333860Cw9
    public final void onDestroy() {
        BasePdVideoView basePdVideoView;
        clearDisposable();
        C330090Cq4 c330090Cq4 = this.f;
        if (c330090Cq4 != null && (basePdVideoView = c330090Cq4.c) != null) {
            basePdVideoView.LJIIIZ(null);
        }
    }

    @Override // X.InterfaceC329780CpZ
    public final void LJJI(final HeadMoreVideo headMoreVideo) {
        PdpTaskManager pdpTaskManager = this.c.P2;
        C0D3Q c0d3q = new C0D3Q() { // from class: X.0Cq3
            @Override // X.C0D3Q
            public final void LIZLLL() {
                C330090Cq4 c330090Cq4;
                BasePdVideoView basePdVideoView;
                ECDraweeView eCDraweeView;
                TextView textView;
                BasePdVideoView basePdVideoView2;
                ViewGroup.MarginLayoutParams marginLayoutParams;
                int iLIZ;
                RecyclerView recyclerView;
                List<VideoHolderItem> videoHolderList;
                VideoHolderItem videoHolderItem;
                final C330100Cq5 c330100Cq5 = this.LJ;
                HeadMoreVideo headMoreVideo2 = headMoreVideo;
                if (!c330100Cq5.e && headMoreVideo2 != null) {
                    c330100Cq5.e = true;
                    VideoModel anchorVideo = headMoreVideo2.getAnchorVideo();
                    if (anchorVideo != null || ((videoHolderList = headMoreVideo2.getVideoHolderList()) != null && (videoHolderItem = (VideoHolderItem) CollectionsKt___CollectionsKt.getOrNull(videoHolderList, headMoreVideo2.getAnchorIndex())) != null && (anchorVideo = videoHolderItem.getVideo()) != null)) {
                        PlayAbilityUtil playAbilityUtil = PlayAbilityUtil.LIZ;
                        PlayerViewScene playerViewScene = PlayerViewScene.SCENE_HEAD_MORE_VIDEO;
                        playAbilityUtil.getClass();
                        C329630CpK c329630CpKLIZ = PlayAbilityUtil.LIZ(anchorVideo, playerViewScene);
                        FrameLayout frameLayout = c330100Cq5.d;
                        if (frameLayout != null) {
                            Context context = c330100Cq5.d.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            final DragRelativeLayout dragRelativeLayout = new DragRelativeLayout(context);
                            dragRelativeLayout.setDockMode(3);
                            Context context2 = dragRelativeLayout.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            C330090Cq4 c330090Cq42 = new C330090Cq4(context2);
                            c330100Cq5.f = c330090Cq42;
                            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                            layoutParams.addRule(11, -1);
                            layoutParams.rightMargin = C357840Dtj.LIZ(12);
                            dragRelativeLayout.addView(c330090Cq42, layoutParams);
                            if (dragRelativeLayout.getChildCount() > 0) {
                                dragRelativeLayout.g = dragRelativeLayout.getChildAt(0);
                            }
                            C330090Cq4 c330090Cq43 = c330100Cq5.f;
                            if (c330090Cq43 != null) {
                                if (ViewCompat.isLaidOut(c330090Cq43) && !c330090Cq43.isLayoutRequested()) {
                                    ViewGroup.LayoutParams layoutParams2 = c330090Cq43.getLayoutParams();
                                    if (!(layoutParams2 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) == null) {
                                        marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                                    }
                                    InterfaceC330420Cqb interfaceC330420CqbMl1 = c330100Cq5.c.ml1();
                                    if (interfaceC330420CqbMl1 != null && (recyclerView = interfaceC330420CqbMl1.getRecyclerView()) != null) {
                                        iLIZ = Integer.valueOf((recyclerView.getTop() + (recyclerView.getHeight() / 2)) - (c330090Cq43.getHeight() / 2)).intValue();
                                    } else {
                                        iLIZ = C357840Dtj.LIZ(152);
                                    }
                                    marginLayoutParams.topMargin = iLIZ;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c330090Cq43, marginLayoutParams);
                                    TimonTransmit.android_view_View_post(dragRelativeLayout, new RunnableC330150CqA(c330090Cq43, dragRelativeLayout));
                                } else {
                                    c330090Cq43.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Cq6
                                        @Override // android.view.View.OnLayoutChangeListener
                                        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                            ViewGroup.MarginLayoutParams marginLayoutParams2;
                                            int iLIZ2;
                                            RecyclerView recyclerView2;
                                            view.removeOnLayoutChangeListener(this);
                                            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                                            if (!(layoutParams3 instanceof ViewGroup.MarginLayoutParams) || (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3) == null) {
                                                marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-2, -2);
                                            }
                                            InterfaceC330420Cqb interfaceC330420CqbMl12 = c330100Cq5.c.ml1();
                                            if (interfaceC330420CqbMl12 != null && (recyclerView2 = interfaceC330420CqbMl12.getRecyclerView()) != null) {
                                                iLIZ2 = Integer.valueOf((recyclerView2.getTop() + (recyclerView2.getHeight() / 2)) - (view.getHeight() / 2)).intValue();
                                            } else {
                                                iLIZ2 = C357840Dtj.LIZ(152);
                                            }
                                            marginLayoutParams2.topMargin = iLIZ2;
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams2);
                                            DragRelativeLayout dragRelativeLayout2 = dragRelativeLayout;
                                            TimonTransmit.android_view_View_post(dragRelativeLayout2, new RunnableC330150CqA(view, dragRelativeLayout2));
                                        }
                                    });
                                }
                            }
                            frameLayout.addView(dragRelativeLayout);
                        }
                        C330090Cq4 c330090Cq44 = c330100Cq5.f;
                        if (c330090Cq44 != null && (basePdVideoView2 = c330090Cq44.c) != null) {
                            AVScene avScene = AVScene.CONTENT_PD_MORE_VIDEO_WINDOW;
                            Intrinsics.checkNotNullParameter(avScene, "avScene");
                            basePdVideoView2.a = avScene;
                            basePdVideoView2.b = true;
                            basePdVideoView2.LIZLLL(c329630CpKLIZ, new ECPlayerOptions(true, true, 0, 0, 0, false, false, false, null, 508, null), null);
                            basePdVideoView2.setMuteState(true);
                            basePdVideoView2.setScaleType(ScaleType.CENTER_CROP);
                        }
                        C330090Cq4 c330090Cq45 = c330100Cq5.f;
                        if (c330090Cq45 != null) {
                            c330090Cq45.c.LJIIJ(c330090Cq45);
                            c330090Cq45.c.LIZJ(c330090Cq45);
                        }
                        C330090Cq4 c330090Cq46 = c330100Cq5.f;
                        if (c330090Cq46 != null && (textView = c330090Cq46.a) != null) {
                            textView.setText("更多视频");
                        }
                        C330090Cq4 c330090Cq47 = c330100Cq5.f;
                        if (c330090Cq47 != null && (eCDraweeView = c330090Cq47.b) != null) {
                            GenericDraweeHierarchy hierarchy = eCDraweeView.getHierarchy();
                            if (hierarchy != null) {
                                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                            }
                            String strLJFF = c329630CpKLIZ.LJFF();
                            if (strLJFF != null) {
                                ECFrescoHelper.bindImage(eCDraweeView, strLJFF);
                            } else {
                                eCDraweeView.setVisibility(8);
                            }
                        }
                        C330090Cq4 c330090Cq48 = c330100Cq5.f;
                        if (c330090Cq48 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c330090Cq48, new ACListenerS20S0200000_7(headMoreVideo2, c330100Cq5, 7));
                        }
                        C329320Cop c329320CopTl1 = c330100Cq5.c.tl1();
                        final C329320Cop c329320CopTl12 = c330100Cq5.c.tl1();
                        c329320CopTl1.LIZIZ(new AbstractC329380Cov(c329320CopTl12) { // from class: X.0Cq8
                            public final boolean LJII = true;

                            @Override // X.InterfaceC329310Coo
                            public final boolean LIZIZ() {
                                return true;
                            }

                            @Override // X.AbstractC329380Cov, X.InterfaceC329310Coo
                            public final boolean LIZLLL() {
                                return this.LJII;
                            }

                            @Override // X.AbstractC329380Cov, X.InterfaceC329310Coo
                            public final boolean LJ() {
                                BasePdVideoView basePdVideoView3;
                                C330090Cq4 c330090Cq49 = c330100Cq5.f;
                                if (c330090Cq49 != null && (basePdVideoView3 = c330090Cq49.c) != null) {
                                    basePdVideoView3.LJIILIIL();
                                    return true;
                                }
                                return true;
                            }

                            @Override // X.AbstractC329380Cov, X.InterfaceC329310Coo
                            public final boolean LJIIIZ() {
                                BasePdVideoView basePdVideoView3;
                                C330090Cq4 c330090Cq49 = c330100Cq5.f;
                                if (c330090Cq49 != null && (basePdVideoView3 = c330090Cq49.c) != null) {
                                    basePdVideoView3.LJII();
                                    return true;
                                }
                                return true;
                            }

                            @Override // X.InterfaceC329310Coo
                            public final Object getPlayer() {
                                BasePdVideoView basePdVideoView3;
                                C330090Cq4 c330090Cq49 = c330100Cq5.f;
                                if (c330090Cq49 != null && (basePdVideoView3 = c330090Cq49.c) != null) {
                                    return basePdVideoView3.getPlayer();
                                }
                                return null;
                            }

                            @Override // X.InterfaceC329310Coo
                            public final boolean isPlaying() {
                                BasePdVideoView basePdVideoView3;
                                C330090Cq4 c330090Cq49 = c330100Cq5.f;
                                if (c330090Cq49 == null || (basePdVideoView3 = c330090Cq49.c) == null || !basePdVideoView3.LJI()) {
                                    return false;
                                }
                                return true;
                            }
                        });
                        C330090Cq4 c330090Cq49 = c330100Cq5.f;
                        if ((c330090Cq49 == null || (basePdVideoView = c330090Cq49.c) == null || !basePdVideoView.LJI()) && (c330090Cq4 = c330100Cq5.f) != null) {
                            TimonTransmit.android_view_View_postDelayed(c330090Cq4, new Runnable() { // from class: X.0Cq9
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C330090Cq4 c330090Cq410;
                                    BasePdVideoView basePdVideoView3;
                                    if (!c330100Cq5.c.tl1().LJIIIIZZ() && (c330090Cq410 = c330100Cq5.f) != null && (basePdVideoView3 = c330090Cq410.c) != null) {
                                        basePdVideoView3.LJIILIIL();
                                    }
                                }
                            }, 800L);
                        }
                        C330090Cq4 c330090Cq410 = c330100Cq5.f;
                        if (c330090Cq410 != null) {
                            c330090Cq410.setAlpha(0.0f);
                        }
                        C330090Cq4 c330090Cq411 = c330100Cq5.f;
                        if (c330090Cq411 != null) {
                            if (ViewCompat.isLaidOut(c330090Cq411) && !c330090Cq411.isLayoutRequested()) {
                                C330090Cq4 c330090Cq412 = c330100Cq5.f;
                                if (c330090Cq412 != null) {
                                    c330090Cq412.setAlpha(1.0f);
                                }
                                c330090Cq411.setTranslationX(c330090Cq411.getWidth() + C357840Dtj.LIZ(12));
                                c330090Cq411.animate().translationX(0.0f).setDuration(1000L).start();
                            } else {
                                c330090Cq411.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0Cq7
                                    @Override // android.view.View.OnLayoutChangeListener
                                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                        view.removeOnLayoutChangeListener(this);
                                        C330090Cq4 c330090Cq413 = c330100Cq5.f;
                                        if (c330090Cq413 != null) {
                                            c330090Cq413.setAlpha(1.0f);
                                        }
                                        view.setTranslationX(view.getWidth() + C357840Dtj.LIZ(12));
                                        view.animate().translationX(0.0f).setDuration(1000L).start();
                                    }
                                });
                            }
                        }
                        C326810Ckm.LIZ(C326810Ckm.LIZ, c330100Cq5.c, "pdp_module_show", headMoreVideo2.getTrack(), false, false, null, "a1.b8094.c05258.d150175", null, 376);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }
        };
        TransmitHandler transmitHandler = PdpTaskManager.LJIIJ;
        pdpTaskManager.LJII(c0d3q, false);
    }

    @Override // X.InterfaceC329780CpZ
    public final void updateVisibility(boolean z) {
        if (z) {
            C330090Cq4 c330090Cq4 = this.f;
            if (c330090Cq4 != null) {
                c330090Cq4.setVisibility(0);
                return;
            }
            return;
        }
        C330090Cq4 c330090Cq42 = this.f;
        if (c330090Cq42 == null) {
            return;
        }
        c330090Cq42.setVisibility(8);
    }

    @Override // X.InterfaceC329780CpZ
    public final void LIZIZ(float f) {
        boolean zLJFF;
        FrameLayout frameLayout = this.d;
        if (frameLayout == null) {
            return;
        }
        InterfaceC330420Cqb interfaceC330420CqbMl1 = this.c.ml1();
        if (interfaceC330420CqbMl1 != null) {
            zLJFF = interfaceC330420CqbMl1.LJFF();
        } else {
            zLJFF = false;
        }
        if (frameLayout.getVisibility() == 0 && zLJFF) {
            if (f == 1.0f && frameLayout.getAlpha() != 1.0f) {
                frameLayout.setAlpha(1.0f);
            } else {
                if (f >= 1.0f || frameLayout.getAlpha() == 0.0f) {
                    return;
                }
                frameLayout.setAlpha(0.0f);
            }
        }
    }

    public C330100Cq5(AnchorV4VM anchorV4VM, FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.c = anchorV4VM;
        this.d = frameLayout;
    }
}
