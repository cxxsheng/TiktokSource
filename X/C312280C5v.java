package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C5v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C312280C5v implements InterfaceC312270C5u {
    public final DataCenter LIZIZ;
    public final BehaviorSubject<C312290C5w> LIZJ;
    public final BehaviorSubject<C312290C5w> LIZLLL;
    public final BehaviorSubject LJ;

    @Override // X.InterfaceC312270C5u
    public final void LJFF() {
    }

    @Override // X.InterfaceC312270C5u
    public final BehaviorSubject LIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC312270C5u
    public final BehaviorSubject LJJIIJ() {
        return this.LJ;
    }

    @Override // X.InterfaceC312270C5u
    public final C312290C5w LIZJ() {
        C312290C5w value = this.LIZLLL.getValue();
        if (value == null) {
            return new C312290C5w(0, 0, null, false, false, null, 62);
        }
        return value;
    }

    @Override // X.InterfaceC312270C5u
    public final C312290C5w LJJIII() {
        C312290C5w value = this.LIZJ.getValue();
        if (value == null) {
            return new C312290C5w(0, 0, null, false, false, null, 62);
        }
        return value;
    }

    @Override // X.InterfaceC312270C5u
    public final void reset() {
        LIZLLL(new C312290C5w(LJJIII().LIZ, LJJIII().LIZIZ, null, false, true, null, 44));
        LJ(new C312290C5w(0, 0, null, false, true, null, 46));
    }

    @Override // X.InterfaceC312270C5u
    public final void LIZLLL(C312290C5w value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZLLL.onNext(value);
    }

    public C312280C5v(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZIZ = dataCenter;
        BehaviorSubject<C312290C5w> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(new C312290C5w(0, 0, null, false, false, null, 62));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.LIZJ = behaviorSubjectCreateDefault;
        BehaviorSubject<C312290C5w> behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault(new C312290C5w(0, 0, null, false, false, null, 62));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(...)");
        this.LIZLLL = behaviorSubjectCreateDefault2;
        this.LJ = behaviorSubjectCreateDefault;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005b  */
    @Override // X.InterfaceC312270C5u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C312290C5w r16) {
        /*
            r15 = this;
            r4 = r16
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r3 = r15
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r3.LIZIZ
            r0 = 0
            r7 = 0
            r5 = 0
            boolean r0 = com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt.isMiddlewareAnchor(r1, r0)
            if (r0 != 0) goto L6a
            int r1 = r4.LIZ
            r0 = 10
            if (r1 != r0) goto L6a
            kotlin.properties.ReadOnlyProperty r2 = X.C668970Q5s.k
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C668970Q5s.LIZ
            r0 = 243(0xf3, float:3.4E-43)
            r0 = r1[r0]
            java.lang.Object r0 = r2.getValue(r7, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L6a
            r0 = 2131859959(0x7f1199f7, float:1.935375E38)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            X.0C5w r8 = new X.0C5w
            r9 = 5
            int r10 = r4.LIZIZ
            java.util.List<java.lang.Integer> r11 = r4.LIZJ
            boolean r12 = r4.LIZLLL
            boolean r13 = r4.LJ
            com.bytedance.android.livesdkapi.depend.message.ClientUIInfo r14 = r4.LIZ()
            r8.<init>(r9, r10, r11, r12, r13, r14)
        L45:
            r4 = r8
        L46:
            io.reactivex.subjects.BehaviorSubject<X.0C5w> r2 = r3.LIZJ
            X.0C5E r0 = X.InterfaceC312270C5u.LIZ
            r0.getClass()
            java.util.Set<java.lang.Integer> r1 = X.C0C5E.LIZIZ
            int r0 = r4.LIZ
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L66
            X.0C5w r4 = new X.0C5w
            r11 = 62
            r6 = r5
            r8 = r5
            r9 = r5
            r10 = r7
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
        L66:
            r2.onNext(r4)
            return
        L6a:
            int r1 = r4.LIZ
            int r0 = r4.LIZIZ
            boolean r0 = X.C310600Bzj.LIZLLL(r1, r0)
            if (r0 == 0) goto L46
            X.0C5w r8 = new X.0C5w
            r9 = 9
            java.util.List<java.lang.Integer> r2 = r4.LIZJ
            boolean r1 = r4.LIZLLL
            boolean r0 = r4.LJ
            com.bytedance.android.livesdkapi.depend.message.ClientUIInfo r14 = r4.LIZ()
            r8 = r8
            r10 = r5
            r11 = r2
            r12 = r1
            r13 = r0
            r8.<init>(r9, r10, r11, r12, r13, r14)
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C312280C5v.LJ(X.0C5w):void");
    }

    @Override // X.InterfaceC312270C5u
    public final boolean LIZIZ(int i, int i2) {
        C312290C5w value;
        C312290C5w value2 = this.LIZJ.getValue();
        if (value2 != null && i == value2.LIZ && (value = this.LIZJ.getValue()) != null && i2 == value.LIZIZ) {
            return true;
        }
        return false;
    }
}
