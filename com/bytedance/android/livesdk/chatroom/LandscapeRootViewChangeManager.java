package com.bytedance.android.livesdk.chatroom;

import X.C1138404Qp;
import X.C1625106Hu;
import X.C1875507Gc;
import X.C279790Ar8;
import X.C281180AtN;
import X.C281190AtO;
import X.HandlerC1685106c2;
import X.InterfaceC1163104a2;
import X.ViewTreeObserverOnGlobalLayoutListenerC1685006c1;
import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class LandscapeRootViewChangeManager {
    public View LIZ;
    public final DataCenter LIZIZ;
    public final RoomContext LIZJ;
    public final boolean LIZLLL;
    public final Runnable LJ;
    public final int LJFF;
    public final int LJI;
    public Rect LJII;
    public final Rect LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public final HandlerC1685106c2 LJIIJJI;
    public final Room LJIIL;
    public final Context LJIILIIL;
    public boolean LJIILJJIL;
    public final boolean LJIILL;
    public boolean LJIILLIIL;
    public final float LJIIZILJ;
    public final boolean LJIJ;
    public final Lazy LJIJI;
    public final ViewTreeObserverOnGlobalLayoutListenerC1685006c1 LJIJJ;

    public final void LIZIZ() {
        if (!LIZ() && DigHoleScreenUtil.LIZ(this.LJIILIIL) && !this.LJIILLIIL) {
            View view = this.LIZ;
            int statusBarHeight = UIUtils.getStatusBarHeight(this.LJIILIIL);
            if (!C1875507Gc.LJ) {
                UIUtils.updateLayoutMargin(view, statusBarHeight, -3, -3, -3);
            }
        }
    }

    public final Pair<Integer, Integer> LIZJ() {
        int iLJIIJ;
        if (this.LJIJ) {
            boolean z = true;
            if (Build.VERSION.SDK_INT < 28 ? !DigHoleScreenUtil.LIZ(this.LJIILIIL) : !DigHoleScreenUtil.isAllScreenForAndroidP(this.LJIILIIL)) {
                z = false;
            }
            if (this.LIZLLL) {
                iLJIIJ = (int) this.LJIIZILJ;
            } else if (z) {
                iLJIIJ = ((Number) this.LJIJI.getValue()).intValue();
            } else {
                iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(20);
            }
            return TuplesKt.to(Integer.valueOf(this.LJII.left + iLJIIJ), Integer.valueOf(this.LJII.right - iLJIIJ));
        }
        Rect rectLJ = LJ();
        int iLJFF = (LJFF() * 16) / 9;
        int i = rectLJ.left;
        int i2 = rectLJ.right;
        int i3 = iLJFF / 2;
        return TuplesKt.to(Integer.valueOf(((i + i2) / 2) - i3), Integer.valueOf(((i + i2) / 2) + i3));
    }

    public final Rect LJ() {
        Rect rect;
        ILivePlayerClient iLivePlayerClientPlayer;
        Rect rect2;
        InterfaceC1163104a2 value = this.LIZJ.Im1().getValue();
        if (value == null || (rect = value.LIZJ()) == null) {
            rect = new Rect();
        }
        ILivePlatformPlayer iLivePlatformPlayerCurRoomPlayer = LivePlatformPlayerManager.INSTANCE.curRoomPlayer();
        if (iLivePlatformPlayerCurRoomPlayer != null && (iLivePlayerClientPlayer = iLivePlatformPlayerCurRoomPlayer.player()) != null) {
            Boolean value2 = iLivePlayerClientPlayer.gameExtraRenderController().LIZLLL().LIZ.getValue();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(value2, bool) || Intrinsics.areEqual(iLivePlayerClientPlayer.extraRenderController().LIZLLL().LIZ().getValue(), bool)) {
                InterfaceC1163104a2 value3 = this.LIZJ.Im1().getValue();
                if (value3 == null || (rect2 = value3.LJ()) == null) {
                    rect2 = new Rect();
                }
                rect.union(rect2);
            }
        }
        return rect;
    }

    public final int LJFF() {
        Rect rect;
        Pair<Integer, Integer> pairLIZIZ;
        InterfaceC1163104a2 value = this.LIZJ.Im1().getValue();
        if (value == null || (rect = value.LIZJ()) == null) {
            rect = new Rect();
        }
        InterfaceC1163104a2 value2 = this.LIZJ.Im1().getValue();
        if (value2 != null) {
            pairLIZIZ = value2.LIZIZ();
        } else {
            pairLIZIZ = null;
        }
        C279790Ar8.h.getClass();
        if (C1138404Qp.LIZIZ() && pairLIZIZ != null && LJ().height() != pairLIZIZ.getSecond().intValue() && pairLIZIZ.getSecond().intValue() != 0) {
            return pairLIZIZ.getSecond().intValue();
        }
        return rect.height();
    }

    public final boolean LIZ() {
        Room room;
        int iLJFF;
        this.LJIIIZ = true;
        if ((!DataCenterExtensionsKt.common(this.LIZIZ).isPortrait()) && this.LJIILIIL != null && !this.LJIILL) {
            Rect rectLJ = LJ();
            if (!this.LJIILJJIL && (room = this.LJIIL) != null && !room.isOfficial() && !C1875507Gc.LJ && (!DataCenterExtensionsKt.common(this.LIZIZ).isPortrait()) && this.LJIILIIL != null && (this.LJIJ || this.LJII.width() / rectLJ.height() > 1.7777778f)) {
                Pair<Integer, Integer> pairLIZJ = LIZJ();
                int iIntValue = pairLIZJ.getFirst().intValue();
                int iIntValue2 = pairLIZJ.getSecond().intValue();
                Rect rect = this.LJII;
                int i = iIntValue - rect.left;
                int i2 = rect.right - iIntValue2;
                if (this.LJIJ) {
                    iLJFF = (rect.width() - i) - i2;
                } else {
                    iLJFF = (LJFF() * 16) / 9;
                }
                int i3 = i + iLJFF;
                if (!VrUtils.LJIILLIIL(this.LIZIZ, false)) {
                    ViewGroup.LayoutParams layoutParams = this.LIZ.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.leftMargin = i;
                    marginLayoutParams.rightMargin = i2;
                    marginLayoutParams.width = iLJFF;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ, marginLayoutParams);
                    LIZLLL(i, i2);
                    C1625106Hu c1625106Hu = new C1625106Hu(i, i3, i, i2);
                    onEvent(c1625106Hu);
                    this.LIZJ.Ul1().setValue(c1625106Hu);
                }
                this.LJIIIZ = false;
                return true;
            }
            this.LJIIIZ = false;
            return false;
        }
        this.LJIIIZ = false;
        return false;
    }

    public final void onEvent(C1625106Hu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (!(this.LIZ.getParent() instanceof ViewGroup)) {
            return;
        }
        ViewParent parent = this.LIZ.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) parent).setClipChildren(false);
        ViewParent parent2 = this.LIZ.getParent();
        Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) parent2).setClipToPadding(false);
        if (!this.LJIJ) {
            int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(14);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.n7y);
            if (!C1875507Gc.LJ) {
                UIUtils.updateLayoutMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, -3, -3, iLJIIJ, -3);
            }
        }
        int i = -event.LIZJ;
        int i2 = -event.LIZLLL;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.sgl);
        if (!C1875507Gc.LJ) {
            UIUtils.updateLayoutMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, i, -3, i2, -3);
        }
        int i3 = -event.LIZJ;
        int i4 = -event.LIZLLL;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.rnj);
        if (!C1875507Gc.LJ) {
            UIUtils.updateLayoutMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, i3, -3, i4, -3);
        }
        int i5 = -event.LIZJ;
        int i6 = -event.LIZLLL;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ, R.id.c7u);
        if (!C1875507Gc.LJ) {
            UIUtils.updateLayoutMargin(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, i5, -3, i6, -3);
        }
        C281190AtO c281190AtOLIZLLL = C281180AtN.LIZLLL();
        if (c281190AtOLIZLLL != null && c281190AtOLIZLLL.b != 0) {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - c281190AtOLIZLLL.b);
            c281190AtOLIZLLL.b = 0L;
            c281190AtOLIZLLL.bl1(iCurrentTimeMillis, "ui_show_interaction");
        }
    }

    public final void LIZLLL(final int i, final int i2) {
        if (!(this.LIZ.getParent() instanceof ViewGroup)) {
            return;
        }
        Object parent = this.LIZ.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        TimonTransmit.android_view_View_post((View) parent, new Runnable() { // from class: X.06NS
            public CallbackRunnable _d_p;
            public final /* synthetic */ int b = 0;
            public final /* synthetic */ int c = 0;

            @Override // java.lang.Runnable
            public final void run() {
                Rect rect = new Rect();
                this.a.LIZ.setEnabled(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(this.a.LIZ, rect);
                rect.top -= this.b;
                rect.bottom += this.c;
                rect.left -= i;
                rect.right += i2;
                TouchDelegate touchDelegate = new TouchDelegate(rect, this.a.LIZ);
                if (this.a.LIZ.getParent() instanceof ViewGroup) {
                    Object parent2 = this.a.LIZ.getParent();
                    Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type android.view.ViewGroup");
                    ((View) parent2).setTouchDelegate(touchDelegate);
                }
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0135  */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.06c1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LandscapeRootViewChangeManager(android.view.View r9, com.bytedance.ies.sdk.widgets.DataCenter r10, com.bytedance.android.livesdk.chatroom.RoomContext r11, boolean r12, java.lang.Runnable r13) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.LandscapeRootViewChangeManager.<init>(android.view.View, com.bytedance.ies.sdk.widgets.DataCenter, com.bytedance.android.livesdk.chatroom.RoomContext, boolean, java.lang.Runnable):void");
    }
}
