package X;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("enable_applog_ticket")
/* renamed from: X.01Qg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C373101Qg {

    @Group
    public static final C373201Qh LIZ = new C373201Qh(false, 100, true, true);
    public static final Lazy LIZIZ;
    public static final boolean LIZJ;
    public static final int LIZLLL;
    public static final boolean LJ;
    public static final boolean LJFF;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01Qf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
                C373201Qh c373201Qh = C373101Qg.LIZ;
                Object objLJII = c385001UvLJ.LJII("enable_applog_ticket", "com/ss/android/ugc/aweme/experiment/EnableAppLogTicket", C373201Qh.class, c373201Qh, "ExpGroup2");
                if (objLJII != null) {
                    return objLJII;
                }
                return c373201Qh;
            }
        });
        LIZIZ = lazy;
        LIZJ = ((C373201Qh) lazy.getValue()).LIZJ();
        LIZLLL = ((C373201Qh) lazy.getValue()).LJ();
        LJ = ((C373201Qh) lazy.getValue()).LIZ();
        LJFF = ((C373201Qh) lazy.getValue()).LIZIZ();
    }
}
