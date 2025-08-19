package X;

import com.bytedance.android.live.revenue.platform.interacteffect.api.MessageType;
import com.bytedance.android.live.revenue.platform.interacteffect.api.Scene;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17bY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21104117bY {
    public final Scene LIZ;
    public final MessageType LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21104117bY)) {
            return false;
        }
        C21104117bY c21104117bY = (C21104117bY) obj;
        return this.LIZ == c21104117bY.LIZ && this.LIZIZ == c21104117bY.LIZIZ && this.LIZJ == c21104117bY.LIZJ && Intrinsics.areEqual(this.LIZLLL, c21104117bY.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectMessageData(scene=");
        sb.append(this.LIZ);
        sb.append(", messageType=");
        sb.append(this.LIZIZ);
        sb.append(", cacheKey=");
        sb.append(this.LIZJ);
        sb.append(", content=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21104117bY(int i, MessageType messageType, Scene scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        this.LIZ = scene;
        this.LIZIZ = messageType;
        this.LIZJ = i;
        this.LIZLLL = str;
    }
}
