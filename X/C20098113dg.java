package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.playereventreporter.VideoInfo;
import com.ss.android.ugc.aweme.playereventreporter.service.PlayerStateManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13dg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20098113dg {
    public final ArrayList<C20098313di> LIZ = new ArrayList<>();
    public C20098313di LIZIZ;

    public final C20098313di LIZ(String str) {
        String str2;
        if (!TextUtils.isEmpty(str)) {
            C20098313di c20098313di = this.LIZIZ;
            if (c20098313di != null) {
                str2 = c20098313di.LIZIZ;
            } else {
                str2 = null;
            }
            if (!TextUtils.equals(str, str2)) {
                if (this.LIZ.size() > 0) {
                    for (int size = this.LIZ.size() - 1; -1 < size; size--) {
                        C20098313di c20098313di2 = this.LIZ.get(size);
                        Intrinsics.checkNotNullExpressionValue(c20098313di2, "get(...)");
                        C20098313di c20098313di3 = c20098313di2;
                        if (TextUtils.equals(c20098313di3.LIZIZ, str)) {
                            return c20098313di3;
                        }
                    }
                }
                return null;
            }
        }
        return this.LIZIZ;
    }

    public final void LIZLLL(String str) {
        C20098313di c20098313di;
        if (TextUtils.isEmpty(str) || (c20098313di = this.LIZIZ) == null) {
            return;
        }
        Intrinsics.checkNotNull(c20098313di);
        if (TextUtils.equals(str, c20098313di.LIZIZ)) {
            C20098313di c20098313di2 = this.LIZIZ;
            Intrinsics.checkNotNull(c20098313di2);
            c20098313di2.LIZJ.getClass();
            PlayerStateManager.PlayerState playerState = PlayerStateManager.PlayerState.PREPARING;
            return;
        }
        if (this.LIZ.size() <= 0) {
            return;
        }
        for (int size = this.LIZ.size() - 1; -1 < size; size--) {
            C20098313di c20098313di3 = this.LIZ.get(size);
            Intrinsics.checkNotNullExpressionValue(c20098313di3, "get(...)");
            C20098313di c20098313di4 = c20098313di3;
            if (TextUtils.equals(c20098313di4.LIZIZ, str)) {
                c20098313di4.LIZJ.getClass();
                PlayerStateManager.PlayerState playerState2 = PlayerStateManager.PlayerState.PREPARING;
                return;
            }
        }
    }

    public final void LJ(String str) {
        C20098313di c20098313di;
        if (TextUtils.isEmpty(str) || (c20098313di = this.LIZIZ) == null) {
            return;
        }
        Intrinsics.checkNotNull(c20098313di);
        if (TextUtils.equals(str, c20098313di.LIZIZ)) {
            this.LIZIZ = null;
            return;
        }
        if (this.LIZ.size() <= 0) {
            return;
        }
        for (int size = this.LIZ.size() - 1; -1 < size; size--) {
            C20098313di c20098313di2 = this.LIZ.get(size);
            Intrinsics.checkNotNullExpressionValue(c20098313di2, "get(...)");
            C20098313di c20098313di3 = c20098313di2;
            if (TextUtils.equals(c20098313di3.LIZIZ, str)) {
                c20098313di3.LIZJ.getClass();
                PlayerStateManager.PlayerState playerState = PlayerStateManager.PlayerState.PREPARING;
                return;
            }
        }
    }

    public final VideoInfo LIZIZ(String str) {
        PlayerStateManager playerStateManager;
        String str2;
        if (C20098813dn.LIZ()) {
            Iterator<C20098313di> it = this.LIZ.iterator();
            String strRelease = "";
            while (it.hasNext()) {
                C20098313di next = it.next();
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
        if (!TextUtils.isEmpty(str)) {
            C20098313di c20098313di = this.LIZIZ;
            if (c20098313di != null) {
                str2 = c20098313di.LIZIZ;
            } else {
                str2 = null;
            }
            if (!TextUtils.equals(str, str2)) {
                if (this.LIZ.size() > 0) {
                    for (int size = this.LIZ.size() - 1; -1 < size; size--) {
                        C20098313di c20098313di2 = this.LIZ.get(size);
                        Intrinsics.checkNotNullExpressionValue(c20098313di2, "get(...)");
                        C20098313di c20098313di3 = c20098313di2;
                        if (TextUtils.equals(c20098313di3.LIZIZ, str)) {
                            return c20098313di3.LIZJ.LIZIZ;
                        }
                    }
                }
                return null;
            }
        }
        C20098313di c20098313di4 = this.LIZIZ;
        if (c20098313di4 == null || (playerStateManager = c20098313di4.LIZJ) == null) {
            return null;
        }
        return playerStateManager.LIZIZ;
    }

    public final void LIZJ(String str, C20112513g0 vff) {
        Intrinsics.checkNotNullParameter(vff, "vff");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C20098313di c20098313di = this.LIZIZ;
        if (c20098313di == null) {
            PlayerStateManager playerStateManager = new PlayerStateManager();
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.LIZIZ = new C20098313di(string, str, playerStateManager);
            playerStateManager.LIZ(vff);
            return;
        }
        Intrinsics.checkNotNull(c20098313di);
        if (TextUtils.equals(str, c20098313di.LIZIZ)) {
            C20098313di c20098313di2 = this.LIZIZ;
            Intrinsics.checkNotNull(c20098313di2);
            c20098313di2.LIZJ.LIZ(vff);
        } else {
            if (this.LIZ.size() <= 0) {
                return;
            }
            for (int size = this.LIZ.size() - 1; -1 < size; size--) {
                C20098313di c20098313di3 = this.LIZ.get(size);
                Intrinsics.checkNotNullExpressionValue(c20098313di3, "get(...)");
                C20098313di c20098313di4 = c20098313di3;
                if (TextUtils.equals(c20098313di4.LIZIZ, str)) {
                    c20098313di4.LIZJ.LIZ(vff);
                    return;
                }
            }
        }
    }

    public final void LJFF(String str, C20098413dj vps) {
        Intrinsics.checkNotNullParameter(vps, "vps");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.LIZIZ != null) {
            if (this.LIZ.size() > 10) {
                this.LIZ.remove(0);
            }
            ArrayList<C20098313di> arrayList = this.LIZ;
            C20098313di c20098313di = this.LIZIZ;
            Intrinsics.checkNotNull(c20098313di);
            arrayList.add(c20098313di);
        }
        PlayerStateManager playerStateManager = new PlayerStateManager();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.LIZIZ = new C20098313di(string, str, playerStateManager);
        playerStateManager.LIZ = str;
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setAppId(vps.LJ);
        videoInfo.setAppVersion(vps.LIZLLL);
        videoInfo.setKey(vps.LIZIZ);
        videoInfo.setContentType(vps.LIZJ);
        videoInfo.setDuration(vps.LJFF);
        videoInfo.setRequestId(vps.LJI);
        videoInfo.setTopActivity(vps.LJIIJJI);
        videoInfo.setFeedTab(vps.LJIIL);
        videoInfo.setFirst(vps.LJIIIIZZ);
        videoInfo.setEnterFrom(vps.LIZ);
        videoInfo.setFromFeedCache(vps.LJIIJ);
        playerStateManager.LIZIZ = videoInfo;
        PlayerStateManager.PlayerState playerState = PlayerStateManager.PlayerState.PREPARING;
    }
}
