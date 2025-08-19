package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r9Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class ViewOnClickListenerC1581610r9Q implements InterfaceC1579640r6F, View.OnClickListener {
    public static final C1587540rIz f;
    public final C1580040r6t a;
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
        return this.c;
    }

    @Override // X.InterfaceC1579640r6F
    public final long getId() {
        return this.b;
    }

    @Override // X.InterfaceC1579640r6F
    public final boolean isFromFirstRequest() {
        return this.d;
    }

    static {
        C1587540rIz c1587540rIzLIZ = C1590890rOO.LIZ();
        c1587540rIzLIZ.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80ffffff");
        c1587540rIzLIZ.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#face15");
        f = c1587540rIzLIZ;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1581610r9Q.class.getName());
            LIZ(this, view);
        }
    }

    public ViewOnClickListenerC1581610r9Q(C1580040r6t message) {
        C1586890rHw c1586890rHw;
        Text displayText;
        Intrinsics.checkNotNullParameter(message, "message");
        this.a = message;
        this.b = message.getMessageId();
        message.getReceiveTime();
        this.c = !message.isFromFirstRequest();
        this.d = message.isFromFirstRequest();
        CommonMessageData commonMessageData = message.baseMessage;
        if (commonMessageData != null && (displayText = commonMessageData.getDisplayText()) != null) {
            AnonymousClass0671.LIZ.getClass();
            C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
            c1586890rHw = C1596210rWy.LIZIZ(displayText, f);
        } else {
            c1586890rHw = new C1586890rHw();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("已加入群聊");
            sb.append(message.b);
            c1586890rHw.LIZIZ(C1596190rWw.LJFF(StringBuilderCache.release(sb)));
        }
        c1586890rHw.LIZIZ = f;
        this.e = c1586890rHw;
    }

    public static void LIZ(ViewOnClickListenerC1581610r9Q viewOnClickListenerC1581610r9Q, View v) {
        IHostAction iHostAction;
        viewOnClickListenerC1581610r9Q.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        final String str = viewOnClickListenerC1581610r9Q.a.b;
        if (str != null && (iHostAction = (IHostAction) ServiceManager.getService(IHostAction.class)) != null) {
            iHostAction.openGroupChat(v.getContext(), str, true, new C18BH() { // from class: X.0r9R
                @Override // X.C18BH
                public final void onSuccess() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("open conversation ");
                    sb.append(str);
                    sb.append(" success");
                    C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
                }

                @Override // X.C18BH
                public final void onFailure(String str2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("open conversation ");
                    sb.append(str);
                    sb.append(" failed. reason=");
                    sb.append(str2);
                    C1578850r4y.LIZIZ(StringBuilderCache.release(sb));
                }
            });
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1581610r9Q.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.cha71.messagelist.ent1.ChatChannelSocialGroupDisplayItem", "com_bytedance_android_livesdk_interactivity_chatchannel_messagelist_entity_ChatChannelSocialGroupDisplayItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
