package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.model.LiveDrawerLog;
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
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Ba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class ViewOnClickListenerC1352705Ba extends C18495076c implements View.OnClickListener {
    public final Context o;
    public final boolean p;
    public final Function0<Unit> q;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZJ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1352705Ba.class.getName());
            LIZJ(this, view);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ViewOnClickListenerC1352705Ba(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a4c2);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        super(strLJJIII, null, false, 6);
        this.o = context;
        this.p = true;
        this.n = this;
        this.q = UtilityKotlinExtentionsKt.LJJI(new ALambdaS833S0100000_2(this, 97));
    }

    public static void LIZJ(ViewOnClickListenerC1352705Ba viewOnClickListenerC1352705Ba, View view) {
        String simpleName;
        viewOnClickListenerC1352705Ba.q.invoke();
        Map<String, String> mapEmptyMap = MapsKt__MapsKt.emptyMap();
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{Room.class, C274780Aj3.class, LiveDrawerLog.class});
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Class[] clsArr = (Class[]) listListOf.toArray(new Class[0]);
        iLiveLoggerLIZLLL.sendLog("livesdk_anchor_gift_effects_setting_click", mapEmptyMap, Arrays.copyOf(clsArr, clsArr.length));
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1352705Ba.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.set.GiftEffectConfigurationItem", "com_bytedance_android_livesdk_chatroom_ui_setting_GiftEffectConfigurationItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
