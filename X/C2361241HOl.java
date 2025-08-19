package X;

import Y.AObserverS277S0100000_51;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerSetting;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerInfo;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerOpr;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerScene;
import com.bytedance.android.livesdkapi.model.LayoutEvent;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HOl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361241HOl implements C1HOZ {
    public final long LIZ;
    public final LifecycleOwner LIZIZ;
    public final ILivePlayerClient LIZJ;
    public final DataCenter LIZLLL;
    public C1HOS LJ;
    public int LJFF;
    public final AObserverS277S0100000_51 LJI;
    public final AObserverS277S0100000_51 LJII;
    public final C2361351HOw LJIIIIZZ;

    public final void LIZJ() {
        Pair<Integer, Integer> pairZk1;
        C903060ZOb c903060ZOb;
        C1HOV c1hov = C1HOV.LIZ;
        GameStickerScene gameStickerScene = GameStickerScene.ENTER;
        C183O c183oLJFF = c1hov.LJFF(gameStickerScene);
        VideoViewParams videoViewParams = null;
        if (c183oLJFF != null) {
            pairZk1 = c183oLJFF.Zk1();
        } else {
            pairZk1 = null;
        }
        C183O c183oLJFF2 = c1hov.LJFF(gameStickerScene);
        if (c183oLJFF2 != null) {
            c903060ZOb = c183oLJFF2.f;
        } else {
            c903060ZOb = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onOutputParamChange params:");
        sb.append(pairZk1);
        sb.append(' ');
        sb.append(c903060ZOb);
        LIZIZ(StringBuilderCache.release(sb));
        if (pairZk1 != null) {
            C1HOS c1hos = this.LJ;
            if (c1hos != null) {
                c1hos.setSize(pairZk1.getFirst().intValue(), pairZk1.getSecond().intValue());
            }
            DataCenter dataCenter = this.LIZLLL;
            if (dataCenter != null) {
                videoViewParams = (VideoViewParams) dataCenter.get("live_render_view_params", (String) null);
            }
            LJ(videoViewParams);
            C1HOS c1hos2 = this.LJ;
            if (c1hos2 != null) {
                c1hos2.LJIIIZ();
                return;
            }
            return;
        }
        if (c903060ZOb != null) {
            C1HOS c1hos3 = this.LJ;
            if (c1hos3 != null) {
                c1hos3.LIZIZ((int) c903060ZOb.LJFF, (int) c903060ZOb.LJ);
            }
            C1HOS c1hos4 = this.LJ;
            if (c1hos4 != null) {
                c1hos4.setSize((int) c903060ZOb.LJI, (int) c903060ZOb.LJII);
            }
            C1HOS c1hos5 = this.LJ;
            if (c1hos5 == null) {
                return;
            }
            c1hos5.LJIIIZ();
            return;
        }
        C1HOS c1hos6 = this.LJ;
        if (c1hos6 != null) {
            c1hos6.setSize(0, 0);
        }
        C1HOS c1hos7 = this.LJ;
        if (c1hos7 == null) {
            return;
        }
        c1hos7.LJIIIZ();
    }

    public final void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" live foldScreen all portrait ");
        sb.append(str);
        ALogger.d("FoldScreenStrategy", StringBuilderCache.release(sb));
    }

    public final void LIZLLL(String str) {
        this.LIZJ.getEventHub().getLayoutEvent().postValue(new LayoutEvent(str));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.bytedance.android.livesdk.chatroom.ui.VideoViewParams r5) {
        /*
            r4 = this;
            long r0 = r4.LIZ
            r3 = 0
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = com.bytedance.android.live.platformplayer.LivePlatformPlayerManager.curPlayer(r0, r3)
            if (r0 == 0) goto L3c
            X.0ZOh r2 = r0.multiRenderController()
            r1 = 1
            if (r2 == 0) goto L3c
            boolean r0 = r2.isEnable()
            if (r0 != r1) goto L3c
            X.0ZPo r0 = r2.LIZLLL()
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r0 = r0.LIZIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 == 0) goto L44
            int r0 = r1.intValue()
            if (r0 <= 0) goto L44
            int r0 = r1.intValue()
        L2e:
            int r1 = r4.LJFF
            if (r0 == r1) goto L3b
            r4.LJFF = r0
            X.1HOS r1 = r4.LJ
            if (r1 == 0) goto L3b
            r1.LIZIZ(r0, r3)
        L3b:
            return
        L3c:
            if (r5 == 0) goto L44
            int r1 = r5.c
            int r0 = r5.b
            int r0 = r0 + r1
            goto L2e
        L44:
            r0 = 0
            goto L2e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2361241HOl.LJ(com.bytedance.android.livesdk.chatroom.ui.VideoViewParams):void");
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
        LIZIZ(StringBuilderCache.release(sb));
        GameStickerOpr gameStickerOpr = info.LIZJ;
        if (gameStickerOpr != GameStickerOpr.CREATE && gameStickerOpr != GameStickerOpr.REFRESH) {
            if (gameStickerOpr == GameStickerOpr.DESTROY) {
                LIZIZ("requestLayout destroy");
                C1HOS c1hos = this.LJ;
                if (c1hos != null) {
                    c1hos.setSize(0, 0);
                }
                c183oLJFF.dl1(null);
                LIZLLL("GameStickerDestroy");
                return;
            }
            return;
        }
        C2361171HOe c2361171HOeLJI = gameStickerSetting.LJI(i);
        if (c2361171HOeLJI != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("requestLayout invisible code:");
            sb2.append(c2361171HOeLJI);
            LIZIZ(StringBuilderCache.release(sb2));
            c183oLJFF.dl1(null);
            LIZLLL("GameStickerHide");
            return;
        }
        LIZIZ("requestLayout setFoldScreenInputSize");
        c183oLJFF.dl1(new C903220ZOr(gameStickerSetting.LJFF(info).ordinal(), info.LIZLLL.getWidth(), info.LIZLLL.getHeight()));
        LIZLLL("GameStickerCreateOrRefresh");
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1HOw] */
    public C2361241HOl(long j, LifecycleOwner owner, ILivePlayerClient player, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(player, "player");
        this.LIZ = j;
        this.LIZIZ = owner;
        this.LIZJ = player;
        this.LIZLLL = dataCenter;
        this.LJFF = -1;
        this.LJI = new AObserverS277S0100000_51(this, 1);
        this.LJII = new AObserverS277S0100000_51(this, 0);
        this.LJIIIIZZ = new C0ZMM() { // from class: X.1HOw
            @Override // X.C0ZMM
            public final void LIZ(int i, int i2, int i3, int i4) {
                this.LIZ.LIZIZ("on render layout change");
                this.LIZ.LIZJ();
            }
        };
    }
}
