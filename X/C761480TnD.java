package X;

import com.ss.android.ugc.aweme.shortvideo.ui.common.rootscenes.BasePublishRootScene;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TnD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761480TnD {
    public final Class<? extends BasePublishRootScene> LIZ;
    public final BasePublishRootScene LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C761480TnD) {
            return CheckNpe.checkEqual(((C761480TnD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PublishRootSceneFactory$Result:%s,%s", LIZ());
    }

    public C761480TnD(Class<? extends BasePublishRootScene> clazz, BasePublishRootScene instance) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.LIZ = clazz;
        this.LIZIZ = instance;
    }
}
