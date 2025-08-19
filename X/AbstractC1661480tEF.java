package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.api.spv.model.SlidesPhotosModel;
import com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tEF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1661480tEF implements InterfaceC1661560tEN {
    public final C1661240tDr a;
    public final ISlidesContext b;
    public boolean c;
    public final Fragment d;
    public SlidesPhotosModel e;
    public final C1661510tEI f;
    public final String g;
    public Aweme h;
    public final FragmentActivity i;

    public void LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public abstract void LIZIZ(SlidesPhotosModel slidesPhotosModel);

    public abstract void LIZJ();

    @Override // X.InterfaceC1661560tEN
    public void onClipProgressFull(int i) {
    }

    @Override // X.InterfaceC1661560tEN
    public void onConfigChanged() {
    }

    @Override // X.InterfaceC1661560tEN
    public void onDestroy() {
    }

    @Override // X.InterfaceC1661560tEN
    public void onPageScrollStateChanged(int i) {
    }

    @Override // X.InterfaceC1661560tEN
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // X.InterfaceC1661560tEN
    public void onSelected(boolean z) {
    }

    @Override // X.InterfaceC1661560tEN
    public void reset() {
    }

    @Override // X.InterfaceC1661490tEG
    public final String getUniqueKey() {
        return this.b.getUniqueKey();
    }

    @Override // X.InterfaceC1661560tEN
    public final void unbind() {
        this.h = null;
        this.e = null;
        LIZJ();
    }

    @Override // X.InterfaceC1661560tEN
    public final void bind(SlidesPhotosModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.e = model;
        this.h = model.getAweme();
        if (!this.c) {
            Fragment fragment = this.d;
            if (fragment != null) {
                LIZ(fragment);
            }
            this.c = true;
        }
        LIZIZ(model);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AbstractC1661480tEF(X.C1661240tDr r7, com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext r8) {
        /*
            r6 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "slidesContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r6.<init>()
            r6.a = r7
            r6.b = r8
            androidx.fragment.app.Fragment r3 = r7.LIZIZ
            r6.d = r3
            java.lang.Class<X.0tEI> r2 = X.C1661510tEI.class
            r5 = 0
            if (r3 == 0) goto L3c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L41
            r0.<init>()     // Catch: java.lang.Throwable -> L41
            java.lang.String r1 = r2.getName()     // Catch: java.lang.Throwable -> L41
            java.lang.String r0 = r6.getUniqueKey()     // Catch: java.lang.Throwable -> L41
            java.lang.String r1 = O.O.C(r1, r0)     // Catch: java.lang.Throwable -> L41
            X.0BMU r0 = new X.0BMU     // Catch: java.lang.Throwable -> L41
            r0.<init>()     // Catch: java.lang.Throwable -> L41
            androidx.lifecycle.ViewModelProvider r0 = androidx.lifecycle.ViewModelProviders.of(r3, r0)     // Catch: java.lang.Throwable -> L41
            androidx.lifecycle.ViewModel r1 = r0.get(r1, r2)     // Catch: java.lang.Throwable -> L41
            com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel r1 = (com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel) r1     // Catch: java.lang.Throwable -> L41
            if (r1 != 0) goto L3d
        L3c:
            r1 = r5
        L3d:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L41
            goto L54
        L41:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.d.mix.ui.pho3.pre.bas129"
            java.lang.String r2 = "<i"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L54:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L5b
            r1 = r5
        L5b:
            com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel r1 = (com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel) r1
            X.0tEI r1 = (X.C1661510tEI) r1
            if (r1 != 0) goto L6e
            com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext r1 = r6.b
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.presenter.InternalContext"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            X.0tEW r1 = (X.InterfaceC1661650tEW) r1
            X.0tEI r1 = r1.getSlidesPhotoItemViewModel()
        L6e:
            r6.f = r1
            X.0tDr r0 = r6.a
            java.lang.String r0 = r0.LIZ
            r6.g = r0
            androidx.fragment.app.Fragment r0 = r6.d
            if (r0 == 0) goto L7e
            androidx.fragment.app.FragmentActivity r5 = r0.getActivity()
        L7e:
            r6.i = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1661480tEF.<init>(X.0tDr, com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext):void");
    }
}
