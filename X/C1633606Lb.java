package X;

import com.bytedance.android.livesdkapi.depend.model.live.ClientComponent;
import com.bytedance.android.livesdkapi.depend.model.live.ClientComponentFunctionInfo;
import com.bytedance.android.livesdkapi.depend.model.live.ClientComponentInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.06Lb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1633606Lb {
    public final HashSet<String> LIZ = new HashSet<>();
    public final HashSet<String> LIZIZ = new HashSet<>();
    public final HashMap<String, Boolean> LIZJ = new HashMap<>();
    public final Map<String, String> LIZLLL = new LinkedHashMap();
    public final Map<String, String> LJ = new LinkedHashMap();

    public C1633606Lb(Room room, boolean z) {
        ClientComponent clientComponent;
        Map<String, ClientComponentInfo> landscapeComponentMap;
        Set<Map.Entry<String, ClientComponentInfo>> setEntrySet;
        String functionId;
        boolean zBooleanValue;
        Boolean boolIsOpen;
        ClientComponentFunctionInfo functionDetail;
        ClientComponent clientComponent2;
        if (z) {
            if (room != null && (clientComponent2 = room.clientComponentData) != null) {
                landscapeComponentMap = clientComponent2.getPortraitComponentMap();
            } else {
                return;
            }
        } else if (room != null && (clientComponent = room.clientComponentData) != null) {
            landscapeComponentMap = clientComponent.getLandscapeComponentMap();
        } else {
            return;
        }
        if (landscapeComponentMap != null && (setEntrySet = landscapeComponentMap.entrySet()) != null) {
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String str = (String) entry.getKey();
                ClientComponentInfo clientComponentInfo = (ClientComponentInfo) entry.getValue();
                if (clientComponentInfo != null && (functionDetail = clientComponentInfo.getFunctionDetail()) != null) {
                    functionId = functionDetail.getFunctionId();
                } else {
                    functionId = null;
                }
                ClientComponentInfo clientComponentInfo2 = (ClientComponentInfo) entry.getValue();
                if (clientComponentInfo2 != null && (boolIsOpen = clientComponentInfo2.isOpen()) != null) {
                    zBooleanValue = boolIsOpen.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                if (str != null && !StringsKt__StringsKt.isBlank(str) && functionId != null && !StringsKt__StringsKt.isBlank(functionId)) {
                    this.LIZ.add(str);
                    this.LIZIZ.add(functionId);
                    this.LIZJ.put(functionId, Boolean.valueOf(zBooleanValue));
                    this.LIZLLL.put(str, functionId);
                    this.LJ.put(functionId, str);
                }
            }
        }
    }
}
