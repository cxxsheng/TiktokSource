package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.01H8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01H8 implements C01H9 {
    public final String LIZ;

    public C01H8() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AssistRegisterBeforeCheckParams:%s", this.LIZ);
    }

    @Override // X.C01H9
    public final Map<String, String> toMap() {
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, ProfileManager.VERSION));
    }

    public C01H8(int i) {
        this.LIZ = ProfileManager.VERSION;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01H8)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C01H8) obj).LIZ}, new Object[]{this.LIZ});
    }
}
