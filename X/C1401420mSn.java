package X;

import X.C0O64;
import X.C1401410mSm;
import X.C1401420mSn;
import X.C318770CUu;
import Y.AConsumerS116S0100000_29;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.closefriends.moment.api.CfFeedSettingsApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS154S1100000_29;

/* renamed from: X.0mSn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401420mSn {
    public static final C1401420mSn LIZ = new C1401420mSn();
    public static final Set<String> LIZIZ = new LinkedHashSet();
    public static final Set<String> LIZJ = new LinkedHashSet();

    public static void LIZ(final C1401410mSm c1401410mSm) {
        FragmentActivity fragmentActivity;
        final Aweme aweme;
        View view = c1401410mSm.LIZ;
        if (view != null && view.getContext() != null && C1404840mYJ.LIZ(c1401410mSm.LIZ, c1401410mSm.LIZJ) && (fragmentActivity = c1401410mSm.LIZLLL) != null) {
            if (!NetworkUtils.isNetworkAvailable(fragmentActivity)) {
                DmtToast.makeNeutralToast(c1401410mSm.LIZLLL, R.string.__res_0x7f112e40).show();
                return;
            }
            C1402430mUQ c1402430mUQ = c1401410mSm.LIZJ;
            if (c1402430mUQ != null && (aweme = c1402430mUQ.LIZ) != null) {
                final String aid = aweme.getAid();
                if (aid == null) {
                    aid = "";
                }
                final String authorUid = aweme.getAuthorUid();
                Set<String> set = LIZJ;
                if (!set.contains(aid)) {
                    set.add(aid);
                    CfFeedSettingsApi.LIZ.getClass();
                    C410850Fx2.LIZIZ.setItem("ignore_reverse_friend", 1, authorUid).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new Function1<BaseResponse, Unit>() { // from class: com.ss.android.ugc.aweme.closefriends.blur.GaussianBlurIgnoreHelper$requestIgnoreHim$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(BaseResponse baseResponse) {
                            C1401420mSn.LIZJ.remove(aid);
                            C1401420mSn.LIZIZ.add(authorUid);
                            C0O64.LIZ(aid, authorUid, "ignore");
                            EventBusWrapper.post(new C318770CUu(authorUid));
                            C1401410mSm c1401410mSm2 = c1401410mSm;
                            if (c1401410mSm2 != null && c1401410mSm2.LIZLLL != null) {
                                Aweme aweme2 = aweme;
                                Function2<User, Integer, Unit> function2 = c1401410mSm2.LJ;
                                if (function2 != null) {
                                    function2.invoke(aweme2.getAuthor(), Integer.valueOf(c1401410mSm2.LIZIZ));
                                }
                            }
                            return Unit.INSTANCE;
                        }
                    }, 31), new AConsumerS116S0100000_29((Function1) new ALambdaS154S1100000_29(aid, c1401410mSm, 2), 31));
                }
            }
        }
    }
}
