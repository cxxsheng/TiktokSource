package X;

import com.bytedance.android.live.ai.api.engine.TaskCallback;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ZkF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC912520ZkF implements InterfaceC911670Zis {
    @Override // X.InterfaceC911670Zis
    public void LIZIZ(String business, InterfaceC912220Zjl handler) {
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(handler, "handler");
    }

    @Override // X.InterfaceC911670Zis
    public void LIZLLL(String businessName) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
    }

    @Override // X.InterfaceC911670Zis
    public void LJ(String businessName, InterfaceC912490ZkC callback) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // X.InterfaceC911670Zis
    public void init() {
    }

    @Override // X.InterfaceC911670Zis
    public boolean isReady() {
        return true;
    }

    @Override // X.InterfaceC911670Zis
    public void onAppLogEvent(String str, JSONObject jSONObject) {
    }

    @Override // X.InterfaceC911670Zis
    public void releaseEngine(String businessName) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
    }

    @Override // X.InterfaceC911670Zis
    public void removeMessageHandler(String businessName) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
    }

    @Override // com.bytedance.android.live.ai.api.engine.TaskEngine
    public final void runTask(String businessName, C0UVG inputData, C912420Zk5 taskConfig, TaskCallback callback) {
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }
}
