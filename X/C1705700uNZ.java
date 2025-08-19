package X;

import com.ss.android.ugc.aweme.im.streak.model.PetAIModelScene;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uNZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1705700uNZ {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final PetAIModelScene LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1705700uNZ) {
            return CheckNpe.checkEqual(((C1705700uNZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PetAIModel:%s,%s,%s,%s", LIZ());
    }

    public C1705700uNZ(String conversationId, String petName, String petAvatarStr, PetAIModelScene scene) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(petName, "petName");
        Intrinsics.checkNotNullParameter(petAvatarStr, "petAvatarStr");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = conversationId;
        this.LIZIZ = petName;
        this.LIZJ = petAvatarStr;
        this.LIZLLL = scene;
    }
}
