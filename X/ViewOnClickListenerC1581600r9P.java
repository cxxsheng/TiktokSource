package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r9P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class ViewOnClickListenerC1581600r9P implements InterfaceC1579640r6F, View.OnClickListener, View.OnLongClickListener, InterfaceC1218320hhT {
    public static final C1587540rIz i;
    public final C1579470r5y a;
    public final boolean b;
    public final C1586890rHw c;
    public final ImageModel d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    @Override // X.InterfaceC1218320hhT
    public final boolean LIZ(View view, C1218330hhU span) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(span, "span");
        return false;
    }

    @Override // X.InterfaceC1579640r6F
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.InterfaceC1579640r6F
    public final boolean LIZIZ() {
        return this.h;
    }

    @Override // X.InterfaceC1579640r6F
    public final boolean LIZJ() {
        return this.f;
    }

    @Override // X.InterfaceC1579640r6F
    public final long getId() {
        return this.e;
    }

    @Override // X.InterfaceC1579640r6F
    public final boolean isFromFirstRequest() {
        return this.g;
    }

    static {
        C1587540rIz c1587540rIzLIZ = C1590890rOO.LIZ();
        c1587540rIzLIZ.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FACE15");
        c1587540rIzLIZ.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#b2FFFFFF");
        i = c1587540rIzLIZ;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1581600r9P.class.getName());
            LJ(this, view);
        }
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return LJFF(this, view);
        }
        OperateMonitor.onLongClick(view, ViewOnClickListenerC1581600r9P.class.getName());
        return LJFF(this, view);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ViewOnClickListenerC1581600r9P(X.C1579470r5y r8) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1581600r9P.<init>(X.0r5y):void");
    }

    public static void LJ(ViewOnClickListenerC1581600r9P viewOnClickListenerC1581600r9P, View view) {
        String simpleName;
        User user = viewOnClickListenerC1581600r9P.a.b;
        if (user != null) {
            C1585950rGQ.LIZLLL(user);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1581600r9P.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.cha71.messagelist.ent1.ChatChannelGiftDisplayItem", "com_bytedance_android_livesdk_interactivity_chatchannel_messagelist_entity_ChatChannelGiftDisplayItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static boolean LJFF(ViewOnClickListenerC1581600r9P viewOnClickListenerC1581600r9P, View view) {
        boolean z;
        String simpleName;
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",3,");
                sb.append(viewOnClickListenerC1581600r9P.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.cha71.messagelist.ent1.ChatChannelGiftDisplayItem", "com_bytedance_android_livesdk_interactivity_chatchannel_messagelist_entity_ChatChannelGiftDisplayItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
        }
        C1579470r5y c1579470r5y = viewOnClickListenerC1581600r9P.a;
        User user = c1579470r5y.b;
        if (user == null) {
            z = false;
        } else {
            C1585950rGQ.LIZJ(user, c1579470r5y.getMessageId(), C1579100r5N.LIZ(viewOnClickListenerC1581600r9P.a));
            z = true;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
