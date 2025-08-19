package X;

import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ayD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C959620ayD {
    public final Map<ILiveEffectComposerManager.EffectInstanceType, String[]> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LiveStickerComposerUtils$GetPathResult:%s", this.LIZ);
    }

    public C959620ayD(Map<ILiveEffectComposerManager.EffectInstanceType, String[]> pathMap) {
        Intrinsics.checkNotNullParameter(pathMap, "pathMap");
        this.LIZ = pathMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C959620ayD)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C959620ayD) obj).LIZ}, new Object[]{this.LIZ});
    }
}
