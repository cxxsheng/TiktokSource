package X;

import com.bytedance.android.live.openplatform.api.utils.image.ImageTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oIS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471890oIS {
    public final ImageTag LIZ;
    public final BaseControllerListener<ImageInfo> LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public C1471890oIS() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1471890oIS)) {
            return false;
        }
        C1471890oIS c1471890oIS = (C1471890oIS) obj;
        return this.LIZ == c1471890oIS.LIZ && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.LIZIZ, c1471890oIS.LIZIZ) && this.LIZJ == c1471890oIS.LIZJ && this.LIZLLL == c1471890oIS.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31 * 31;
        BaseControllerListener<ImageInfo> baseControllerListener = this.LIZIZ;
        return ((((iHashCode + (baseControllerListener != null ? baseControllerListener.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageLoadConfig(tag=");
        sb.append(this.LIZ);
        sb.append(", scaleConfig=");
        sb.append((Object) null);
        sb.append(", controllerListener=");
        sb.append(this.LIZIZ);
        sb.append(", removeControllerListenerAfterPlayOnce=");
        sb.append(this.LIZJ);
        sb.append(", enableFrameMonitor=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1471890oIS(ImageTag tag, BaseControllerListener baseControllerListener, boolean z, boolean z2, int i) {
        baseControllerListener = (i & 4) != 0 ? null : baseControllerListener;
        z = (i & 8) != 0 ? false : z;
        z2 = (i & 16) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = tag;
        this.LIZIZ = baseControllerListener;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }
}
