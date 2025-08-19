package X;

import com.bytedance.android.livesdk.gift.model.IGiftPage;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;

/* renamed from: X.0ssR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1647960ssR implements InterfaceC1648120ssh {
    public final List<IGiftPage> LIZ() {
        C1647950ssQ c1647950ssQ;
        if (this instanceof C1648610stU) {
            C1647950ssQ c1647950ssQ2 = ((C1648610stU) this).LIZ;
            if (c1647950ssQ2 == null) {
                return null;
            }
            return c1647950ssQ2.LIZ;
        }
        if (!(this instanceof C1648600stT) || (c1647950ssQ = ((C1648600stT) this).LIZ) == null) {
            return null;
        }
        return c1647950ssQ.LIZ;
    }

    public final String LIZLLL() {
        if (this instanceof C1648110ssg) {
            return "IDLE";
        }
        if (this instanceof C1648610stU) {
            return "OnSyncList:";
        }
        if (this instanceof C1648600stT) {
            return "OnSyncFinish";
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<com.bytedance.android.livesdk.gift.model.IGiftPage, java.util.Map<java.lang.Integer, java.util.List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel<?>>>> LIZIZ() {
        /*
            r1 = this;
            boolean r0 = r1 instanceof X.C1648610stU
            if (r0 == 0) goto L15
            r0 = r1
            X.0stU r0 = (X.C1648610stU) r0
            X.0ssQ r0 = r0.LIZ
            if (r0 == 0) goto Lf
            java.util.Map<com.bytedance.android.livesdk.gift.model.IGiftPage, java.util.Map<java.lang.Integer, java.util.List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel<?>>>> r0 = r0.LIZIZ
        Ld:
            if (r0 != 0) goto L14
        Lf:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
        L14:
            return r0
        L15:
            boolean r0 = r1 instanceof X.C1648600stT
            if (r0 == 0) goto Lf
            r0 = r1
            X.0stT r0 = (X.C1648600stT) r0
            X.0ssQ r0 = r0.LIZ
            if (r0 == 0) goto Lf
            java.util.Map<com.bytedance.android.livesdk.gift.model.IGiftPage, java.util.Map<java.lang.Integer, java.util.List<com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel<?>>>> r0 = r0.LIZIZ
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1647960ssR.LIZIZ():java.util.Map");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C1648220ssr> LIZJ() {
        /*
            r1 = this;
            boolean r0 = r1 instanceof X.C1648610stU
            if (r0 == 0) goto L14
            r0 = r1
            X.0stU r0 = (X.C1648610stU) r0
            X.0ssQ r0 = r0.LIZ
            if (r0 == 0) goto Lf
            java.util.List<X.0ssr> r0 = r0.LIZJ
        Ld:
            if (r0 != 0) goto L13
        Lf:
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L13:
            return r0
        L14:
            boolean r0 = r1 instanceof X.C1648600stT
            if (r0 == 0) goto Lf
            r0 = r1
            X.0stT r0 = (X.C1648600stT) r0
            X.0ssQ r0 = r0.LIZ
            if (r0 == 0) goto Lf
            java.util.List<X.0ssr> r0 = r0.LIZJ
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1647960ssR.LIZJ():java.util.List");
    }
}
