package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerSetting;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerInfo;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerOpr;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerScene;
import com.bytedance.android.livesdkapi.model.LayoutEvent;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HOo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361271HOo implements C1HOZ {
    public final long LIZ;
    public final LifecycleOwner LIZIZ;
    public final ILivePlayerClient LIZJ;
    public C1HOS LIZLLL;
    public final C2361281HOp LJ;
    public final C2361321HOt LJFF;

    public final C183O LIZJ() {
        return C1HOV.LIZ.LJFF(GameStickerScene.ENTER);
    }

    public final void LIZIZ() {
        LIZLLL("detach");
        this.LIZLLL = null;
        IRenderView renderView = this.LIZJ.getRenderView();
        if (renderView != null) {
            renderView.LIZ(this.LJ);
            renderView.LJI(this.LJFF);
        }
        C183O c183oLIZJ = LIZJ();
        if (c183oLIZJ != null) {
            c183oLIZJ.h = null;
        }
        C183O c183oLIZJ2 = LIZJ();
        if (c183oLIZJ2 != null) {
            c183oLIZJ2.c = null;
        }
        C183O c183oLIZJ3 = LIZJ();
        if (c183oLIZJ3 != null) {
            c183oLIZJ3.JZ0(null);
        }
    }

    public final void LIZLLL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" live landscape LayoutStrategy ");
        sb.append(str);
        ALogger.d("LayoutStrategyLandscape", StringBuilderCache.release(sb));
    }

    @Override // X.C1HOZ
    public final void LIZ(GameStickerInfo info, int i) {
        Intrinsics.checkNotNullParameter(info, "info");
        GameStickerSetting gameStickerSetting = GameStickerSetting.LIZ;
        if (!gameStickerSetting.LIZ(info.getStickerType())) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestLayout operate:");
        sb.append(info.LIZJ);
        sb.append(" code:");
        sb.append(i);
        LIZLLL(StringBuilderCache.release(sb));
        GameStickerOpr gameStickerOpr = info.LIZJ;
        if (gameStickerOpr != GameStickerOpr.CREATE && gameStickerOpr != GameStickerOpr.REFRESH) {
            if (gameStickerOpr == GameStickerOpr.DESTROY) {
                C1HOS c1hos = this.LIZLLL;
                if (c1hos != null) {
                    c1hos.setSize(0, 0);
                }
                C183O c183oLIZJ = LIZJ();
                if (c183oLIZJ != null) {
                    c183oLIZJ.c = null;
                }
                this.LIZJ.getEventHub().getLayoutEvent().setValue(new LayoutEvent("GameStickerDestroy"));
                return;
            }
            return;
        }
        C2361171HOe c2361171HOeLJI = gameStickerSetting.LJI(i);
        if (c2361171HOeLJI != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("requestLayout invisible code:");
            sb2.append(c2361171HOeLJI);
            LIZLLL(StringBuilderCache.release(sb2));
            C183O c183oLIZJ2 = LIZJ();
            if (c183oLIZJ2 != null) {
                c183oLIZJ2.c = null;
            }
            this.LIZJ.getEventHub().getLayoutEvent().setValue(new LayoutEvent("GameStickerHide"));
            return;
        }
        C183O c183oLIZJ3 = LIZJ();
        if (c183oLIZJ3 != null) {
            c183oLIZJ3.c = new C903220ZOr(gameStickerSetting.LJFF(info).ordinal(), info.LIZLLL.getWidth(), info.LIZLLL.getHeight());
        }
        this.LIZJ.getEventHub().getLayoutEvent().setValue(new LayoutEvent("GameStickerCreateOrRefresh"));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1HOp] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1HOt] */
    public C2361271HOo(long j, LifecycleOwner owner, ILivePlayerClient player) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(player, "player");
        this.LIZ = j;
        this.LIZIZ = owner;
        this.LIZJ = player;
        this.LJ = new C0ZMM() { // from class: X.1HOp
            @Override // X.C0ZMM
            public final void LIZ(int i, int i2, int i3, int i4) {
                C903060ZOb c903060ZObBl1;
                C903270ZOw c903270ZOw;
                C183O c183oLIZJ = this.LIZ.LIZJ();
                if (c183oLIZJ != null && (c903060ZObBl1 = c183oLIZJ.bl1()) != null) {
                    C2361271HOo c2361271HOo = this.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("render view layout finish ");
                    sb.append(c903060ZObBl1);
                    c2361271HOo.LIZLLL(StringBuilderCache.release(sb));
                    C2361271HOo c2361271HOo2 = this.LIZ;
                    C183O c183oLIZJ2 = c2361271HOo2.LIZJ();
                    if (c183oLIZJ2 != null && (c903270ZOw = c183oLIZJ2.h) != null) {
                        c2361271HOo2.LJ(c903270ZOw.LIZ, c903270ZOw.LIZIZ, c903270ZOw.LIZJ, c903270ZOw.LIZLLL);
                    }
                    C1HOS c1hos = this.LIZ.LIZLLL;
                    if (c1hos != null) {
                        c1hos.LIZIZ((int) c903060ZObBl1.LJFF, (int) c903060ZObBl1.LJ);
                    }
                    C1HOS c1hos2 = this.LIZ.LIZLLL;
                    if (c1hos2 != null) {
                        c1hos2.setSize((int) c903060ZObBl1.LJI, (int) c903060ZObBl1.LJII);
                    }
                    C1HOS c1hos3 = this.LIZ.LIZLLL;
                    if (c1hos3 != null) {
                        c1hos3.LJIIIZ();
                        return;
                    }
                    return;
                }
                this.LIZ.LIZLLL("render view layout finish hide");
                C1HOS c1hos4 = this.LIZ.LIZLLL;
                if (c1hos4 != null) {
                    c1hos4.setSize(0, 0);
                }
                C1HOS c1hos5 = this.LIZ.LIZLLL;
                if (c1hos5 == null) {
                    return;
                }
                c1hos5.LJIIIZ();
            }
        };
        this.LJFF = new InterfaceC903650ZQi() { // from class: X.1HOt
            @Override // X.InterfaceC903650ZQi
            public final void LIZ(float f, float f2, float f3, float f4) {
                C903270ZOw c903270ZOw;
                this.LIZ.LJ(f, f2, f3, f4);
                C2361271HOo c2361271HOo = this.LIZ;
                C183O c183oLIZJ = c2361271HOo.LIZJ();
                if (c183oLIZJ == null || (c903270ZOw = c183oLIZJ.h) == null) {
                    c903270ZOw = new C903270ZOw();
                }
                c903270ZOw.LIZ = f;
                c903270ZOw.LIZIZ = f2;
                c903270ZOw.LIZJ = f3;
                c903270ZOw.LIZLLL = f4;
                C183O c183oLIZJ2 = c2361271HOo.LIZJ();
                if (c183oLIZJ2 != null) {
                    c183oLIZJ2.h = c903270ZOw;
                }
            }
        };
    }

    public final void LJ(float f, float f2, float f3, float f4) {
        C903060ZOb c903060ZObBl1;
        C183O c183oLIZJ = LIZJ();
        if (c183oLIZJ != null && (c903060ZObBl1 = c183oLIZJ.bl1()) != null) {
            float f5 = f2 + ((c903060ZObBl1.LIZLLL + c903060ZObBl1.LJII) * (f4 - 1) * 0.5f);
            C1HOS c1hos = this.LIZLLL;
            if (c1hos != null) {
                c1hos.LJIIJ(f, f5, f3, f4);
            }
        }
    }
}
