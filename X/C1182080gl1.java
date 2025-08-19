package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.result.ECSearchResultGroupModule;
import com.ss.android.ugc.aweme.search.common.result.ECSearchResultListModule;
import com.ss.android.ugc.aweme.search.common.result.ECSearchResultListPresenter;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.0gl1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1182080gl1 implements InterfaceC1184130goK {
    public final ECSearchResultFragment LIZ;
    public RecyclerView LIZIZ;
    public final /* synthetic */ ECSearchResultFragment LIZJ;

    @Override // X.InterfaceC1184130goK
    public final ECSearchResultFragment LIZJ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1184130goK
    public final C1182550glm LIZ() {
        ECSearchResultListPresenter eCSearchResultListPresenter;
        C1182550glm c1182550glm;
        ECSearchResultGroupModule eCSearchResultGroupModule = this.LIZJ.f12036J;
        if (eCSearchResultGroupModule == null) {
            return null;
        }
        ECSearchResultListModule eCSearchResultListModuleLJIJJLI = eCSearchResultGroupModule.LJIJJLI();
        if (eCSearchResultListModuleLJIJJLI != null) {
            eCSearchResultListPresenter = eCSearchResultListModuleLJIJJLI.c;
            if (eCSearchResultListPresenter == null) {
                eCSearchResultListPresenter = new ECSearchResultListPresenter(eCSearchResultListModuleLJIJJLI.b);
                eCSearchResultListModuleLJIJJLI.c = eCSearchResultListPresenter;
            }
        } else {
            eCSearchResultListPresenter = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("kiwiFruitHost: containerStatusProvider = ");
        if (eCSearchResultListPresenter != null) {
            c1182550glm = new C1182550glm(eCSearchResultListPresenter);
        } else {
            c1182550glm = null;
        }
        sb.append(c1182550glm);
        Logger.d("KiwiFruitDebug", StringBuilderCache.release(sb));
        if (eCSearchResultListPresenter == null) {
            return null;
        }
        return new C1182550glm(eCSearchResultListPresenter);
    }

    public C1182080gl1(ECSearchResultFragment eCSearchResultFragment) {
        this.LIZJ = eCSearchResultFragment;
        this.LIZ = eCSearchResultFragment;
    }

    @Override // X.InterfaceC1184130goK
    public final void LIZIZ(boolean z, boolean z2) {
        Unit unit;
        try {
            RecyclerView recyclerView = this.LIZIZ;
            if (recyclerView != null) {
                new C0BR2().LIZ(recyclerView, z, z2);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.ECSearchResultFragment$kiwiFruitHost$1", "onItemMobShow", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
