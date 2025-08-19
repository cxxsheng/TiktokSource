package X;

import android.app.Activity;
import android.webkit.WebView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qKj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1550180qKj implements InterfaceC1549640qJr {
    public WeakReference<Activity> LIZ;
    public ISchemaData LIZIZ;
    public ISchemaModel LIZJ;
    public C1548480qHz LIZLLL;
    public IKitViewService LJ;
    public WebView LJFF;
    public final C1550190qKk LJI = new C1550190qKk(this);

    @Override // X.InterfaceC1549640qJr
    public final C1548480qHz getExtraParams() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1549640qJr
    public final ISchemaModel getKitModel() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1549640qJr
    public final ISchemaData getSchemaData() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1549640qJr
    public final Activity getActivity() {
        WeakReference<Activity> weakReference = this.LIZ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void LIZ(SchemaModelUnion schemaModelUnion) {
        ISchemaData iSchemaData;
        ISchemaModel iSchemaModel;
        ISchemaModel iSchemaModel2;
        ISchemaModel kitModel = null;
        if (schemaModelUnion != null) {
            iSchemaData = schemaModelUnion.LIZ;
        } else {
            iSchemaData = null;
        }
        this.LIZIZ = iSchemaData;
        if (schemaModelUnion != null) {
            iSchemaModel = schemaModelUnion.LIZIZ;
        } else {
            iSchemaModel = null;
        }
        boolean z = iSchemaModel instanceof BDXContainerModel;
        if (schemaModelUnion != null) {
            iSchemaModel2 = schemaModelUnion.LIZJ;
        } else {
            iSchemaModel2 = null;
        }
        boolean z2 = iSchemaModel2 instanceof BDXPageModel;
        if (schemaModelUnion != null) {
            kitModel = schemaModelUnion.getKitModel();
        }
        this.LIZJ = kitModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC1549640qJr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T extends com.ss.android.ugc.aweme.ad.container.api.business.Business> T get(java.lang.Class<T> r9) {
        /*
            r8 = this;
            java.lang.String r0 = "_cls"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            X.0qKk r7 = r8.LJI
            r7.getClass()
            java.util.HashMap<java.lang.Class<?>, com.ss.android.ugc.aweme.ad.container.api.business.Business> r0 = r7.LIZIZ
            boolean r0 = r0.containsKey(r9)
            r6 = 0
            if (r0 == 0) goto L21
            java.util.HashMap<java.lang.Class<?>, com.ss.android.ugc.aweme.ad.container.api.business.Business> r0 = r7.LIZIZ
            java.lang.Object r1 = r0.get(r9)
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.ad.container.api.business.Business
            if (r0 == 0) goto L20
            r6 = r1
            com.ss.android.ugc.aweme.ad.container.api.business.Business r6 = (com.ss.android.ugc.aweme.ad.container.api.business.Business) r6
        L20:
            return r6
        L21:
            int r0 = r9.getModifiers()
            boolean r0 = java.lang.reflect.Modifier.isAbstract(r0)
            if (r0 != 0) goto L75
            r4 = 1
            java.lang.Class[] r1 = new java.lang.Class[r4]     // Catch: java.lang.Throwable -> L59
            java.lang.Class<X.0qKj> r0 = X.C1550180qKj.class
            r3 = 0
            r1[r3] = r0     // Catch: java.lang.Throwable -> L59
            java.lang.reflect.Constructor r2 = r9.getDeclaredConstructor(r1)     // Catch: java.lang.Throwable -> L59
            r2.setAccessible(r4)     // Catch: java.lang.Throwable -> L59
            java.lang.Object[] r1 = new java.lang.Object[r4]     // Catch: java.lang.Throwable -> L59
            X.0qKj r0 = r7.LIZ     // Catch: java.lang.Throwable -> L59
            r1[r3] = r0     // Catch: java.lang.Throwable -> L59
            java.lang.Object r5 = r2.newInstance(r1)     // Catch: java.lang.Throwable -> L59
            r1 = r5
            com.ss.android.ugc.aweme.ad.container.api.business.Business r1 = (com.ss.android.ugc.aweme.ad.container.api.business.Business) r1     // Catch: java.lang.Throwable -> L57
            if (r1 == 0) goto L55
            java.util.HashMap<java.lang.Class<?>, com.ss.android.ugc.aweme.ad.container.api.business.Business> r0 = r7.LIZIZ     // Catch: java.lang.Throwable -> L57
            java.lang.Object r0 = r0.put(r9, r1)     // Catch: java.lang.Throwable -> L57
            com.ss.android.ugc.aweme.ad.container.api.business.Business r0 = (com.ss.android.ugc.aweme.ad.container.api.business.Business) r0     // Catch: java.lang.Throwable -> L57
        L51:
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L57
            goto L6d
        L55:
            r0 = r6
            goto L51
        L57:
            r4 = move-exception
            goto L5b
        L59:
            r4 = move-exception
            r5 = r6
        L5b:
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ad.con.bu.rif11"
            java.lang.String r0 = "g"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L6d:
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.ad.container.api.business.Business
            if (r0 == 0) goto L20
            r6 = r5
            com.ss.android.ugc.aweme.ad.container.api.business.Business r6 = (com.ss.android.ugc.aweme.ad.container.api.business.Business) r6
            return r6
        L75:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r1 = r9.getSimpleName()
            java.lang.String r0 = "can't use abstract class!"
            java.lang.String r0 = r0.concat(r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1550180qKj.get(java.lang.Class):com.ss.android.ugc.aweme.ad.container.api.business.Business");
    }

    @Override // X.InterfaceC1549640qJr
    public void onEvent(String name, Object obj) {
        Intrinsics.checkNotNullParameter(name, "name");
        IKitViewService iKitViewService = this.LJ;
        if (iKitViewService != null) {
            iKitViewService.sendEvent(name, obj);
        }
    }
}
