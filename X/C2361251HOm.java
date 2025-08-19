package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerSetting;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerInfo;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerOpr;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerScene;
import com.bytedance.android.livesdkapi.model.LayoutEvent;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HOm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361251HOm implements C1HOZ {
    public final long LIZ;
    public final LifecycleOwner LIZIZ;
    public final ILivePlayerClient LIZJ;
    public C1HOS LIZLLL;
    public final C2361331HOu LJ;
    public final C2361301HOr LJFF;

    public final C183O LIZIZ() {
        return C1HOV.LIZ.LJFF(GameStickerScene.ENTER);
    }

    public final void LIZLLL() {
        C903060ZOb c903060ZObBl1;
        C903060ZOb c903060ZOb;
        C903270ZOw c903270ZOw;
        C1HOV c1hov = C1HOV.LIZ;
        GameStickerScene gameStickerScene = GameStickerScene.ENTER;
        C183O c183oLJFF = c1hov.LJFF(gameStickerScene);
        C903060ZOb c903060ZOb2 = null;
        if (c183oLJFF != null) {
            c903060ZObBl1 = c183oLJFF.bl1();
        } else {
            c903060ZObBl1 = null;
        }
        C183O c183oLJFF2 = c1hov.LJFF(gameStickerScene);
        if (c183oLJFF2 != null) {
            c903060ZOb2 = c183oLJFF2.f;
        }
        if (c903060ZObBl1 == null) {
            c903060ZOb = c903060ZOb2;
        } else {
            c903060ZOb = c903060ZObBl1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onOutputParamChange params:");
        sb.append(c903060ZObBl1);
        sb.append(' ');
        sb.append(c903060ZOb2);
        LIZJ(StringBuilderCache.release(sb));
        if (c903060ZOb != null) {
            C183O c183oLIZIZ = LIZIZ();
            if (c183oLIZIZ != null && (c903270ZOw = c183oLIZIZ.h) != null) {
                LJFF(c903270ZOw.LIZ, c903270ZOw.LIZIZ, c903270ZOw.LIZJ, c903270ZOw.LIZLLL);
            }
            C1HOS c1hos = this.LIZLLL;
            if (c1hos != null) {
                c1hos.LIZIZ((int) c903060ZOb.LJFF, (int) c903060ZOb.LJ);
            }
            C1HOS c1hos2 = this.LIZLLL;
            if (c1hos2 != null) {
                c1hos2.setSize((int) c903060ZOb.LJI, (int) c903060ZOb.LJII);
            }
            C1HOS c1hos3 = this.LIZLLL;
            if (c1hos3 != null) {
                c1hos3.LJIIIZ();
                return;
            }
            return;
        }
        C1HOS c1hos4 = this.LIZLLL;
        if (c1hos4 != null) {
            c1hos4.setSize(0, 0);
        }
        C1HOS c1hos5 = this.LIZLLL;
        if (c1hos5 == null) {
            return;
        }
        c1hos5.LJIIIZ();
    }

    public final void LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" live foldScreen full landscape ");
        sb.append(str);
        ALogger.d("FoldScreenStrategy", StringBuilderCache.release(sb));
    }

    public final void LJ(String str) {
        this.LIZJ.getEventHub().getLayoutEvent().postValue(new LayoutEvent(str));
    }

    @Override // X.C1HOZ
    public final void LIZ(GameStickerInfo info, int i) {
        Intrinsics.checkNotNullParameter(info, "info");
        C183O c183oLJFF = C1HOV.LIZ.LJFF(GameStickerScene.ENTER);
        if (c183oLJFF == null) {
            return;
        }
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
                LIZJ("requestLayout destroy");
                C1HOS c1hos = this.LIZLLL;
                if (c1hos != null) {
                    c1hos.setSize(0, 0);
                }
                c183oLJFF.dl1(null);
                LJ("GameStickerDestroy");
                return;
            }
            return;
        }
        C2361171HOe c2361171HOeLJI = gameStickerSetting.LJI(i);
        if (c2361171HOeLJI != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("requestLayout invisible code ");
            sb2.append(c2361171HOeLJI);
            LIZJ(StringBuilderCache.release(sb2));
            c183oLJFF.dl1(null);
            LJ("GameStickerHide");
            return;
        }
        LIZJ("requestLayout setFoldScreenInputSize");
        c183oLJFF.dl1(new C903220ZOr(gameStickerSetting.LJFF(info).ordinal(), info.LIZLLL.getWidth(), info.LIZLLL.getHeight()));
        LJ("GameStickerCreateOrRefresh");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1HOu] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1HOr] */
    public C2361251HOm(long j, LifecycleOwner owner, ILivePlayerClient player) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(player, "player");
        this.LIZ = j;
        this.LIZIZ = owner;
        this.LIZJ = player;
        this.LJ = new C0ZMM() { // from class: X.1HOu
            @Override // X.C0ZMM
            public final void LIZ(int i, int i2, int i3, int i4) {
                this.LIZ.LIZJ("on render layout change");
                this.LIZ.LIZLLL();
            }
        };
        this.LJFF = new InterfaceC903650ZQi() { // from class: X.1HOr
            @Override // X.InterfaceC903650ZQi
            public final void LIZ(float f, float f2, float f3, float f4) {
                C903270ZOw c903270ZOw;
                this.LIZ.LJFF(f, f2, f3, f4);
                C2361251HOm c2361251HOm = this.LIZ;
                C183O c183oLIZIZ = c2361251HOm.LIZIZ();
                if (c183oLIZIZ == null || (c903270ZOw = c183oLIZIZ.h) == null) {
                    c903270ZOw = new C903270ZOw();
                }
                c903270ZOw.LIZ = f;
                c903270ZOw.LIZIZ = f2;
                c903270ZOw.LIZJ = f3;
                c903270ZOw.LIZLLL = f4;
                C183O c183oLIZIZ2 = c2361251HOm.LIZIZ();
                if (c183oLIZIZ2 != null) {
                    c183oLIZIZ2.h = c903270ZOw;
                }
            }
        };
    }

    public final void LJFF(float f, float f2, float f3, float f4) {
        C903060ZOb c903060ZObBl1;
        C183O c183oLIZIZ = LIZIZ();
        if (c183oLIZIZ != null && (c903060ZObBl1 = c183oLIZIZ.bl1()) != null) {
            float f5 = f2 + ((c903060ZObBl1.LIZLLL + c903060ZObBl1.LJII) * (f4 - 1) * 0.5f);
            C1HOS c1hos = this.LIZLLL;
            if (c1hos != null) {
                c1hos.LJIIJ(f, f5, f3, f4);
            }
        }
    }
}
