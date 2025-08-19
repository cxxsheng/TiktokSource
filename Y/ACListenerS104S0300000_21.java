package Y;

import X.AbstractC1073130dvI;
import X.C0Z1V;
import X.C0Z1W;
import X.C10753042i;
import X.C19321610bj;
import X.C19442610vF;
import X.InterfaceC1382030lxW;
import X.InterfaceC19442910vI;
import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.MixItemInteractListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.service.FlowFeedCommonService;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class ACListenerS104S0300000_21 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$0(ACListenerS104S0300000_21 aCListenerS104S0300000_21, DialogInterface dialogInterface, int i) {
        final MixItemInteractListener mixItemInteractListener = (MixItemInteractListener) aCListenerS104S0300000_21.l0;
        final Aweme aweme = (Aweme) aCListenerS104S0300000_21.l1;
        List list = (List) aCListenerS104S0300000_21.l2;
        mixItemInteractListener.getClass();
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        String str = (String) list.get(i);
        FragmentActivity fragmentActivityLJIJJ = mixItemInteractListener.LJIJJ();
        Intrinsics.checkNotNull(fragmentActivityLJIJJ);
        if (TextUtils.equals(str, fragmentActivityLJIJJ.getString(R.string.__res_0x7f117fff))) {
            mixItemInteractListener.LJIIL(aweme, null, null);
            return;
        }
        FragmentActivity fragmentActivityLJIJJ2 = mixItemInteractListener.LJIJJ();
        Intrinsics.checkNotNull(fragmentActivityLJIJJ2);
        if (TextUtils.equals(str, fragmentActivityLJIJJ2.getString(R.string.__res_0x7f11b5cf))) {
            new C19442610vF((InterfaceC1382030lxW) new C10753042i(mixItemInteractListener.LJIJJ()), (InterfaceC19442910vI) new C19321610bj() { // from class: X.0YPs
                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final String getEnterFrom() {
                    return mixItemInteractListener.a.getEventType();
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final void LJ(int i2, User user) {
                    Intrinsics.checkNotNullParameter(user, "user");
                    FollowStatisticsServiceImpl.LJJI().LJIILL(aweme, getEnterFrom());
                }
            }, false).LJ(aweme.getAuthor());
            C0Z1V c0z1v = new C0Z1V();
            aweme.getAuthorUid();
            EventBusWrapper.post(c0z1v);
            return;
        }
        FragmentActivity fragmentActivityLJIJJ3 = mixItemInteractListener.LJIJJ();
        Intrinsics.checkNotNull(fragmentActivityLJIJJ3);
        if (!TextUtils.equals(str, fragmentActivityLJIJJ3.getString(R.string.__res_0x7f113342))) {
            return;
        }
        FlowFeedCommonService flowFeedCommonServiceLIZ = C0Z1W.LIZ();
        FragmentActivity fragmentActivityLJIJJ4 = mixItemInteractListener.LJIJJ();
        Intrinsics.checkNotNull(fragmentActivityLJIJJ4);
        flowFeedCommonServiceLIZ.setFeedStatus(fragmentActivityLJIJJ4, aweme);
    }

    public static final void onClick$1(ACListenerS104S0300000_21 aCListenerS104S0300000_21, DialogInterface dialogInterface, int i) {
        final AbstractC1073130dvI abstractC1073130dvI = (AbstractC1073130dvI) aCListenerS104S0300000_21.l0;
        final Aweme aweme = (Aweme) aCListenerS104S0300000_21.l1;
        List list = (List) aCListenerS104S0300000_21.l2;
        abstractC1073130dvI.getClass();
        dialogInterface.dismiss();
        String str = (String) list.get(i);
        if (TextUtils.equals(str, abstractC1073130dvI.LJJJJLL().getString(R.string.__res_0x7f117fff))) {
            abstractC1073130dvI.LJIIL(aweme, null, null);
            return;
        }
        if (TextUtils.equals(str, abstractC1073130dvI.LJJJJLL().getString(R.string.__res_0x7f11b5cf))) {
            new C19442610vF((InterfaceC1382030lxW) new C10753042i((FragmentActivity) abstractC1073130dvI.LJJJJLL()), (InterfaceC19442910vI) new C19321610bj() { // from class: X.0Z1U
                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final String getEnterFrom() {
                    return abstractC1073130dvI.getEventType();
                }

                @Override // X.C19321610bj, X.InterfaceC19442910vI
                public final void LJ(int i2, User user) {
                    FollowStatisticsServiceImpl.LJJI().LJIILL(aweme, getEnterFrom());
                }
            }, false).LJ(aweme.getAuthor());
            C0Z1V c0z1v = new C0Z1V();
            aweme.getAuthorUid();
            EventBusWrapper.post(c0z1v);
            return;
        }
        if (!TextUtils.equals(str, abstractC1073130dvI.LJJJJLL().getString(R.string.__res_0x7f113342))) {
            return;
        }
        C0Z1W.LIZ().setFeedStatus(abstractC1073130dvI.LJJJJLL(), aweme);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS104S0300000_21(Object obj, MixItemInteractListener mixItemInteractListener, Aweme aweme, List<String> list) {
        this.$t = list;
        this.l0 = obj;
        this.l1 = mixItemInteractListener;
        this.l2 = aweme;
    }
}
