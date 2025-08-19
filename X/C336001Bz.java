package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.ArrayList;
import java.util.List;

@ABKey("fps_coin_switch")
/* renamed from: X.01Bz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C336001Bz implements C01C7 {
    public static final C336001Bz LIZ = new C336001Bz();

    @Override // X.C01C7
    public final String getGroup() {
        return "fps_coin_switch";
    }

    @Override // X.C01C7
    public final List<Integer> value() {
        ArrayList arrayList = null;
        String[] strArr = (String[]) ABManager.getInstance().getValueSafely(true, "fps_coin_switch", 31744, null);
        if (strArr != null) {
            arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str)));
            }
        }
        return arrayList;
    }
}
