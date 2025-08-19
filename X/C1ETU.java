package X;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.viewmodel.CreationExtras;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.1ETU, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ETU extends ViewModel {
    public static final C1300390jpq e = new ViewModelProvider.Factory() { // from class: X.0jpq
        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
            return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
            return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final <T extends ViewModel> T create(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new C1ETU();
        }
    };
    public final C1ETV a;
    public final C2286071ETi b;
    public final C1ETV c;
    public String d;

    public C1ETU() {
        C1ETV c1etv = new C1ETV();
        this.a = c1etv;
        this.b = new C2286071ETi();
        this.c = c1etv;
    }

    public final void Zk1(C2286031ETe c2286031ETe) {
        String string = ApplicationHolder.getApplication().getString(R.string.__res_0x7f111ae7);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C1ETV.LJ(this.a, c2286031ETe, new C1ETZ(string, new AbstractC2286001ETb() { // from class: X.1ETf
        }));
    }

    public static final void al1(C1ETX c1etx, C1ETU c1etu, C1ETX c1etx2, AbstractC2285991ETa abstractC2285991ETa) {
        c1etx.e.c = 0;
        c1etu.a.LIZIZ(c1etx2, c1etx, C1ETY.LIZ(false), true);
        if (abstractC2285991ETa instanceof C1ETW) {
            c1etu.a.LIZIZ(abstractC2285991ETa, ((C1ETW) abstractC2285991ETa).clone(), C1ETY.LIZ(false), true);
        }
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f111ae7);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.AbstractC2285991ETa> Yk1(java.lang.String r14, java.util.List<X.C2064107w4> r15, int r16, X.C2286011ETc r17) {
        /*
            r13 = this;
            r5 = 1
            r4 = 0
            if (r14 == 0) goto Lc
            int r0 = r14.length()
            if (r0 == 0) goto Lc
            r13.d = r14
        Lc:
            if (r15 == 0) goto Lf1
            int r0 = r15.size()
            r6 = r17
            if (r0 != r5) goto L44
            java.lang.Object r0 = r15.get(r4)
            X.07w4 r0 = (X.C2064107w4) r0
            java.util.List r0 = r0.LIZIZ()
            if (r0 == 0) goto L28
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L44
        L28:
            X.1ETZ[] r3 = new X.C1ETZ[r5]
            X.1ETZ r2 = new X.1ETZ
            java.lang.Object r0 = r15.get(r4)
            X.07w4 r0 = (X.C2064107w4) r0
            java.lang.String r1 = r0.LIZ()
            X.1ETP r0 = X.C1ETP.LIZ
            r2.<init>(r1, r0)
            r2.c = r6
            r3[r4] = r2
            java.util.List r0 = kotlin.collections.CollectionsKt.mutableListOf(r3)
            return r0
        L44:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r0 = r15.size()
            if (r0 != r5) goto Ldf
            r7 = 1
        L50:
            java.util.Iterator r12 = r15.iterator()
        L54:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto Le2
            java.lang.Object r0 = r12.next()
            X.07w4 r0 = (X.C2064107w4) r0
            java.lang.String r8 = r0.LIZ()
            java.util.List r0 = r0.LIZIZ()
            if (r0 == 0) goto Lcd
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.util.Iterator r9 = r0.iterator()
        L73:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L8e
            java.lang.Object r1 = r9.next()
            r0 = r1
            com.ss.ugc.aweme.RecWord r0 = (com.ss.ugc.aweme.RecWord) r0
            java.lang.String r0 = r0.text
            if (r0 == 0) goto L73
            int r0 = r0.length()
            if (r0 == 0) goto L73
            r2.add(r1)
            goto L73
        L8e:
            java.util.ArrayList r10 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r0)
            r10.<init>(r0)
            java.util.Iterator r11 = r2.iterator()
        L9d:
            boolean r0 = r11.hasNext()
            if (r0 == 0) goto Lba
            java.lang.Object r9 = r11.next()
            com.ss.ugc.aweme.RecWord r9 = (com.ss.ugc.aweme.RecWord) r9
            X.1ETO r2 = new X.1ETO
            java.lang.String r1 = r9.text
            if (r1 != 0) goto Lb1
            java.lang.String r1 = ""
        Lb1:
            int r0 = r9.type
            r2.<init>(r1, r0, r5, r9)
            r10.add(r2)
            goto L9d
        Lba:
            r0 = 4
            kotlin.jvm.internal.AFLambdaS463S0000000_49 r2 = kotlin.jvm.internal.AFLambdaS463S0000000_49.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS463S0000000_49 r2 = (kotlin.jvm.internal.AFLambdaS463S0000000_49) r2
            Y.AComparatorS809S0100000_28 r1 = new Y.AComparatorS809S0100000_28
            r0 = 1
            r1.<init>(r2, r0)
            java.util.List r1 = kotlin.collections.CollectionsKt.sortedWith(r10, r1)
            if (r1 != 0) goto Ld1
        Lcd:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
        Ld1:
            X.1ETW r0 = new X.1ETW
            r2 = r16
            r0.<init>(r8, r1, r2, r4)
            r0.h = r7
            r3.add(r0)
            goto L54
        Ldf:
            r7 = 0
            goto L50
        Le2:
            int r0 = r3.size()
            if (r0 != r5) goto Lf0
            java.lang.Object r0 = r3.get(r4)
            X.1ETa r0 = (X.AbstractC2285991ETa) r0
            r0.c = r6
        Lf0:
            return r3
        Lf1:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1ETU.Yk1(java.lang.String, java.util.List, int, X.1ETc):java.util.List");
    }

    public static final void bl1(C1ETO c1eto, C1ETU c1etu, C1ETW c1etw, C1ETW c1etw2, C1ETX c1etx) {
        DuxToast.showText(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f111ae7);
        c1eto.c = 1;
        c1etu.a.LIZIZ(c1etw, c1etw2, C1ETY.LIZ(false), true);
        C1ETV c1etv = c1etu.a;
        c1etx.getClass();
        c1etv.LIZIZ(c1etx, new C1ETX(c1etx.e, c1etx.d), C1ETY.LIZ(false), true);
    }
}
