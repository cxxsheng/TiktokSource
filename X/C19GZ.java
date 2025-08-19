package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live_ad.room.bottom_right.BottomRightWidgetState;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* renamed from: X.19GZ, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19GZ extends AbstractC21552119Ga implements C19HD, InterfaceC21554019Gt {
    public C19FN o;
    public C19FN p;
    public boolean q;
    public boolean r;
    public InterfaceC21553819Gr s;

    @Override // X.C19HD
    public final void LIZJ() {
        LJJIII();
    }

    @Override // X.InterfaceC1447650nfM
    public final void onLoad() {
        this.i = true;
        EventBusWrapper.register(this);
    }

    @Override // X.AbstractC21552119Ga
    public final void LJIJJ() {
        super.LJIJJ();
        LJJIIJ();
        EventBusWrapper.unregister(this);
    }

    @Override // X.AbstractC21552119Ga
    public final boolean LJIJJLI() {
        if (!this.r && this.k) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC21552119Ga
    public final boolean LJIL() {
        boolean z;
        if (C21552919Gi.LIZJ == BottomRightWidgetState.SHOW && !C21552919Gi.LJ) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    public final void LJJIIJ() {
        this.r = false;
        InterfaceC21553819Gr interfaceC21553819Gr = this.s;
        if (interfaceC21553819Gr != null) {
            interfaceC21553819Gr.release();
        }
        this.s = null;
        this.o = null;
        this.p = null;
    }

    @Override // X.AbstractC21552119Ga
    public final void LJJ() throws JSONException, NumberFormatException {
        super.LJJ();
        C19FA.LIZ("close", AbstractC21552119Ga.LJIJI(this.p), this.o, LJIJ(), null, 112);
        C19FA.LIZIZ("live_card_close", AbstractC21552119Ga.LJIJI(this.p), this.o, LJIJ(), null, false, null, ReportExperiment.MASK_REPORT);
        if (!this.q) {
            C21426618mT.LIZ("直播间小风车", "小风车卡片自动隐藏");
            InterfaceC21553819Gr interfaceC21553819Gr = this.s;
            if (interfaceC21553819Gr != null) {
                interfaceC21553819Gr.start();
                return;
            }
            return;
        }
        C21426618mT.LIZ("直播间小风车", "小风车卡片被用户关闭");
        C21552919Gi.LJ = true;
    }

    @Override // X.AbstractC21552119Ga
    public final void LJJIFFI() throws JSONException, NumberFormatException {
        String str;
        this.h = BottomRightWidgetState.SHOW_FAIL;
        InterfaceC21553619Gp interfaceC21553619Gp = this.f;
        if (interfaceC21553619Gp != null && interfaceC21553619Gp.LIZIZ()) {
            str = "load_timeout";
        } else {
            str = "data_load_fail";
        }
        C19FA.LIZ("othershow_fail", AbstractC21552119Ga.LJIJI(this.p), this.p, LJIJ(), str, 96);
        C19FA.LIZIZ("live_card_showfail", AbstractC21552119Ga.LJIJI(this.p), this.p, LJIJ(), str, false, null, 224);
        InterfaceC21553819Gr interfaceC21553819Gr = this.s;
        if (interfaceC21553819Gr != null) {
            interfaceC21553819Gr.start();
        }
    }

    @Override // X.AbstractC21552119Ga
    public final void LJJI() throws JSONException, NumberFormatException {
        String strCreateBtmId;
        long jLongValue;
        Long lLJIIL;
        View container;
        this.h = BottomRightWidgetState.SHOW;
        C21426618mT.LIZ("直播间小风车", "小风车卡片展示");
        this.o = this.p;
        this.r = false;
        InterfaceC21553819Gr interfaceC21553819Gr = this.s;
        if (interfaceC21553819Gr != null) {
            interfaceC21553819Gr.stop();
        }
        C19FA.LIZ("othershow", AbstractC21552119Ga.LJIJI(this.p), this.p, LJIJ(), null, 112);
        String strLJIJI = AbstractC21552119Ga.LJIJI(this.p);
        C19FN c19fn = this.p;
        IRoomState iRoomStateLJIJ = LJIJ();
        InterfaceC21553619Gp interfaceC21553619Gp = this.f;
        if (interfaceC21553619Gp != null && (container = interfaceC21553619Gp.getContainer()) != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c9398.d89329", Boolean.FALSE);
            btmItemBuilder.withView(container);
            strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
        } else {
            strCreateBtmId = null;
        }
        C19FA.LIZIZ("live_card_show", strLJIJI, c19fn, iRoomStateLJIJ, null, true, strCreateBtmId, 48);
        C19FN c19fn2 = C21552919Gi.LIZIZ;
        if (c19fn2 != null && (lLJIIL = c19fn2.LJIIL()) != null) {
            jLongValue = lLJIIL.longValue() * 1000;
        } else {
            jLongValue = 60000;
        }
        this.k = false;
        this.g.postDelayed(this.n, jLongValue);
    }

    @Subscribe
    public final void onReceiveWidgetShowEvent(C405810Fou event) {
        Intrinsics.checkNotNullParameter(event, "event");
        boolean z = event.LIZ;
        this.r = z;
        if (!z) {
            LJIIZILJ(false);
        }
    }

    @Override // X.InterfaceC21554019Gt
    public final void LIZLLL(BottomRightWidgetState pushState) {
        Intrinsics.checkNotNullParameter(pushState, "pushState");
        int i = C21552419Gd.LIZ[pushState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    LJII();
                    LJIIZILJ(true);
                    LJJIIJ();
                    return;
                }
                return;
            }
            if (this.h == BottomRightWidgetState.SHOW) {
                LJIIZILJ(true);
            }
            LJII();
            InterfaceC21553819Gr interfaceC21553819Gr = this.s;
            if (interfaceC21553819Gr == null) {
                return;
            }
            interfaceC21553819Gr.stop();
            return;
        }
        if (this.h == BottomRightWidgetState.SHOW) {
            LJIIZILJ(true);
        }
        InterfaceC21553819Gr interfaceC21553819Gr2 = this.s;
        if (interfaceC21553819Gr2 != null) {
            interfaceC21553819Gr2.stop();
        }
        LJJIII();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19GZ(Context context, InterfaceC2344361Gj1 handler, String uniqueKey, C19FM webViewHolder, BehaviorSubject<IRoomState> roomStateSubject) {
        super(context, handler, uniqueKey, webViewHolder, roomStateSubject);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(webViewHolder, "webViewHolder");
        Intrinsics.checkNotNullParameter(roomStateSubject, "roomStateSubject");
    }
}
