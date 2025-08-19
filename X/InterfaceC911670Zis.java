package X;

import com.bytedance.android.live.ai.api.engine.TaskEngine;
import org.json.JSONObject;

/* renamed from: X.0Zis, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC911670Zis extends TaskEngine {
    void LIZ(String str, C0UVG c0uvg, C912420Zk5 c912420Zk5, InterfaceC912490ZkC interfaceC912490ZkC);

    void LIZIZ(String str, InterfaceC912220Zjl interfaceC912220Zjl);

    void LIZJ(String str, InterfaceC912540ZkH interfaceC912540ZkH);

    void LIZLLL(String str);

    void LJ(String str, InterfaceC912490ZkC interfaceC912490ZkC);

    void init();

    boolean isReady();

    void onAppLogEvent(String str, JSONObject jSONObject);

    void releaseEngine(String str);

    void removeMessageHandler(String str);
}
