package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.experiment.ImCustomBlockExp;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.serverpush.model.ChatBlockSetting;
import com.ss.android.ugc.aweme.setting.viewmodel.PrivacySettingViewModel;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0W0r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C820540W0r extends C0W06 {
    public final CommonItemView c;
    public final Lazy d;

    @Override // X.C0W08
    public final boolean isVisible() {
        return ImCustomBlockExp.LIZ();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C820540W0r.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C820540W0r(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(fragmentActivity, 569));
        this.b.getClass();
        PrivacySettingViewModel.cl1().observe(fragmentActivity, new C511760JvP(new ALambdaS903S0100000_19(this, 597)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [T, com.ss.android.ugc.aweme.setting.serverpush.model.ChatBlockSetting] */
    public static void LIZ(C820540W0r c820540W0r, View view) {
        String simpleName;
        boolean z;
        ChatBlockSetting chatBlockSettingLJIIJ;
        c820540W0r.getClass();
        ClickUtils.LIZ.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            C820250Vzo c820250Vzo = new C820250Vzo();
            c820250Vzo.LIZ = c820540W0r.b.d;
            c820250Vzo.LIZIZ = (String) c820540W0r.d.getValue();
            CommonItemView commonItemView = c820540W0r.c;
            int i = 0;
            if (commonItemView != null && commonItemView.LJIIIZ()) {
                z = true;
            } else {
                z = false;
            }
            c820250Vzo.LIZLLL = Boolean.valueOf(!z);
            C820240Vzn.LIZLLL("add_message_smart_block", c820250Vzo.LIZ());
            CommonItemView commonItemView2 = c820540W0r.c;
            if (commonItemView2 != null && commonItemView2.LJIIIZ()) {
                i = 1;
            }
            int i2 = i ^ 1;
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            InterfaceC821540W4n spService = IMProxy.get().getSpService();
            if (spService != null && (chatBlockSettingLJIIJ = spService.LJIIJ()) != null) {
                objectRef.element = new ChatBlockSetting(chatBlockSettingLJIIJ.LIZIZ(), chatBlockSettingLJIIJ.LIZJ(), chatBlockSettingLJIIJ.LJ(), chatBlockSettingLJIIJ.LIZLLL(), new ArrayList(), chatBlockSettingLJIIJ.LIZ(), i2);
            }
            c820540W0r.b.Zk1((ChatBlockSetting) objectRef.element, new ALambdaS492S0200000_19(objectRef, (Ref.ObjectRef<ChatBlockSetting>) c820540W0r, (C820540W0r) 105));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c820540W0r.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.ChatBlockSmartTypeItemAction", "com_ss_android_ugc_aweme_setting_ui_action_ChatBlockSmartTypeItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
