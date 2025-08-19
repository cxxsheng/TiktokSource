package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CMZ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CMZ extends AbstractC1487370ohQ {
    public static final C0CMZ LIZJ = new C0CMZ();

    @Override // X.AbstractC1487370ohQ
    public final boolean LIZIZ() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0CO4
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value.booleanValue();
    }

    public static void LJFF(C0CMZ c0cmz) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1448940nhR.LIZ.getClass();
        C1448910nhO callback = C1448920nhP.LIZIZ;
        C1451820nm5 config = C1451820nm5.LIZLLL;
        c0cmz.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        c0cmz.LIZJ("on_link_destroyed", linkedHashMap, callback, config);
    }

    public static void LJI(C0CMZ c0cmz) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1448940nhR.LIZ.getClass();
        C1448910nhO callback = C1448920nhP.LIZIZ;
        C1451820nm5 config = C1451820nm5.LIZLLL;
        c0cmz.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        c0cmz.LIZLLL("self_mute", linkedHashMap, callback, config);
    }
}
