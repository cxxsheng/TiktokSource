package X;

import Y.AObjectS330S0200000_18;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T98, reason: invalid class name */
/* loaded from: classes11.dex */
public final /* synthetic */ class C0T98 implements Function1 {
    public final /* synthetic */ C0TH7 a;
    public final /* synthetic */ DraftSaveFrom c;
    public final /* synthetic */ boolean b = true;
    public final /* synthetic */ Runnable d = null;

    public /* synthetic */ C0T98(C0TH7 c0th7, DraftSaveFrom draftSaveFrom) {
        this.a = c0th7;
        this.c = draftSaveFrom;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        T tInvoke;
        final C0TH7 c0th7 = this.a;
        final boolean z = this.b;
        final DraftSaveFrom draftSaveFrom = this.c;
        final Runnable runnable = this.d;
        C420420GTt c420420GTt = (C420420GTt) obj;
        c0th7.getClass();
        CreativeLoginDSLKt.LJII(c420420GTt, new AObjectS330S0200000_18(c0th7, z, draftSaveFrom, runnable, 4));
        Function0 function0 = new Function0() { // from class: X.0T59
            /* JADX WARN: Removed duplicated region for block: B:157:0x05ec  */
            /* JADX WARN: Removed duplicated region for block: B:74:0x02ec  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x002f  */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invoke() {
                /*
                    Method dump skipped, instructions count: 2115
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0T59.invoke():java.lang.Object");
            }
        };
        Intrinsics.checkNotNullParameter(c420420GTt, "<this>");
        if (c420420GTt.LIZ) {
            tInvoke = function0.invoke();
        } else {
            tInvoke = 0;
        }
        c420420GTt.LIZIZ = tInvoke;
        return Unit.INSTANCE;
    }
}
