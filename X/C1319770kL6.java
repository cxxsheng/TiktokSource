package X;

import Y.AObjectS131S0300000_28;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kL6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319770kL6 extends AbstractC1319510kKg {
    public Disposable a;

    @Override // X.AbstractC1319510kKg
    public final void U(C1319820kLB hotSpotDetailPageContext) {
        C847803Cv c847803Cv;
        MutableLiveData<Aweme> mutableLiveData;
        Intrinsics.checkNotNullParameter(hotSpotDetailPageContext, "hotSpotDetailPageContext");
        FragmentActivity fragmentActivity = hotSpotDetailPageContext.b;
        if (fragmentActivity != null && (c847803Cv = (C847803Cv) ViewModelProviders.of(fragmentActivity).get(C847803Cv.class)) != null && (mutableLiveData = c847803Cv.a) != null) {
            mutableLiveData.observe(fragmentActivity, new AObjectS131S0300000_28(fragmentActivity, hotSpotDetailPageContext, this, 4));
        }
    }
}
