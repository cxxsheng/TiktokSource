package X;

import Y.ACListenerS19S0210000_29;
import Y.ACListenerS553S0100000_29;
import android.content.Context;
import com.ss.android.ugc.aweme.CKBeautyContextImpl;
import com.ss.android.ugc.aweme.DefaultBeautyEffectDataImpl;
import com.ss.android.ugc.aweme.business.CKBeautyBusinessManagerImpl;
import com.ss.android.ugc.aweme.property.BeautyRefactorMemoryLeakBugfix;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mDX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391960mDX extends CKBeautyBusinessManagerImpl {
    public final CKBeautyContextImpl LJIIJ;
    public final InterfaceC1392000mDb LJIIJJI;
    public final C0RSN LJIIL;
    public final Context LJIILIIL;
    public final WeakReference<Context> LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;

    @Override // com.ss.android.ugc.aweme.business.CKBeautyBusinessManagerImpl
    public final InterfaceC1392380mED LIZIZ() {
        return (InterfaceC1392380mED) this.LJIIZILJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.business.CKBeautyBusinessManagerImpl
    public final InterfaceC1391780mDF LIZJ() {
        return (InterfaceC1391780mDF) this.LJIJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.business.CKBeautyBusinessManagerImpl
    public final InterfaceC1391800mDH LIZLLL() {
        return (InterfaceC1391800mDH) this.LJIILL.getValue();
    }

    @Override // com.ss.android.ugc.aweme.business.CKBeautyBusinessManagerImpl
    public final InterfaceC1392200mDv LJ() {
        return (InterfaceC1392200mDv) this.LJIILLIIL.getValue();
    }

    public final Context LJIILIIL() {
        if (((Boolean) BeautyRefactorMemoryLeakBugfix.LIZ.getValue()).booleanValue()) {
            WeakReference<Context> weakReference = this.LJIILJJIL;
            if (weakReference != null) {
                return weakReference.get();
            }
            return null;
        }
        return this.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.business.CKBeautyBusinessManagerImpl
    public final void LJII() {
        Context contextLJIILIIL = LJIILIIL();
        if (contextLJIILIIL != null) {
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = "应用中";
            c677850Qbc.LIZ.LIZJ = new C676260QXt(0, 0.0d, 7);
            CreativeStyleToastFactory.LIZ(contextLJIILIIL, c677850Qbc).show();
        }
    }

    @Override // com.ss.android.ugc.aweme.business.CKBeautyBusinessManagerImpl, X.InterfaceC698300RKn
    public final List<C701020RUz> X() {
        Context contextLJIILIIL;
        if (C1391630mD0.LJI(getData()) && (contextLJIILIIL = LJIILIIL()) != null) {
            C1DRD c1drd = new C1DRD();
            C2260271DSc c2260271DSc = c1drd.LIZ;
            c2260271DSc.LIZIZ = "清除美颜";
            c2260271DSc.LIZ = "确认清除所有美颜效果";
            c1drd.LIZIZ("清除", new ACListenerS553S0100000_29(this, 12));
            c1drd.LIZ("取消", new ACListenerS553S0100000_29(this, 13));
            c1drd.LIZ.LJIIZILJ = false;
            CreativeStyleDialogFactory.LIZ(contextLJIILIIL, 1816, c1drd).show();
            InterfaceC1391570mCu interfaceC1391570mCu = this.LJIIL.LIZIZ.LJFF;
            if (interfaceC1391570mCu != null) {
                interfaceC1391570mCu.LJIILIIL("panel_none", C1391630mD0.LIZLLL(getData()));
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return super.X();
    }

    @Override // com.ss.android.ugc.aweme.business.CKBeautyBusinessManagerImpl, X.InterfaceC698300RKn
    public final void l0(C1391640mD1 beauty, int i) {
        InterfaceC1391570mCu interfaceC1391570mCu;
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        if (C1391620mCz.LIZ(getData()) && (interfaceC1391570mCu = this.LJIIL.LIZIZ.LJFF) != null) {
            interfaceC1391570mCu.LJIILL(getData(), beauty, "3");
        }
        super.l0(beauty, i);
    }

    @Override // com.ss.android.ugc.aweme.business.CKBeautyBusinessManagerImpl, X.InterfaceC698300RKn
    public final List<C701020RUz> Y(C1391640mD1 beauty, boolean z) {
        Context contextLJIILIIL;
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        if (z && C1391620mCz.LIZIZ(getData()) && (contextLJIILIIL = LJIILIIL()) != null) {
            C1DRD c1drd = new C1DRD();
            C2260271DSc c2260271DSc = c1drd.LIZ;
            c2260271DSc.LIZIZ = "清除风格";
            c2260271DSc.LIZ = "确认清除风格及相关手动调整";
            c1drd.LIZIZ("清除", new ACListenerS19S0210000_29(this, beauty, z, 0));
            c1drd.LIZ("取消", new ACListenerS553S0100000_29(this, 14));
            c1drd.LIZ.LJIIZILJ = false;
            CreativeStyleDialogFactory.LIZ(contextLJIILIIL, 1816, c1drd).show();
            InterfaceC1391570mCu interfaceC1391570mCu = this.LJIIL.LIZIZ.LJFF;
            if (interfaceC1391570mCu != null) {
                interfaceC1391570mCu.LJIJ(C1391630mD0.LJ(getData()));
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return super.Y(beauty, z);
    }

    @Override // com.ss.android.ugc.aweme.business.CKBeautyBusinessManagerImpl, X.InterfaceC698300RKn
    public final List<C701020RUz> b0(C1391640mD1 beauty, boolean z) {
        int iIntValue;
        C1392110mDm c1392110mDm;
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        if (!beauty.LJ.LJFF) {
            C698400RKx c698400RKx = beauty.LJ.LJII;
            List<C1392110mDm> listLIZ = beauty.LIZLLL.LIZ();
            if (listLIZ != null && (c1392110mDm = (C1392110mDm) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null) {
                iIntValue = Integer.valueOf((int) C1392210mDw.LIZ(c1392110mDm, c1392110mDm.LJI())).intValue();
            } else {
                iIntValue = 0;
            }
            c698400RKx.LIZIZ = iIntValue;
            beauty.LJ.LJFF = true;
        }
        return super.b0(beauty, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ab  */
    @Override // com.ss.android.ugc.aweme.business.CKBeautyBusinessManagerImpl, X.InterfaceC698300RKn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C701020RUz> n0(X.C1391640mD1 r10, boolean r11) {
        /*
            r9 = this;
            java.lang.String r0 = "beauty"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r5 = 0
            java.lang.String r6 = "取消"
            java.lang.String r7 = "确认"
            java.lang.String r8 = "确认使用风格效果"
            r4 = 1816(0x718, float:2.545E-42)
            r2 = 0
            if (r11 == 0) goto Lfc
            boolean r0 = r10.LJIIIZ()
            if (r0 != 0) goto L2f
            java.lang.String r1 = r10.LJIIIIZZ()
            X.0RKt r0 = r9.getData()
            X.0mD1 r0 = X.C1391630mD0.LJ(r0)
            if (r0 == 0) goto L8b
            java.lang.String r0 = r0.LJIIIIZZ()
        L29:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L8d
        L2f:
            X.0RKt r1 = r9.getData()
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.0mD1 r0 = X.C1391630mD0.LJ(r1)
            if (r0 != 0) goto L8d
            boolean r0 = X.C1391630mD0.LJI(r1)
            if (r0 == 0) goto L8d
            android.content.Context r3 = r9.LJIILIIL()
            if (r3 == 0) goto Lfc
            X.1DRD r2 = new X.1DRD
            r2.<init>()
            X.1DSc r1 = r2.LIZ
            r1.LIZIZ = r8
            java.lang.String r0 = "使用风格美颜将替换已有美颜参数"
            r1.LIZ = r0
            Y.ACListenerS19S0210000_29 r1 = new Y.ACListenerS19S0210000_29
            r0 = 1
            r1.<init>(r9, r10, r11, r0)
            r2.LIZIZ(r7, r1)
            Y.ACListenerS256S0200000_29 r1 = new Y.ACListenerS256S0200000_29
            r0 = 10
            r1.<init>(r9, r10, r0)
            r2.LIZ(r6, r1)
            X.1DSc r0 = r2.LIZ
            r0.LJIIZILJ = r5
            X.0Gjb r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory.LIZ(r3, r4, r2)
            r0.show()
            X.0RSN r0 = r9.LJIIL
            X.0mDQ r0 = r0.LIZIZ
            X.0mCu r2 = r0.LJFF
            if (r2 == 0) goto L86
            X.0RKt r1 = r9.getData()
            java.lang.String r0 = "2"
            r2.LJIILL(r1, r10, r0)
        L86:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        L8b:
            r0 = r2
            goto L29
        L8d:
            boolean r0 = r10.LJIIIZ()
            if (r0 != 0) goto Lab
            java.lang.String r1 = r10.LJIIIIZZ()
            X.0RKt r0 = r9.getData()
            X.0mD1 r0 = X.C1391630mD0.LJ(r0)
            if (r0 == 0) goto La5
            java.lang.String r2 = r0.LJIIIIZZ()
        La5:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 != 0) goto Lfc
        Lab:
            X.0RKt r0 = r9.getData()
            boolean r0 = X.C1391620mCz.LIZ(r0)
            if (r0 == 0) goto Lfc
            android.content.Context r3 = r9.LJIILIIL()
            if (r3 == 0) goto Lfc
            X.1DRD r2 = new X.1DRD
            r2.<init>()
            X.1DSc r1 = r2.LIZ
            r1.LIZIZ = r8
            java.lang.String r0 = "使用风格效果将替换当前美颜参数"
            r1.LIZ = r0
            Y.ACListenerS19S0210000_29 r1 = new Y.ACListenerS19S0210000_29
            r0 = 2
            r1.<init>(r9, r10, r11, r0)
            r2.LIZIZ(r7, r1)
            Y.ACListenerS256S0200000_29 r1 = new Y.ACListenerS256S0200000_29
            r0 = 11
            r1.<init>(r9, r10, r0)
            r2.LIZ(r6, r1)
            X.1DSc r0 = r2.LIZ
            r0.LJIIZILJ = r5
            X.0Gjb r0 = com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory.LIZ(r3, r4, r2)
            r0.show()
            X.0RSN r0 = r9.LJIIL
            X.0mDQ r0 = r0.LIZIZ
            X.0mCu r2 = r0.LJFF
            if (r2 == 0) goto Lf7
            X.0RKt r1 = r9.getData()
            java.lang.String r0 = "1"
            r2.LJIILL(r1, r10, r0)
        Lf7:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        Lfc:
            java.util.List r0 = super.n0(r10, r11)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1391960mDX.n0(X.0mD1, boolean):java.util.List");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1391960mDX(CKBeautyContextImpl beautyContext, DefaultBeautyEffectDataImpl effectApi, C1392030mDe beautySource, C0RSN beautyConfig, Context context, WeakReference weakReference, int i) {
        super(beautyContext, effectApi, beautySource, beautyConfig);
        context = (i & 16) != 0 ? null : context;
        weakReference = (i & 32) != 0 ? null : weakReference;
        Intrinsics.checkNotNullParameter(beautyContext, "beautyContext");
        Intrinsics.checkNotNullParameter(effectApi, "effectApi");
        Intrinsics.checkNotNullParameter(beautySource, "beautySource");
        Intrinsics.checkNotNullParameter(beautyConfig, "beautyConfig");
        this.LJIIJ = beautyContext;
        this.LJIIJJI = beautySource;
        this.LJIIL = beautyConfig;
        this.LJIILIIL = context;
        this.LJIILJJIL = weakReference;
        this.LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(620));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(621));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 827));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 828));
    }
}
