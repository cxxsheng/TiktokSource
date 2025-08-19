package X;

import com.bytedance.android.live.core.setting.SettingKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rYL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1597060rYL {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final int LIZJ;
    public static final int LIZLLL;
    public static final boolean LJ;
    public static final int LJFF;
    public static final int LJI;
    public static final boolean LJII;

    static {
        C1597090rYO c1597090rYO = new SettingKey<C1597070rYM>() { // from class: X.0rYO
            {
                new C1597070rYM();
                new C1597070rYM();
            }
        };
        LIZ = c1597090rYO.getValue().LIZLLL();
        LIZIZ = c1597090rYO.getValue().LIZ();
        LIZJ = c1597090rYO.getValue().LIZJ();
        LIZLLL = c1597090rYO.getValue().LIZIZ();
        LJ = c1597090rYO.getValue().LJ();
        LJFF = c1597090rYO.getValue().LJI();
        LJI = c1597090rYO.getValue().LJFF();
        Boolean value = new SettingKey<Boolean>() { // from class: X.082b
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LJII = value.booleanValue();
    }
}
