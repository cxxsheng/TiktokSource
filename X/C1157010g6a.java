package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatSettingsManger;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0g6a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1157010g6a {
    public List<Object> LIZ;

    public final synchronized <T> void LIZIZ(T t2) {
        if (t2 != null) {
            List<Object> list = this.LIZ;
            if (list != null) {
                ((ArrayList) list).remove(t2);
            }
        }
    }

    public final synchronized <T> T LIZ(T t2) {
        boolean zBooleanValue;
        if (t2 == null) {
            return t2;
        }
        LuckyCatSettingsManger luckyCatSettingsManger = C818870Vxa.LIZ;
        luckyCatSettingsManger.getClass();
        Object objLJIIJ = luckyCatSettingsManger.LJIIJ("common", "disable_strong_ref_container");
        if (objLJIIJ instanceof Boolean) {
            zBooleanValue = ((Boolean) objLJIIJ).booleanValue();
        } else {
            zBooleanValue = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disable strong ref container : ");
        sb.append(zBooleanValue);
        C1160410gC4.LIZJ("SimpleStrongRefContainer", StringBuilderCache.release(sb));
        if (zBooleanValue) {
            return t2;
        }
        List<Object> list = this.LIZ;
        if (list == null) {
            this.LIZ = new ArrayList();
        } else if (((ArrayList) list).contains(t2)) {
            return t2;
        }
        ((ArrayList) this.LIZ).add(t2);
        return t2;
    }
}
