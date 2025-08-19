package X;

import android.graphics.Bitmap;
import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext;
import com.ss.ugc.aweme.PhotoModel;

/* renamed from: X.0tFX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1662280tFX extends AbstractC1664180tIb implements InterfaceC1661750tEg, InterfaceC1661490tEG {
    public final View d;
    public final C1661240tDr e;
    public final ISlidesContext f;
    public final C1661510tEI g;
    public int h;
    public PhotoModel i;
    public boolean j;

    @Override // X.InterfaceC1661750tEg
    public View LIZIZ() {
        return null;
    }

    public void LJFF() {
    }

    @Override // X.InterfaceC1661750tEg
    public Bitmap getBitmap() {
        return null;
    }

    public void onPageScrollStateChanged(int i) {
    }

    @Override // X.InterfaceC1661750tEg
    public void onViewHolderSelected(int i) {
    }

    @Override // X.InterfaceC1661750tEg
    public void onViewHolderUnSelected() {
    }

    @Override // X.InterfaceC1661490tEG
    public final String getUniqueKey() {
        return this.f.getUniqueKey();
    }

    public void LJI(boolean z) {
        this.j = false;
    }

    public static void LJ(LottieAnimationView lottieAnimationView) {
        if (lottieAnimationView != null) {
            lottieAnimationView.setVisibility(8);
            lottieAnimationView.cancelAnimation();
        }
    }

    public void LIZLLL(PhotoModel photoModel, int i) {
        this.j = true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AbstractC1662280tFX(android.view.View r7, X.C1661240tDr r8, com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext r9) {
        /*
            r6 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "slidesContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r6.<init>(r7)
            r6.d = r7
            r6.e = r8
            r6.f = r9
            java.lang.Class<X.0tEI> r3 = X.C1661510tEI.class
            r5 = 0
            androidx.fragment.app.Fragment r2 = r8.LIZIZ     // Catch: java.lang.Throwable -> L46
            if (r2 == 0) goto L41
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L46
            r0.<init>()     // Catch: java.lang.Throwable -> L46
            java.lang.String r1 = r3.getName()     // Catch: java.lang.Throwable -> L46
            java.lang.String r0 = r6.getUniqueKey()     // Catch: java.lang.Throwable -> L46
            java.lang.String r1 = O.O.C(r1, r0)     // Catch: java.lang.Throwable -> L46
            X.0BMU r0 = new X.0BMU     // Catch: java.lang.Throwable -> L46
            r0.<init>()     // Catch: java.lang.Throwable -> L46
            androidx.lifecycle.ViewModelProvider r0 = androidx.lifecycle.ViewModelProviders.of(r2, r0)     // Catch: java.lang.Throwable -> L46
            androidx.lifecycle.ViewModel r1 = r0.get(r1, r3)     // Catch: java.lang.Throwable -> L46
            com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel r1 = (com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel) r1     // Catch: java.lang.Throwable -> L46
            if (r1 != 0) goto L42
        L41:
            r1 = r5
        L42:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L46
            goto L59
        L46:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.d.mix.ui.pho3.vie.bas173"
            java.lang.String r2 = "<i"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r1)
        L59:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 != 0) goto L60
            r5 = r1
        L60:
            com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel r5 = (com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel) r5
            X.0tEI r5 = (X.C1661510tEI) r5
            if (r5 != 0) goto L73
            com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext r1 = r6.f
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.presenter.InternalContext"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            X.0tEW r1 = (X.InterfaceC1661650tEW) r1
            X.0tEI r5 = r1.getSlidesPhotoItemViewModel()
        L73:
            r6.g = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1662280tFX.<init>(android.view.View, X.0tDr, com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext):void");
    }
}
