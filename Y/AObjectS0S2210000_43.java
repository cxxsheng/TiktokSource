package Y;

import X.C21097817aX;
import X.C21098017aZ;
import X.C21099317am;
import X.InterfaceC21099417an;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AObjectS0S2210000_43 implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS0S2210000_43 aObjectS0S2210000_43, Object obj) {
        C21097817aX c21097817aX = (C21097817aX) aObjectS0S2210000_43.l2;
        String str = aObjectS0S2210000_43.s0;
        boolean z = aObjectS0S2210000_43.z4;
        BehaviorSubject behaviorSubject = (BehaviorSubject) aObjectS0S2210000_43.l3;
        String str2 = aObjectS0S2210000_43.s1;
        InterfaceC21099417an interfaceC21099417an = (InterfaceC21099417an) obj;
        Intrinsics.checkNotNull(interfaceC21099417an);
        C21099317am.LIZIZ(c21097817aX, str, interfaceC21099417an, z);
        behaviorSubject.onNext(new C21098017aZ(str2, c21097817aX));
        if (c21097817aX.LIZIZ()) {
            behaviorSubject.onComplete();
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS0S2210000_43 aObjectS0S2210000_43, Object obj) {
        C21097817aX c21097817aX = (C21097817aX) aObjectS0S2210000_43.l2;
        String str = aObjectS0S2210000_43.s0;
        boolean z = aObjectS0S2210000_43.z4;
        BehaviorSubject behaviorSubject = (BehaviorSubject) aObjectS0S2210000_43.l3;
        String str2 = aObjectS0S2210000_43.s1;
        C21099317am.LIZIZ(c21097817aX, str, C21099317am.LIZ(), z);
        behaviorSubject.onNext(new C21098017aZ(str2, c21097817aX));
        if (c21097817aX.LIZIZ()) {
            behaviorSubject.onComplete();
        }
        return Unit.INSTANCE;
    }

    public AObjectS0S2210000_43(C21097817aX c21097817aX, String str, boolean z, BehaviorSubject behaviorSubject, String str2, int i) {
        this.$t = i;
        this.l2 = c21097817aX;
        this.s0 = str;
        this.z4 = z;
        this.l3 = behaviorSubject;
        this.s1 = str2;
    }
}
