package cn.ever.cloud.android.services.upload;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FailedItem {
    public final Integer errCode;
    public final String errMsg;
    public final String itemKey;

    private Object[] getObjects() {
        return new Object[]{this.itemKey, this.errCode, this.errMsg};
    }

    public final FailedItem copy(String itemKey, Integer num, String str) {
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        return new FailedItem(itemKey, num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FailedItem) {
            return CheckNpe.checkEqual(((FailedItem) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FailedItem:%s,%s,%s", getObjects());
    }

    public final Integer getErrCode() {
        return this.errCode;
    }

    public final String getErrMsg() {
        return this.errMsg;
    }

    public final String getItemKey() {
        return this.itemKey;
    }

    public FailedItem(String itemKey, Integer num, String str) {
        Intrinsics.checkNotNullParameter(itemKey, "itemKey");
        this.itemKey = itemKey;
        this.errCode = num;
        this.errMsg = str;
    }
}
