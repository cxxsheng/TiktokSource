package X;

import Y.AObserverS277S0100000_51;
import android.util.Pair;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerSetting;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerInfo;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerOpr;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HOh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361201HOh implements C1HOZ {
    public final LifecycleOwner LIZ;
    public final C0ZVG LIZIZ;
    public final String LIZJ;
    public C1HOS LIZLLL;
    public int LJ;
    public final AObserverS277S0100000_51 LJFF;
    public final AObserverS277S0100000_51 LJI;

    public final C1HOT LJ() {
        C1HOT gameStickerServiceV2 = null;
        try {
            ILiveService iLiveService = (ILiveService) ServiceManager.getService(ILiveService.class);
            if (iLiveService != null) {
                gameStickerServiceV2 = iLiveService.getGameStickerServiceV2();
                return gameStickerServiceV2;
            }
        } catch (AbstractMethodError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.gam10.layoutstategy.LivePreviewPortraitLayoutStrategy", "service", "java/lang/AbstractMethodError", ProfileManager.VERSION);
        }
        return gameStickerServiceV2;
    }

    public final void LIZIZ() {
        InterfaceC903120ZOh interfaceC903120ZOhMultiRenderController;
        C903450ZPo c903450ZPoLIZLLL;
        MutableLiveData<Integer> mutableLiveData;
        LIZJ("detach");
        this.LIZLLL = null;
        this.LJ = 0;
        this.LIZIZ.f2669t.removeObserver(this.LJFF);
        ILivePlayerClient iLivePlayerClient = this.LIZIZ.c;
        if (iLivePlayerClient != null && (interfaceC903120ZOhMultiRenderController = iLivePlayerClient.multiRenderController()) != null && (c903450ZPoLIZLLL = interfaceC903120ZOhMultiRenderController.LIZLLL()) != null && (mutableLiveData = c903450ZPoLIZLLL.LIZIZ) != null) {
            mutableLiveData.removeObserver(this.LJI);
        }
    }

    public final void LIZLLL() {
        int top;
        int iIntValue;
        int measuredHeight;
        int measuredWidth;
        int iIntValue2;
        IRenderView renderView;
        Pair<Integer, Integer> measuredSize;
        Integer num;
        InterfaceC903120ZOh interfaceC903120ZOhMultiRenderController;
        InterfaceC903120ZOh interfaceC903120ZOhMultiRenderController2;
        C903450ZPo c903450ZPoLIZLLL;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        C0ZVG c0zvg = this.LIZIZ;
        ILivePlayerClient iLivePlayerClient = c0zvg.c;
        if (iLivePlayerClient != null && (interfaceC903120ZOhMultiRenderController = iLivePlayerClient.multiRenderController()) != null && interfaceC903120ZOhMultiRenderController.isEnable()) {
            ILivePlayerClient iLivePlayerClient2 = c0zvg.c;
            if (iLivePlayerClient2 != null && (interfaceC903120ZOhMultiRenderController2 = iLivePlayerClient2.multiRenderController()) != null && (c903450ZPoLIZLLL = interfaceC903120ZOhMultiRenderController2.LIZLLL()) != null && (mutableLiveData = c903450ZPoLIZLLL.LIZIZ) != null && (value = mutableLiveData.getValue()) != null) {
                iIntValue2 = value.intValue();
            } else {
                iIntValue2 = -1;
            }
        } else {
            ILivePlayerPosition iLivePlayerPosition = c0zvg.s;
            if (iLivePlayerPosition != null) {
                top = iLivePlayerPosition.getTop();
            } else {
                top = 0;
            }
            LivePlayerView livePlayerView = c0zvg.b;
            if (livePlayerView != null && (renderView = livePlayerView.getRenderView()) != null && (measuredSize = renderView.getMeasuredSize()) != null && (num = (Integer) measuredSize.second) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            LivePlayerView livePlayerView2 = c0zvg.b;
            if (livePlayerView2 != null) {
                measuredHeight = livePlayerView2.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
            LivePlayerView livePlayerView3 = c0zvg.b;
            if (livePlayerView3 != null) {
                measuredWidth = livePlayerView3.getMeasuredWidth();
            } else {
                measuredWidth = 0;
            }
            if (top != 0 && iIntValue != 0 && measuredHeight != iIntValue && measuredWidth <= measuredHeight) {
                iIntValue2 = top + iIntValue;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("marginTop:");
                sb.append(top);
                sb.append(", renderViewHeight:");
                sb.append(iIntValue);
                sb.append(", playerViewHeight:");
                sb.append(measuredHeight);
                sb.append(", playerViewWidth:");
                sb.append(measuredWidth);
                LIZJ(StringBuilderCache.release(sb));
                iIntValue2 = -1;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("calculateMarinTop:");
        sb2.append(iIntValue2);
        sb2.append(' ');
        sb2.append(this.LJ);
        LIZJ(StringBuilderCache.release(sb2));
        if (iIntValue2 != this.LJ && iIntValue2 > 0) {
            this.LJ = iIntValue2;
            C1HOS c1hos = this.LIZLLL;
            if (c1hos != null) {
                c1hos.LJFF(true);
            }
            C1HOS c1hos2 = this.LIZLLL;
            if (c1hos2 != null) {
                c1hos2.LIZIZ(iIntValue2, 0);
            }
        }
    }

    public final void LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append(" preview portrait LayoutStrategy ");
        sb.append(str);
        C1EWD.LIZJ(3, "LayoutStrategyPreview", StringBuilderCache.release(sb));
    }

    @Override // X.C1HOZ
    public final void LIZ(GameStickerInfo info, int i) {
        Intrinsics.checkNotNullParameter(info, "info");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestLayout operate:");
        sb.append(info.LIZJ);
        sb.append(" code:");
        sb.append(i);
        LIZJ(StringBuilderCache.release(sb));
        GameStickerOpr gameStickerOpr = info.LIZJ;
        if (gameStickerOpr != GameStickerOpr.CREATE && gameStickerOpr != GameStickerOpr.REFRESH) {
            if (gameStickerOpr == GameStickerOpr.DESTROY) {
                C1HOS c1hos = this.LIZLLL;
                if (c1hos != null) {
                    c1hos.setSize(0, 0);
                }
                C1HOS c1hos2 = this.LIZLLL;
                if (c1hos2 != null) {
                    c1hos2.LJIIIZ();
                    return;
                }
                return;
            }
            return;
        }
        LIZLLL();
        C1HOT c1hotLJ = LJ();
        if (c1hotLJ != null) {
            c1hotLJ.getSetting();
            C2361171HOe c2361171HOeLJI = GameStickerSetting.LIZ.LJI(i);
            if (c2361171HOeLJI != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("requestLayout invisible code ");
                sb2.append(c2361171HOeLJI);
                LIZJ(StringBuilderCache.release(sb2));
                C1HOS c1hos3 = this.LIZLLL;
                if (c1hos3 != null) {
                    c1hos3.setSize(0, 0);
                }
                C1HOS c1hos4 = this.LIZLLL;
                if (c1hos4 == null) {
                    return;
                }
                c1hos4.LJIIIZ();
                return;
            }
        }
        C1HOT c1hotLJ2 = LJ();
        if (c1hotLJ2 == null) {
            return;
        }
        c1hotLJ2.LIZLLL();
        kotlin.Pair<Integer, Integer> pairLIZ = C903260ZOv.LIZ.LIZ(info);
        C1HOS c1hos5 = this.LIZLLL;
        if (c1hos5 != null) {
            c1hos5.setSize(pairLIZ.getFirst().intValue(), pairLIZ.getSecond().intValue());
        }
        C1HOS c1hos6 = this.LIZLLL;
        if (c1hos6 == null) {
            return;
        }
        c1hos6.LJIIIZ();
    }

    public C2361201HOh(LifecycleOwner owner, C0ZVG previewPlayerContext, String roomId) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(previewPlayerContext, "previewPlayerContext");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = owner;
        this.LIZIZ = previewPlayerContext;
        this.LIZJ = roomId;
        this.LJ = -1;
        this.LJFF = new AObserverS277S0100000_51(this, 17);
        this.LJI = new AObserverS277S0100000_51(this, 16);
    }
}
