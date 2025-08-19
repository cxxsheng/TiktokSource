package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.pia.core.tracing.EventName;
import com.bytedance.pia.core.utils.GsonUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.1GCE, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1GCE implements C1GDP {
    public static final List<EventName> LIZJ = Arrays.asList(EventName.NavigateStart, EventName.WorkerEnvironmentInitializeStart, EventName.WorkerEnvironmentInitializeEnd, EventName.WorkerScriptRequestStart, EventName.WorkerScriptRequestEnd, EventName.WorkerExecuteStart);
    public final JsonObject LIZ = new JsonObject();
    public final Set<EventName> LIZIZ = new HashSet(LIZJ);

    public void LIZ() {
        throw null;
    }

    @Override // X.C1GDP
    public final boolean isFinished() {
        return ((HashSet) this.LIZIZ).isEmpty();
    }

    @Override // X.InterfaceC1508420pFN
    public final void accept(C1GC4 c1gc4) {
        C1GC4 c1gc42 = c1gc4;
        if (!isFinished()) {
            if (((HashSet) this.LIZIZ).contains(c1gc42.LIZIZ)) {
                ((HashSet) this.LIZIZ).remove(c1gc42.LIZIZ);
                switch (C1GCG.LIZ[c1gc42.LIZIZ.ordinal()]) {
                    case 1:
                        LIZIZ(c1gc42, "NAVS", "t");
                        break;
                    case 2:
                        LIZIZ(c1gc42, "WEI", "s");
                        break;
                    case 3:
                        LIZIZ(c1gc42, "WEI", "e");
                        break;
                    case 4:
                        LIZIZ(c1gc42, "RW", "s");
                        break;
                    case 5:
                        LIZIZ(c1gc42, "RW", "e");
                        break;
                    case 6:
                        LIZIZ(c1gc42, "WR", "t");
                        break;
                }
                if (isFinished()) {
                    LIZ();
                }
            }
        }
    }

    public final void LIZIZ(C1GC4 c1gc4, String str, String str2) {
        JsonObject jsonObject;
        JsonElement jsonElement = this.LIZ.get(str);
        if (jsonElement != null && jsonElement.isJsonObject()) {
            jsonObject = jsonElement.getAsJsonObject();
        } else {
            jsonObject = new JsonObject();
        }
        jsonObject.addProperty(str2, c1gc4.LIZJ);
        JsonElement jsonTree = GsonProtectorUtils.toJsonTree(GsonUtils.LIZIZ(), c1gc4.LIZLLL);
        if (jsonTree.isJsonObject()) {
            for (Map.Entry<String, JsonElement> entry : jsonTree.getAsJsonObject().entrySet()) {
                jsonObject.add(entry.getKey(), entry.getValue());
            }
        }
        this.LIZ.add(str, jsonObject);
    }
}
