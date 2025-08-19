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

/* renamed from: X.0W0s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C820550W0s extends C0W06 {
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
            OperateMonitor.onClick(view, C820550W0s.class.getName());
            LIZ(this, view);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C820550W0s(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(fragmentActivity, 570));
        this.b.getClass();
        PrivacySettingViewModel.cl1().observe(fragmentActivity, new C511880Jvb(new ALambdaS903S0100000_19(this, 614)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [T, com.ss.android.ugc.aweme.setting.serverpush.model.ChatBlockSetting] */
    public static void LIZ(C820550W0s c820550W0s, View view) {
        String simpleName;
        ChatBlockSetting chatBlockSettingLJIIJ;
        int i;
        long jLJ;
        c820550W0s.getClass();
        ClickUtils.LIZ.getClass();
        if (!NoDoubleClickUtils.isDoubleClick(view)) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            InterfaceC821540W4n spService = IMProxy.get().getSpService();
            if (spService != null && (chatBlockSettingLJIIJ = spService.LJIIJ()) != null) {
                CommonItemView commonItemView = c820550W0s.c;
                if (commonItemView != null && commonItemView.LJIIIZ()) {
                    i = 1;
                } else {
                    i = 0;
                }
                int i2 = 1 ^ i;
                ArrayList<Long> arrayListLIZJ = chatBlockSettingLJIIJ.LIZJ();
                if (chatBlockSettingLJIIJ.LJ() == 0) {
                    jLJ = 259200;
                } else {
                    jLJ = chatBlockSettingLJIIJ.LJ();
                }
                objectRef.element = new ChatBlockSetting(i2, arrayListLIZJ, jLJ, chatBlockSettingLJIIJ.LIZLLL(), new ArrayList(), chatBlockSettingLJIIJ.LIZ(), chatBlockSettingLJIIJ.LJI());
            }
            c820550W0s.b.Zk1((ChatBlockSetting) objectRef.element, new ALambdaS492S0200000_19(objectRef, (Ref.ObjectRef<ChatBlockSetting>) c820550W0s, (C820550W0s) 107));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c820550W0s.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ui.act1.PrivacyChatBlockItemAction", "com_ss_android_ugc_aweme_setting_ui_action_PrivacyChatBlockItemAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
