package X;

import android.app.Application;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.filter.repository.api.util.DataFunctionsKt;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R7U, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R7U extends C0R7X implements C0R7W {
    public final Keva LIZ = Keva.getRepo("CameraFilterStrategy_Repo");

    @Override // X.C0R7X
    public final int LJ() {
        return C2268221DjV.LIZ().LJIJJLI().getFrontCameraFilter(-1);
    }

    @Override // X.C0R7W
    public final boolean LIZ() {
        return !Intrinsics.areEqual(this.LIZ.getString("CameraFilter_Selected_Filter", ""), "");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
    @Override // X.C0R7W
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZJ() {
        /*
            r9 = this;
            com.bytedance.keva.Keva r1 = r9.LIZ
            java.lang.String r0 = "CameraFilter_Selected_Filter"
            java.lang.String r7 = ""
            java.lang.String r6 = r1.getString(r0, r7)
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0RIT r0 = r0.LJJZZI()
            X.0lbE r8 = r0.LJI()
            r5 = 0
            X.0R7Z r0 = r8.LJIIL()     // Catch: java.lang.Throwable -> L6e
            androidx.lifecycle.MutableLiveData r0 = r0.LIZLLL()     // Catch: java.lang.Throwable -> L6e
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L6e
            java.util.Collection r0 = (java.util.Collection) r0     // Catch: java.lang.Throwable -> L6e
            r4 = 1
            if (r0 == 0) goto L30
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L6e
            if (r0 != 0) goto L30
            r0 = 0
            goto L31
        L30:
            r0 = 1
        L31:
            if (r0 != 0) goto L65
            X.0R7Z r0 = r8.LJIIL()     // Catch: java.lang.Throwable -> L6e
            androidx.lifecycle.MutableLiveData r0 = r0.LIZLLL()     // Catch: java.lang.Throwable -> L6e
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L6e
            java.util.List r0 = (java.util.List) r0     // Catch: java.lang.Throwable -> L6e
            r3 = 0
            if (r0 == 0) goto L62
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L6e
        L48:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L6e
            if (r0 == 0) goto L60
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L6e
            r0 = r1
            com.ss.android.ugc.aweme.filter.FilterBean r0 = (com.ss.android.ugc.aweme.filter.FilterBean) r0     // Catch: java.lang.Throwable -> L6e
            java.lang.String r0 = r0.getResId()     // Catch: java.lang.Throwable -> L6e
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)     // Catch: java.lang.Throwable -> L6e
            if (r0 == 0) goto L48
            r3 = r1
        L60:
            com.ss.android.ugc.aweme.filter.FilterBean r3 = (com.ss.android.ugc.aweme.filter.FilterBean) r3     // Catch: java.lang.Throwable -> L6e
        L62:
            if (r3 != 0) goto L65
            goto L66
        L65:
            r4 = 0
        L66:
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r4)     // Catch: java.lang.Throwable -> L6e
            kotlin.Result.m1866constructorimpl(r2)     // Catch: java.lang.Throwable -> L6e
            goto L81
        L6e:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sho.con1.cam46"
            java.lang.String r2 = "gdeffilfocam"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r2 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r2)
        L81:
            java.lang.Boolean r1 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.Result.m1872isFailureimpl(r2)
            if (r0 == 0) goto L8a
            r2 = r1
        L8a:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r1 = r2.booleanValue()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)
            if (r0 != 0) goto L9c
            if (r1 != 0) goto L9c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            return r6
        L9c:
            com.ss.android.ugc.aweme.filter.FilterBean r0 = LJII(r8)
            if (r0 == 0) goto Laa
            java.lang.String r6 = r0.getResId()
        La6:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            return r6
        Laa:
            X.0R7Z r0 = r8.LJIIL()
            com.ss.android.ugc.aweme.filter.FilterBean r0 = X.C0SYF.LIZLLL(r0, r5)
            java.lang.String r6 = r0.getResId()
            goto La6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0R7U.LIZJ():java.lang.String");
    }

    @Override // X.C0R7W
    public final void LIZIZ(String filterResId) {
        Intrinsics.checkNotNullParameter(filterResId, "filterResId");
        this.LIZ.storeString("CameraFilter_Selected_Filter", filterResId);
    }

    @Override // X.C0R7X
    public final void LJI(int i) {
        C2268221DjV.LIZ().LJIJJLI().setFrontCameraFilter(i);
    }

    public static FilterBean LJII(InterfaceC1368210lbE interfaceC1368210lbE) {
        C0R7Z c0r7zLJIIL;
        Collection collection;
        List list;
        FilterBean filterBean;
        Application application = C2317371Fga.LIZ;
        synchronized (C2317371Fga.class) {
            c0r7zLJIIL = C2268221DjV.LIZ().LJJZZI().LJI().LJIIL();
        }
        Map.Entry entry = (Map.Entry) CollectionsKt___CollectionsKt.firstOrNull(DataFunctionsKt.LIZ((List) c0r7zLJIIL.LIZIZ().getValue()).entrySet());
        if (entry == null || (collection = (Collection) entry.getValue()) == null || collection.isEmpty() || (list = (List) entry.getValue()) == null || (filterBean = (FilterBean) CollectionsKt___CollectionsKt.firstOrNull(list)) == null || !C0SYF.LJIIJJI(filterBean, interfaceC1368210lbE)) {
            return null;
        }
        return filterBean;
    }

    @Override // X.C0R7X
    public final int LJFF(int i, InterfaceC1368210lbE filterRepository) {
        Intrinsics.checkNotNullParameter(filterRepository, "filterRepository");
        FilterBean filterBeanLJII = LJII(filterRepository);
        if (filterBeanLJII != null) {
            return filterBeanLJII.getId();
        }
        return C0SYF.LIZLLL(filterRepository.LJIIL(), 0).getId();
    }
}
