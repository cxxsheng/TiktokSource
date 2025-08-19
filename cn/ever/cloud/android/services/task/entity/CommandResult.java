package cn.ever.cloud.android.services.task.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class CommandResult {
    public final int code;
    public final CommandResultData data;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.code), this.data};
    }

    public final CommandResult copy(int i, CommandResultData commandResultData) {
        return new CommandResult(i, commandResultData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CommandResult) {
            return CheckNpe.checkEqual(((CommandResult) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CommandResult:%s,%s", getObjects());
    }

    public final int getCode() {
        return this.code;
    }

    public final CommandResultData getData() {
        return this.data;
    }

    public CommandResult(int i, CommandResultData commandResultData) {
        this.code = i;
        this.data = commandResultData;
    }
}
