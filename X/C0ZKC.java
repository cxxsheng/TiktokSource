package X;

import com.ss.android.ugc.aweme.search.mob.ReturnToTopMobEvent;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZKC, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZKC {
    public Function0<String> LIZ;
    public Function0<String> LIZIZ;
    public String LIZJ;
    public String LIZLLL;

    public final void LIZ(ReturnToTopMobEvent<?> returnToTopMobEvent) {
        String strInvoke;
        Function0<String> function0 = this.LIZ;
        String strInvoke2 = null;
        if (function0 != null) {
            strInvoke = function0.invoke();
        } else {
            strInvoke = null;
        }
        returnToTopMobEvent.LJJZ(strInvoke);
        Function0<String> function02 = this.LIZIZ;
        if (function02 != null) {
            strInvoke2 = function02.invoke();
        }
        returnToTopMobEvent.LJJLL(strInvoke2);
        returnToTopMobEvent.LJJIJIIJI(this.LIZJ);
        returnToTopMobEvent.LJJI("ecommerce_subtab_name", this.LIZLLL);
        Intrinsics.checkNotNull(returnToTopMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.ReturnToTopMobEvent");
    }
}
