package X;

import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.tt.miniapphost.AppbrandHostConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vj6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1757490vj6 implements InterfaceC1757820vjd {
    public final /* synthetic */ IpcBaseCallback<JSONObject> LIZ;

    @Override // X.InterfaceC1757820vjd
    public final void onCancel(String str) {
    }

    public C1757490vj6(IpcBaseCallback<JSONObject> ipcBaseCallback) {
        this.LIZ = ipcBaseCallback;
    }

    @Override // X.InterfaceC1757820vjd
    public final void LIZ(int i, int i2, String str, boolean z) throws JSONException {
        IpcBaseCallback<JSONObject> ipcBaseCallback = this.LIZ;
        if (ipcBaseCallback != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("success", z);
            jSONObject.put("width", i);
            jSONObject.put("height", i2);
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, str);
            ipcBaseCallback.onResponse(0, "", jSONObject);
        }
    }
}
