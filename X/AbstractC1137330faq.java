package X;

import com.bytedance.ug.sdk.luckybird.incentive.taskservice.model.SourceType;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.model.TaskDataModel;
import com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.IBaseTask;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0faq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1137330faq implements IBaseTask {
    public C1137290fam LIZ;
    public IBaseTask.STATUS LIZIZ;
    public final CopyOnWriteArrayList<InterfaceC1137480fb5> LIZJ;

    @Override // com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.IBaseTask
    public final C1137290fam LIZJ() {
        return this.LIZ;
    }

    @Override // com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.IBaseTask
    public final IBaseTask.STATUS getStatus() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.IBaseTask
    public void release() {
        this.LIZJ.clear();
    }

    public AbstractC1137330faq(C1137290fam data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZIZ = IBaseTask.STATUS.IDLE;
        this.LIZJ = new CopyOnWriteArrayList<>();
    }

    @Override // com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.IBaseTask
    public final void LJ(InterfaceC1137480fb5 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.LIZJ.contains(listener)) {
            this.LIZJ.add(listener);
        }
    }

    @Override // com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.IBaseTask
    public final void LJFF(IBaseTask.STATUS status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZIZ = status;
        Iterator<InterfaceC1137480fb5> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            InterfaceC1137480fb5 next = it.next();
            if (next != null) {
                next.LJIIIIZZ(status);
            }
        }
    }

    @Override // com.bytedance.ug.sdk.luckybird.incentive.taskservice.template.IBaseTask
    public final void LIZLLL(C1137290fam taskData) {
        Intrinsics.checkNotNullParameter(taskData, "taskData");
        this.LIZ = taskData;
        Iterator<InterfaceC1137480fb5> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            InterfaceC1137480fb5 next = it.next();
            if (next != null) {
                next.LIZIZ(this.LIZ);
            }
        }
    }

    public final boolean equals(Object obj) {
        String str;
        C1137350fas c1137350fas;
        C1137350fas c1137350fas2;
        if (obj instanceof AbstractC1137330faq) {
            C1137290fam c1137290fam = ((AbstractC1137330faq) obj).LIZ;
            String str2 = null;
            if (c1137290fam != null && (c1137350fas2 = c1137290fam.LIZJ) != null) {
                str = c1137350fas2.LIZ;
            } else {
                str = null;
            }
            C1137290fam c1137290fam2 = this.LIZ;
            if (c1137290fam2 != null && (c1137350fas = c1137290fam2.LIZJ) != null) {
                str2 = c1137350fas.LIZ;
            }
            if (Intrinsics.areEqual(str, str2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJIIIZ(JsonObject jsonObject, Function1 onDataReceived) {
        Intrinsics.checkNotNullParameter(onDataReceived, "onDataReceived");
        ConcurrentHashMap<SourceType, InterfaceC1137420faz> concurrentHashMap = TaskDataModel.LIZ;
        SourceType sourceType = SourceType.COLD_START;
        if (jsonObject == null) {
            jsonObject = new JsonObject();
        }
        TaskDataModel.LIZLLL(sourceType, jsonObject, onDataReceived);
    }
}
