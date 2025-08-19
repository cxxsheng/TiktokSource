package X;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* renamed from: X.11zh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19725011zh {
    public final Function0<Unit> LIZ = null;
    public final List<Function0<Unit>> LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(null);
    public final List<ObjectAnimator> LIZJ = CollectionsKt__CollectionsKt.mutableListOf(null);
    public final List<AnimatorSet> LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(null);
    public final List<ValueAnimator> LJ = new ArrayList();

    public final void LIZJ() {
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            Function0 function0 = (Function0) it.next();
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public final void LIZ() {
        C1EWE.LIZIZ(3, "DownloadButtonAnimation", "AnimationHandler clear");
        for (ValueAnimator valueAnimator : this.LIZJ) {
            if (valueAnimator != null && valueAnimator.isRunning()) {
                valueAnimator.cancel();
            }
        }
        for (AnimatorSet animatorSet : this.LIZLLL) {
            if (animatorSet != null && animatorSet.isRunning()) {
                animatorSet.cancel();
            }
        }
        for (ValueAnimator valueAnimator2 : this.LJ) {
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                valueAnimator2.cancel();
            }
        }
        this.LIZJ.clear();
        this.LIZLLL.clear();
        this.LIZJ.clear();
        ((ArrayList) this.LJ).clear();
    }

    public C19725011zh(int i) {
    }

    public static void LIZIZ(C19725011zh c19725011zh, ObjectAnimator objectAnimator, AnimatorSet animatorSet, Function0 function0) {
        c19725011zh.LIZJ.add(objectAnimator);
        c19725011zh.LIZLLL.add(animatorSet);
        ((ArrayList) c19725011zh.LJ).add(null);
        c19725011zh.LIZIZ.add(function0);
    }
}
