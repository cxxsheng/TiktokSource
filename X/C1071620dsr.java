package X;

import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.detail.common.card.AbsCardPresenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dsr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1071620dsr {
    public static final InterfaceC1665920tLP LIZ(View view) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(view, "<this>");
        Object obj = null;
        try {
            Object tag = view.getTag(R.id.tbz);
            if (tag instanceof InterfaceC1665920tLP) {
                objCreateFailure = (InterfaceC1665920tLP) tag;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.de.flo.ut.KtExtensionsKt", "getPhotosView", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (InterfaceC1665920tLP) obj;
    }

    public static final <D extends C1072320dtz, M extends C1071600dsp<D>> InterfaceC1665920tLP LIZIZ(AbsCardPresenter<D, M> absCardPresenter) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(absCardPresenter, "<this>");
        try {
            objCreateFailure = absCardPresenter.LJJIJIIJI().rootView();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.de.flo.ut.KtExtensionsKt", "getPhotosView", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Object obj = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        View view = (View) objCreateFailure;
        if (view != null) {
            try {
                Object tag = view.getTag(R.id.tbz);
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.bytedance.ies.ugc.aweme.slides.minidetail.api.IAbilityForFlow");
                objCreateFailure2 = (InterfaceC1665920tLP) tag;
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.ph.de.flo.ut.KtExtensionsKt", "getPhotosView", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                obj = objCreateFailure2;
            }
            InterfaceC1665920tLP interfaceC1665920tLP = (InterfaceC1665920tLP) obj;
            if (interfaceC1665920tLP != null) {
                return interfaceC1665920tLP;
            }
            throw new IllegalStateException("getPhotosView should be called after setTag(R.id.photos_view_tag, photosView)");
        }
        throw new IllegalStateException("getPhotosView should be called after uiManager init");
    }
}
