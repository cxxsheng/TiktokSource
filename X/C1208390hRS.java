package X;

import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0hRS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208390hRS extends BaseTextCardPresenter implements InterfaceC1209270hSs {
    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        InterfaceC1208490hRc<C1208440hRX> interfaceC1208490hRc;
        super.onUnBind();
        C1207240hPb c1207240hPb = (C1207240hPb) this.b;
        if (c1207240hPb != null && (interfaceC1208490hRc = c1207240hPb.f3071m) != null) {
            interfaceC1208490hRc.LIZLLL(U(), this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1209140hSf Z() {
        C1207210hPY c1207210hPY;
        List<C1205890hNQ> listLJFF;
        Object next;
        C1209150hSg c1209150hSgLIZ;
        List<C1209370hT2> listLIZJ;
        C1209150hSg c1209150hSgLIZ2;
        C1209140hSf c1209140hSfLIZ;
        String strLIZ;
        C1209140hSf c1209140hSfLIZ2;
        C1207240hPb c1207240hPb = (C1207240hPb) this.b;
        if (c1207240hPb == null || (c1207210hPY = (C1207210hPY) c1207240hPb.c) == null || (listLJFF = c1207210hPY.LJFF()) == null) {
            return null;
        }
        Iterator<T> it = listLJFF.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C1205890hNQ c1205890hNQ = (C1205890hNQ) next;
                C1209150hSg c1209150hSgLIZ3 = c1205890hNQ.LIZ();
                if (c1209150hSgLIZ3 != null && (c1209140hSfLIZ2 = c1209150hSgLIZ3.LIZ()) != null) {
                    listLIZJ = c1209140hSfLIZ2.LIZJ();
                } else {
                    listLIZJ = null;
                }
                if ((listLIZJ != null && !listLIZJ.isEmpty()) || ((c1209150hSgLIZ2 = c1205890hNQ.LIZ()) != null && (c1209140hSfLIZ = c1209150hSgLIZ2.LIZ()) != null && (strLIZ = c1209140hSfLIZ.LIZ()) != null && strLIZ.length() != 0)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1205890hNQ c1205890hNQ2 = (C1205890hNQ) next;
        if (c1205890hNQ2 == null || (c1209150hSgLIZ = c1205890hNQ2.LIZ()) == null) {
            return null;
        }
        return c1209150hSgLIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter, X.C882050YcC
    public final /* bridge */ /* synthetic */ void T(C1207240hPb<C1207210hPY> c1207240hPb) {
        T(c1207240hPb);
    }

    @Override // X.InterfaceC1209270hSs
    public final void o(C1209030hSU c1209030hSU) {
        C1184790gpO<C1209030hSU> c1184790gpO;
        C1208580hRl c1208580hRl = (C1208580hRl) getQContext().vmOfManager(C1208580hRl.class);
        if (c1208580hRl != null && (c1184790gpO = c1208580hRl.a) != null) {
            c1184790gpO.setValue(c1209030hSU);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x009f  */
    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T(X.C1207240hPb<X.C1207210hPY> r10) {
        /*
            r9 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            super.T(r10)
            X.0hSf r2 = r9.Z()
            com.ss.android.ugc.aweme.kiwi.model.QModel r0 = r9.b
            X.0hPb r0 = (X.C1207240hPb) r0
            r5 = 0
            r3 = 1
            if (r0 == 0) goto La1
            com.ss.ugc.android.cachalot.core.model.FeedStructModel r0 = r0.d
            if (r0 == 0) goto La1
            java.lang.Integer r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt.LJI(r0)
            if (r0 == 0) goto La1
            int r0 = r0.intValue()
            if (r0 != 0) goto La1
            r0 = 1
        L25:
            r6 = 0
            if (r0 == 0) goto L9f
            X.0hRc<X.0hRX> r0 = r10.f3071m
            if (r0 == 0) goto L9d
            com.ss.android.ugc.aweme.search.module.copilot.AiCopilotMode r1 = r0.LIZJ()
        L30:
            com.ss.android.ugc.aweme.search.module.copilot.AiCopilotMode r0 = com.ss.android.ugc.aweme.search.module.copilot.AiCopilotMode.VIEW
            if (r1 != r0) goto L9f
            r8 = 1
        L35:
            if (r2 == 0) goto L8f
            X.0hRc<X.0hRX> r7 = r10.f3071m
            if (r7 == 0) goto L87
            java.lang.String r4 = r9.U()
            X.0hRX r2 = new X.0hRX
            r2.<init>()
            com.ss.android.ugc.aweme.kiwi.model.QModel r0 = r9.b
            X.0hPb r0 = (X.C1207240hPb) r0
            if (r0 == 0) goto L8d
            T r0 = r0.c
            X.0hPY r0 = (X.C1207210hPY) r0
            if (r0 == 0) goto L8d
            X.0hR2 r0 = r0.LIZLLL()
        L54:
            r2.LIZJ(r0)
            com.ss.android.ugc.aweme.kiwi.model.QModel r0 = r9.b
            X.0hPb r0 = (X.C1207240hPb) r0
            if (r0 == 0) goto L72
            T r0 = r0.c
            X.0hPY r0 = (X.C1207210hPY) r0
            if (r0 == 0) goto L72
            java.util.List r1 = r0.LJFF()
            if (r1 == 0) goto L72
            java.util.List r0 = r2.LIZIZ()
            if (r0 == 0) goto L72
            r0.addAll(r1)
        L72:
            X.0hSe r1 = new X.0hSe
            X.0hSf r0 = r9.Z()
            if (r0 == 0) goto L7e
            java.util.List r6 = r0.LIZJ()
        L7e:
            r1.<init>(r3, r6)
            r2.LIZLLL = r1
            X.0hSU r6 = r7.LJ(r2, r4, r5)
        L87:
            if (r8 == 0) goto L8c
            r9.o(r6)
        L8c:
            return
        L8d:
            r0 = r6
            goto L54
        L8f:
            if (r8 == 0) goto L8c
            X.0hRc<X.0hRX> r1 = r10.f3071m
            if (r1 == 0) goto L8c
            java.lang.String r0 = r9.U()
            r1.LIZ(r0, r9, r3)
            return
        L9d:
            r1 = r6
            goto L30
        L9f:
            r8 = 0
            goto L35
        La1:
            r0 = 0
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1208390hRS.T(X.0hPb):void");
    }
}
