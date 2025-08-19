package X;

import X.AbstractC1696680u91;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.pocket.PocketDetailFragment;
import com.ss.android.ugc.aweme.detail.pocket.PocketPageType;
import com.ss.android.ugc.aweme.detail.pocket.PocketVideoListDialog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uAs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1697830uAs<K extends FlowAwemeSet, VM extends AbstractC1696680u91<K>> extends RecyclerView.ViewHolder {
    public final View a;
    public final InterfaceC1696870u9K<Aweme, K, VM> b;
    public Aweme c;
    public boolean d;
    public PocketPageType e;
    public final int f;
    public final int g;

    public abstract void h2();

    public void j2(Aweme aweme) {
        String value;
        if (aweme == null) {
            return;
        }
        this.c = aweme;
        Fragment pocketFragment = this.b.getPocketFragment();
        if (pocketFragment instanceof PocketVideoListDialog) {
            this.e = PocketPageType.POCKET_DIALOG;
            this.d = false;
        } else if (pocketFragment instanceof PocketDetailFragment) {
            this.e = PocketPageType.POCKET_DETAIL;
            this.d = true;
        } else {
            this.e = PocketPageType.UNKNOWN;
            this.d = false;
        }
        View view = this.a;
        String aid = aweme.getAid();
        MutableLiveData<String> mutableLiveData = ((AbstractC1696680u91) this.b.getViewModel()).u;
        if (mutableLiveData != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        i2(view, Intrinsics.areEqual(aid, value));
        if (this.e == PocketPageType.POCKET_DETAIL) {
            h2();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1697830uAs(View view, InterfaceC1696870u9K<Aweme, K, VM> pocketContext) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(pocketContext, "pocketContext");
        this.a = view;
        this.b = pocketContext;
        this.e = PocketPageType.UNKNOWN;
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(view.getContext().getResources(), R.color.TextPrimary);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f060198);
    }

    public void i2(View view, boolean z) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (z) {
            if (!this.d) {
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1FFFFFFF"));
                return;
            } else {
                view.setBackgroundResource(R.color.__res_0x7f060040);
                return;
            }
        }
        view.setBackgroundColor(0);
    }
}
