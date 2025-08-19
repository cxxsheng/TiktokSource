package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.ui.LeftSlideGuideManager;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13v6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20206113v6 implements InterfaceC1400270mQw {
    public final C20234513zg LIZ;
    public C20192613sv LIZIZ;
    public final PublishSubject<Integer> LIZJ;
    public final PublishSubject<Integer> LIZLLL;
    public boolean LJ;

    public final C20234613zh LIZIZ() {
        C20234613zh c20234613zhVV = this.LIZ.VV();
        Intrinsics.checkNotNullExpressionValue(c20234613zhVV, "getFragmentPanel(...)");
        return c20234613zhVV;
    }

    @Override // X.InterfaceC1400270mQw
    public final boolean LIZ() {
        AbstractC1399900mQL abstractC1399900mQL;
        LeftSlideGuideManager leftSlideGuideManager = this.LIZ.VV().x2;
        if (leftSlideGuideManager == null || (abstractC1399900mQL = leftSlideGuideManager.LIZ.get(0)) == null || !abstractC1399900mQL.LJIIIIZZ) {
            return false;
        }
        return true;
    }

    public final Observable<Integer> LIZJ() {
        Observable<Integer> observableHide = this.LIZ.VV().m4.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "getOnFeedAdaptionFinishObservable(...)");
        return observableHide;
    }

    public final PublishSubject LIZLLL() {
        FragmentActivity activity;
        MutableLiveData<Integer> mutableLiveData;
        if (this.LIZIZ == null && (activity = this.LIZ.getActivity()) != null) {
            C20192613sv c20192613svLIZ = C782140UfR.LIZ(activity);
            this.LIZIZ = c20192613svLIZ;
            if (c20192613svLIZ != null && (mutableLiveData = c20192613svLIZ.g) != null) {
                mutableLiveData.observe(this.LIZ, new C514060Jz7(new ALambdaS924S0100000_40(this, 98)));
            }
        }
        return this.LIZJ;
    }

    public final PublishSubject LJ() {
        C20192613sv c20192613svLIZ;
        MutableLiveData<Integer> mutableLiveData;
        if (!this.LJ) {
            this.LJ = true;
            FragmentActivity activity = this.LIZ.getActivity();
            if (activity != null && (c20192613svLIZ = C782140UfR.LIZ(activity)) != null && (mutableLiveData = c20192613svLIZ.h) != null) {
                mutableLiveData.observe(this.LIZ, new C514060Jz7(new ALambdaS924S0100000_40(this, 99)));
            }
        }
        return this.LIZLLL;
    }

    public C20206113v6(C20234513zg followFragment) {
        Intrinsics.checkNotNullParameter(followFragment, "followFragment");
        this.LIZ = followFragment;
        PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZJ = publishSubjectCreate;
        PublishSubject<Integer> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LIZLLL = publishSubjectCreate2;
    }
}
