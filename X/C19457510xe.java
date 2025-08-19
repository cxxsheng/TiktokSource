package X;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.following.recent.RecentlyUpdateViewModel;
import com.ss.android.ugc.aweme.following.ui.moreOption.MoreOptionManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10xe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public class C19457510xe extends BaseAdapter<Object> {
    public final String A;
    public final String B;
    public final MoreOptionManager C;
    public final String D;
    public final FragmentActivity x;
    public final InterfaceC19466610z7 y;
    public final String z;

    public String LLLLZIL() {
        return this.D;
    }

    public void LLLLZLLIL(int i) {
        if (i == getItemCount() - 10 && this.y.hasMore()) {
            this.y.loadMore();
        }
    }

    public List<Class<? extends AbstractViewOnClickListenerC19455010xF>> LLLLZLL(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        ArrayList arrayList = new ArrayList();
        if (!C3192015n.LIZ) {
            arrayList.add(C19456210xR.class);
        }
        if (RelationService.INSTANCE.remarkNameService().LIZ(user)) {
            arrayList.add(C19456110xQ.class);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C19465910z0 c19465910z0;
        LLLLZLLIL(i);
        if ((viewHolder instanceof C19465910z0) && (c19465910z0 = (C19465910z0) viewHolder) != null) {
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.model.User");
            User user = (User) obj;
            Intrinsics.checkNotNullParameter(user, "user");
            c19465910z0.v2(user);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1200, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C19465910z0(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.x, this.z);
    }

    public C19457510xe(FragmentActivity activity, RecentlyUpdateViewModel mRecentUpdateVM, String previousPage, String str, String secondPage) {
        String str2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mRecentUpdateVM, "mRecentUpdateVM");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(secondPage, "secondPage");
        this.x = activity;
        this.y = mRecentUpdateVM;
        this.z = previousPage;
        this.A = str;
        this.B = secondPage;
        if (!Intrinsics.areEqual(previousPage, "following") && TextUtils.isEmpty(str)) {
            str2 = "follow_recent_update";
        } else {
            str2 = "recent_update";
        }
        this.D = str2;
        this.C = new MoreOptionManager(new C19457210xb(activity, activity, LLLLZIL(), new C19457310xc(AFLambdaS365S0000000_12.get$arr$(277), new ALambdaS922S0100000_38(this, 357)), null, previousPage, secondPage, 16));
    }
}
