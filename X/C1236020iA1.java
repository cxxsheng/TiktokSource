package X;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("squirtle_sec_sensitive_filter")
/* renamed from: X.0iA1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236020iA1 {

    @Group("squirtle_sec_sensitive_filter")
    public static final C1236030iA2 LIZ;
    public static final C1236030iA2 LIZIZ;

    static {
        C1236030iA2 c1236030iA2 = new C1236030iA2(new C1235920i9r(CollectionsKt__CollectionsJVMKt.listOf("none"), CollectionsKt__CollectionsJVMKt.listOf("none")), new C1235920i9r(CollectionsKt__CollectionsJVMKt.listOf("none"), CollectionsKt__CollectionsJVMKt.listOf("none")), new C1235920i9r(CollectionsKt__CollectionsJVMKt.listOf("none"), CollectionsKt__CollectionsJVMKt.listOf("none")));
        LIZ = c1236030iA2;
        C1236030iA2 c1236030iA22 = (C1236030iA2) C385001Uv.LJ("ab_repo_cold_boot").LJII("squirtle_sec_sensitive_filter", "com/bytedance/ies/security/settings/SquirtleSensitiveFilterConfig", C1236030iA2.class, c1236030iA2, "ExpGroup1");
        if (c1236030iA22 != null) {
            c1236030iA2 = c1236030iA22;
        }
        LIZIZ = c1236030iA2;
    }

    public static C1235920i9r LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        int iHashCode = scene.hashCode();
        if (iHashCode != -1705609098) {
            if (iHashCode != 1239745267) {
                if (iHashCode == 1664502704 && scene.equals("appjump_security")) {
                    return LIZIZ.LIZ();
                }
            } else if (scene.equals("exported_mgr_security")) {
                return LIZIZ.LIZIZ();
            }
        } else if (scene.equals("route_security")) {
            return LIZIZ.LIZLLL();
        }
        return new C1235920i9r(CollectionsKt__CollectionsJVMKt.listOf("none"), CollectionsKt__CollectionsJVMKt.listOf("none"));
    }
}
