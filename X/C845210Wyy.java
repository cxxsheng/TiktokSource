package X;

import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.LessonListSourceType;
import com.bytedance.ies.ugc.aweme.classroom.ui.adapter.ClassroomListAdapter;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wyy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C845210Wyy {
    public final EzListAdapter<String, InterfaceC844280WxT> LIZ;
    public final int LIZIZ;
    public final LessonListSourceType LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C845210Wyy) {
            return CheckNpe.checkEqual(((C845210Wyy) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RegistryConfig:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C845210Wyy(ClassroomListAdapter adapter, int i, LessonListSourceType sourceType, boolean z, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(sourceType, "sourceType");
        this.LIZ = adapter;
        this.LIZIZ = i;
        this.LIZJ = sourceType;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = z3;
    }
}
