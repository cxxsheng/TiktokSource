package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.ArrayList;
import java.util.List;

@ABKey("fps_common_switch")
/* renamed from: X.01C2, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01C2 implements C01C7 {
    public static final C01C2 LIZ = new C01C2();

    @Override // X.C01C7
    public final String getGroup() {
        return "fps_common_switch";
    }

    @Override // X.C01C7
    public final List<Integer> value() {
        ArrayList arrayList = null;
        String[] strArr = (String[]) ABManager.getInstance().getValueSafely(true, "fps_common_switch", 31744, null);
        if (strArr != null) {
            arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str)));
            }
        }
        return arrayList;
    }
}
