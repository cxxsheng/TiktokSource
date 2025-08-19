package com.bytedance.android.gamecp.business.gamedetail;

import X.C19655911oY;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.Stack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GamePromoteDetailDialogManager {
    public static final GamePromoteDetailDialogManager LIZ = new GamePromoteDetailDialogManager();
    public static final Stack<WeakReference<? extends DialogFragment>> LIZIZ = new Stack<>();
    public static CompositeDisposable LIZJ = new CompositeDisposable();
    public static boolean LIZLLL;

    public static void LIZ(Bundle bundle) {
        Activity topActivity;
        Class clsLJLJLJ = HostProxy.getHostService().getLiveService().LJLJLJ();
        if (clsLJLJLJ == null) {
            return;
        }
        try {
            if (!Intrinsics.areEqual(new SettingKey<Boolean>() { // from class: X.0FqG
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue(), Boolean.TRUE) || (topActivity = HostProxy.getHostService().getHostAppService().getResumedActivity()) == null) {
                topActivity = HostProxy.getHostService().getHostAppService().getTopActivity();
            }
            Intent intent = new Intent(topActivity, (Class<?>) clsLJLJLJ);
            String string = bundle.getString("origin_schema");
            if (string == null) {
                string = "";
            }
            TextUtils.isEmpty(string);
            intent.putExtra("schema", string);
            if (topActivity != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(topActivity, intent);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.gam45", "opdetwhnohos", "java/lang/Exception", ProfileManager.VERSION);
            C19655911oY.LIZ(e, "gameDetail-openDetailWhenNoHost");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007a A[PHI: r1
      0x007a: PHI (r1v2 boolean) = (r1v1 boolean), (r1v4 boolean) binds: [B:33:0x0077, B:25:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(boolean r5) {
        /*
            X.0Fq7 r0 = X.C406560Fq7.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L32
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            X.11mU r2 = r0.getHostFoldPadService()
            boolean r0 = r2.LLILL()
            if (r0 == 0) goto L32
            android.app.Activity r0 = X.C19596811f1.LIZIZ()
            androidx.fragment.app.FragmentActivity r1 = X.C0PLD.LIZIZ(r0)
            if (r1 == 0) goto L32
            boolean r0 = r2.LJLZ(r1)
            if (r0 == 0) goto L32
            java.lang.String r0 = "click_return"
            r2.LJLJJLL(r1, r0)
            return
        L32:
            java.util.Stack<java.lang.ref.WeakReference<? extends androidx.fragment.app.DialogFragment>> r1 = com.bytedance.android.gamecp.business.gamedetail.GamePromoteDetailDialogManager.LIZIZ
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L69
            java.lang.Object r0 = r1.pop()
            java.lang.ref.Reference r0 = (java.lang.ref.Reference) r0
            r4 = 0
            if (r0 == 0) goto L49
            java.lang.Object r4 = r0.get()
            androidx.fragment.app.DialogFragment r4 = (androidx.fragment.app.DialogFragment) r4
        L49:
            if (r5 == 0) goto L69
            if (r4 == 0) goto L69
            androidx.fragment.app.FragmentActivity r3 = r4.getActivity()
            r2 = 1
            if (r3 == 0) goto L69
            boolean r0 = r3.isFinishing()
            if (r0 != 0) goto L76
            r1 = 1
        L5b:
            boolean r0 = r3.isDestroyed()
            if (r0 != 0) goto L7a
        L61:
            r2 = r2 & r1
            if (r2 == 0) goto L69
            if (r4 == 0) goto L69
            r4.dismiss()
        L69:
            io.reactivex.disposables.CompositeDisposable r0 = com.bytedance.android.gamecp.business.gamedetail.GamePromoteDetailDialogManager.LIZJ
            r0.dispose()
            io.reactivex.disposables.CompositeDisposable r0 = new io.reactivex.disposables.CompositeDisposable
            r0.<init>()
            com.bytedance.android.gamecp.business.gamedetail.GamePromoteDetailDialogManager.LIZJ = r0
            return
        L76:
            r1 = 0
            if (r3 == 0) goto L7a
            goto L5b
        L7a:
            r2 = 0
            goto L61
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.GamePromoteDetailDialogManager.LIZIZ(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(android.content.Context r13, android.os.Bundle r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 557
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.GamePromoteDetailDialogManager.LIZLLL(android.content.Context, android.os.Bundle, boolean):void");
    }
}
