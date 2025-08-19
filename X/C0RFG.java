package X;

import X.InterfaceC690860Qwb;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.als.LogicComponent;
import com.google.common.base.Supplier;
import com.ss.android.ugc.aweme.api.IntensityChangeState;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RFG, reason: invalid class name */
/* loaded from: classes9.dex */
public abstract class C0RFG<API extends InterfaceC690860Qwb> extends LogicComponent<API> implements InterfaceC690860Qwb, InterfaceC680210QfQ {
    public final C1391850mDM a;
    public final C1391890mDQ b;
    public final Supplier<String> c;
    public final Boolean d;
    public final C1391150mCE e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;

    @Override // X.InterfaceC690860Qwb
    public void r9() {
    }

    public abstract InterfaceC1373870lkM s0();

    public InterfaceC698290RKm u0() {
        return null;
    }

    @Override // X.InterfaceC690860Qwb
    public final C1391850mDM Fh() {
        return this.a;
    }

    @Override // X.InterfaceC690860Qwb
    public final C1391890mDQ rZ0() {
        return this.b;
    }

    @Override // X.InterfaceC690860Qwb
    public final C1391150mCE vg() {
        return this.e;
    }

    @Override // X.InterfaceC690860Qwb
    public final void Ag() {
        x0().LIZIZ().Ag();
    }

    @Override // X.InterfaceC690860Qwb
    public final void LJLLL() {
        x0().LIZIZ().LJLLL();
    }

    @Override // X.InterfaceC690860Qwb
    public final boolean LJZI() {
        return x0().LIZIZ().LJZI();
    }

    @Override // X.InterfaceC690860Qwb
    public final void P() {
        x0().LIZIZ().W();
    }

    @Override // X.InterfaceC690860Qwb
    public final void V() {
        x0().LIZJ().LIZJ();
    }

    @Override // X.InterfaceC690860Qwb
    public final void Xc() {
        x0().LIZIZ().Xc();
    }

    @Override // X.InterfaceC690860Qwb
    public final C0RF7 Yr0() {
        return (C0RF7) this.k.getValue();
    }

    @Override // X.InterfaceC690860Qwb
    public final void a3() {
        x0().LIZIZ().a3();
    }

    @Override // X.InterfaceC690860Qwb
    public final InterfaceC1391250mCO oW() {
        return (InterfaceC1391250mCO) this.j.getValue();
    }

    @Override // X.InterfaceC690860Qwb
    public final C0TM6 ri() {
        return (C0TM6) this.i.getValue();
    }

    public final C0RFH x0() {
        return (C0RFH) this.f.getValue();
    }

    @Override // X.InterfaceC690860Qwb
    public final void applyBeauty() {
        CKBeautyLog.LIZIZ("xmq-beauty: inner load beauty");
        x0().LIZIZ().applyBeauty();
    }

    public final InterfaceC1391250mCO t0() {
        return new C698380RKv((MutableLiveData) this.g.getValue(), (MutableLiveData) this.h.getValue(), x0().LIZ().LIZJ, this);
    }

    @Override // X.InterfaceC690860Qwb
    public final void y3() {
        if (this.a.LJJIII) {
            x0().LIZIZ().y3();
        }
    }

    @Override // com.bytedance.als.LogicComponent
    public void onCreate() {
        super.onCreate();
        CKBeautyLog.LIZ("PreFetchBeautyData-Step day_happy CKBeautyComponent onCreate new-beauty");
        x0().LIZ().LIZIZ(this, new ALambdaS900S0100000_16(this, (C0RFG<InterfaceC690860Qwb>) 1172), true);
        x0().LIZIZ().LJJIIJZLJL();
    }

    @Override // X.InterfaceC690860Qwb
    public void i6(String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        x0().LIZJ().LIZLLL(itemId);
    }

    public final void z0(C698360RKt c698360RKt) {
        Collection collection = (Collection) ((LiveData) this.g.getValue()).getValue();
        if ((collection == null || collection.isEmpty()) && (!c698360RKt.LIZ.isEmpty())) {
            J8(c698360RKt.LIZ);
        }
        if (!c698360RKt.LIZ.isEmpty()) {
            ((LiveData) this.g.getValue()).setValue(c698360RKt.LIZ);
            ((LiveData) this.h.getValue()).setValue(c698360RKt.LIZIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c5  */
    @Override // X.InterfaceC690860Qwb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void J8(java.util.List<X.C1391680mD5> r18) {
        /*
            r17 = this;
            r2 = r17
            r0 = r18
            if (r0 != 0) goto L14
            kotlin.Lazy r0 = r2.g
            java.lang.Object r0 = r0.getValue()
            androidx.lifecycle.LiveData r0 = (androidx.lifecycle.LiveData) r0
            java.lang.Object r0 = r0.getValue()
            java.util.List r0 = (java.util.List) r0
        L14:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            if (r0 == 0) goto Lc8
            java.util.Iterator r8 = r0.iterator()
        L1f:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto Lc8
            java.lang.Object r5 = r8.next()
            X.0mD5 r5 = (X.C1391680mD5) r5
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>()
            kotlin.jvm.internal.Ref$BooleanRef r4 = new kotlin.jvm.internal.Ref$BooleanRef
            r4.<init>()
            java.util.List<X.0mD5> r0 = r5.LIZLLL
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            java.lang.String r15 = ""
            if (r0 == 0) goto L8c
            java.util.List<X.0mD5> r0 = r5.LIZLLL
            java.util.Iterator r7 = r0.iterator()
        L51:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L8a
            java.lang.Object r6 = r7.next()
            r3 = r6
            X.0mD5 r3 = (X.C1391680mD5) r3
            X.0mD6 r0 = r3.LJ
            boolean r0 = r0.LIZ
            if (r0 == 0) goto L51
            X.0mD5 r0 = X.C1390800mBf.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 != 0) goto L51
        L6c:
            X.0mD5 r6 = (X.C1391680mD5) r6
            if (r6 == 0) goto La2
            X.0mBe r0 = r6.LIZ
            java.lang.String r11 = r0.LIZ
            java.util.List<X.0mD1> r0 = r6.LIZJ
            java.util.Iterator r3 = r0.iterator()
        L7a:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto La3
            java.lang.Object r0 = r3.next()
            X.0mD1 r0 = (X.C1391640mD1) r0
            X.C698390RKw.LIZ(r13, r14, r4, r0)
            goto L7a
        L8a:
            r6 = 0
            goto L6c
        L8c:
            java.util.List<X.0mD1> r0 = r5.LIZJ
            java.util.Iterator r3 = r0.iterator()
        L92:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto La2
            java.lang.Object r0 = r3.next()
            X.0mD1 r0 = (X.C1391640mD1) r0
            X.C698390RKw.LIZ(r13, r14, r4, r0)
            goto L92
        La2:
            r11 = r15
        La3:
            X.0mD1 r3 = X.C1391630mD0.LJFF(r5)
            if (r3 == 0) goto Lc5
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r3.LIZ
            java.lang.String r15 = r0.getId()
            com.ss.android.ugc.effectmanager.effect.model.Effect r0 = r3.LIZ
            java.lang.String r16 = r0.getName()
        Lb5:
            X.0TM5 r9 = new X.0TM5
            X.0mBe r0 = r5.LIZ
            java.lang.String r10 = r0.LIZ
            boolean r12 = r4.element
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            r1.add(r9)
            goto L1f
        Lc5:
            r16 = r15
            goto Lb5
        Lc8:
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Lee
            kotlin.Lazy r0 = r2.i
            java.lang.Object r0 = r0.getValue()
            X.0TM6 r0 = (X.C0TM6) r0
            java.util.List r0 = r0.LIZIZ()
            r0.clear()
            kotlin.Lazy r0 = r2.i
            java.lang.Object r0 = r0.getValue()
            X.0TM6 r0 = (X.C0TM6) r0
            java.util.List r0 = r0.LIZIZ()
            r0.addAll(r1)
        Lee:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0RFG.J8(java.util.List):void");
    }

    @Override // X.InterfaceC690860Qwb
    public final void si(String itemId, int i, IntensityChangeState changeState) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(changeState, "changeState");
        x0().LIZJ().LIZ(itemId, i, changeState);
    }

    public C0RFG(C1391850mDM aBBeautyConfig, C1391890mDQ providerConfig, C0RFB c0rfb, Boolean bool, C1391150mCE viewConfig) {
        Intrinsics.checkNotNullParameter(aBBeautyConfig, "aBBeautyConfig");
        Intrinsics.checkNotNullParameter(providerConfig, "providerConfig");
        Intrinsics.checkNotNullParameter(viewConfig, "viewConfig");
        this.a = aBBeautyConfig;
        this.b = providerConfig;
        this.c = c0rfb;
        this.d = bool;
        this.e = viewConfig;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, (C0RFG<InterfaceC690860Qwb>) 1098));
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(802));
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(803));
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(801));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, (C0RFG<InterfaceC690860Qwb>) 1096));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, (C0RFG<InterfaceC690860Qwb>) 1099));
    }
}
