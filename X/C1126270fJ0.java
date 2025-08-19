package X;

import android.net.Uri;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fJ0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1126270fJ0 extends AbstractC1133610fUq implements InterfaceViewOnClickListenerC1127150fKQ {
    @Override // X.InterfaceViewOnClickListenerC1127150fKQ
    public final boolean isVisible() {
        InterfaceC1126280fJ1 interfaceC1126280fJ1 = (InterfaceC1126280fJ1) this.a.LJJ(InterfaceC1126280fJ1.class);
        if (interfaceC1126280fJ1 != null && interfaceC1126280fJ1.isVisible()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1126270fJ0(InterfaceC1126290fJ2 pContext_) {
        super(pContext_);
        Intrinsics.checkNotNullParameter(pContext_, "pContext_");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJJLJ(this, view);
        } else {
            OperateMonitor.onClick(view, C1126270fJ0.class.getName());
            LJJLJ(this, view);
        }
    }

    public static void LJJLJ(C1126270fJ0 c1126270fJ0, View view) {
        String enterFrom;
        c1126270fJ0.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClick, widgetModel=");
        String simpleName = null;
        sb.append((Object) null);
        ALog.i("ShoppingInnerViceComponent", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual((Object) null, "open_schema")) {
            Uri.parse(null).buildUpon().appendQueryParameter("secondary_source", "addicon").build().toString();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        InterfaceC1126420fJF interfaceC1126420fJF = (InterfaceC1126420fJF) c1126270fJ0.a.query(InterfaceC1126420fJF.class);
        if (interfaceC1126420fJF != null) {
            enterFrom = interfaceC1126420fJF.getEnterFrom();
        } else {
            enterFrom = null;
        }
        eventMapBuilderNewBuilder.appendParam("page_name", enterFrom);
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) null);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_ecom_merge_addicon_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.pendant_base.new_pendant_frame.shopping_inner.component.ShoppingInnerViceComponent", "com.ss.android.ugc.pendant_base.new_pendant_frame.shopping_inner.component.ShoppingInnerViceComponent", "mobWidgetClick", "()V", "0");
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(c1126270fJ0.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.new15.sho70.com3.sho71", "com_ss_android_ugc_pendant_base_new_pendant_frame_shopping_inner_component_ShoppingInnerViceComponent_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
