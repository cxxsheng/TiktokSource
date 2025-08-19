package cn.ever.cloud.sdk.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class EcPageData<T> {
    public final String cursor;
    public final List<T> data;
    public final boolean hasMore;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.hasMore), this.cursor, this.data};
    }

    public final EcPageData<T> copy(boolean z, String str, List<? extends T> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return new EcPageData<>(z, str, data);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EcPageData) {
            return CheckNpe.checkEqual(((EcPageData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EcPageData:%s,%s,%s", getObjects());
    }

    public final String getCursor() {
        return this.cursor;
    }

    public final List<T> getData() {
        return this.data;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EcPageData(boolean z, String str, List<? extends T> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.hasMore = z;
        this.cursor = str;
        this.data = data;
    }
}
