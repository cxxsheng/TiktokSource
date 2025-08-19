package com.bytedance.android.livesdk.chatroom.ui.setting;

import X.C0XNL;
import X.C1621630sBy;
import X.C18495076c;
import X.C2359291HGy;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class ParticipateHourRankSettingItem extends C18495076c implements View.OnClickListener {
    public final Context o;
    public final Lazy p;
    public final Function0<Unit> q;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZJ(this, view);
        } else {
            OperateMonitor.onClick(view, ParticipateHourRankSettingItem.class.getName());
            LIZJ(this, view);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ParticipateHourRankSettingItem(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a4c1);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        super(strLJJIII, null, false, 6);
        this.o = context;
        Lazy lazyMainThreadLazy = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS298S0000000_2.get$arr$(67));
        this.p = lazyMainThreadLazy;
        this.n = this;
        Room room = (Room) lazyMainThreadLazy.getValue();
        if (room != null) {
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_hourly_rank_setting_show", MapsKt__MapsKt.mapOf(TuplesKt.to("room_id", String.valueOf(room.getId())), TuplesKt.to("anchor_id", room.getOwnerUserIdString())), new Object[0]);
        }
        this.q = UtilityKotlinExtentionsKt.LJJI(new ALambdaS833S0100000_2(this, 98));
    }

    public static void LIZJ(ParticipateHourRankSettingItem participateHourRankSettingItem, View view) {
        String simpleName;
        participateHourRankSettingItem.q.invoke();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(participateHourRankSettingItem.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.set.ParticipateHourRankSettingItem", "com_bytedance_android_livesdk_chatroom_ui_setting_ParticipateHourRankSettingItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
