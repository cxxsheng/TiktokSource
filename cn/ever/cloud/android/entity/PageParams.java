package cn.ever.cloud.android.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes6.dex */
public final class PageParams {
    public final int count;
    public final String cursor;

    private Object[] getObjects() {
        return new Object[]{this.cursor, Integer.valueOf(this.count)};
    }

    public final PageParams copy(String str, int i) {
        return new PageParams(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PageParams) {
            return CheckNpe.checkEqual(((PageParams) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PageParams:%s,%s", getObjects());
    }

    public final int getCount() {
        return this.count;
    }

    public final String getCursor() {
        return this.cursor;
    }

    public PageParams(String str, int i) {
        this.cursor = str;
        this.count = i;
    }
}
