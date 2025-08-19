package X;

import com.bytedance.android.live.liveinteract.videotalk.emoji.widget.DynamicEmojiCoreInfo;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q0v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C667700Q0v {
    public C0Q11 LIZ;
    public final BehaviorSubject<C0Q11> LIZIZ;

    public C667700Q0v() {
        C0Q18 c0q18 = new C0Q18();
        this.LIZ = c0q18;
        BehaviorSubject<C0Q11> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(c0q18);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.LIZIZ = behaviorSubjectCreateDefault;
    }

    public final DynamicEmojiCoreInfo LIZ() {
        C0Q11 c0q11 = this.LIZ;
        if (c0q11 instanceof C0Q14) {
            return ((C0Q14) c0q11).LIZ;
        }
        if (c0q11 instanceof C0Q13) {
            return ((C0Q13) c0q11).LIZ;
        }
        if (c0q11 instanceof C0Q15) {
            return ((C0Q15) c0q11).LIZ;
        }
        if (c0q11 instanceof C0Q12) {
            return ((C0Q12) c0q11).LIZ;
        }
        return null;
    }

    public final void LIZIZ(AbstractC667710Q0w action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C667740Q0z) {
            C0Q14 c0q14 = new C0Q14(((C667740Q0z) action).LIZ);
            this.LIZ = c0q14;
            this.LIZIZ.onNext(c0q14);
            return;
        }
        if (action instanceof C667730Q0y) {
            C0Q13 c0q13 = new C0Q13(((C667730Q0y) action).LIZ);
            this.LIZ = c0q13;
            this.LIZIZ.onNext(c0q13);
            return;
        }
        if (action instanceof C0Q10) {
            C0Q15 c0q15 = new C0Q15(((C0Q10) action).LIZ);
            this.LIZ = c0q15;
            this.LIZIZ.onNext(c0q15);
        } else if (action instanceof C667720Q0x) {
            C0Q12 c0q12 = new C0Q12(((C667720Q0x) action).LIZ);
            this.LIZ = c0q12;
            this.LIZIZ.onNext(c0q12);
        } else {
            if (action instanceof C0Q17) {
                C0Q18 c0q18 = new C0Q18();
                this.LIZ = c0q18;
                this.LIZIZ.onNext(c0q18);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
    }
}
