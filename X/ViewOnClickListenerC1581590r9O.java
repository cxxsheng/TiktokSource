package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.ITextPieceUser;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r9O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class ViewOnClickListenerC1581590r9O implements InterfaceC1579640r6F, View.OnClickListener, InterfaceC1218320hhT {
    public static final C1587540rIz f;
    public final C1579370r5o a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public final C1586890rHw e;

    @Override // X.InterfaceC1579640r6F
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.InterfaceC1579640r6F
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.InterfaceC1579640r6F
    public final boolean LIZIZ() {
        return this.d;
    }

    @Override // X.InterfaceC1579640r6F
    public final long getId() {
        return this.b;
    }

    @Override // X.InterfaceC1579640r6F
    public final boolean isFromFirstRequest() {
        return this.c;
    }

    static {
        C1587540rIz c1587540rIzLIZ = C1590890rOO.LIZ();
        c1587540rIzLIZ.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80ffffff");
        c1587540rIzLIZ.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff");
        f = c1587540rIzLIZ;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1581590r9O.class.getName());
            LJ(this, view);
        }
    }

    public ViewOnClickListenerC1581590r9O(C1579370r5o message) {
        C1586890rHw c1586890rHw;
        User user;
        Text displayText;
        Intrinsics.checkNotNullParameter(message, "message");
        this.a = message;
        this.b = message.getMessageId();
        this.c = message.isFromFirstRequest();
        message.getReceiveTime();
        this.d = !message.isFromFirstRequest();
        CommonMessageData commonMessageData = message.baseMessage;
        if (commonMessageData != null && (displayText = commonMessageData.getDisplayText()) != null) {
            AnonymousClass0671.LIZ.getClass();
            C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
            c1586890rHw = C1596210rWy.LIZIZ(displayText, f);
        } else {
            c1586890rHw = new C1586890rHw();
            c1586890rHw.LIZIZ(C1596190rWw.LJFF(""));
        }
        for (RenderPiece renderPiece : c1586890rHw.LIZ) {
            ITextPieceUser userValue = renderPiece.getUserValue();
            IBaseUser user2 = userValue != null ? userValue.getUser() : null;
            if ((user2 instanceof User) && (user = (User) user2) != null) {
                renderPiece.setClickAction(new C1581140r8f(user));
            }
        }
        c1586890rHw.LIZIZ = f;
        this.e = c1586890rHw;
    }

    @Override // X.InterfaceC1218320hhT
    public final boolean LIZ(View view, C1218330hhU span) {
        C1581140r8f c1581140r8f;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(span, "span");
        Object obj = span.a;
        if ((obj instanceof C1581140r8f) && (c1581140r8f = (C1581140r8f) obj) != null) {
            C1585950rGQ.LIZLLL(c1581140r8f.a);
            return true;
        }
        return false;
    }

    public static void LJ(ViewOnClickListenerC1581590r9O viewOnClickListenerC1581590r9O, View view) {
        String simpleName;
        User user = viewOnClickListenerC1581590r9O.a.b;
        if (user != null) {
            C1585950rGQ.LIZLLL(user);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1581590r9O.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.cha71.messagelist.ent1.ChatChannelAccessDisplayItem", "com_bytedance_android_livesdk_interactivity_chatchannel_messagelist_entity_ChatChannelAccessDisplayItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
