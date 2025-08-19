package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.File;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02Zu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C652702Zu {
    public final File LIZ;
    public boolean LIZIZ;
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C652702Zu) {
            return CheckNpe.checkEqual(((C652702Zu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BBoxEcgLogBean:%s,%s", LIZ());
    }

    public C652702Zu(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.LIZ = file;
        this.LIZIZ = false;
        try {
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            String str = (String) StringsKt__StringsKt.split$default((CharSequence) name, new String[]{"_"}, false, 0, 6, (Object) null).get(3);
            if (StringsKt__StringsJVMKt.startsWith$default(str, "17", false, 2, null)) {
                this.LIZJ = Long.parseLong(str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ecg.BBoxEcgLogBean", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
