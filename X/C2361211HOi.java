package X;

import Y.AObserverS277S0100000_51;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.platformplayer.layout.ILivePlayerPosition;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerSetting;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerInfo;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerOpr;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerScene;
import com.bytedance.android.livesdkapi.model.LayoutEvent;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HOi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361211HOi implements C1HOZ {
    public final LifecycleOwner LIZ;
    public final C0ZVG LIZIZ;
    public final String LIZJ;
    public C1HOS LIZLLL;
    public int LJ;
    public IRenderView LJFF;
    public final AObserverS277S0100000_51 LJI;
    public final C2361361HOx LJII;

    public final C1HOT LJ() {
        C1HOT gameStickerServiceV2 = null;
        try {
            ILiveService iLiveService = (ILiveService) ServiceManager.getService(ILiveService.class);
            if (iLiveService != null) {
                gameStickerServiceV2 = iLiveService.getGameStickerServiceV2();
                return gameStickerServiceV2;
            }
        } catch (AbstractMethodError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.gam10.layoutstategy.LivePreviewFoldScreenLayoutStrategy", "service", "java/lang/AbstractMethodError", ProfileManager.VERSION);
        }
        return gameStickerServiceV2;
    }

    public final void LIZIZ() {
        InterfaceC903120ZOh interfaceC903120ZOhMultiRenderController;
        C903450ZPo c903450ZPoLIZLLL;
        MutableLiveData<Integer> mutableLiveData;
        C183O c183oLJFF;
        LIZJ("detach");
        this.LIZLLL = null;
        C1HOT c1hotLJ = LJ();
        if (c1hotLJ != null && (c183oLJFF = c1hotLJ.LJFF(GameStickerScene.PREVIEW)) != null) {
            c183oLJFF.dl1(null);
            c183oLJFF.el1(null);
            c183oLJFF.g = null;
            c183oLJFF.li0(this.LIZ);
        }
        ILivePlayerClient iLivePlayerClient = this.LIZIZ.c;
        if (iLivePlayerClient != null && (interfaceC903120ZOhMultiRenderController = iLivePlayerClient.multiRenderController()) != null && (c903450ZPoLIZLLL = interfaceC903120ZOhMultiRenderController.LIZLLL()) != null && (mutableLiveData = c903450ZPoLIZLLL.LIZIZ) != null) {
            mutableLiveData.removeObserver(this.LJI);
        }
        IRenderView iRenderView = this.LJFF;
        if (iRenderView != null) {
            iRenderView.LIZ(this.LJII);
        }
        this.LJFF = null;
    }

    public final void LIZLLL() {
        Pair<Integer, Integer> pairZk1;
        int top;
        int iIntValue;
        int measuredHeight;
        int measuredWidth;
        int iIntValue2;
        IRenderView renderView;
        android.util.Pair<Integer, Integer> measuredSize;
        Integer num;
        InterfaceC903120ZOh interfaceC903120ZOhMultiRenderController;
        InterfaceC903120ZOh interfaceC903120ZOhMultiRenderController2;
        C903450ZPo c903450ZPoLIZLLL;
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        C183O c183oLJFF;
        C183O c183oLJFF2;
        C1HOT c1hotLJ = LJ();
        C903060ZOb c903060ZOb = null;
        if (c1hotLJ != null && (c183oLJFF2 = c1hotLJ.LJFF(GameStickerScene.PREVIEW)) != null) {
            pairZk1 = c183oLJFF2.Zk1();
        } else {
            pairZk1 = null;
        }
        C1HOT c1hotLJ2 = LJ();
        if (c1hotLJ2 != null && (c183oLJFF = c1hotLJ2.LJFF(GameStickerScene.PREVIEW)) != null) {
            c903060ZOb = c183oLJFF.f;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onOutputParamChange params:");
        sb.append(pairZk1);
        sb.append(' ');
        sb.append(c903060ZOb);
        LIZJ(StringBuilderCache.release(sb));
        if (pairZk1 != null) {
            C1HOS c1hos = this.LIZLLL;
            if (c1hos != null) {
                c1hos.setSize(pairZk1.getFirst().intValue(), pairZk1.getSecond().intValue());
            }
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
                if (top != 0 && iIntValue != 0 && measuredHeight != iIntValue) {
                    iIntValue2 = top + iIntValue;
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("marginTop:");
                    sb2.append(top);
                    sb2.append(", renderViewHeight:");
                    sb2.append(iIntValue);
                    sb2.append(", playerViewHeight:");
                    sb2.append(measuredHeight);
                    sb2.append(", playerViewWidth:");
                    sb2.append(measuredWidth);
                    LIZJ(StringBuilderCache.release(sb2));
                    iIntValue2 = -1;
                }
            }
            if (iIntValue2 != this.LJ && iIntValue2 > 0) {
                this.LJ = iIntValue2;
                C1HOS c1hos2 = this.LIZLLL;
                if (c1hos2 != null) {
                    c1hos2.LJFF(true);
                }
                C1HOS c1hos3 = this.LIZLLL;
                if (c1hos3 != null) {
                    c1hos3.LIZIZ(iIntValue2, 0);
                }
            }
            C1HOS c1hos4 = this.LIZLLL;
            if (c1hos4 != null) {
                c1hos4.LJIIIZ();
                return;
            }
            return;
        }
        if (c903060ZOb != null) {
            C1HOS c1hos5 = this.LIZLLL;
            if (c1hos5 != null) {
                c1hos5.LIZIZ((int) c903060ZOb.LJFF, (int) c903060ZOb.LJ);
            }
            C1HOS c1hos6 = this.LIZLLL;
            if (c1hos6 != null) {
                c1hos6.setSize((int) c903060ZOb.LJI, (int) c903060ZOb.LJII);
            }
            C1HOS c1hos7 = this.LIZLLL;
            if (c1hos7 == null) {
                return;
            }
            c1hos7.LJIIIZ();
            return;
        }
        C1HOS c1hos8 = this.LIZLLL;
        if (c1hos8 != null) {
            c1hos8.setSize(0, 0);
        }
        C1HOS c1hos9 = this.LIZLLL;
        if (c1hos9 == null) {
            return;
        }
        c1hos9.LJIIIZ();
    }

    public final void LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append(" preview fold screen LayoutStrategy ");
        sb.append(str);
        C1EWD.LIZJ(3, "LayoutStrategyPreview", StringBuilderCache.release(sb));
    }

    @Override // X.C1HOZ
    public final void LIZ(GameStickerInfo info, int i) {
        C183O c183oLJFF;
        Intrinsics.checkNotNullParameter(info, "info");
        C1HOT c1hotLJ = LJ();
        if (c1hotLJ == null || (c183oLJFF = c1hotLJ.LJFF(GameStickerScene.PREVIEW)) == null) {
            return;
        }
        c1hotLJ.getSetting();
        GameStickerSetting gameStickerSetting = GameStickerSetting.LIZ;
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
                c183oLJFF.dl1(null);
                C0ZVG c0zvg = this.LIZIZ;
                ((InterfaceC1616790s4A) c0zvg.x.LIZ(c0zvg, C0ZVG.y[2])).LIZ(new LayoutEvent("GameStickerDestroy"));
                return;
            }
            return;
        }
        C1HOT c1hotLJ2 = LJ();
        if (c1hotLJ2 != null) {
            c1hotLJ2.getSetting();
            C2361171HOe c2361171HOeLJI = gameStickerSetting.LJI(i);
            if (c2361171HOeLJI != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("requestLayout invisible code ");
                sb2.append(c2361171HOeLJI);
                LIZJ(StringBuilderCache.release(sb2));
                c183oLJFF.dl1(null);
                C0ZVG c0zvg2 = this.LIZIZ;
                ((InterfaceC1616790s4A) c0zvg2.x.LIZ(c0zvg2, C0ZVG.y[2])).LIZ(new LayoutEvent("GameStickerHide"));
                return;
            }
        }
        c183oLJFF.dl1(new C903220ZOr(gameStickerSetting.LJFF(info).ordinal(), info.LIZLLL.getWidth(), info.LIZLLL.getHeight()));
        C0ZVG c0zvg3 = this.LIZIZ;
        ((InterfaceC1616790s4A) c0zvg3.x.LIZ(c0zvg3, C0ZVG.y[2])).LIZ(new LayoutEvent("GameStickerCreateOrRefresh"));
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1HOx] */
    public C2361211HOi(LifecycleOwner owner, C0ZVG previewPlayerContext, String roomId) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(previewPlayerContext, "previewPlayerContext");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = owner;
        this.LIZIZ = previewPlayerContext;
        this.LIZJ = roomId;
        this.LJ = -1;
        this.LJI = new AObserverS277S0100000_51(this, 15);
        this.LJII = new C0ZMM() { // from class: X.1HOx
            @Override // X.C0ZMM
            public final void LIZ(int i, int i2, int i3, int i4) {
                this.LIZ.LIZJ("render view layout change");
                this.LIZ.LIZLLL();
            }
        };
    }
}
