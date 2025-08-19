package X;

import com.ss.android.ugc.aweme.shareplatform.root.AdapterChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.panelv2.SharePanelConfigV2;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eHi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1087030eHi extends SharePanelConfigV2.Builder {
    public final Map<String, List<ShareChannelModel>> LJIJJLI = new LinkedHashMap();
    public String LJIL;
    public InterfaceC1081850e9M LJJ;

    public final C1086920eHX LJ() {
        C1086920eHX c1086920eHX = new C1086920eHX(this);
        if (!this.LJIJJLI.isEmpty()) {
            Map<String, List<ShareChannelModel>> map = this.LJIJJLI;
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            c1086920eHX.LJIIZILJ = map;
            c1086920eHX.LJIJJ = this.LJIL;
            c1086920eHX.LJIJJLI = this.LJJ;
        }
        return c1086920eHX;
    }

    public static void LIZIZ(C1087030eHi c1087030eHi, InterfaceC1094210eTI channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        c1087030eHi.LIZ(-1, new AdapterChannelModel(channel));
    }

    public static void LIZLLL(C1087030eHi c1087030eHi, SheetAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        c1087030eHi.LIZJ(-1, new AdapterChannelModel(action));
    }

    public final void LIZ(int i, ShareChannelModel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        List<ShareChannelModel> arrayList = (List) ((LinkedHashMap) this.LJIJJLI).get("channels");
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.size() < i || i < 0) {
            i = arrayList.size();
        }
        arrayList.add(i, channel);
        this.LJIJJLI.put("channels", arrayList);
    }

    public final void LIZJ(int i, ShareChannelModel action) {
        Intrinsics.checkNotNullParameter(action, "action");
        List<ShareChannelModel> arrayList = (List) ((LinkedHashMap) this.LJIJJLI).get("actions");
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        if (arrayList.size() < i || i < 0) {
            i = arrayList.size();
        }
        arrayList.add(i, action);
        this.LJIJJLI.put("actions", arrayList);
    }
}
