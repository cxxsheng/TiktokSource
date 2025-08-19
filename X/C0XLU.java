package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XLU, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0XLU extends BaseAdapter<IMUser> implements C0XMP<C0XLV> {
    public final FragmentActivity x;
    public Function4<? super Integer, ? super Integer, ? super IMUser, ? super String, Unit> y;
    public final int z = 1;

    public int LLLLZIL() {
        return this.z;
    }

    public C0XLU(FragmentActivity fragmentActivity) {
        this.x = fragmentActivity;
    }

    @Override // X.C0XMP
    public final RecyclerView.ViewHolder LLJLLL(ViewGroup viewGroup) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2a88, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C0XLV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C0XMP
    public final long LJIIJJI(int i) {
        if (i >= 0 && i < this.mItems.size()) {
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
            Intrinsics.checkNotNull(((IMUser) obj).getInitialLetter());
            return r1.charAt(0);
        }
        return -1L;
    }

    @Override // X.C0XMP
    public final void LJIJJ(int i, RecyclerView.ViewHolder viewHolder) {
        C0XLV c0xlv = (C0XLV) viewHolder;
        Intrinsics.checkNotNull(c0xlv, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.group.adapter.FollowingGroupSelectListAdapter.FollowingGroupSelectHeaderHolder");
        Object obj = this.mItems.get(i);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
        String letter = ((IMUser) obj).getInitialLetter();
        Intrinsics.checkNotNull(letter);
        c0xlv.getClass();
        Intrinsics.checkNotNullParameter(letter, "letter");
        c0xlv.a.setText(letter);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.group.viewHolder.FollowingGroupSelectViewHolder");
        C851400XLj c851400XLj = (C851400XLj) viewHolder;
        Object obj = this.mItems.get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        IMUser imUser = (IMUser) obj;
        int iLLLLZIL = LLLLZIL();
        c851400XLj.getClass();
        Intrinsics.checkNotNullParameter(imUser, "imUser");
        c851400XLj.h2(imUser, iLLLLZIL, "");
        c851400XLj.b = this.y;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2a89, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C851400XLj(this.x, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }
}
