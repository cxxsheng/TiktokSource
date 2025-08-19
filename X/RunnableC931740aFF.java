package X;

import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.xtab.newtab.component.LiveSkyLightComponent;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.ui.LiveTabCommonLayoutManager;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.ui.LiveTabCommonRecyclerView;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0aFF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class RunnableC931740aFF implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ LiveSkyLightComponent a;

    public RunnableC931740aFF(LiveSkyLightComponent liveSkyLightComponent) {
        this.a = liveSkyLightComponent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        int iFindFirstVisibleItemPosition;
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = this.a.LIZLLL();
        if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.a) != null && (value = mutableLiveData.getValue()) != null && value.booleanValue()) {
            LiveTabCommonLayoutManager liveTabCommonLayoutManager = this.a.h;
            int iFindLastVisibleItemPosition = -1;
            if (liveTabCommonLayoutManager != null) {
                iFindFirstVisibleItemPosition = liveTabCommonLayoutManager.findFirstVisibleItemPosition();
            } else {
                iFindFirstVisibleItemPosition = -1;
            }
            LiveTabCommonLayoutManager liveTabCommonLayoutManager2 = this.a.h;
            if (liveTabCommonLayoutManager2 != null) {
                iFindLastVisibleItemPosition = liveTabCommonLayoutManager2.findLastVisibleItemPosition();
            }
            if (iFindFirstVisibleItemPosition >= 0 && iFindLastVisibleItemPosition >= 0) {
                if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
                    return;
                }
                while (true) {
                    LiveTabCommonRecyclerView liveTabCommonRecyclerView = this.a.f;
                    if (liveTabCommonRecyclerView != null) {
                        viewHolderFindViewHolderForAdapterPosition = liveTabCommonRecyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
                    } else {
                        viewHolderFindViewHolderForAdapterPosition = null;
                    }
                    if (viewHolderFindViewHolderForAdapterPosition instanceof AbstractC931660aF7) {
                        ((AbstractC931660aF7) viewHolderFindViewHolderForAdapterPosition).k2();
                    }
                    if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                        iFindFirstVisibleItemPosition++;
                    } else {
                        return;
                    }
                }
            } else {
                C932530aGW.LJ(this.a.d, "illegal position, resume anim skipped!");
            }
        } else {
            C932530aGW.LJ(this.a.d, "skylight not show, resume anim skipped!");
        }
    }
}
