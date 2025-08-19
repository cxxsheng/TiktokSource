package X;

import android.content.Context;
import android.graphics.Outline;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AnimatedImageView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.DuetModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.player.sdk.api.ISimplifyPlayer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0kQq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1323330kQq extends C868910Xw6 {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f3171m = 0;
    public View c;
    public AnimatedImageView d;
    public DmtLoadingLayout e;
    public KeepSurfaceTextureView f;
    public Aweme g;
    public C13ZT h;
    public int j;
    public boolean k;
    public final DuetModel l;

    @Override // X.C868910Xw6, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/commerce_challenge_impl/duet/ChallengeTaskDuetItemFragment";
    }

    @Override // X.C868910Xw6, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ChallengeTaskDuetItemFragment";
    }

    public C1323330kQq() {
        DuetModel duetModel = C1297270jko.LIZ().LIZ;
        this.l = duetModel == null ? new DuetModel() : duetModel;
    }

    public final void playVideo() throws NumberFormatException {
        Aweme aweme;
        Video video;
        if (this.h != null && (aweme = this.g) != null && aweme.getVideo() != null) {
            Aweme aweme2 = this.g;
            if (aweme2 == null || (video = aweme2.getVideo()) == null) {
                video = new Video();
            }
            C13ZT c13zt = this.h;
            if (c13zt != null) {
                c13zt.LJI("challenge_task_duet", video);
            }
            View view = this.c;
            if (view != null) {
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0kQr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DmtLoadingLayout dmtLoadingLayout;
                        C1323330kQq c1323330kQq = this.a;
                        if (!c1323330kQq.k && (dmtLoadingLayout = c1323330kQq.e) != null) {
                            dmtLoadingLayout.setVisibility(0);
                        }
                    }
                }, 300L);
                return;
            }
            return;
        }
        DmtLoadingLayout dmtLoadingLayout = this.e;
        if (dmtLoadingLayout != null) {
            dmtLoadingLayout.setVisibility(8);
        }
    }

    @Override // X.C868910Xw6, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        AnimatedImageView animatedImageView = this.d;
        if (animatedImageView != null) {
            animatedImageView.setVisibility(8);
        }
    }

    @Override // X.C868910Xw6, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(MediaError mediaError) {
        DmtLoadingLayout dmtLoadingLayout = this.e;
        if (dmtLoadingLayout != null) {
            dmtLoadingLayout.setVisibility(8);
        }
        AnimatedImageView animatedImageView = this.d;
        if (animatedImageView != null) {
            animatedImageView.setVisibility(0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        C13ZT c13zt = new C13ZT();
        this.h = c13zt;
        c13zt.c.add(this);
        ISimplifyPlayer iSimplifyPlayer = c13zt.a;
        if (iSimplifyPlayer != null) {
            iSimplifyPlayer.setOnUIPlayListener(c13zt.j);
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            i = arguments.getInt("position");
        } else {
            i = 0;
        }
        this.j = i;
    }

    @Override // X.C868910Xw6, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        String aid;
        String shootWay;
        this.k = true;
        DmtLoadingLayout dmtLoadingLayout = this.e;
        if (dmtLoadingLayout != null) {
            dmtLoadingLayout.setVisibility(8);
        }
        AnimatedImageView animatedImageView = this.d;
        if (animatedImageView != null) {
            animatedImageView.setVisibility(8);
        }
        Aweme aweme = this.g;
        String str = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        DuetModel duetModel = this.l;
        String shootWay2 = null;
        if (duetModel != null) {
            shootWay = duetModel.getShootWay();
        } else {
            shootWay = null;
        }
        if (TextUtils.equals("challenge", shootWay)) {
            str = "challenge_duet";
        } else {
            DuetModel duetModel2 = this.l;
            if (duetModel2 != null) {
                shootWay2 = duetModel2.getShootWay();
            }
            if (TextUtils.equals("task_platform", shootWay2)) {
                str = "task_duet";
            }
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("item_id", aid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("dm_duet_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce_challenge_impl.duet.ChallengeTaskDuetItemFragment", "com.ss.android.ugc.aweme.commerce_challenge_impl.duet.ChallengeTaskDuetItemFragment", "mobPlay", "(Ljava/lang/String;)V", "0");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, final ViewGroup viewGroup, Bundle bundle) throws NumberFormatException {
        AnimatedImageView animatedImageView;
        DmtLoadingLayout dmtLoadingLayout;
        KeepSurfaceTextureView keepSurfaceTextureView;
        C13ZT c13zt;
        Video video;
        UrlModel dynamicCover;
        List<String> urlList;
        Context context;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.c == null) {
            this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1dca, viewGroup, false);
        }
        View view = this.c;
        String str = null;
        if (view != null) {
            animatedImageView = (AnimatedImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lfl);
        } else {
            animatedImageView = null;
        }
        this.d = animatedImageView;
        View view2 = this.c;
        if (view2 != null) {
            dmtLoadingLayout = (DmtLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.pws);
        } else {
            dmtLoadingLayout = null;
        }
        this.e = dmtLoadingLayout;
        View view3 = this.c;
        if (view3 != null) {
            keepSurfaceTextureView = (KeepSurfaceTextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._4bi_res_0x7f0ac4e6);
        } else {
            keepSurfaceTextureView = null;
        }
        this.f = keepSurfaceTextureView;
        View view4 = this.c;
        if (view4 != null) {
            AnimatedImageView animatedImageView2 = this.d;
            if (animatedImageView2 != null) {
                context = animatedImageView2.getContext();
            } else {
                context = null;
            }
            final int iDip2Px = (int) UIUtils.dip2Px(context, 8.0f);
            view4.setOutlineProvider(new ViewOutlineProvider(iDip2Px) { // from class: X.08L5
                public final int LIZ;

                {
                    this.LIZ = iDip2Px;
                }

                @Override // android.view.ViewOutlineProvider
                public final void getOutline(View view5, Outline outline) {
                    Intrinsics.checkNotNullParameter(view5, "view");
                    Intrinsics.checkNotNullParameter(outline, "outline");
                    outline.setRoundRect(0, 0, view5.getWidth(), view5.getHeight(), this.LIZ);
                }
            });
        }
        View view5 = this.c;
        if (view5 != null) {
            view5.setClipToOutline(true);
        }
        C13ZT c13zt2 = this.h;
        if (c13zt2 != null) {
            c13zt2.LJII(this.f);
        }
        View view6 = this.c;
        if (view6 != null) {
            view6.setTag(Integer.valueOf(this.j));
        }
        View view7 = this.c;
        if (view7 != null) {
            TimonTransmit.android_view_View_post(view7, new Runnable() { // from class: X.0Qeo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int measuredWidth;
                    Context context2;
                    if (viewGroup != null) {
                        View view8 = this.c;
                        if (view8 != null) {
                            measuredWidth = view8.getMeasuredWidth();
                        } else {
                            measuredWidth = 0;
                        }
                        View view9 = this.c;
                        if (view9 != null) {
                            context2 = view9.getContext();
                        } else {
                            context2 = null;
                        }
                        int screenWidth = (ScreenUtils.getScreenWidth(context2) - measuredWidth) / 2;
                        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                        layoutParams2.leftMargin = screenWidth;
                        layoutParams2.rightMargin = screenWidth;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams2);
                    }
                }
            });
        }
        Aweme aweme = this.g;
        if (aweme != null && (video = aweme.getVideo()) != null && (dynamicCover = video.getDynamicCover()) != null && (urlList = dynamicCover.getUrlList()) != null) {
            str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        }
        if (!TextUtils.isEmpty(str)) {
            FrescoHelper.LJIILIIL(this.d, str, 1, 1);
        }
        if (this.j == 0 && (c13zt = this.h) != null && !c13zt.LIZIZ()) {
            playVideo();
        }
        return this.c;
    }
}
