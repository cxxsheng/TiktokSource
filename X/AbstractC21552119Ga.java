package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.room.handler.viewinterface.Rect;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.live_ad.experiment.Remove3sCardShowAB;
import com.ss.android.ugc.aweme.live_ad.room.bottom_right.BottomRightWidgetState;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Ga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21552119Ga implements InterfaceC1721506hu {
    public final Context a;
    public final InterfaceC2344361Gj1 b;
    public final String c;
    public final C19FM d;
    public final BehaviorSubject<IRoomState> e;
    public InterfaceC21553619Gp f;
    public final TransmitHandler g;
    public BottomRightWidgetState h;
    public boolean i;
    public String j;
    public boolean k;
    public final RunnableC21552219Gb l;

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC21552819Gh f4498m;
    public final RunnableC21553219Gl n;

    public abstract boolean LJIJJLI();

    public abstract boolean LJIL();

    public abstract void LJJI();

    public abstract void LJJIFFI();

    @Override // X.InterfaceC1447650nfM
    public final void onShow() {
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewAttached(Rect viewContainerLayoutParam) {
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewDetached() {
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewWillDetach() {
    }

    @Override // X.InterfaceC1447650nfM
    public final void onUnload() {
        this.i = false;
        LJIJJ();
    }

    public final IRoomState LJIJ() {
        return this.e.getValue();
    }

    public void LJIJJ() {
        this.h = BottomRightWidgetState.DISMISS;
        InterfaceC21553619Gp interfaceC21553619Gp = this.f;
        if (interfaceC21553619Gp != null) {
            interfaceC21553619Gp.release();
        }
        LJII();
    }

    public void LJJ() {
        this.h = BottomRightWidgetState.DISMISS;
        InterfaceC21553619Gp interfaceC21553619Gp = this.f;
        if (interfaceC21553619Gp != null) {
            interfaceC21553619Gp.release();
        }
    }

    public final void LJII() {
        QmiHandler.removeCallbacks2(this.g, this.l);
        QmiHandler.removeCallbacks2(this.g, this.n);
        QmiHandler.removeCallbacks2(this.g, this.f4498m);
    }

    @Override // X.InterfaceC1447650nfM
    public final View getView() {
        View container;
        InterfaceC21553619Gp interfaceC21553619Gp = this.f;
        if (interfaceC21553619Gp == null || (container = interfaceC21553619Gp.getContainer()) == null) {
            return new View(this.a);
        }
        return container;
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [X.19Gm] */
    public final void LJJIII() {
        C19H1 c19h1LJIILJJIL;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1;
        String str;
        String roomId;
        Map<String, String> reportParams;
        long jLongValue;
        Long lLJIIJJI;
        LJII();
        InterfaceC21553619Gp interfaceC21553619Gp = this.f;
        if (interfaceC21553619Gp != null) {
            interfaceC21553619Gp.release();
        }
        final C19GZ c19gz = (C19GZ) this;
        C21426618mT.LIZ("直播间小风车", "创建小风车卡片");
        c19gz.q = false;
        if (C21552919Gi.LIZJ == BottomRightWidgetState.SHOW && !C21552919Gi.LJ) {
            if (c19gz.s == null) {
                C19FN c19fn = C21552919Gi.LIZIZ;
                if (c19fn != null && (lLJIIJJI = c19fn.LJIIJJI()) != null) {
                    jLongValue = lLJIIJJI.longValue() * 1000;
                } else {
                    jLongValue = 100000;
                }
                c19gz.s = new C19HB(jLongValue, c19gz);
            }
            C19FN c19fn2 = C21552919Gi.LIZIZ;
            String roomId2 = null;
            if (c19fn2 != null) {
                c19gz.p = c19fn2;
                Context context = c19gz.a;
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                Activity activity = (Activity) context;
                C19FM webViewHolder = c19gz.d;
                IRoomState iRoomStateLJIJ = c19gz.LJIJ();
                ?? r11 = new C05E6() { // from class: X.19Gm
                    @Override // X.C05E6
                    public final void LIZ() {
                        C19GZ c19gz2 = c19gz;
                        c19gz2.q = true;
                        c19gz2.LJIIZILJ(true);
                    }
                };
                boolean zIsNotNullOrEmpty = StringUtilKt.isNotNullOrEmpty(c19fn2.LIZLLL());
                C18NO c18no = new C18NO() { // from class: X.19Gj
                    @Override // X.C18NO
                    public final void onFinish() {
                        if (((Boolean) Remove3sCardShowAB.LIZ.getValue()).booleanValue()) {
                            c19gz.LJJII(0L);
                        }
                    }
                };
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(webViewHolder, "webViewHolder");
                if (ABManager.getInstance().getBooleanValue(true, "clue_ad_auto_open_bottom_card", 31744, false)) {
                    if (iRoomStateLJIJ != null) {
                        roomId2 = iRoomStateLJIJ.getRoomId();
                    }
                    if (!TextUtils.equals(roomId2, c19gz.j)) {
                        String str2 = "";
                        if (iRoomStateLJIJ == null || (reportParams = iRoomStateLJIJ.getReportParams()) == null || (str = reportParams.get("enter_method")) == null) {
                            str = "";
                        }
                        if (TextUtils.equals(str, "video_head") && c19fn2.LJII() != 3 && c19fn2.LJII() != 10 && c19fn2.LJII() != 5 && c19fn2.LJII() != 6) {
                            String strLJIILJJIL = c19fn2.LJIILJJIL();
                            if (strLJIILJJIL != null) {
                                strLJIILJJIL = Uri.parse(strLJIILJJIL).buildUpon().appendQueryParameter("live_right_graphic_auto_tap", ProfileManager.VERSION).toString();
                            }
                            c19fn2.LJIJJ(strLJIILJJIL);
                            if (iRoomStateLJIJ != null && (roomId = iRoomStateLJIJ.getRoomId()) != null) {
                                str2 = roomId;
                            }
                            c19gz.j = str2;
                        }
                    }
                }
                c19gz.f = new C19FG(activity, iRoomStateLJIJ, webViewHolder, c19fn2, r11, c18no, false, zIsNotNullOrEmpty);
            }
            C19FN c19fn3 = c19gz.p;
            if (c19fn3 != null) {
                int iLJIILL = c19fn3.LJIILL();
                if (((Boolean) Remove3sCardShowAB.LIZ.getValue()).booleanValue()) {
                    long j = iLJIILL * 1000;
                    C19GO c19goLIZIZ = C19GG.LIZIZ(c19gz.c);
                    if (c19goLIZIZ != null && c19goLIZIZ.LJIILIIL() && (c19h1LJIILJJIL = c19goLIZIZ.LJIILJJIL()) != null && (interfaceC1162204ZtAl1 = c19h1LJIILJJIL.al1()) != null && interfaceC1162204ZtAl1.getValue().booleanValue()) {
                        c19gz.g.postDelayed(c19gz.f4498m, j);
                    }
                } else {
                    c19gz.LJJII(iLJIILL * 1000);
                }
            }
        }
        this.h = BottomRightWidgetState.PENDING;
    }

    public static String LJIJI(C19FN c19fn) {
        String strLJIILJJIL;
        if (c19fn != null && (strLJIILJJIL = c19fn.LJIILJJIL()) != null && strLJIILJJIL.length() != 0) {
            return "card_new_lynx";
        }
        return "card_new";
    }

    public final void LJIIZILJ(boolean z) {
        if (this.h == BottomRightWidgetState.SHOW) {
            if (z || !LJIJJLI()) {
                this.b.requestDismiss(this);
                LJJ();
            }
        }
    }

    @Override // X.InterfaceC1447650nfM
    public final void onViewWillAttach(Rect viewContainerLayoutParam) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(viewContainerLayoutParam, "viewContainerLayoutParam");
        View view = getView();
        int i = C672070QHq.LIZ;
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewParent parent = view.getParent();
        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
    }

    public final void LJJII(long j) {
        C19H1 c19h1LJIILJJIL;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1;
        C19GO c19goLIZIZ = C19GG.LIZIZ(this.c);
        if (c19goLIZIZ != null && c19goLIZIZ.LJIILIIL() && (c19h1LJIILJJIL = c19goLIZIZ.LJIILJJIL()) != null && (interfaceC1162204ZtAl1 = c19h1LJIILJJIL.al1()) != null && interfaceC1162204ZtAl1.getValue().booleanValue()) {
            this.g.postDelayed(this.l, j);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.19Gh] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.19Gl] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.19Gb] */
    public AbstractC21552119Ga(Context context, InterfaceC2344361Gj1 handler, String uniqueKey, C19FM webViewHolder, BehaviorSubject<IRoomState> roomStateSubject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(webViewHolder, "webViewHolder");
        Intrinsics.checkNotNullParameter(roomStateSubject, "roomStateSubject");
        this.a = context;
        this.b = handler;
        this.c = uniqueKey;
        this.d = webViewHolder;
        this.e = roomStateSubject;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AbsBottomRightWidget_<init>_uiHandler");
        this.g = transmitHandler;
        this.h = BottomRightWidgetState.DISMISS;
        this.j = "";
        this.l = new Runnable() { // from class: X.19Gb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IRoomState iRoomStateLJIJ;
                InterfaceC15989067s interfaceC15989067s;
                Bundle extra;
                InterfaceC21553619Gp interfaceC21553619Gp = this.a.f;
                if (interfaceC21553619Gp != null && interfaceC21553619Gp.LIZ() && !this.a.LJIL() && (iRoomStateLJIJ = this.a.LJIJ()) != null && iRoomStateLJIJ.LIZIZ()) {
                    AbstractC21552119Ga abstractC21552119Ga = this.a;
                    if (!abstractC21552119Ga.i) {
                        InterfaceC2344361Gj1 interfaceC2344361Gj1 = abstractC21552119Ga.b;
                        IRoomState iRoomStateLJIJ2 = abstractC21552119Ga.LJIJ();
                        if (iRoomStateLJIJ2 != null && iRoomStateLJIJ2.isPortrait()) {
                            interfaceC15989067s = C1614906Dw.LIZ;
                        } else {
                            IRoomState iRoomStateLJIJ3 = abstractC21552119Ga.LJIJ();
                            if (iRoomStateLJIJ3 != null && (extra = iRoomStateLJIJ3.getExtra()) != null && extra.getBoolean("EXTRA_BOOL_IS_LANDSCAPE_NEW_STYLE", false)) {
                                interfaceC15989067s = C1614906Dw.LIZ;
                            } else {
                                interfaceC15989067s = C06CO.LIZ;
                            }
                        }
                        interfaceC2344361Gj1.LIZIZ(abstractC21552119Ga, interfaceC15989067s);
                    }
                    abstractC21552119Ga.b.requestShow(abstractC21552119Ga);
                    this.a.LJJI();
                    return;
                }
                this.a.LJJIFFI();
            }
        };
        this.f4498m = new Runnable() { // from class: X.19Gh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC21553619Gp interfaceC21553619Gp = this.a.f;
                if (interfaceC21553619Gp != null && !interfaceC21553619Gp.LIZ()) {
                    AbstractC21552119Ga abstractC21552119Ga = this.a;
                    if (abstractC21552119Ga.h != BottomRightWidgetState.SHOW_FAIL) {
                        abstractC21552119Ga.LJJIFFI();
                    }
                }
            }
        };
        this.n = new Runnable() { // from class: X.19Gl
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC21552119Ga abstractC21552119Ga = this.a;
                abstractC21552119Ga.k = true;
                abstractC21552119Ga.LJIIZILJ(false);
            }
        };
    }
}
