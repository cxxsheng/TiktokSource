package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerSetting;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerInfo;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerOpr;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerScene;
import com.bytedance.android.livesdkapi.model.LayoutEvent;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HOj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361221HOj implements C1HOZ {
    public final LifecycleOwner LIZ;
    public final C0ZVG LIZIZ;
    public final String LIZJ;
    public C1HOS LIZLLL;
    public IRenderView LJ;
    public final C2361291HOq LJFF;

    public final C1HOT LIZLLL() {
        C1HOT gameStickerServiceV2 = null;
        try {
            ILiveService iLiveService = (ILiveService) ServiceManager.getService(ILiveService.class);
            if (iLiveService != null) {
                gameStickerServiceV2 = iLiveService.getGameStickerServiceV2();
                return gameStickerServiceV2;
            }
        } catch (AbstractMethodError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.gam10.layoutstategy.LivePreviewLandscapeLayoutStrategy", "service", "java/lang/AbstractMethodError", ProfileManager.VERSION);
        }
        return gameStickerServiceV2;
    }

    public final void LIZIZ() {
        C183O c183oLJFF;
        this.LIZLLL = null;
        C1HOT c1hotLIZLLL = LIZLLL();
        if (c1hotLIZLLL != null && (c183oLJFF = c1hotLIZLLL.LJFF(GameStickerScene.PREVIEW)) != null) {
            c183oLJFF.c = null;
            c183oLJFF.JZ0(null);
        }
        IRenderView iRenderView = this.LJ;
        if (iRenderView != null) {
            iRenderView.LIZ(this.LJFF);
        }
        this.LJ = null;
    }

    public final void LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append(" preview landscape LayoutStrategy ");
        sb.append(str);
        C1EWD.LIZJ(3, "LayoutStrategyPreview", StringBuilderCache.release(sb));
    }

    @Override // X.C1HOZ
    public final void LIZ(GameStickerInfo info, int i) {
        C183O c183oLJFF;
        Intrinsics.checkNotNullParameter(info, "info");
        LIZJ("requestLayout");
        C1HOT c1hotLIZLLL = LIZLLL();
        if (c1hotLIZLLL == null || (c183oLJFF = c1hotLIZLLL.LJFF(GameStickerScene.PREVIEW)) == null) {
            return;
        }
        c1hotLIZLLL.getSetting();
        GameStickerSetting gameStickerSetting = GameStickerSetting.LIZ;
        if (!gameStickerSetting.LIZ(info.getStickerType())) {
            LIZJ("requestLayout not enable landscape");
            return;
        }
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
                c183oLJFF.c = null;
                C0ZVG c0zvg = this.LIZIZ;
                ((InterfaceC1616790s4A) c0zvg.x.LIZ(c0zvg, C0ZVG.y[2])).LIZ(new LayoutEvent("GameStickerDestroy"));
                return;
            }
            return;
        }
        C2361171HOe c2361171HOeLJI = gameStickerSetting.LJI(i);
        if (c2361171HOeLJI != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("requestLayout invisible code:");
            sb2.append(c2361171HOeLJI);
            LIZJ(StringBuilderCache.release(sb2));
            c183oLJFF.c = null;
            C0ZVG c0zvg2 = this.LIZIZ;
            ((InterfaceC1616790s4A) c0zvg2.x.LIZ(c0zvg2, C0ZVG.y[2])).LIZ(new LayoutEvent("GameStickerHide"));
            return;
        }
        c183oLJFF.c = new C903220ZOr(gameStickerSetting.LJFF(info).ordinal(), info.LIZLLL.getWidth(), info.LIZLLL.getHeight());
        C0ZVG c0zvg3 = this.LIZIZ;
        ((InterfaceC1616790s4A) c0zvg3.x.LIZ(c0zvg3, C0ZVG.y[2])).LIZ(new LayoutEvent("GameStickerCreateOrRefresh"));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1HOq] */
    public C2361221HOj(LifecycleOwner owner, C0ZVG previewPlayerContext, String roomId) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(previewPlayerContext, "previewPlayerContext");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.LIZ = owner;
        this.LIZIZ = previewPlayerContext;
        this.LIZJ = roomId;
        this.LJFF = new C0ZMM() { // from class: X.1HOq
            @Override // X.C0ZMM
            public final void LIZ(int i, int i2, int i3, int i4) {
                C183O c183oLJFF;
                C903060ZOb c903060ZObBl1;
                C1HOT c1hotLIZLLL = this.LIZ.LIZLLL();
                if (c1hotLIZLLL != null && (c183oLJFF = c1hotLIZLLL.LJFF(GameStickerScene.PREVIEW)) != null && (c903060ZObBl1 = c183oLJFF.bl1()) != null) {
                    C2361221HOj c2361221HOj = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("render view layout finish ");
                    sb.append(c903060ZObBl1);
                    c2361221HOj.LIZJ(StringBuilderCache.release(sb));
                    C1HOS c1hos = this.LIZ.LIZLLL;
                    if (c1hos != null) {
                        c1hos.LJFF(true);
                    }
                    C1HOS c1hos2 = this.LIZ.LIZLLL;
                    if (c1hos2 != null) {
                        c1hos2.LIZIZ((int) c903060ZObBl1.LJFF, (int) c903060ZObBl1.LJ);
                    }
                    C1HOS c1hos3 = this.LIZ.LIZLLL;
                    if (c1hos3 != null) {
                        c1hos3.setSize((int) c903060ZObBl1.LJI, (int) c903060ZObBl1.LJII);
                    }
                    C1HOS c1hos4 = this.LIZ.LIZLLL;
                    if (c1hos4 != null) {
                        c1hos4.LJIIIZ();
                        return;
                    }
                    return;
                }
                this.LIZ.LIZJ("render view layout finish null");
                C1HOS c1hos5 = this.LIZ.LIZLLL;
                if (c1hos5 != null) {
                    c1hos5.setSize(0, 0);
                }
                C1HOS c1hos6 = this.LIZ.LIZLLL;
                if (c1hos6 == null) {
                    return;
                }
                c1hos6.LJIIIZ();
            }
        };
    }
}
