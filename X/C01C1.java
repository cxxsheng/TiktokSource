package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.ArrayList;
import java.util.List;

@ABKey("fps_pendant_switch")
/* renamed from: X.01C1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01C1 implements C01C7 {
    public static final C01C1 LIZ = new C01C1();

    @Override // X.C01C7
    public final String getGroup() {
        return "fps_pendant_switch";
    }

    @Override // X.C01C7
    public final List<Integer> value() {
        ArrayList arrayList = null;
        String[] strArr = (String[]) ABManager.getInstance().getValueSafely(true, "fps_pendant_switch", 31744, null);
        if (strArr != null) {
            arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str)));
            }
        }
        return arrayList;
    }
}
