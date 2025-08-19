package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.AiStreamState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.viewmodel.SearchAiStreamViewModel;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hLy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1204990hLy implements InterfaceC1205450hMi {
    public final SearchAiStreamViewModel LIZ;

    public C1204990hLy(SearchAiStreamViewModel searchAiStreamViewModel) {
        this.LIZ = searchAiStreamViewModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1205450hMi
    public final AiStreamState LIZIZ(String str) {
        SearchAiStreamViewModel searchAiStreamViewModel = this.LIZ;
        if (searchAiStreamViewModel != null) {
            return (AiStreamState) searchAiStreamViewModel.Zk1(str).getValue();
        }
        return null;
    }

    @Override // X.InterfaceC1205450hMi
    public final void LIZJ(InterfaceC1204950hLu listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        SearchAiStreamViewModel searchAiStreamViewModel = this.LIZ;
        if (searchAiStreamViewModel != null) {
            ((ArrayList) searchAiStreamViewModel.d).remove(listener);
        }
    }

    @Override // X.InterfaceC1205450hMi
    public final boolean LIZLLL(String str) {
        AiStreamState aiStreamStateLIZIZ = LIZIZ(str);
        if (aiStreamStateLIZIZ != null && aiStreamStateLIZIZ != AiStreamState.GENERATE_FINISHED && aiStreamStateLIZIZ != AiStreamState.TIMEOUT && aiStreamStateLIZIZ != AiStreamState.PAUSE_FINISHED && aiStreamStateLIZIZ != AiStreamState.NETWORK_ERROR) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1205450hMi
    public final void LJ(InterfaceC1204950hLu listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        SearchAiStreamViewModel searchAiStreamViewModel = this.LIZ;
        if (searchAiStreamViewModel != null) {
            ((ArrayList) searchAiStreamViewModel.d).add(listener);
        }
    }

    @Override // X.InterfaceC1205450hMi
    public final void LIZ(String str, Observer<AiStreamState> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        SearchAiStreamViewModel searchAiStreamViewModel = this.LIZ;
        if (searchAiStreamViewModel != null) {
            searchAiStreamViewModel.Zk1(str).removeObserver(observer);
        }
    }

    @Override // X.InterfaceC1205450hMi
    public final void LJFF(final Fragment owner, final Observer observer, final String str) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!SearchTool.LJIIJ()) {
            SearchTool.LJIILJJIL(new Runnable() { // from class: X.0hLz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SearchAiStreamViewModel searchAiStreamViewModel = this.a.LIZ;
                    if (searchAiStreamViewModel != null) {
                        searchAiStreamViewModel.Zk1(str).observe(owner, observer);
                    }
                }
            });
            return;
        }
        SearchAiStreamViewModel searchAiStreamViewModel = this.LIZ;
        if (searchAiStreamViewModel != null) {
            searchAiStreamViewModel.Zk1(str).observe(owner, observer);
        }
    }
}
