package X;

import com.bytedance.ug.sdk.service.IUgService;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* renamed from: X.0g4A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1155510g4A implements IUgService {
    public final List<C0WCG> a = new CopyOnWriteArrayList();
    public final C1155500g49 b = new C1155500g49();
    public volatile JSONObject c;

    @Override // com.bytedance.ug.sdk.service.IUgService
    public final String name() {
        return "com.bytedance.ug.sdk.luckycat.impl.manager.HostSettingsService";
    }

    public final void LIZ() {
        if (this.c == null) {
            synchronized (this) {
                if (this.c == null) {
                    JSONObject jSONObjectLIZ = this.b.LIZ();
                    this.c = jSONObjectLIZ;
                    LJ(jSONObjectLIZ);
                }
            }
        }
    }

    public final void LJ(JSONObject jSONObject) {
        Object[] array;
        if (jSONObject == null) {
            return;
        }
        synchronized (this.a) {
            if (((CopyOnWriteArrayList) this.a).size() > 0) {
                array = ((CopyOnWriteArrayList) this.a).toArray();
            } else {
                array = null;
            }
        }
        if (array != null) {
            for (Object obj : array) {
                ((C0WCG) obj).LIZ(jSONObject);
            }
        }
    }
}
