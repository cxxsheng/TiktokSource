package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.liveinteract.revenue.game.linker.GameRtcRoomController;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PBN, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PBN extends GameRtcRoomController {
    public final C0C8C LJIIL;
    public final C0PBO LJIILIIL;

    public final C0C8G LJ() {
        return (C0C8G) this.LJIIL.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.game.linker.GameRtcRoomController
    public final void LJIIL() {
        super.LJIIL();
        LJIILLIIL("joinGameRtcRoom", true);
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.game.linker.GameRtcRoomController, X.C0PBU
    public final void LIZIZ() {
        C0CBI c0cbiLJLJLJ;
        super.LIZIZ();
        C0C8G c0c8gLJ = LJ();
        if (c0c8gLJ != null && (c0cbiLJLJLJ = c0c8gLJ.LJLJLJ()) != null) {
            c0cbiLJLJLJ.LJJJZ(this.LJIILIIL);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.game.linker.GameRtcRoomController
    public final void LJIILIIL() {
        super.LJIILIIL();
        LJIILLIIL("leaveGameRtcRoom", false);
        String strLIZLLL = GameRtcRoomController.LIZLLL();
        if (strLIZLLL == null) {
            ALogger.e("GameRtcRoomController", "onLeaveGameRtcRoom return, cause: anchorRtcUserId == null");
        } else {
            LJIIZILJ(strLIZLLL, "leaveGameRtcRoom", false);
        }
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.game.linker.GameRtcRoomController, X.C0PBU
    public final void detach() {
        C0CBI c0cbiLJLJLJ;
        super.detach();
        C0C8G c0c8gLJ = LJ();
        if (c0c8gLJ != null && (c0cbiLJLJLJ = c0c8gLJ.LJLJLJ()) != null) {
            c0cbiLJLJLJ.LJJIIJZLJL(this.LJIILIIL);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0PBO] */
    public C0PBN(C0C8C outerScopeProvider) {
        super(outerScopeProvider);
        Intrinsics.checkNotNullParameter(outerScopeProvider, "outerScopeProvider");
        this.LJIIL = outerScopeProvider;
        this.LJIILIIL = new C315300CHl() { // from class: X.0PBO
            @Override // X.C315300CHl, X.C0CLD
            public final void LJI(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLocalUserAudioPublishStateChanged, publishStatus: ");
                sb.append(i);
                ALogger.i("GameRtcRoomController", StringBuilderCache.release(sb));
                C0PBN c0pbn = this.LIZ;
                if (c0pbn.LIZJ && i == 1) {
                    c0pbn.LJIILLIIL("onLocalUserAudioPublishStateChanged -> keep mute", true);
                }
            }

            @Override // X.C315300CHl, X.C0CLD
            public final void LJFF(String interactId, boolean z) {
                Intrinsics.checkNotNullParameter(interactId, "interactId");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRemoteAudioMute, interactId: ");
                sb.append(interactId);
                sb.append(", isMuteAudio: ");
                sb.append(z);
                ALogger.i("GameRtcRoomController", StringBuilderCache.release(sb));
                C0PBN c0pbn = this.LIZ;
                if (c0pbn.LIZJ && c0pbn.LIZIZ && !z && Intrinsics.areEqual(GameRtcRoomController.LIZLLL(), interactId)) {
                    this.LIZ.LJIIZILJ(interactId, "onAnchorPublishAudioInMultiLink -> keep mute", true);
                }
            }
        };
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.game.linker.GameRtcRoomController, X.C0PBU
    public final void LIZ(boolean z) {
        C0CBI c0cbiLJLJLJ;
        super.LIZ(z);
        if (this.LIZJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onIsXplayRunningChange: ");
            sb.append(z);
            ALogger.i("GameRtcRoomController", StringBuilderCache.release(sb));
            C0C8G c0c8gLJ = LJ();
            if (c0c8gLJ != null && (c0cbiLJLJLJ = c0c8gLJ.LJLJLJ()) != null && c0cbiLJLJLJ.getClient() != null) {
                String strLIZLLL = GameRtcRoomController.LIZLLL();
                if (strLIZLLL == null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onIsXplayRunningChange: ");
                    sb2.append(z);
                    sb2.append(" return, cause: anchorRtcUserId == null");
                    ALogger.e("GameRtcRoomController", StringBuilderCache.release(sb2));
                    return;
                }
                if (z) {
                    LJIIIZ(strLIZLLL, "onIsXplayRunningChange", false);
                    LJIIZILJ(strLIZLLL, "onIsXplayRunningChange", true);
                    return;
                } else {
                    LJIIIZ(strLIZLLL, "onIsXplayRunningChange", true);
                    LJIIZILJ(strLIZLLL, "onIsXplayRunningChange", false);
                    return;
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onIsXplayRunningChange: ");
            sb3.append(z);
            sb3.append(" return, cause: client == null");
            ALogger.e("GameRtcRoomController", StringBuilderCache.release(sb3));
        }
    }

    public final void LJIILLIIL(final String str, final boolean z) {
        C0CBI c0cbiLJLJLJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteMultiLinkLocalAudioStream, mute: ");
        sb.append(z);
        sb.append(", reason: ");
        sb.append(str);
        ALogger.i("GameRtcRoomController", StringBuilderCache.release(sb));
        C0C8G c0c8gLJ = LJ();
        if (c0c8gLJ != null && c0c8gLJ.LJLJLJ() != null) {
            C0C8G c0c8gLJ2 = LJ();
            if (c0c8gLJ2 != null && (c0cbiLJLJLJ = c0c8gLJ2.LJLJLJ()) != null && c0cbiLJLJLJ.getClient() != null) {
                MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0PBP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0CBI c0cbiLJLJLJ2;
                        C0C8G c0c8gLJ3 = this.a.LJ();
                        if (c0c8gLJ3 != null && (c0cbiLJLJLJ2 = c0c8gLJ3.LJLJLJ()) != null) {
                            c0cbiLJLJLJ2.LJJJJLL(str, z);
                        }
                    }
                });
                return;
            } else {
                ALogger.w("GameRtcRoomController", "muteMultiLinkLocalAudioStream return, cause: client is null");
                return;
            }
        }
        ALogger.w("GameRtcRoomController", "muteMultiLinkLocalAudioStream return, cause: rtcManager is null");
    }

    @Override // com.bytedance.android.live.liveinteract.revenue.game.linker.GameRtcRoomController
    public final void LJIIJ(String str, String str2, boolean z) {
        C0CBI c0cbiLJLJLJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAnchorPublishStreamAudio, roomId: ");
        sb.append(str);
        sb.append(", uid: ");
        sb.append(str2);
        sb.append(", isPublish: ");
        sb.append(z);
        sb.append(", isXplayRunning: ");
        sb.append(this.LIZIZ);
        ALogger.i("GameRtcRoomController", StringBuilderCache.release(sb));
        if (z) {
            C0C8G c0c8gLJ = LJ();
            if (c0c8gLJ != null && (c0cbiLJLJLJ = c0c8gLJ.LJLJLJ()) != null && c0cbiLJLJLJ.getClient() != null) {
                if (str2 == null) {
                    ALogger.e("GameRtcRoomController", "onAnchorPublishStreamAudio return, cause: anchorRtcUserId == null");
                    return;
                } else if (this.LIZIZ) {
                    LJIIZILJ(str2, "onAnchorPublishStreamAudio", true);
                    return;
                } else {
                    LJIIIZ(str2, "onAnchorPublishStreamAudio", true);
                    LJIIZILJ(str2, "onAnchorPublishStreamAudio", false);
                    return;
                }
            }
            ALogger.e("GameRtcRoomController", "onAnchorPublishStreamAudio return, cause: client == null");
        }
    }

    public final void LJIIZILJ(String str, String str2, boolean z) {
        C0CBI c0cbiLJLJLJ;
        C0CBI c0cbiLJLJLJ2;
        C0CBI c0cbiLJLJLJ3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteMultiLinkRemoteAudioStream, interactId: ");
        sb.append(str);
        sb.append(", mute: ");
        sb.append(z);
        sb.append(", reason: ");
        sb.append(str2);
        ALogger.i("GameRtcRoomController", StringBuilderCache.release(sb));
        C0C8G c0c8gLJ = LJ();
        if (c0c8gLJ != null && c0c8gLJ.LJLJLJ() != null) {
            C0C8G c0c8gLJ2 = LJ();
            if (c0c8gLJ2 != null && (c0cbiLJLJLJ = c0c8gLJ2.LJLJLJ()) != null && c0cbiLJLJLJ.getClient() != null) {
                C0C8G c0c8gLJ3 = LJ();
                if (c0c8gLJ3 != null && (c0cbiLJLJLJ3 = c0c8gLJ3.LJLJLJ()) != null) {
                    c0cbiLJLJLJ3.LJJZZI(str, z);
                }
                C0C8G c0c8gLJ4 = LJ();
                if (c0c8gLJ4 != null && (c0cbiLJLJLJ2 = c0c8gLJ4.LJLJLJ()) != null) {
                    c0cbiLJLJLJ2.LLLLLLZZ(str, z, str2, false);
                    return;
                }
                return;
            }
            ALogger.w("GameRtcRoomController", "muteMultiLinkRemoteAudioStream return, cause: client is null");
            return;
        }
        ALogger.w("GameRtcRoomController", "muteMultiLinkRemoteAudioStream return, cause: rtcManager is null");
    }
}
