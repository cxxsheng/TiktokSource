package X;

import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wCE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775550wCE implements InterfaceC1775540wCD {
    public final /* synthetic */ IpcBaseCallback<JSONObject> LIZ;

    @Override // X.InterfaceC1775540wCD
    public final void onRecordCancel(String str) {
    }

    public C1775550wCE(IpcBaseCallback<JSONObject> ipcBaseCallback) {
        this.LIZ = ipcBaseCallback;
    }

    @Override // X.InterfaceC1775540wCD
    public final void onRecordResult(String str, String str2) throws JSONException {
        IpcBaseCallback<JSONObject> ipcBaseCallback = this.LIZ;
        if (ipcBaseCallback != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 1);
            jSONObject.put("filePath", str2);
            ipcBaseCallback.onResponse(0, "", jSONObject);
        }
    }

    @Override // X.InterfaceC1775540wCD
    public final void onRecordStart(String str, JSONObject jSONObject) throws JSONException {
        IpcBaseCallback<JSONObject> ipcBaseCallback = this.LIZ;
        if (ipcBaseCallback != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("recorderType", str);
            jSONObject2.put("data", jSONObject);
            ipcBaseCallback.onResponse(0, "", jSONObject2);
        }
    }

    @Override // X.InterfaceC1775540wCD
    public final void onRecordError(Integer num, String str) throws JSONException {
        IpcBaseCallback<JSONObject> ipcBaseCallback = this.LIZ;
        if (ipcBaseCallback != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 3);
            jSONObject.put("code", num);
            jSONObject.put("message", str);
            ipcBaseCallback.onResponse(0, "", jSONObject);
        }
    }

    @Override // X.InterfaceC1775540wCD
    public void onRecordEvent(String str, String str2, JSONObject jSONObject) throws JSONException {
        IpcBaseCallback<JSONObject> ipcBaseCallback = this.LIZ;
        if (ipcBaseCallback != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", 2);
            jSONObject2.put("event", str);
            jSONObject2.put("message", str2);
            jSONObject2.put("data", jSONObject);
            ipcBaseCallback.onResponse(0, "", jSONObject2);
        }
    }
}
