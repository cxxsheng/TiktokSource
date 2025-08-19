package X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.hangout.service.HangoutServiceImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bullet.api.IBulletService;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10XC, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10XC extends C10VO implements Disposable {
    public final /* synthetic */ C1075160dyZ d;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.d.dispose();
    }

    @Override // X.C10VR
    public final String getTag() {
        return "hangout_and_learning_mark";
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.d.isDisposed();
    }

    @Override // X.C10VR
    public final boolean isViewVisible() {
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10XC(C10VT helper) {
        super(helper);
        Intrinsics.checkNotNullParameter(helper, "helper");
        this.d = new C1075160dyZ();
        helper.getWindowPartentFragment().getLifecycle().addObserver(new LifecycleEventObserver() { // from class: X.10XD
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(event, "event");
                if (event == Lifecycle.Event.ON_DESTROY) {
                    this.a.dispose();
                }
            }
        });
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C10XC.class.getName());
            LIZIZ(this, view);
        }
    }

    public static void LIZIZ(C10XC c10xc, View view) {
        String secUid;
        String str;
        User user = c10xc.c;
        String simpleName = null;
        if (user != null && (secUid = user.getSecUid()) != null && view != null && view.getContext() != null) {
            String str2 = "0";
            if (!LocalTest.get().isHangoutContentMarkOpen().booleanValue()) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            if (LocalTest.get().isKnowLedgeAuthorMarkOpen().booleanValue()) {
                str2 = ProfileManager.VERSION;
            }
            String strLJIIJ = HangoutServiceImpl.LIZIZ().LJIIJ(str, str2, null, secUid);
            IBulletService iBulletServiceCreateIBulletServicebyMonsterPlugin = BulletService.createIBulletServicebyMonsterPlugin(false);
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iBulletServiceCreateIBulletServicebyMonsterPlugin.open(context, strLJIIJ);
        }
        c10xc.a.onClickCallBack();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c10xc.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.act1.ProfileLearningAndHangoutAuthorAction", "com_ss_android_ugc_aweme_profile_ui_action_ProfileLearningAndHangoutAuthorAction_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
