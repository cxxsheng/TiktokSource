package X;

import Y.AObjectS149S0100000_9;
import androidx.core.util.Consumer;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ln2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375530ln2 {
    public final FragmentActivity LIZ;
    public final String LIZIZ;

    public final void LIZ(final Function1<? super AVChallenge, Unit> challengeFetchCallback) {
        Intrinsics.checkNotNullParameter(challengeFetchCallback, "challengeFetchCallback");
        Lazy lazy = SCreationConfig.LIZ;
        if (SCreationConfig.LIZ()) {
            C2268221DjV.LIZ().getChallengeService().LJFF(this.LIZIZ, new Consumer() { // from class: X.0Tta
                @Override // androidx.core.util.Consumer
                public final void accept(Object avChallenge) {
                    Intrinsics.checkNotNullParameter(avChallenge, "avChallenge");
                    challengeFetchCallback.invoke(avChallenge);
                }
            });
            return;
        }
        C1354650lFM c1354650lFMLIZJ = C1375450lmu.LIZJ(this.LIZ);
        String str = this.LIZIZ;
        c1354650lFMLIZJ.a.getClass();
        final MutableLiveData mutableLiveData = new MutableLiveData();
        C2268221DjV.LIZ().getChallengeService().LJFF(str, new Consumer() { // from class: X.0lFR
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                mutableLiveData.setValue(LiveDataWrapper.LIZLLL(LiveDataWrapper.STATUS.SUCCESS, obj));
            }
        });
        mutableLiveData.observe(this.LIZ, new AObjectS149S0100000_9(challengeFetchCallback, 6));
    }

    public C1375530ln2(FragmentActivity activity, String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = str;
    }
}
