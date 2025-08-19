package X;

import com.bytedance.android.livesdkapi.distribution.EXTERNAL_CONFIG_TYPE;
import com.bytedance.android.livesdkapi.distribution.config.ShieldMode;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UQ9, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UQ9 {
    public final Map<EXTERNAL_CONFIG_TYPE, C0UQ1> LIZ;
    public C776460URd LIZIZ;
    public List<String> LIZJ;
    public Map<String, ? extends C04QR> LIZLLL;
    public C282960AwF LJ;
    public boolean LJFF;
    public boolean LJI;

    public C0UQ9() {
        final int i = 0;
        EXTERNAL_CONFIG_TYPE external_config_type = EXTERNAL_CONFIG_TYPE.Guide;
        final ShieldMode shieldMode = ShieldMode.NONE;
        this.LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(EXTERNAL_CONFIG_TYPE.OrientationChange, new C0UQ7(7)), TuplesKt.to(external_config_type, new C0UQ3(true, shieldMode, null)), TuplesKt.to(EXTERNAL_CONFIG_TYPE.Gesture, new C0UQ2(true, shieldMode, null)), TuplesKt.to(EXTERNAL_CONFIG_TYPE.LongPressPanel, new C0UQ1(i) { // from class: X.0UQ5
            /* JADX WARN: Illegal instructions before constructor call */
            {
                ShieldMode shieldMode2 = ShieldMode.NONE;
                Intrinsics.checkNotNullParameter(shieldMode2, "shieldMode");
                super(true, shieldMode2, null);
            }
        }), TuplesKt.to(EXTERNAL_CONFIG_TYPE.Component, new C0UQ1(i) { // from class: X.0UQ4
            /* JADX WARN: Illegal instructions before constructor call */
            {
                ShieldMode shieldMode2 = ShieldMode.NONE;
                Intrinsics.checkNotNullParameter(shieldMode2, "shieldMode");
                super(true, shieldMode2, null);
            }
        }), TuplesKt.to(EXTERNAL_CONFIG_TYPE.Service, new C0UQ1(i) { // from class: X.0UQ6
            /* JADX WARN: Illegal instructions before constructor call */
            {
                ShieldMode shieldMode2 = ShieldMode.NONE;
                Intrinsics.checkNotNullParameter(shieldMode2, "shieldMode");
                super(true, shieldMode2, null);
            }
        }), TuplesKt.to(EXTERNAL_CONFIG_TYPE.LivePage, new C0UQ1(shieldMode) { // from class: X.0UQ8
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(true, shieldMode, null);
                Intrinsics.checkNotNullParameter(shieldMode, "shieldMode");
            }
        }));
        this.LJFF = true;
    }
}
