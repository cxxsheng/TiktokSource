package X;

import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiHelper;
import com.bytedance.android.live.liveinteract.utils.MultiSceneEnterRoomStatisticsUtils;
import com.bytedance.android.live.platformplayer.widget.IInteractPreloadManager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ZeQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908910ZeQ implements InterfaceC909140Zen, IInteractPreloadManager {
    public final ViewGroup a;
    public final C04MP b;
    public final String c;
    public IInteractFeedView d;
    public Room e;
    public int f;
    public int g;
    public Pair<Integer, ? extends JSONObject> h;
    public final LiveSeiHelper i;
    public ViewTreeObserverOnDrawListenerC908920ZeR j;
    public List<? extends SeiRegion> k;

    @Override // X.InterfaceC909140Zen
    public final boolean Pd(int i, int i2) {
        return true;
    }

    public final void LIZIZ() {
        ALogger.d(this.c, "[layoutLoad] clearInteractFeedView");
        IInteractFeedView iInteractFeedView = this.d;
        if (iInteractFeedView != null) {
            iInteractFeedView.reset();
            ViewGroup viewGroup = this.a;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
            this.d = null;
        }
    }

    @Override // com.bytedance.android.live.platformplayer.widget.IInteractPreloadManager
    public final void onSei(String str) {
        this.i.updateSei(str);
    }

    public final void LIZ(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.e = room;
        LIZIZ();
        this.f = 0;
        this.h = new Pair<>(0, new JSONObject());
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0184  */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0ZeR] */
    @Override // X.InterfaceC909140Zen
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSeiUpdated(com.bytedance.android.livesdkapi.model.SeiAppData r11) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C908910ZeQ.onSeiUpdated(com.bytedance.android.livesdkapi.model.SeiAppData):void");
    }

    public C908910ZeQ(ViewGroup viewGroup, MultiSceneEnterRoomStatisticsUtils enterRoomStatistic, C04MP c04mp) {
        Intrinsics.checkNotNullParameter(enterRoomStatistic, "enterRoomStatistic");
        this.a = viewGroup;
        this.b = c04mp;
        this.c = "InteractPreloadManager";
        new HashMap();
        this.h = new Pair<>(0, new JSONObject());
        this.i = new LiveSeiHelper(this);
    }
}
