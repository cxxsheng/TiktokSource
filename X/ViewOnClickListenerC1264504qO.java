package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.ui.TicketPriceInputDialogFragment;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04qO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class ViewOnClickListenerC1264504qO extends RecyclerView.ViewHolder implements View.OnClickListener {
    public final TicketPriceInputDialogFragment a;
    public final TextView b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            h2(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1264504qO.class.getName());
            h2(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC1264504qO(View itemView, TicketPriceInputDialogFragment ticketPriceInputDialogFragment) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = ticketPriceInputDialogFragment;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qgn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static void h2(ViewOnClickListenerC1264504qO viewOnClickListenerC1264504qO, View view) {
        String string;
        String string2;
        viewOnClickListenerC1264504qO.getClass();
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("enter_from_merge", "direct_shoot");
        pairArr[1] = TuplesKt.to("live_type", "video_live");
        CharSequence text = viewOnClickListenerC1264504qO.b.getText();
        String simpleName = null;
        if (text != null) {
            string = text.toString();
        } else {
            string = null;
        }
        pairArr[2] = TuplesKt.to("price", string);
        iLiveLoggerLIZLLL.sendLog("livesdk_paidlive_activity_price_filling_shortcut_panel_click", MapsKt__MapsKt.mapOf(pairArr), Room.class);
        TicketPriceInputDialogFragment ticketPriceInputDialogFragment = viewOnClickListenerC1264504qO.a;
        if (ticketPriceInputDialogFragment != null) {
            CharSequence text2 = viewOnClickListenerC1264504qO.b.getText();
            if (text2 != null) {
                string2 = text2.toString();
            } else {
                string2 = null;
            }
            ticketPriceInputDialogFragment.dismissInputDialog(string2, true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1264504qO.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.TicketPriceInputDialogFragment$RecommendPriceViewHolder", "com_bytedance_android_livesdk_chatroom_ui_TicketPriceInputDialogFragment$RecommendPriceViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
