package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0rSW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1593450rSW {
    public static final Boolean LIZ = new SettingKey<Boolean>() { // from class: X.0824
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();
    public static final int LIZIZ = C1621630sBy.LIZJ(new SettingKey<Integer>() { // from class: X.04Vo
    }.getValue().floatValue() * 1.0f);

    public static C1593350rSM LIZ(int i) {
        int i2;
        if (LIZ.booleanValue() && i < (i2 = LIZIZ)) {
            C1587380rIj c1587380rIj = C1587380rIj.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("right margin ");
            sb.append(i);
            sb.append(" too small, use min right margin");
            c1587380rIj.LIZ(StringBuilderCache.release(sb));
            return new C1593350rSM(-1, i2, 2);
        }
        return new C1593350rSM(-1, i, 2);
    }
}
