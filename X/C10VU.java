package X;

import Y.AObjectS175S0100000_38;
import android.graphics.PorterDuff;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS137S0101000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10VU, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10VU extends C10VO implements ByteXGenericLifecycleObserver {
    public View d;
    public DmtSettingSwitch e;

    @Override // X.C10VR
    public final String getTag() {
        return "set_special_follow";
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C10VR
    public final boolean isViewVisible() {
        if (C19315810an.LIZIZ(this.c) && C1115400f1T.LIZIZ()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10VU(C10VT helper) {
        super(helper);
        Intrinsics.checkNotNullParameter(helper, "helper");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C10VU.class.getName());
            LIZIZ(this, view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(android.view.View r3) {
        /*
            if (r3 != 0) goto L3
            return
        L3:
            r0 = 2131398470(0x7f0a8f46, float:1.8417738E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r2
            r0 = 2131399147(0x7f0a91eb, float:1.8419111E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r3, r0)
            com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch r0 = (com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch) r0
            if (r0 == 0) goto L34
            boolean r1 = r0.isChecked()
            r0 = 1
            if (r1 != r0) goto L34
            android.content.Context r1 = r3.getContext()
            if (r1 == 0) goto L42
            r0 = 2131849397(0x7f1170b5, float:1.9332327E38)
            java.lang.String r1 = r1.getString(r0)
        L2b:
            X.05Eg r0 = new X.05Eg
            r0.<init>()
            androidx.core.view.ViewCompat.setAccessibilityDelegate(r3, r0)
            return
        L34:
            android.content.Context r1 = r3.getContext()
            if (r1 == 0) goto L42
            r0 = 2131849398(0x7f1170b6, float:1.9332329E38)
            java.lang.String r1 = r1.getString(r0)
            goto L2b
        L42:
            r1 = 0
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10VU.LIZLLL(android.view.View):void");
    }

    @Override // X.C10VO
    public final boolean LIZ(ViewGroup container) throws Throwable {
        String str;
        String uid;
        Intrinsics.checkNotNullParameter(container, "container");
        boolean z = false;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.getWindowContext()), R.layout.__res_0x7f0d2bd8, container, false);
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.title)).setText(C1115400f1T.LIZ());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zc_), this);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.icon);
        if (imageView != null) {
            imageView.setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getWindowContext(), R.color.__res_0x7f060192), PorterDuff.Mode.SRC_IN);
        }
        DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.right_switch);
        this.e = dmtSettingSwitch;
        if (dmtSettingSwitch != null) {
            dmtSettingSwitch.setEnableTouch(false);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this);
        DmtSettingSwitch dmtSettingSwitch2 = this.e;
        if (dmtSettingSwitch2 != null) {
            User user = this.c;
            if (user != null && user.specialFollowStatus == 1) {
                z = true;
            }
            dmtSettingSwitch2.setChecked(z);
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag("set_special_follow");
        LIZLLL(this.d);
        C19456510xU c19456510xU = C19456510xU.LIZIZ;
        String enterFrom = this.a.getEnterFrom();
        if (this.a.isProfileCancelFollowDialogFragment()) {
            str = "followed_button";
        } else {
            str = "profile_more";
        }
        User user2 = this.c;
        if (user2 == null || (uid = user2.getUid()) == null) {
            uid = "";
        }
        c19456510xU.LIZ(enterFrom, "follow_panel", str, uid);
        container.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.b.gl1().observe(this.a.getLifeCycleOwner(), new AObjectS175S0100000_38(this, 165));
        return true;
    }

    public final void LIZJ(int i, String str) {
        String secUid;
        String str2;
        C19456510xU c19456510xU = C19456510xU.LIZIZ;
        User user = this.c;
        if (user != null) {
            secUid = user.getSecUid();
        } else {
            secUid = null;
        }
        String enterFrom = this.a.getEnterFrom();
        if (this.a.isProfileCancelFollowDialogFragment()) {
            str2 = "followed_button";
        } else {
            str2 = "profile_more";
        }
        c19456510xU.LIZJ(str, secUid, i, enterFrom, "follow_panel", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("follow_panel_position", str2)), this.a.getWindowContext().getSupportFragmentManager(), this.a.getLifeCycleOwner(), -1, new ALambdaS137S0101000_38(this, i, 13));
    }

    public static void LIZIZ(C10VU c10vu, View view) {
        String uid;
        int i;
        Integer numValueOf;
        c10vu.getClass();
        String simpleName = null;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null && numValueOf.intValue() == R.id.zc_) {
            C19456510xU c19456510xU = C19456510xU.LIZIZ;
            FragmentManager supportFragmentManager = c10vu.a.getWindowContext().getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            c19456510xU.LIZIZ(supportFragmentManager, c10vu.a.getEnterFrom(), c10vu.c);
            C556160Lkp.LIZ.LJJJI(C08CP.LIZ(new ALambdaS922S0100000_38(c10vu, 771)), new AObjectS175S0100000_38(c10vu, 166));
        } else {
            User user = c10vu.c;
            if (user != null && (uid = user.getUid()) != null) {
                User user2 = c10vu.c;
                if (user2 != null && user2.specialFollowStatus == 1) {
                    i = 1;
                } else {
                    i = 0;
                }
                c10vu.LIZJ(i ^ 1, uid);
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c10vu.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.act1.ProfileSpecialFollowAction", "com_ss_android_ugc_aweme_profile_ui_action_ProfileSpecialFollowAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
