package X;

import Y.AObserverS277S0100000_51;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerSetting;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerInfo;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerOpr;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HOk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361231HOk implements C1HOZ {
    public final long LIZ;
    public final LifecycleOwner LIZIZ;
    public final ILivePlayerClient LIZJ;
    public final DataCenter LIZLLL;
    public C1HOS LJ;
    public int LJFF;
    public final AObserverS277S0100000_51 LJI;
    public final AObserverS277S0100000_51 LJII;

    public final void LIZIZ() {
        LIZJ("detach");
        this.LJ = null;
        DataCenter dataCenter = this.LIZLLL;
        if (dataCenter != null) {
            dataCenter.removeObserver("live_render_view_params", this.LJI);
        }
        this.LIZJ.multiRenderController().LIZLLL().LIZIZ.removeObserver(this.LJII);
    }

    public final void LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(" live portrait LayoutStrategy ");
        sb.append(str);
        ALogger.d("LayoutStrategyPortrait", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.bytedance.android.livesdk.chatroom.ui.VideoViewParams r5) {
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
        throw new UnsupportedOperationException("Method not decompiled: X.C2361231HOk.LIZLLL(com.bytedance.android.livesdk.chatroom.ui.VideoViewParams):void");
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
                C1HOS c1hos = this.LJ;
                if (c1hos != null) {
                    c1hos.setSize(0, 0);
                }
                C1HOS c1hos2 = this.LJ;
                if (c1hos2 != null) {
                    c1hos2.LJIIIZ();
                    return;
                }
                return;
            }
            return;
        }
        DataCenter dataCenter = this.LIZLLL;
        VideoViewParams videoViewParams = null;
        if (dataCenter != null) {
            videoViewParams = (VideoViewParams) dataCenter.get("live_render_view_params", (String) null);
        }
        LIZLLL(videoViewParams);
        C2361171HOe c2361171HOeLJI = GameStickerSetting.LIZ.LJI(i);
        if (c2361171HOeLJI != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("requestLayout invisible code:");
            sb2.append(c2361171HOeLJI);
            LIZJ(StringBuilderCache.release(sb2));
            C1HOS c1hos3 = this.LJ;
            if (c1hos3 != null) {
                c1hos3.setSize(0, 0);
            }
            C1HOS c1hos4 = this.LJ;
            if (c1hos4 == null) {
                return;
            }
            c1hos4.LJIIIZ();
            return;
        }
        Pair<Integer, Integer> pairLIZ = C903260ZOv.LIZ.LIZ(info);
        C1HOS c1hos5 = this.LJ;
        if (c1hos5 != null) {
            c1hos5.setSize(pairLIZ.getFirst().intValue(), pairLIZ.getSecond().intValue());
        }
        C1HOS c1hos6 = this.LJ;
        if (c1hos6 == null) {
            return;
        }
        c1hos6.LJIIIZ();
    }

    public C2361231HOk(long j, LifecycleOwner owner, ILivePlayerClient player, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(player, "player");
        this.LIZ = j;
        this.LIZIZ = owner;
        this.LIZJ = player;
        this.LIZLLL = dataCenter;
        this.LJFF = -1;
        this.LJI = new AObserverS277S0100000_51(this, 3);
        this.LJII = new AObserverS277S0100000_51(this, 2);
    }
}
