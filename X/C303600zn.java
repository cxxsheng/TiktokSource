package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.ArrayList;

@ABKey("ecom_search_send_request_key_config")
/* renamed from: X.00zn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C303600zn {

    @Group(isDefault = true)
    public static final ArrayList<String> LIZ = new ArrayList<>();

    public static ArrayList LIZ() {
        ABManager aBManager = ABManager.getInstance();
        ArrayList<String> arrayList = LIZ;
        ArrayList arrayList2 = (ArrayList) aBManager.getValueSafely(true, "ecom_search_send_request_key_config", 31744, ArrayList.class, arrayList);
        if (arrayList2 != null) {
            return arrayList2;
        }
        return arrayList;
    }
}
