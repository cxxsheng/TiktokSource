package com.bytedance.android.live.broadcast.setting;

import X.C0XNL;
import X.C1621630sBy;
import X.C18495076c;
import X.InterfaceC1950507dk;
import android.app.Activity;
import android.view.View;
import com.bytedance.android.live.broadcast.utils.KeyRoomInfoUtilForSaas;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class KeyRoomInfoSettingItemForSaas extends C18495076c {
    /* JADX WARN: Illegal instructions before constructor call */
    public KeyRoomInfoSettingItemForSaas(final Activity activity, final InterfaceC1950507dk ability) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a2ba);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        super(strLJJIII, null, false, 14);
        KeyRoomInfoUtilForSaas.LIZ.LIZJ();
        this.n = new View.OnClickListener() { // from class: com.bytedance.android.live.broadcast.setting.KeyRoomInfoSettingItemForSaas.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                Activity activity2 = activity;
                if (activity2 != null) {
                    KeyRoomInfoUtilForSaas.LIZ.LIZIZ(activity2, new ALambdaS833S0100000_2(ability, 44));
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.set.KeyRoomInfoSettingItemForSaas$1", "com_bytedance_android_live_broadcast_setting_KeyRoomInfoSettingItemForSaas$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
    }
}
