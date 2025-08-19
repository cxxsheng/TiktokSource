package com.bytedance.android.live.liveinteract.videotalk.themecompetition;

import X.C0Q1T;
import X.C1384805Nj;
import X.C1812906we;
import X.C307120Bu7;
import X.C307130Bu8;
import X.C307210BuG;
import X.C309750ByM;
import X.InterfaceC307200BuF;
import X.InterfaceC311130C1k;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.seat.SeatAnimManager;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.ui.SeatAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ThemedCompetitionViewManager implements InterfaceC307200BuF {
    public final ViewGroup LIZ;
    public final SeatAnimManager LIZIZ;
    public final HSImageView LIZJ;
    public boolean LIZLLL;
    public final List<String> LJ;

    public final void LIZIZ() {
        HSImageView hSImageView = this.LIZJ;
        if (hSImageView != null) {
            UtilityKotlinExtentionsKt.LJIL(hSImageView);
        }
        HSImageView hSImageView2 = this.LIZJ;
        if (hSImageView2 != null) {
            C1384805Nj.LIZ(hSImageView2, C1812906we.LIZ(C309750ByM.LIZIZ), new ALambdaS837S0100000_6(this, NitaOptAB.OPEN_ALL));
        }
    }

    public final void LIZ(List<String> userIdList) {
        C0Q1T c0q1t;
        Intrinsics.checkNotNullParameter(userIdList, "userIdList");
        ArrayList arrayList = (ArrayList) userIdList;
        if (arrayList.isEmpty()) {
            return;
        }
        if (this.LIZLLL) {
            ((ArrayList) this.LJ).clear();
            ((ArrayList) this.LJ).addAll(arrayList);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            SeatAnimManager seatAnimManager = this.LIZIZ;
            if (seatAnimManager != null) {
                C307210BuG c307210BuG = new C307210BuG(str, C1812906we.LIZ(C309750ByM.LIZLLL));
                if (seatAnimManager.LJFF(c307210BuG.LIZ)) {
                    seatAnimManager.LJI(c307210BuG.LIZ);
                }
                Map<String, SeatAnimationView> map = seatAnimManager.LIZIZ;
                String str2 = c307210BuG.LIZ;
                str2.toString();
                SeatAnimationView seatAnimationView = (SeatAnimationView) ((LinkedHashMap) map).get(str2);
                if (seatAnimationView != null && (c0q1t = seatAnimationView.a) != null) {
                    c0q1t.LIZJ(c307210BuG);
                }
            }
        }
        ((ArrayList) this.LJ).clear();
    }

    public ThemedCompetitionViewManager(ViewGroup viewGroup, SeatAnimManager seatAnimManager) {
        HSImageView hSImageView;
        this.LIZ = viewGroup;
        this.LIZIZ = seatAnimManager;
        if (viewGroup != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id._0gs_res_0x7f0aac75);
        } else {
            hSImageView = null;
        }
        this.LIZJ = hSImageView;
        this.LJ = new ArrayList();
        C307130Bu8.e.getClass();
        InterfaceC311130C1k interfaceC311130C1kLIZLLL = C307120Bu7.LIZLLL();
        if (interfaceC311130C1kLIZLLL != null) {
            interfaceC311130C1kLIZLLL.W8(this);
        }
    }
}
