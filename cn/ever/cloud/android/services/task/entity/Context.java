package cn.ever.cloud.android.services.task.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class Context {
    public final Resource resource;

    private Object[] getObjects() {
        return new Object[]{this.resource};
    }

    public final Context copy(Resource resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        return new Context(resource);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Context) {
            return CheckNpe.checkEqual(((Context) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("Context:%s", getObjects());
    }

    public final Resource getResource() {
        return this.resource;
    }

    public Context(Resource resource) {
        Intrinsics.checkNotNullParameter(resource, "resource");
        this.resource = resource;
    }
}
