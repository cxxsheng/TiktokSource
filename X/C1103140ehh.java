package X;

import androidx.collection.RenamedArraySet;
import com.ss.android.ugc.aweme.task.commontask.videotask.rule.PageRule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ehh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103140ehh {
    public static final /* synthetic */ int LJFF = 0;
    public final Function5<? super Boolean, ? super Boolean, ? super Boolean, ? super Boolean, ? super Boolean, Boolean> LIZ;
    public final ArrayList<AbstractC1103060ehZ> LIZIZ;
    public final C1103150ehi LIZJ;
    public final RenamedArraySet<Function1<Boolean, Unit>> LIZLLL;
    public boolean LJ;

    public final void LIZIZ() {
        Iterator<AbstractC1103060ehZ> it = this.LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            AbstractC1103060ehZ next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LIZ(this.LIZJ);
        }
    }

    public final void LIZJ() {
        Iterator<AbstractC1103060ehZ> it = this.LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            AbstractC1103060ehZ next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LIZJ(this.LIZJ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ() {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1103140ehh.LIZ():boolean");
    }

    public /* synthetic */ C1103140ehh(C1103130ehg c1103130ehg, Function5 function5) {
        this(true, c1103130ehg, function5, false);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0ehi] */
    public C1103140ehh(boolean z, C1103130ehg taskRule, Function5 ruleCombination, boolean z2) {
        Intrinsics.checkNotNullParameter(taskRule, "taskRule");
        Intrinsics.checkNotNullParameter(ruleCombination, "ruleCombination");
        this.LIZ = ruleCombination;
        ArrayList<AbstractC1103060ehZ> arrayList = new ArrayList<>();
        this.LIZIZ = arrayList;
        this.LIZLLL = new RenamedArraySet<>(0);
        this.LJ = true;
        List<String> listLIZLLL = taskRule.LIZLLL();
        arrayList.add(new C1102010efs(listLIZLLL == null ? new ArrayList<>() : listLIZLLL, true, true, z2));
        List<String> listLIZIZ = taskRule.LIZIZ();
        arrayList.add(new PageRule(listLIZIZ == null ? new ArrayList<>() : listLIZIZ, true));
        C1101940efl c1101940eflLIZJ = taskRule.LIZJ();
        arrayList.add(new C1101910efi(c1101940eflLIZJ == null ? new C1101940efl(false, true, false) : c1101940eflLIZJ, z));
        C1104520ejv c1104520ejvLIZ = taskRule.LIZ();
        if (c1104520ejvLIZ == null) {
            Boolean bool = Boolean.FALSE;
            c1104520ejvLIZ = new C1104520ejv(false, false, bool, false, bool);
        }
        arrayList.add(new C1104510eju(c1104520ejvLIZ, new InterfaceC1103090ehc() { // from class: X.0ehj
            @Override // X.InterfaceC1103090ehc
            public final boolean LIZ(boolean z3, boolean z4) {
                return z3 && z4;
            }
        }));
        this.LIZJ = new InterfaceC1101920efj<Boolean>() { // from class: X.0ehi
            @Override // X.InterfaceC1101920efj
            public final void onChange(Boolean bool2) {
                bool2.booleanValue();
                this.LIZ.LIZ();
            }
        };
    }
}
