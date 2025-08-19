package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ugj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C782940Ugj {
    public final String LIZ;
    public final View LIZIZ;
    public final List<C777090UTo> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function0<Unit> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C782940Ugj)) {
            return false;
        }
        C782940Ugj c782940Ugj = (C782940Ugj) obj;
        return Intrinsics.areEqual(this.LIZ, c782940Ugj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c782940Ugj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c782940Ugj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c782940Ugj.LIZLLL) && Intrinsics.areEqual(this.LJ, c782940Ugj.LJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        View view = this.LIZIZ;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        List<C777090UTo> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Function0<Unit> function0 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0<Unit> function02 = this.LJ;
        return iHashCode4 + (function02 != null ? function02.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewWithExtra(name=");
        sb.append(this.LIZ);
        sb.append(", view=");
        sb.append(this.LIZIZ);
        sb.append(", downGradeMethodsWithPriority=");
        sb.append(this.LIZJ);
        sb.append(", firstViewMethod=");
        sb.append(this.LIZLLL);
        sb.append(", normalViewMethod=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C782940Ugj(String name, View view, List<C777090UTo> list, Function0<Unit> function0, Function0<Unit> function02) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = view;
        this.LIZJ = list;
        this.LIZLLL = function0;
        this.LJ = function02;
    }
}
