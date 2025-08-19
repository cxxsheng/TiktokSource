package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.growth_shopping_api.DefaultTaskPanelServiceImpl;
import com.ss.android.ugc.aweme.growth_shopping_api.ITaskPanelService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fIq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1126170fIq extends AbstractC1133610fUq implements InterfaceViewOnClickListenerC1650906Rs {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1126170fIq(C1126380fJB pContext_) {
        super(pContext_);
        Intrinsics.checkNotNullParameter(pContext_, "pContext_");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJLJ(this, view);
        } else {
            OperateMonitor.onClick(view, C1126170fIq.class.getName());
            LJJLJ(this, view);
        }
    }

    public static void LJJLJ(C1126170fIq c1126170fIq, View view) {
        Context currentActivity;
        String simpleName;
        ITaskPanelService iTaskPanelServiceLIZJ;
        c1126170fIq.getClass();
        ALog.i("ShoppingInnerCenterComponent", "center area click");
        if (view == null || (currentActivity = view.getContext()) == null) {
            currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        }
        if (currentActivity != null) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITaskPanelService.class, false);
            if (serviceFromMap != null) {
                iTaskPanelServiceLIZJ = (ITaskPanelService) serviceFromMap;
            } else {
                iTaskPanelServiceLIZJ = DefaultTaskPanelServiceImpl.LIZJ();
            }
            if (iTaskPanelServiceLIZJ != null) {
                iTaskPanelServiceLIZJ.LIZ(currentActivity, "allowance_flow_page", "shoppingInner");
            }
        } else {
            ALog.e("ShoppingInnerCenterComponent", "showTaskPanel failed, context=null");
        }
        InterfaceViewOnClickListenerC1651106Ru interfaceViewOnClickListenerC1651106Ru = (InterfaceViewOnClickListenerC1651106Ru) c1126170fIq.a.query(InterfaceViewOnClickListenerC1651106Ru.class);
        if (interfaceViewOnClickListenerC1651106Ru != null) {
            interfaceViewOnClickListenerC1651106Ru.Vq();
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1126170fIq.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.new15.sho70.com3.ShoppingInnerCenterComponent", "com_ss_android_ugc_pendant_base_new_pendant_frame_shopping_inner_component_ShoppingInnerCenterComponent_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
