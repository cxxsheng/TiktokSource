package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.FeedListPresenter;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AGm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2180811AGm<Response, ReqParam> extends FeedListPresenter<Response, ReqParam> implements OnBreakPointChangeListener {
    public BreakPointUpdate n;
    public Observer<BreakPointUpdate> o;

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.FeedListPresenter, com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        if (getFragment().getActivity() != null) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            Observer<BreakPointUpdate> observer = this.o;
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LJIJ(observer);
            this.o = null;
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.FeedListPresenter, com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter
    public final void LLJLIL() {
        DuxWindowAdaptManager.INSTANCE.getClass();
        this.n = new BreakPointUpdate(1, DuxWindowAdaptManager.LJIIIZ(), DuxWindowAdaptManager.LJIIJ(), DuxWindowAdaptManager.LJI(null));
        super.LLJLIL();
        FragmentActivity activity = getFragment().getActivity();
        if (activity != null) {
            this.o = DuxWindowAdaptManager.LIZ(new BreakPointConfig((LifecycleOwner) activity), this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2180811AGm(C1AGH<Response, ReqParam> config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
    public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
        Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
        if (Intrinsics.areEqual(this.n, windowSizeWithPageSize)) {
            return;
        }
        this.n = windowSizeWithPageSize;
        this.h.getValue().getClass();
        RecyclerView.Adapter adapter = LLJZ().getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }
}
