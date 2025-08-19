package X;

import com.bytedance.android.livesdkapi.distribution.LiveExternalScene;
import com.bytedance.android.livesdkapi.distribution.LiveExternalType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ava, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282550Ava {
    public final LiveExternalScene LIZ;
    public final LiveExternalType LIZIZ;
    public C776450URc LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public String LJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C282550Ava) {
            return CheckNpe.checkEqual(((C282550Ava) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InitParams:%s,%s", LIZ());
    }

    public C282550Ava(LiveExternalScene scene, LiveExternalType type) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = scene;
        this.LIZIZ = type;
        this.LJI = "all";
    }
}
