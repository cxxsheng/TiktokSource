package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.following.recent.unread.UnreadRecentUpdateVM;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10xf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public class C19457610xf extends C19457510xe implements C0XMP<C19457710xg>, InterfaceC2254608lh {
    public final Set<String> E;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return 0;
    }

    @Override // X.C19457510xe
    public final void LLLLZLLIL(int i) {
        if (TextUtils.equals(this.z, "homepage_follow")) {
            super.LLLLZLLIL(i);
        }
    }

    @Override // X.InterfaceC2254608lh
    public final boolean LLIIIZ(int i) {
        if (i >= 0 && i < this.mItems.size() - 1 && LJIIJJI(i) != LJIIJJI(i + 1)) {
            return true;
        }
        return false;
    }

    @Override // X.C0XMP
    public final RecyclerView.ViewHolder LLJLLL(ViewGroup viewGroup) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d120f, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C19457710xg(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C0XMP
    public long LJIIJJI(int i) {
        User user;
        if (i >= 0 && i < this.mItems.size()) {
            Object obj = this.mItems.get(i);
            if ((obj instanceof User) && (user = (User) obj) != null && CollectionsKt___CollectionsKt.contains(this.E, user.getUid())) {
                return 1L;
            }
            return 2L;
        }
        return -1L;
    }

    @Override // X.C0XMP
    /* renamed from: LLLLZLLLI, reason: merged with bridge method [inline-methods] */
    public void LJIJJ(C19457710xg c19457710xg, int i) {
        long jLJIIJJI = LJIIJJI(i);
        if (jLJIIJJI == 1) {
            if (c19457710xg != null) {
                c19457710xg.h2("常看的人");
            }
        } else {
            if (jLJIIJJI != 2 || c19457710xg == null) {
                return;
            }
            c19457710xg.h2("查看更多作者");
        }
    }

    @Override // X.C19457510xe, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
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

    @Override // X.C19457510xe, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1200, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C19466010z1(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.x, this.z);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19457610xf(FragmentActivity activity, UnreadRecentUpdateVM recentUpdateVM, String previousPage, String secondPage) {
        super(activity, recentUpdateVM, previousPage, null, secondPage);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(recentUpdateVM, "recentUpdateVM");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        Intrinsics.checkNotNullParameter(secondPage, "secondPage");
        this.E = new LinkedHashSet();
    }
}
