package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashSet;

@ABKey("ALogLargeObjectOptWhiteListAB")
/* renamed from: X.01fe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C433501fe {

    @Group(isDefault = true, value = "默认")
    public static final C433601ff LIZ = new C433601ff();
    public static C433601ff LIZIZ = null;
    public static volatile HashSet<String> LIZJ = null;

    public static void LIZ() {
        if (LIZIZ != null) {
            return;
        }
        C433601ff c433601ff = (C433601ff) ABManager.getInstance().getValueSafely(true, "ALogLargeObjectOptWhiteListAB", 31744, C433601ff.class, LIZ);
        LIZIZ = c433601ff;
        if (c433601ff != null) {
            HashSet<String> hashSet = new HashSet<>();
            String str = LIZIZ.LIZ;
            if (str != null) {
                String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                for (String str2 : strArrSplit) {
                    hashSet.add(str2);
                }
                LIZJ = hashSet;
            }
        }
        LIZIZ = LIZ;
    }
}
