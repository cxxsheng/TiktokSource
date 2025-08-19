package X;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.13Es, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20019913Es {
    public static final /* synthetic */ int LIZIZ = 0;
    public final String LIZ;

    public C20019913Es(String filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        this.LIZ = C20019713Eq.LIZLLL(filter);
    }

    public boolean LIZ(C19948512ue c19948512ue) {
        if (!StringsKt__StringsJVMKt.equals(this.LIZ, "false", true) && !Intrinsics.areEqual(this.LIZ, "0")) {
            if (!StringsKt__StringsJVMKt.equals(this.LIZ, "true", true)) {
                Intrinsics.areEqual(this.LIZ, ProfileManager.VERSION);
            }
            return true;
        }
        return false;
    }
}
