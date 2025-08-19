package X;

import com.bytedance.timon.ruler.hardcode.GuardFuseHardCodeValidator;
import com.bytedance.timon.ruler.hardcode.GuardV2HardCodeValidator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.02ju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C714702ju {
    public static final Map<String, C029I> LIZ = MapsKt__MapsKt.mapOf(new Pair("guard", new GuardV2HardCodeValidator()), new Pair("guard_fuse", new GuardFuseHardCodeValidator()), new Pair("bpea", new GuardFuseHardCodeValidator()), new Pair("network_common_params", new GuardFuseHardCodeValidator()), new Pair("api_control_guard", new GuardFuseHardCodeValidator()), new Pair("api_control_fuse", new GuardFuseHardCodeValidator()));
}
