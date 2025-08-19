package X;

import android.app.Application;
import com.bytedance.timon.bpea.IBPEADomainModule;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

/* renamed from: X.0iNe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1244470iNe implements IBPEADomainModule {
    public Integer LIZ;

    public abstract void LIZLLL(JsonArray jsonArray);

    public void LJ(JsonObject jsonObject) {
    }

    public abstract void LJFF(JsonObject jsonObject);

    @Override // com.bytedance.timon.bpea.IBPEADomainModule
    public void LIZ(JsonObject jsonObject, Application application, Integer num) {
        JsonArray asJsonArray;
        JsonObject asJsonObject;
        JsonObject asJsonObject2;
        this.LIZ = num;
        JsonObject asJsonObject3 = null;
        if (jsonObject != null) {
            asJsonArray = jsonObject.getAsJsonArray("pipeline");
        } else {
            asJsonArray = null;
        }
        LIZLLL(asJsonArray);
        if (jsonObject != null) {
            asJsonObject = jsonObject.getAsJsonObject("errorStrategy");
        } else {
            asJsonObject = null;
        }
        LJFF(asJsonObject);
        if (num != null && (num.intValue() & 4) > 0) {
            return;
        }
        if (jsonObject != null && (asJsonObject2 = jsonObject.getAsJsonObject("limit")) != null) {
            asJsonObject3 = asJsonObject2.getAsJsonObject("dynamicList");
        }
        LJ(asJsonObject3);
    }
}
