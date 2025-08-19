package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdkapi.depend.model.broadcast.CommonDot;
import com.bytedance.android.livesdkapi.depend.model.broadcast.InteractionItemDotInfo;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ItemDotInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o3J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462500o3J extends ExtendedToolbarButton.NetworkIcon {
    public final String A;
    public final int B;
    public final ItemDotInfo C;
    public boolean D;
    public int E;

    /* renamed from: t, reason: collision with root package name */
    public CharSequence f3369t;
    public InteractEntranceCell u;
    public final List<C2477809gb> v;
    public C0A2T w;
    public boolean x;
    public boolean y;
    public boolean z;

    public final String LJII() {
        CommonDot dot;
        ItemDotInfo itemDotInfo = this.C;
        if (itemDotInfo != null && (dot = itemDotInfo.getDot()) != null) {
            return Long.valueOf(dot.getId()).toString();
        }
        return null;
    }

    public final boolean LJIIIZ() {
        C06RT c06rtLIZJ = C1673506aA.LIZJ();
        if ((c06rtLIZJ instanceof C078V) && c06rtLIZJ != null) {
            return c06rtLIZJ.LJIJ(this);
        }
        return false;
    }

    public final boolean LJIIJ() {
        C078W c078wLJIIL;
        if (this.k) {
            return true ^ C079D.LIZ(this.j);
        }
        CommonDot dot = null;
        if (this.C != null) {
            InterfaceC1443380nYT broadcastDotManager = ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).getBroadcastDotManager();
            ItemDotInfo itemDotInfo = this.C;
            if (itemDotInfo != null) {
                dot = itemDotInfo.getDot();
            }
            if (broadcastDotManager.LIZ(dot)) {
                return true;
            }
        }
        C06RT c06rtLIZJ = C1673506aA.LIZJ();
        if ((c06rtLIZJ instanceof C078V) && c06rtLIZJ != null && (c078wLJIIL = c06rtLIZJ.LJIIL(this)) != null && c078wLJIIL.showRedDot()) {
            return true;
        }
        return false;
    }

    public final String LJIIIIZZ(boolean z) {
        String str = this.j;
        if (z && str.length() >= this.B + 1) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = str.substring(0, this.B);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            return StringBuilderCache.release(sb);
        }
        return str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1462500o3J(List url, String title, boolean z, String id, CharSequence summary, InteractEntranceCell targetEntranceCell, List list, C0A2T c0a2t) {
        int i;
        ItemDotInfo itemDot;
        super(title, id, url, z);
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(summary, "summary");
        Intrinsics.checkNotNullParameter(targetEntranceCell, "targetEntranceCell");
        this.f3369t = summary;
        this.u = targetEntranceCell;
        this.v = list;
        this.w = c0a2t;
        this.x = true;
        this.A = "";
        if (C1654106Sy.LIZ.getValue().booleanValue()) {
            i = 5;
        } else {
            i = 4;
        }
        this.B = i;
        this.D = true;
        this.E = -1;
        this.f6380m = R.drawable.__res_0x7f086f94;
        try {
            String str = this.u.g;
            if (str != null && str.length() > 0) {
                InteractionItemDotInfo interactionItemDotInfo = (InteractionItemDotInfo) GsonHelper.get().fromJson(this.u.g, InteractionItemDotInfo.class);
                if (interactionItemDotInfo != null) {
                    itemDot = interactionItemDotInfo.getItemDot();
                } else {
                    itemDot = null;
                }
                this.C = itemDot;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.api.to.ope159", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
