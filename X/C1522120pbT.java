package X;

import com.bytedance.sdk.xbridge.cn.auth.ILocalStorage;
import com.bytedance.sdk.xbridge.cn.auth.IPermissionConfigProvider;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pbT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1522120pbT extends AbstractC1522160pbX {
    public final String LIZIZ = "LocalPermissionLoader";

    @Override // X.AbstractC1522160pbX
    public final String LIZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC1522160pbX
    public final JSONObject LIZIZ() throws JSONException {
        Object objLIZJ;
        ILocalStorage iLocalStorageProvideLocalStorage;
        IPermissionConfigProvider iPermissionConfigProvider = this.LIZ;
        if (iPermissionConfigProvider != null && (iLocalStorageProvideLocalStorage = iPermissionConfigProvider.provideLocalStorage()) != null) {
            objLIZJ = C1522140pbV.LIZJ(iLocalStorageProvideLocalStorage);
        } else {
            objLIZJ = null;
        }
        if (C1522140pbV.LIZ(objLIZJ)) {
            return null;
        }
        Intrinsics.checkNotNull(objLIZJ);
        JSONObject jSONObjectLIZIZ = C1522140pbV.LIZIZ(objLIZJ);
        if (C598802Fb.LIZ) {
            C598802Fb.LIZIZ = jSONObjectLIZIZ;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("data", jSONObjectLIZIZ);
        return jSONObject;
    }
}
