package X;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.host.BdpGameVideoService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.minigame.merge.appbase.service.protocol.media.MediaService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.component.nativeview.api.VideoModelWrap;
import com.minigame.merge.miniapp.component.nativeview.video.Events$OnVideoLogicEvent;
import com.minigame.merge.miniapp.video.view.CoreVideoView;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.tt.miniapphost.AppBrandLogger;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1CAy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2230331CAy extends C1CB4 {
    public final C1CCA c;
    public final C1CB7 d;
    public final VideoModelWrap e;
    public boolean f;
    public boolean g;
    public Runnable h;
    public final C2214981Bfp i;

    @Override // X.C1CB4, X.C1CBB
    public C1CB2 getPatchAdManager() {
        return null;
    }

    public final VideoModelWrap getVideoModel() {
        return this.e;
    }

    public final C1CCA getViewParent() {
        return this.c;
    }

    private final BdpAppContext getMiniAppContext() {
        return this.d.a;
    }

    @Override // X.C1CB4, X.C1CBB
    public String getPostRollAdUnitId() {
        return this.e.postRollAdUnitId;
    }

    @Override // X.C1CB4, X.C1CBB
    public String getPreRollAdUnitId() {
        return this.e.preRollAdUnitId;
    }

    public final C1CBH LIZJ() {
        int i = C1CBF.Z;
        final C1CB7 c1cb7 = this.d;
        getViewParent().getClass();
        return new C1CBF(this, c1cb7) { // from class: X.1CAh
            @Override // X.C1CBK
            public final void LJI(Events$OnVideoLogicEvent.Action action) {
                Intrinsics.checkNotNullParameter(action, "action");
                if (!this.i.e) {
                    return;
                }
                super.LJI(action);
                ((MediaService) this.D.getService(MediaService.class)).exitFullScreen(this.W);
                C496360JRv.LIZ(this.W);
                C1CCA viewParent = this.W.getViewParent();
                if (viewParent == null) {
                    return;
                }
                viewParent.addView(this.W, this.f4620Y);
                this.W.getId();
                throw null;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, c1cb7);
                Intrinsics.checkNotNull(this);
                Intrinsics.checkNotNull(c1cb7);
            }

            @Override // X.C1CBH
            public final void LJIJJLI(boolean z, Events$OnVideoLogicEvent.Action action) {
                Intrinsics.checkNotNullParameter(action, "action");
                if (z) {
                    LJFF(this.W.getVideoModel().direction, action);
                } else {
                    LJI(action);
                }
            }

            @Override // X.C1CBK
            public final void LJFF(int i2, Events$OnVideoLogicEvent.Action action) {
                Intrinsics.checkNotNullParameter(action, "action");
                super.LJFF(i2, action);
                if (i2 != 0) {
                    if (i2 != 90) {
                        ((MediaService) this.f4619X.a.getService(MediaService.class)).enterFullScreen(this.W, MediaService.ScreenOrientation.LANDSCAPE);
                    } else {
                        ((MediaService) this.f4619X.a.getService(MediaService.class)).enterFullScreen(this.W, MediaService.ScreenOrientation.REVERSE_LANDSCAPE);
                    }
                } else {
                    ((MediaService) this.f4619X.a.getService(MediaService.class)).enterFullScreen(this.W, MediaService.ScreenOrientation.PORTRAIT);
                }
                ViewGroup.LayoutParams layoutParams = this.W.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.minigame.merge.miniapp.view.webcore.AbsoluteLayout.LayoutParams");
                this.f4620Y = (C1CB3) layoutParams;
                FragmentActivity currentActivity = this.f4619X.a.getCurrentActivity();
                C2230331CAy c2230331CAy = this.W;
                if (currentActivity != null && c2230331CAy != null) {
                    C496360JRv.LIZ(c2230331CAy);
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(currentActivity.getWindow());
                    if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) {
                        ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView).addView(c2230331CAy, new ViewGroup.LayoutParams(-1, -1));
                    }
                }
            }
        };
    }

    public final void onEvent(C1CBU event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.a.b.onEvent(event);
    }

    @Override // X.C1CB4, X.C1CB8, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.com3.na.vi.VideoView", "com_minigame_merge_miniapp_component_nativeview_video_VideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(VideoModelWrap entity) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(entity, "entity");
        VideoModelWrap videoModelWrap = this.e;
        entity.videoPlayerId = videoModelWrap.videoPlayerId;
        videoModelWrap.direction = entity.direction;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if ((layoutParams instanceof C1CB3) && !((C1CB3) layoutParams).LIZLLL) {
            z = true;
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.minigame.merge.miniapp.view.webcore.AbsoluteLayout.LayoutParams");
            C1CB3 c1cb3 = (C1CB3) layoutParams;
            if (entity.hasPosition) {
                C2230341CAz c2230341CAz = entity.position;
                int i = c2230341CAz.LIZIZ;
                int i2 = c2230341CAz.LIZ;
                int webScrollX = i - this.c.getWebScrollX();
                int webScrollY = i2 - this.c.getWebScrollY();
                C2230341CAz c2230341CAz2 = entity.position;
                ((ViewGroup.LayoutParams) c1cb3).height = c2230341CAz2.LIZLLL;
                ((ViewGroup.LayoutParams) c1cb3).width = c2230341CAz2.LIZJ;
                c1cb3.LIZ = webScrollX;
                c1cb3.LIZIZ = webScrollY;
                z2 = true;
            } else {
                z2 = false;
            }
            if (entity.position.LJII) {
                c1cb3.getClass();
            }
            C2230341CAz c2230341CAz3 = entity.position;
            if (c2230341CAz3.LJI) {
                c1cb3.LIZJ = c2230341CAz3.LJ;
            } else if (z2) {
            }
            requestLayout();
        } else {
            z = false;
        }
        if (entity.hide) {
            if (getVisibility() == 0) {
                setVisibility(8);
                Events$OnVideoLogicEvent.Action action = Events$OnVideoLogicEvent.Action.PAUSE_BY_VISIBILITY_HIDE;
                C1CBH c1cbh = this.a;
                if (c1cbh != null) {
                    c1cbh.LJIILIIL(action);
                }
            }
        } else {
            C1CBH c1cbh2 = this.a;
            if (c1cbh2 != null) {
                CoreVideoView coreVideoView = c1cbh2.i;
                if (coreVideoView != null) {
                    coreVideoView.setObjectFit(entity.objectFit);
                } else {
                    AppBrandLogger.e("TTBaseVideoController", "updateShowStateError coreVideoView == null");
                }
                Bundle bundle = new Bundle();
                bundle.putSerializable("showState", entity);
                c1cbh2.LIZIZ(new C1CBA(203, bundle));
            }
            setVisibility(0);
            String path = entity.filePath;
            if (!TextUtils.isEmpty(path)) {
                Intrinsics.checkNotNullExpressionValue(path, "path");
                if (StringsKt__StringsJVMKt.startsWith$default(path, "ttfile", false, 2, null)) {
                    path = ((PathService) getMiniAppContext().getService(PathService.class)).toRealPath(path);
                }
            }
            entity.filePath = path;
            C1CBH c1cbh3 = this.a;
            if (c1cbh3 != null) {
                c1cbh3.LJIILJJIL(entity, false);
            }
            if (Intrinsics.areEqual("intertrust", entity.drmType)) {
                ((BdpGameVideoService) BdpManager.getInst().getService(BdpGameVideoService.class)).queryVideoFeature(241);
                BdpLogger.d("tmg_VideoView", "try to query video feature: intertrust drm.");
            }
        }
        if (z) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt("video_view_width", entity.position.LIZJ);
            bundle2.putInt("video_view_height", entity.position.LIZLLL);
            C1CBG videoController = getVideoController();
            videoController.getClass();
            videoController.LIZIZ(new C1CBA(309, bundle2));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1Bfp] */
    public C2230331CAy(C1CCA viewParent, C1CB7 mVideoComponent, VideoModelWrap videoModel) {
        super(mVideoComponent.a, viewParent.getContext());
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(mVideoComponent, "mVideoComponent");
        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
        this.c = viewParent;
        this.d = mVideoComponent;
        this.e = videoModel;
        this.i = new BroadcastReceiver() { // from class: X.1Bfp
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Context context, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                C2230331CAy c2230331CAy = this.LIZ;
                Events$OnVideoLogicEvent.Action action = Events$OnVideoLogicEvent.Action.PAUSE_BY_BECOMING_NOISY;
                C1CBH c1cbh = c2230331CAy.a;
                if (c1cbh != null) {
                    c1cbh.LJIILIIL(action);
                }
            }
        };
        if (getMiniAppContext().getCurrentActivity() != null) {
        } else {
            throw new RuntimeException("Activity is null.");
        }
    }
}
