package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.feed.manager.IInteractFeedViewListener;
import com.bytedance.android.livesdkapi.feed.manager.ILivePreviewKtvComponentWidget;
import com.bytedance.android.livesdkapi.feed.manager.ISingleBroadcastPreviewKtvComponent;
import com.bytedance.android.livesdkapi.ktv.IKtvComponentFeedView;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QAj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C670180QAj implements ILivePreviewKtvComponentWidget {
    public final View LIZ;
    public final ISingleBroadcastPreviewKtvComponent LIZIZ;
    public IKtvComponentFeedView LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public IRoom LJFF;
    public final C670170QAi LJI;

    @Override // com.bytedance.android.livesdkapi.feed.manager.ILivePreviewKtvComponentWidget
    public final void unBind() {
        IKtvComponentFeedView iKtvComponentFeedView = this.LIZJ;
        if (iKtvComponentFeedView != null) {
            iKtvComponentFeedView.reset();
        }
        this.LIZJ = null;
        this.LIZLLL = false;
        this.LJ = false;
        ISingleBroadcastPreviewKtvComponent iSingleBroadcastPreviewKtvComponent = this.LIZIZ;
        if (iSingleBroadcastPreviewKtvComponent != null) {
            iSingleBroadcastPreviewKtvComponent.unregisterFeedViewListener(this.LJI);
        }
    }

    public final void LIZIZ() {
        View view;
        ISingleBroadcastPreviewKtvComponent iSingleBroadcastPreviewKtvComponent;
        View view2;
        if (this.LIZJ != null && (iSingleBroadcastPreviewKtvComponent = this.LIZIZ) != null && iSingleBroadcastPreviewKtvComponent.getFeedView() != null) {
            Object obj = this.LIZJ;
            if ((obj instanceof View) && (view2 = (View) obj) != null) {
                view2.setAlpha(0.0f);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkInteractFeedViewVisible.MvKtv.hide KtvComponent.");
            sb.append(this.LIZJ);
            ALogger.d("LivePreviewKtvComponentWidget", StringBuilderCache.release(sb));
            return;
        }
        Object obj2 = this.LIZJ;
        if ((obj2 instanceof View) && (view = (View) obj2) != null) {
            view.setAlpha(1.0f);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkInteractFeedViewVisible.MvKtv.show KtvComponent.");
        sb2.append(this.LIZJ);
        ALogger.d("LivePreviewKtvComponentWidget", StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.android.livesdkapi.feed.manager.ILivePreviewKtvComponentWidget
    public final void onBind(IRoom room) {
        List<Long> playModes;
        Intrinsics.checkNotNullParameter(room, "room");
        IKtvComponentFeedView iKtvComponentFeedView = this.LIZJ;
        if (iKtvComponentFeedView != null) {
            iKtvComponentFeedView.reset();
        }
        ISingleBroadcastPreviewKtvComponent iSingleBroadcastPreviewKtvComponent = this.LIZIZ;
        if (iSingleBroadcastPreviewKtvComponent != null) {
            iSingleBroadcastPreviewKtvComponent.registerFeedViewListener(this.LJI);
        }
        this.LJFF = room;
        ILinkerDetail linkerDetail = room.getLinkerDetail();
        if (linkerDetail != null && (playModes = linkerDetail.getPlayModes()) != null && playModes.contains(21L)) {
            LIZ(room, "opt");
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0QAi] */
    public C670180QAj(View containerView, ISingleBroadcastPreviewKtvComponent iSingleBroadcastPreviewKtvComponent) {
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LIZ = containerView;
        this.LIZIZ = iSingleBroadcastPreviewKtvComponent;
        this.LJI = new IInteractFeedViewListener() { // from class: X.0QAi
            @Override // com.bytedance.android.livesdkapi.feed.manager.IInteractFeedViewListener
            public final void onKtvVideoStateChange(VideoStateSeiData videoSei) {
                Intrinsics.checkNotNullParameter(videoSei, "videoSei");
                C670180QAj c670180QAj = this.LIZ;
                if (c670180QAj.LIZLLL) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onKtvVideoStateChange.MvKtv.hide KtvComponent.");
                    sb.append(this.LIZ.LIZJ);
                    ALogger.d("LivePreviewKtvComponentWidget", StringBuilderCache.release(sb));
                    return;
                }
                IKtvComponentFeedView iKtvComponentFeedView = c670180QAj.LIZJ;
                if (iKtvComponentFeedView != null) {
                    iKtvComponentFeedView.onKtvVideoStateChange(videoSei);
                }
                this.LIZ.LIZIZ();
            }

            @Override // com.bytedance.android.livesdkapi.feed.manager.IInteractFeedViewListener
            public final void onSeiUpdateRaw(String sei) {
                IRoom iRoom;
                Intrinsics.checkNotNullParameter(sei, "sei");
                C670180QAj c670180QAj = this.LIZ;
                if (c670180QAj.LIZLLL) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onSeiUpdateRaw.MvKtv.hide KtvComponent.");
                    sb.append(this.LIZ.LIZJ);
                    ALogger.d("LivePreviewKtvComponentWidget", StringBuilderCache.release(sb));
                    return;
                }
                if (!c670180QAj.LJ && (iRoom = c670180QAj.LJFF) != null) {
                    c670180QAj.LIZ(iRoom, "sei");
                }
                IKtvComponentFeedView iKtvComponentFeedView = this.LIZ.LIZJ;
                if (iKtvComponentFeedView != null) {
                    iKtvComponentFeedView.LJIILJJIL(sei);
                }
                this.LIZ.LIZIZ();
            }

            @Override // com.bytedance.android.livesdkapi.feed.manager.IInteractFeedViewListener
            public final void updateSceneByVer(SeiAppData seiAppData) {
                View view;
                Intrinsics.checkNotNullParameter(seiAppData, "seiAppData");
                if (seiAppData.LJIILIIL() == 3 && seiAppData.LJIIIIZZ() == 9) {
                    Object obj = this.LIZ.LIZJ;
                    if ((obj instanceof View) && (view = (View) obj) != null) {
                        view.setAlpha(0.0f);
                    }
                    this.LIZ.LIZLLL = true;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("updateSceneByVer.MvKtv.hide KtvComponent.");
                    sb.append(this.LIZ.LIZJ);
                    ALogger.d("LivePreviewKtvComponentWidget", StringBuilderCache.release(sb));
                    return;
                }
                this.LIZ.LIZLLL = false;
            }
        };
    }

    public final void LIZ(IRoom iRoom, String str) {
        InterfaceC670190QAk ktvComponentFeedViewService;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindKtvComponentFeedView, source: ");
        sb.append(str);
        ALogger.i("LivePreviewKtvComponentWidget", StringBuilderCache.release(sb));
        this.LJ = true;
        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
        IKtvComponentFeedView ktvComponentFeedView = null;
        if (iKtvService != null && (ktvComponentFeedViewService = iKtvService.getKtvComponentFeedViewService()) != null) {
            ktvComponentFeedView = ktvComponentFeedViewService.getKtvComponentFeedView();
        }
        this.LIZJ = ktvComponentFeedView;
        if (ktvComponentFeedView != null) {
            ktvComponentFeedView.updateRoom(iRoom);
        }
        IKtvComponentFeedView iKtvComponentFeedView = this.LIZJ;
        if (iKtvComponentFeedView != null) {
            View view = this.LIZ;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-1, -2);
            layoutParams.leftToLeft = 0;
            layoutParams.rightToRight = 0;
            layoutParams.topToTop = 0;
            iKtvComponentFeedView.LJJLJ((ViewGroup) view, layoutParams);
        }
    }
}
