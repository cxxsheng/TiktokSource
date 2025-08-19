package X;

import com.bytedance.android.live.link.player.MultiPlayerScene;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.transfer.monitor.PlayerStatus;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ed, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21037617Ed {
    public final MultiPlayerScene LIZ;
    public final PlayerStatus LIZIZ;
    public final Float LIZJ;
    public final Float LIZLLL;
    public final Float LJ;
    public final Float LJFF;
    public final String LJI;

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF});
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playerScene = ");
        sb.append(this.LIZ);
        sb.append(", errorCode = ");
        sb.append(this.LIZIZ);
        StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
        if (this.LIZJ != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(", ratioLeft = ");
            sb3.append(this.LIZJ);
            sb2.append(StringBuilderCache.release(sb3));
        }
        if (this.LIZLLL != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(", ratioTop = ");
            sb4.append(this.LIZLLL);
            sb2.append(StringBuilderCache.release(sb4));
        }
        if (this.LJ != null) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(", ratioRight = ");
            sb5.append(this.LJ);
            sb2.append(StringBuilderCache.release(sb5));
        }
        if (this.LJFF != null) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(", ratioBottom = ");
            sb6.append(this.LJFF);
            sb2.append(StringBuilderCache.release(sb6));
        }
        if (this.LJI != null) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(", message = ");
            sb7.append(this.LJI);
            sb2.append(StringBuilderCache.release(sb7));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C21037617Ed.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.revlink.impl.multianchor.dialog.transfer.monitor.MultiPlayerMessage");
        C21037617Ed c21037617Ed = (C21037617Ed) obj;
        if (this.LIZ == c21037617Ed.LIZ && this.LIZIZ == c21037617Ed.LIZIZ && Intrinsics.areEqual(this.LIZJ, c21037617Ed.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21037617Ed.LIZLLL) && Intrinsics.areEqual(this.LJ, c21037617Ed.LJ) && Intrinsics.areEqual(this.LJFF, c21037617Ed.LJFF) && Intrinsics.areEqual(this.LJI, c21037617Ed.LJI)) {
            return true;
        }
        return false;
    }

    public /* synthetic */ C21037617Ed(MultiPlayerScene multiPlayerScene, PlayerStatus playerStatus) {
        this(multiPlayerScene, playerStatus, null, null, null, null, null);
    }

    public C21037617Ed(MultiPlayerScene playerScene, PlayerStatus playerStatus, Float f, Float f2, Float f3, Float f4, String str) {
        Intrinsics.checkNotNullParameter(playerScene, "playerScene");
        Intrinsics.checkNotNullParameter(playerStatus, "playerStatus");
        this.LIZ = playerScene;
        this.LIZIZ = playerStatus;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = f3;
        this.LJFF = f4;
        this.LJI = str;
    }
}
