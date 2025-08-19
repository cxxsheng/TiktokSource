package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.ArrayList;
import java.util.List;

@ABKey("fps_feed_switch")
/* renamed from: X.01C3, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01C3 implements C01C7 {
    public static final C01C3 LIZ = new C01C3();

    @Override // X.C01C7
    public final String getGroup() {
        return "fps_feed_switch";
    }

    @Override // X.C01C7
    public final List<Integer> value() {
        ArrayList arrayList = null;
        String[] strArr = (String[]) ABManager.getInstance().getValueSafely(true, "fps_feed_switch", 31744, null);
        if (strArr != null) {
            arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str)));
            }
        }
        return arrayList;
    }
}
