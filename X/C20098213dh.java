package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.playereventreporter.VideoInfo;
import com.ss.android.ugc.aweme.simreporterdt.PlayerStateManager;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13dh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20098213dh {
    public final ArrayList<C20098513dk> LIZ = new ArrayList<>();
    public C20098513dk LIZIZ;

    public final synchronized C20098513dk LIZ(String str) {
        String str2;
        if (!TextUtils.isEmpty(str)) {
            C20098513dk c20098513dk = this.LIZIZ;
            if (c20098513dk != null) {
                str2 = c20098513dk.LIZIZ;
            } else {
                str2 = null;
            }
            if (!TextUtils.equals(str, str2)) {
                if (this.LIZ.size() > 0) {
                    for (int size = this.LIZ.size() - 1; -1 < size; size--) {
                        C20098513dk c20098513dk2 = this.LIZ.get(size);
                        Intrinsics.checkNotNullExpressionValue(c20098513dk2, "get(...)");
                        C20098513dk c20098513dk3 = c20098513dk2;
                        if (TextUtils.equals(c20098513dk3.LIZIZ, str)) {
                            return c20098513dk3;
                        }
                    }
                }
                return null;
            }
        }
        return this.LIZIZ;
    }

    public final synchronized C20074313Zq LIZIZ(String str) {
        PlayerStateManager playerStateManager;
        String str2;
        C20074313Zq c20074313Zq = null;
        if (!TextUtils.isEmpty(str)) {
            C20098513dk c20098513dk = this.LIZIZ;
            if (c20098513dk != null) {
                str2 = c20098513dk.LIZIZ;
            } else {
                str2 = null;
            }
            if (!TextUtils.equals(str, str2)) {
                if (this.LIZ.size() > 0) {
                    for (int size = this.LIZ.size() - 1; -1 < size; size--) {
                        C20098513dk c20098513dk2 = this.LIZ.get(size);
                        Intrinsics.checkNotNullExpressionValue(c20098513dk2, "get(...)");
                        C20098513dk c20098513dk3 = c20098513dk2;
                        if (TextUtils.equals(c20098513dk3.LIZIZ, str)) {
                            return c20098513dk3.LIZJ.LIZJ;
                        }
                    }
                }
                return null;
            }
        }
        C20098513dk c20098513dk4 = this.LIZIZ;
        if (c20098513dk4 != null && (playerStateManager = c20098513dk4.LIZJ) != null) {
            c20074313Zq = playerStateManager.LIZJ;
        }
        return c20074313Zq;
    }

    public final synchronized void LJFF(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C20098513dk c20098513dk = this.LIZIZ;
        if (c20098513dk == null) {
            return;
        }
        Intrinsics.checkNotNull(c20098513dk);
        if (TextUtils.equals(str, c20098513dk.LIZIZ)) {
            C20098513dk c20098513dk2 = this.LIZIZ;
            Intrinsics.checkNotNull(c20098513dk2);
            c20098513dk2.LIZJ.getClass();
            PlayerStateManager.PlayerState playerState = PlayerStateManager.PlayerState.PREPARING;
        } else if (this.LIZ.size() > 0) {
            int size = this.LIZ.size() - 1;
            while (true) {
                if (-1 >= size) {
                    break;
                }
                C20098513dk c20098513dk3 = this.LIZ.get(size);
                Intrinsics.checkNotNullExpressionValue(c20098513dk3, "get(...)");
                C20098513dk c20098513dk4 = c20098513dk3;
                if (TextUtils.equals(c20098513dk4.LIZIZ, str)) {
                    c20098513dk4.LIZJ.getClass();
                    PlayerStateManager.PlayerState playerState2 = PlayerStateManager.PlayerState.PREPARING;
                    break;
                }
                size--;
            }
        }
    }

    public final synchronized void LJI(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C20098513dk c20098513dk = this.LIZIZ;
        if (c20098513dk == null) {
            return;
        }
        Intrinsics.checkNotNull(c20098513dk);
        if (TextUtils.equals(str, c20098513dk.LIZIZ)) {
            C20098513dk c20098513dk2 = this.LIZIZ;
            Intrinsics.checkNotNull(c20098513dk2);
            c20098513dk2.LIZJ.getClass();
            PlayerStateManager.PlayerState playerState = PlayerStateManager.PlayerState.PREPARING;
        } else if (this.LIZ.size() > 0) {
            int size = this.LIZ.size() - 1;
            while (true) {
                if (-1 >= size) {
                    break;
                }
                C20098513dk c20098513dk3 = this.LIZ.get(size);
                Intrinsics.checkNotNullExpressionValue(c20098513dk3, "get(...)");
                C20098513dk c20098513dk4 = c20098513dk3;
                if (TextUtils.equals(c20098513dk4.LIZIZ, str)) {
                    c20098513dk4.LIZJ.getClass();
                    PlayerStateManager.PlayerState playerState2 = PlayerStateManager.PlayerState.PREPARING;
                    break;
                }
                size--;
            }
        }
    }

    public final synchronized void LJII(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C20098513dk c20098513dk = this.LIZIZ;
        if (c20098513dk == null) {
            return;
        }
        Intrinsics.checkNotNull(c20098513dk);
        if (TextUtils.equals(str, c20098513dk.LIZIZ)) {
            this.LIZIZ = null;
        } else if (this.LIZ.size() > 0) {
            int size = this.LIZ.size() - 1;
            while (true) {
                if (-1 >= size) {
                    break;
                }
                C20098513dk c20098513dk2 = this.LIZ.get(size);
                Intrinsics.checkNotNullExpressionValue(c20098513dk2, "get(...)");
                C20098513dk c20098513dk3 = c20098513dk2;
                if (TextUtils.equals(c20098513dk3.LIZIZ, str)) {
                    c20098513dk3.LIZJ.getClass();
                    PlayerStateManager.PlayerState playerState = PlayerStateManager.PlayerState.PREPARING;
                    break;
                }
                size--;
            }
        }
    }

    public final synchronized VideoInfo LIZJ(String str) {
        PlayerStateManager playerStateManager;
        String str2;
        if (C13ZA.LIZ()) {
            String strRelease = "";
            Iterator<C20098513dk> it = this.LIZ.iterator();
            while (it.hasNext()) {
                C20098513dk next = it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(next.LIZIZ);
                sb.append(',');
                strRelease = StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pm getCurrentVideoInfo sessionList size ");
            sb2.append(this.LIZ.size());
            sb2.append(" ,session list : ");
            sb2.append(strRelease);
            StringBuilderCache.release(sb2);
        }
        VideoInfo videoInfo = null;
        if (!TextUtils.isEmpty(str)) {
            C20098513dk c20098513dk = this.LIZIZ;
            if (c20098513dk != null) {
                str2 = c20098513dk.LIZIZ;
            } else {
                str2 = null;
            }
            if (!TextUtils.equals(str, str2)) {
                if (this.LIZ.size() > 0) {
                    for (int size = this.LIZ.size() - 1; -1 < size; size--) {
                        C20098513dk c20098513dk2 = this.LIZ.get(size);
                        Intrinsics.checkNotNullExpressionValue(c20098513dk2, "get(...)");
                        C20098513dk c20098513dk3 = c20098513dk2;
                        if (TextUtils.equals(c20098513dk3.LIZIZ, str)) {
                            return c20098513dk3.LIZJ.LIZIZ;
                        }
                    }
                }
                return null;
            }
        }
        C20098513dk c20098513dk4 = this.LIZIZ;
        if (c20098513dk4 != null && (playerStateManager = c20098513dk4.LIZJ) != null) {
            videoInfo = playerStateManager.LIZIZ;
        }
        return videoInfo;
    }

    public final synchronized void LIZLLL(String str, C13Z5 vff) {
        Intrinsics.checkNotNullParameter(vff, "vff");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C20098513dk c20098513dk = this.LIZIZ;
        if (c20098513dk == null) {
            PlayerStateManager playerStateManager = new PlayerStateManager();
            String str2 = vff.LJJIJL;
            Intrinsics.checkNotNull(str2);
            C20098513dk c20098513dk2 = new C20098513dk(str2, str, playerStateManager);
            this.LIZIZ = c20098513dk2;
            Intrinsics.checkNotNull(c20098513dk2);
            c20098513dk2.LIZJ.LIZ(vff);
        } else {
            Intrinsics.checkNotNull(c20098513dk);
            if (TextUtils.equals(str, c20098513dk.LIZIZ)) {
                C20098513dk c20098513dk3 = this.LIZIZ;
                Intrinsics.checkNotNull(c20098513dk3);
                c20098513dk3.LIZJ.LIZ(vff);
            } else if (this.LIZ.size() > 0) {
                int size = this.LIZ.size() - 1;
                while (true) {
                    if (-1 >= size) {
                        break;
                    }
                    C20098513dk c20098513dk4 = this.LIZ.get(size);
                    Intrinsics.checkNotNullExpressionValue(c20098513dk4, "get(...)");
                    C20098513dk c20098513dk5 = c20098513dk4;
                    if (TextUtils.equals(c20098513dk5.LIZIZ, str)) {
                        c20098513dk5.LIZJ.LIZ(vff);
                        break;
                    }
                    size--;
                }
            }
        }
    }

    public final synchronized void LJ(String str, C20074313Zq c20074313Zq) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C20098513dk c20098513dk = this.LIZIZ;
        if (c20098513dk == null) {
            return;
        }
        Intrinsics.checkNotNull(c20098513dk);
        if (TextUtils.equals(str, c20098513dk.LIZIZ)) {
            C20098513dk c20098513dk2 = this.LIZIZ;
            Intrinsics.checkNotNull(c20098513dk2);
            PlayerStateManager playerStateManager = c20098513dk2.LIZJ;
            playerStateManager.getClass();
            PlayerStateManager.PlayerState playerState = PlayerStateManager.PlayerState.PREPARING;
            playerStateManager.LIZJ = c20074313Zq;
        } else if (this.LIZ.size() > 0) {
            int size = this.LIZ.size() - 1;
            while (true) {
                if (-1 >= size) {
                    break;
                }
                C20098513dk c20098513dk3 = this.LIZ.get(size);
                Intrinsics.checkNotNullExpressionValue(c20098513dk3, "get(...)");
                C20098513dk c20098513dk4 = c20098513dk3;
                if (TextUtils.equals(c20098513dk4.LIZIZ, str)) {
                    PlayerStateManager playerStateManager2 = c20098513dk4.LIZJ;
                    playerStateManager2.getClass();
                    PlayerStateManager.PlayerState playerState2 = PlayerStateManager.PlayerState.PREPARING;
                    playerStateManager2.LIZJ = c20074313Zq;
                    break;
                }
                size--;
            }
        }
    }

    public final synchronized void LJIIIIZZ(String str, C20075513a2 vps) {
        Intrinsics.checkNotNullParameter(vps, "vps");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C20098513dk c20098513dk = this.LIZIZ;
        if (c20098513dk != null) {
            if (!TextUtils.equals(str, c20098513dk.LIZIZ)) {
                if (this.LIZ.size() > 10) {
                    this.LIZ.remove(0);
                }
                ArrayList<C20098513dk> arrayList = this.LIZ;
                C20098513dk c20098513dk2 = this.LIZIZ;
                Intrinsics.checkNotNull(c20098513dk2);
                arrayList.add(c20098513dk2);
                PlayerStateManager playerStateManager = new PlayerStateManager();
                String str2 = vps.LJFF;
                Intrinsics.checkNotNull(str2);
                C20098513dk c20098513dk3 = new C20098513dk(str2, str, playerStateManager);
                this.LIZIZ = c20098513dk3;
                Intrinsics.checkNotNull(c20098513dk3);
                c20098513dk3.LIZJ.LIZIZ(str, vps);
            } else {
                C20098513dk c20098513dk4 = this.LIZIZ;
                Intrinsics.checkNotNull(c20098513dk4);
                c20098513dk4.LIZJ.LIZJ(str, vps);
            }
        } else {
            PlayerStateManager playerStateManager2 = new PlayerStateManager();
            String str3 = vps.LJFF;
            Intrinsics.checkNotNull(str3);
            C20098513dk c20098513dk5 = new C20098513dk(str3, str, playerStateManager2);
            this.LIZIZ = c20098513dk5;
            Intrinsics.checkNotNull(c20098513dk5);
            c20098513dk5.LIZJ.LIZIZ(str, vps);
        }
    }
}
