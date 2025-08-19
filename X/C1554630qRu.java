package X;

import com.ss.android.ugc.aweme.enterprise.rifle.EnterpriseResourceMatchRule;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qRu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554630qRu {
    public final String LIZ;
    public final AbstractC1554660qRx LIZIZ;
    public final EnterpriseResourceMatchRule LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1554630qRu) {
            return CheckNpe.checkEqual(((C1554630qRu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnterpriseRifleConfig:%s,%s,%s", LIZ());
    }

    public C1554630qRu() {
        this("", C1554650qRw.LIZ, EnterpriseResourceMatchRule.Customized);
    }

    public C1554630qRu(String scene, AbstractC1554660qRx rifleContainerType, EnterpriseResourceMatchRule rifleResMatchRule) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(rifleContainerType, "rifleContainerType");
        Intrinsics.checkNotNullParameter(rifleResMatchRule, "rifleResMatchRule");
        this.LIZ = scene;
        this.LIZIZ = rifleContainerType;
        this.LIZJ = rifleResMatchRule;
    }
}
