package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.room.incentiveinfo.IncentiveInfoLayout;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rl9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1605000rl9 {
    public final Context LIZ;
    public final DataCenter LIZIZ;
    public final ViewGroup LIZJ;
    public final IRoom LIZLLL;
    public final View LJ;
    public final IncentiveInfoLayout LJFF;
    public C1605300rld LJI;
    public final C1605050rlE<InterfaceC1605390rlm> LJII;
    public final List<C1605160rlP> LJIIIIZZ;
    public final List<InterfaceC1604990rl8<C1605120rlL>> LJIIIZ;

    public final void LIZ() {
        Iterator<InterfaceC1604990rl8<C1605120rlL>> it = this.LJIIIZ.iterator();
        while (it.hasNext()) {
            it.next().reset();
        }
        ((ArrayList) this.LJIIIZ).clear();
    }

    public final void LIZIZ() {
        for (C1605160rlP c1605160rlP : this.LJIIIIZZ) {
            boolean z = true;
            if (((ArrayList) this.LJIIIIZZ).size() > 1) {
                z = false;
            }
            c1605160rlP.LIZJ = Boolean.valueOf(z);
        }
    }

    public final void LIZJ(C1605120rlL c1605120rlL) {
        List<C1605160rlP> list = this.LJIIIIZZ;
        ArrayList arrayList = (ArrayList) list;
        ((C1605160rlP) ((ArrayList) list).get(arrayList.indexOf(c1605120rlL.LIZIZ))).LIZIZ = c1605120rlL.LIZIZ.LIZIZ;
        LIZIZ();
    }

    public C1605000rl9(Context context, DataCenter dataCenter, C1627510sLS c1627510sLS, ViewGroup container, IRoom iRoom, View parentView) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.LIZ = context;
        this.LIZIZ = dataCenter;
        this.LIZJ = container;
        this.LIZLLL = iRoom;
        this.LJ = parentView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.lpb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJFF = (IncentiveInfoLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJII = new C1605050rlE<>();
        this.LJIIIIZZ = new ArrayList();
        this.LJIIIZ = new ArrayList();
    }
}
