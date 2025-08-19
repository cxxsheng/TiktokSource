package com.bytedance.android.gamecp_business_impl.service.playcard;

import X.C1674880tZr;
import X.InterfaceC1674860tZp;
import X.InterfaceC1674890tZs;
import X.InterfaceC1678060tez;
import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonConfig;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class GameHorizonViewController implements InterfaceC1674860tZp {
    public final InterfaceC1674890tZs LIZ;
    public final Context LIZIZ;
    public final Aweme LIZJ;
    public final ViewGroup LIZLLL;
    public final InterfaceC1674860tZp LJ;
    public final int LJFF;
    public CommonHorizonView LJI;
    public final ArrayList<InterfaceC1678060tez> LJII;
    public HorizonScaleType LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;

    @Override // X.InterfaceC1674860tZp
    public final long getCurrentPosition() {
        InterfaceC1674860tZp interfaceC1674860tZp = this.LJ;
        if (interfaceC1674860tZp != null) {
            return interfaceC1674860tZp.getCurrentPosition();
        }
        return 0L;
    }

    @Override // X.InterfaceC1674860tZp
    public final String getScaleType() {
        if (this.LJIIIIZZ == HorizonScaleType.CENTER_CROP) {
            return "fill";
        }
        return "fit";
    }

    @Override // X.InterfaceC1674860tZp
    public final void pause() {
        CommonHorizonView commonHorizonView = this.LJI;
        if (commonHorizonView != null) {
            commonHorizonView.pauseLoop();
        }
        InterfaceC1674860tZp interfaceC1674860tZp = this.LJ;
        if (interfaceC1674860tZp != null) {
            interfaceC1674860tZp.pause();
        }
    }

    @Override // X.InterfaceC1674860tZp
    public final void stop() {
        CommonHorizonView commonHorizonView = this.LJI;
        if (commonHorizonView != null) {
            commonHorizonView.stopLoop();
        }
        InterfaceC1674860tZp interfaceC1674860tZp = this.LJ;
        if (interfaceC1674860tZp != null) {
            interfaceC1674860tZp.stop();
        }
    }

    @Override // X.InterfaceC1674860tZp
    public final void play() {
        LIZLLL();
        CommonHorizonView commonHorizonView = this.LJI;
        if (commonHorizonView != null) {
            commonHorizonView.startLoop(false);
        }
        InterfaceC1674860tZp interfaceC1674860tZp = this.LJ;
        if (interfaceC1674860tZp != null) {
            interfaceC1674860tZp.play();
        }
    }

    @Override // X.InterfaceC1674860tZp
    public final void LIZJ() {
        LIZLLL();
        InterfaceC1674890tZs interfaceC1674890tZs = this.LIZ;
        if (interfaceC1674890tZs != null && interfaceC1674890tZs.LIZJ()) {
            CommonHorizonView commonHorizonView = this.LJI;
            if (commonHorizonView != null) {
                commonHorizonView.startLoop(false);
            }
        } else {
            CommonHorizonView commonHorizonView2 = this.LJI;
            if (commonHorizonView2 != null) {
                commonHorizonView2.pauseLoop();
            }
        }
        InterfaceC1674860tZp interfaceC1674860tZp = this.LJ;
        if (interfaceC1674860tZp != null) {
            interfaceC1674860tZp.LIZJ();
        }
    }

    @Override // X.InterfaceC1674860tZp
    public final void release() {
        VideoItemParams videoItemParams;
        int currentPosition;
        C1674880tZr c1674880tZr = InterfaceC1674890tZs.LIZ;
        InterfaceC1674890tZs interfaceC1674890tZs = this.LIZ;
        if (interfaceC1674890tZs != null) {
            videoItemParams = interfaceC1674890tZs.getVideoItemParams();
        } else {
            videoItemParams = null;
        }
        long currentPosition2 = getCurrentPosition();
        CommonHorizonView commonHorizonView = this.LJI;
        if (commonHorizonView != null) {
            currentPosition = commonHorizonView.getCurrentPosition();
        } else {
            currentPosition = 0;
        }
        c1674880tZr.getClass();
        if (videoItemParams != null) {
            HostProxy.getHostService().getHostVideoPlayerService().LJLL(currentPosition, currentPosition2, videoItemParams);
        }
        CommonHorizonView commonHorizonView2 = this.LJI;
        if (commonHorizonView2 != null) {
            commonHorizonView2.stopLoop();
            commonHorizonView2.unbind();
            commonHorizonView2.onDestroy();
        }
        InterfaceC1674860tZp interfaceC1674860tZp = this.LJ;
        if (interfaceC1674860tZp != null) {
            interfaceC1674860tZp.release();
        }
    }

    public final void LIZLLL() {
        FragmentActivity fragmentActivity;
        if (this.LJIIJ) {
            return;
        }
        this.LJIIJ = true;
        CommonHorizonConfig.Builder builder = new CommonHorizonConfig.Builder();
        builder.enterFrom(HorizonEnterFrom.GAME_PROMOTE);
        builder.clipPlayDuration(2000L);
        builder.scrollAnimationDuration(800L);
        builder.autoPlay(true);
        builder.showInnerProgressBar(true);
        builder.dragEnabled(true);
        builder.showStickerTag(false);
        builder.enableLoopPlay(this.LJIIIZ);
        builder.scaleType(this.LJIIIIZZ);
        builder.closeImgPreload(true);
        builder.initPosition(this.LJFF);
        CommonHorizonConfig commonHorizonConfigBuild = builder.build();
        CommonHorizonParams commonHorizonParams = new CommonHorizonParams();
        Activity activity = ViewUtils.getActivity(this.LIZIZ);
        if (activity instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) activity;
        } else {
            fragmentActivity = null;
        }
        commonHorizonParams.LIZIZ = fragmentActivity;
        commonHorizonParams.setLifecycleOwner(fragmentActivity);
        commonHorizonParams.setEventType("gamecp");
        commonHorizonConfigBuild.configProvider(AFLambdaS391S0000000_33.get$arr$(10));
        commonHorizonParams.setConfig(commonHorizonConfigBuild);
        CommonHorizonView commonHorizonView = new CommonHorizonView(this.LIZLLL, commonHorizonParams);
        commonHorizonView.setConfig(commonHorizonConfigBuild);
        commonHorizonView.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0tZq
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                Iterator<InterfaceC1678060tez> it = this.a.LJII.iterator();
                while (it.hasNext()) {
                    InterfaceC1678060tez next = it.next();
                    if (next != null) {
                        next.onItemSelected(i);
                    }
                }
            }
        });
        commonHorizonView.bind(new CommonHorizonModel(this.LIZJ, null, 6));
        this.LJI = commonHorizonView;
    }

    @Override // X.InterfaceC1674860tZp
    public final void seek(float f) {
        InterfaceC1674860tZp interfaceC1674860tZp = this.LJ;
        if (interfaceC1674860tZp != null) {
            interfaceC1674860tZp.seek(f);
        }
    }

    @Override // X.InterfaceC1674860tZp
    public final void setLoop(boolean z) {
        this.LJIIIZ = this.LJIIIZ;
    }

    @Override // X.InterfaceC1674860tZp
    public final void setMute(boolean z) {
        InterfaceC1674860tZp interfaceC1674860tZp = this.LJ;
        if (interfaceC1674860tZp != null) {
            interfaceC1674860tZp.setMute(z);
        }
    }

    @Override // X.InterfaceC1674860tZp
    public final void LIZ(String type) {
        HorizonScaleType horizonScaleType;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "fill")) {
            horizonScaleType = HorizonScaleType.CENTER_CROP;
        } else {
            horizonScaleType = HorizonScaleType.FIT_CENTER;
        }
        this.LJIIIIZZ = horizonScaleType;
    }

    @Override // X.InterfaceC1674860tZp
    public final void LIZIZ(InterfaceC1678060tez listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJII.add(listener);
        InterfaceC1674860tZp interfaceC1674860tZp = this.LJ;
        if (interfaceC1674860tZp != null) {
            interfaceC1674860tZp.LIZIZ(listener);
        }
    }

    public GameHorizonViewController(InterfaceC1674890tZs interfaceC1674890tZs, Context context, Aweme aweme, ViewGroup playCardContainerView, InterfaceC1674860tZp interfaceC1674860tZp, int i) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(playCardContainerView, "playCardContainerView");
        this.LIZ = interfaceC1674890tZs;
        this.LIZIZ = context;
        this.LIZJ = aweme;
        this.LIZLLL = playCardContainerView;
        this.LJ = interfaceC1674860tZp;
        this.LJFF = i;
        this.LJII = new ArrayList<>();
        this.LJIIIIZZ = HorizonScaleType.CENTER_CROP;
        this.LJIIIZ = true;
    }
}
