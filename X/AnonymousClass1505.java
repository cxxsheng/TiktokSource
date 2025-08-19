package X;

import com.bytedance.ug.sdk.luckydog.api.model.LuckyDogSchemaBean;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1505, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1505 {
    public final String LIZ;
    public final LuckyDogSchemaBean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass1505) {
            return CheckNpe.checkEqual(((AnonymousClass1505) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyDogCrossOverGuideMgr$CrossOverGuideEventArgs:%s,%s", LIZ());
    }

    public AnonymousClass1505() {
        this(null, null);
    }

    public AnonymousClass1505(LuckyDogSchemaBean luckyDogSchemaBean, String str) {
        this.LIZ = str;
        this.LIZIZ = luckyDogSchemaBean;
    }
}
