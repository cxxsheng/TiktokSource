package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.utils.VideoToMallUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideStrategy;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ciZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1026800ciZ implements InterfaceC1026950cio {
    public static final C1026070chO LJFF = new Object() { // from class: X.0chO
    };
    public static C1026620ciH LJI;
    public Aweme LIZ;
    public String LIZIZ;
    public C1026570ciC LIZJ;
    public boolean LIZLLL = true;
    public RunnableC1026810cia LJ;

    public abstract void LIZ(C1026620ciH c1026620ciH);

    @Override // X.InterfaceC1026950cio
    public void LIZLLL(int i) {
    }

    @Override // X.InterfaceC1026950cio
    public final void LJFF() {
    }

    @Override // X.InterfaceC1026950cio
    public final void LJIIIZ(int i, int i2) {
    }

    @Override // X.InterfaceC1026950cio
    public void onAttach() {
    }

    @Override // X.InterfaceC1026950cio
    public void onDestroy() {
    }

    @Override // X.InterfaceC1026950cio
    public final void onPause() {
        this.LIZLLL = false;
    }

    @Override // X.InterfaceC1026950cio
    public final void onResume() {
        this.LIZLLL = true;
        RunnableC1026810cia runnableC1026810cia = this.LJ;
        if (runnableC1026810cia != null) {
            runnableC1026810cia.run();
        }
        this.LJ = null;
    }

    @Override // X.InterfaceC1026950cio
    public final void LIZIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // X.InterfaceC1026950cio
    public void LIZJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // X.InterfaceC1026950cio
    public final void LJ(JSONObject data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC1026950cio
    public final void LJIIJ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // X.InterfaceC1026950cio
    public final void LJI(C1026620ciH event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = this.LIZ;
        if (Intrinsics.areEqual(event.LJIIJ, Boolean.TRUE) && VideoToMallUtils.LIZ(aweme)) {
            if (this.LIZLLL) {
                Lazy lazy = TabLandGuideStrategy.LIZ;
                Aweme aweme2 = this.LIZ;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                if (!TabLandGuideStrategy.LJIILJJIL(aid)) {
                    LJI = event;
                }
                LIZ(event);
                return;
            }
            this.LJ = new RunnableC1026810cia(this, event);
        }
    }

    @Override // X.InterfaceC1026950cio
    public void LJII(Aweme aweme, C1026570ciC c1026570ciC, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = aweme;
        this.LIZJ = c1026570ciC;
        this.LIZIZ = enterFrom;
    }
}
