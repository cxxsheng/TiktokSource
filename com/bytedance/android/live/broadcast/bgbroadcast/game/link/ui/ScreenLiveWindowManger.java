package com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui;

import X.C04YG;
import X.C1621630sBy;
import X.C17L2;
import X.C21042917Ge;
import X.C280530AsK;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.anchorlink.usercenter.AnchorLinkUserCenter;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.chatroom.interact.LiveInRoomVideoChangeEvent;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes39.dex */
public final class ScreenLiveWindowManger implements C17L2 {
    public final RelativeLayout LIZ;
    public final DataCenter LIZIZ;
    public final AnchorLinkUserCenter LIZJ;
    public final boolean LIZLLL;
    public final LifecycleOwner LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final C21042917Ge LJIIIZ;
    public final ArrayList<ScreenLiveWindow> LJIIJ;
    public Room LJIIJJI;
    public boolean LJIIL;
    public Function2<? super String, ? super Boolean, Unit> LJIILIIL;

    @Override // X.C17L2
    public final boolean LIZ(int i) {
        return i == 14;
    }

    public final void LJ() {
        boolean z;
        int i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZ);
        if (this.LJIIJ.size() < 1) {
            this.LIZIZ.lambda$put$1("cmd_interact_player_view_change", new LiveInRoomVideoChangeEvent(false, 0));
            return;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.LIZIZ, 0L, 2);
        if (roomContextLIZLLL != null && roomContextLIZLLL.Jn1().getValue().booleanValue() && !roomContextLIZLLL.LJJJJZI().getValue().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(this.LJFF, this.LJI);
        if (z) {
            i = 0;
        } else {
            i = this.LJII;
        }
        layoutParams.rightMargin = i;
        layoutParams.bottomMargin = this.LJIIIIZZ;
        layoutParams.addRule(11);
        layoutParams.addRule(12);
        this.LIZ.addView(this.LJIIJ.get(0).LIZIZ, 0, layoutParams);
        this.LIZIZ.lambda$put$1("cmd_interact_player_view_change", new LiveInRoomVideoChangeEvent(true, (int) this.LIZ.getContext().getResources().getDimension(R.dimen.__res_0x7f070b14)));
    }

    public final void LIZLLL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserLeave interactId=");
        sb.append(str);
        sb.append(", current windows size ");
        sb.append(this.LJIIJ.size());
        ALogger.i("ttlive_anchor", StringBuilderCache.release(sb));
        TypeIntrinsics.asMutableCollection(this.LJIIJ).remove(LIZIZ(str));
        LJ();
    }

    public final ScreenLiveWindow LIZIZ(String str) {
        ScreenLiveWindow screenLiveWindow;
        User user;
        Iterator<ScreenLiveWindow> it = this.LJIIJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        do {
            String idString = null;
            if (!it.hasNext()) {
                return null;
            }
            ScreenLiveWindow next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            screenLiveWindow = next;
            if (C280530AsK.LIZIZ("0")) {
                AnchorLinkUser anchorLinkUser = screenLiveWindow.LIZLLL;
                if (anchorLinkUser != null && (user = anchorLinkUser.getUser()) != null) {
                    idString = user.getIdString();
                }
                if (Intrinsics.areEqual(idString, "0")) {
                    return screenLiveWindow;
                }
            }
        } while (!TextUtils.equals(screenLiveWindow.LJ, str));
        return screenLiveWindow;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveWindowManger.LIZJ(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x012b  */
    @Override // X.C17L2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSeiUpdated(com.bytedance.android.livesdkapi.model.SeiAppData r9) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.bgbroadcast.game.link.ui.ScreenLiveWindowManger.onSeiUpdated(com.bytedance.android.livesdkapi.model.SeiAppData):void");
    }

    public ScreenLiveWindowManger(RelativeLayout container, DataCenter dataCenter, AnchorLinkUserCenter anchorLinkUserCenter, boolean z, LifecycleOwner lifecycleOwner) {
        int i;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = container;
        this.LIZIZ = dataCenter;
        this.LIZJ = anchorLinkUserCenter;
        this.LIZLLL = z;
        this.LJ = lifecycleOwner;
        this.LJFF = C1621630sBy.LJIIIZ(R.dimen.__res_0x7f070d6b);
        this.LJI = C1621630sBy.LJIIIZ(R.dimen.__res_0x7f070d69);
        this.LJII = C1621630sBy.LJIIIZ(R.dimen.__res_0x7f070d6a);
        if (z) {
            i = R.dimen.__res_0x7f070d67;
        } else {
            i = R.dimen.__res_0x7f070d68;
        }
        this.LJIIIIZZ = C1621630sBy.LJIIIZ(i);
        this.LJIIIZ = new C21042917Ge(this);
        this.LJIIJ = new ArrayList<>();
        this.LJIILIIL = AFLambdaS417S0000000_4.get$arr$(3);
    }
}
