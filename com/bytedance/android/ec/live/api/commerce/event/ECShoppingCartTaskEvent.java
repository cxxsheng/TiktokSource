package com.bytedance.android.ec.live.api.commerce.event;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShoppingCartTaskEvent {
    public final String passThroughJson;
    public final String taskGuideMsg;
    public final String taskId;
    public final String taskMetaId;
    public final int taskScene;
    public final int taskStatus;

    private Object[] getObjects() {
        return new Object[]{this.taskId, this.taskMetaId, Integer.valueOf(this.taskStatus), Integer.valueOf(this.taskScene), this.taskGuideMsg, this.passThroughJson};
    }

    public final ECShoppingCartTaskEvent copy(String taskId, String taskMetaId, int i, int i2, String taskGuideMsg, String passThroughJson) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(taskMetaId, "taskMetaId");
        Intrinsics.checkNotNullParameter(taskGuideMsg, "taskGuideMsg");
        Intrinsics.checkNotNullParameter(passThroughJson, "passThroughJson");
        return new ECShoppingCartTaskEvent(taskId, taskMetaId, i, i2, taskGuideMsg, passThroughJson);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECShoppingCartTaskEvent) {
            return CheckNpe.checkEqual(((ECShoppingCartTaskEvent) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ECShoppingCartTaskEvent:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getPassThroughJson() {
        return this.passThroughJson;
    }

    public final String getTaskGuideMsg() {
        return this.taskGuideMsg;
    }

    public final String getTaskId() {
        return this.taskId;
    }

    public final String getTaskMetaId() {
        return this.taskMetaId;
    }

    public final int getTaskScene() {
        return this.taskScene;
    }

    public final int getTaskStatus() {
        return this.taskStatus;
    }

    public ECShoppingCartTaskEvent() {
        this("", "", 0, 0, "", "");
    }

    public ECShoppingCartTaskEvent(String taskId, String taskMetaId, int i, int i2, String taskGuideMsg, String passThroughJson) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(taskMetaId, "taskMetaId");
        Intrinsics.checkNotNullParameter(taskGuideMsg, "taskGuideMsg");
        Intrinsics.checkNotNullParameter(passThroughJson, "passThroughJson");
        this.taskId = taskId;
        this.taskMetaId = taskMetaId;
        this.taskStatus = i;
        this.taskScene = i2;
        this.taskGuideMsg = taskGuideMsg;
        this.passThroughJson = passThroughJson;
    }
}
