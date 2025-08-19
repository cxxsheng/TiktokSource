package cn.ever.cloud.sdk.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes5.dex */
public final class EcPageParams {
    public final int count;
    public final String cursor;

    private Object[] getObjects() {
        return new Object[]{this.cursor, Integer.valueOf(this.count)};
    }

    public final EcPageParams copy(String str, int i) {
        return new EcPageParams(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EcPageParams) {
            return CheckNpe.checkEqual(((EcPageParams) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EcPageParams:%s,%s", getObjects());
    }

    public final int getCount() {
        return this.count;
    }

    public final String getCursor() {
        return this.cursor;
    }

    public EcPageParams(String str, int i) {
        this.cursor = str;
        this.count = i;
    }
}
