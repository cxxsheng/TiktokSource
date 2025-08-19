package Y;

import X.C1348700l5l;
import X.C1349060l6L;
import X.C19348610g5;
import X.C21607219aV;
import X.C21629519e6;
import X.C2231971CHg;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.DiggLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.plugin.common.ui.PluginDialogBlankActivity;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.specact.homepage.HpSpecactDecoupleHelper;
import com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes22.dex */
public class ARunnableS161S0200000_28 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.lang.Runnable
    public final void run() throws JSONException, IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$6(ARunnableS161S0200000_28 aRunnableS161S0200000_28) {
        ((PublishVideoJumpActivity) aRunnableS161S0200000_28.l0).r4((List) aRunnableS161S0200000_28.l1);
    }

    public static final void run$8(ARunnableS161S0200000_28 aRunnableS161S0200000_28) {
        HpSpecactDecoupleHelper hpSpecactDecoupleHelper = (HpSpecactDecoupleHelper) aRunnableS161S0200000_28.l0;
        AbsFragment absFragment = (AbsFragment) aRunnableS161S0200000_28.l1;
        hpSpecactDecoupleHelper.getClass();
        HpSpecactDecoupleHelper.LIZ(absFragment);
    }

    public static final void run$9(ARunnableS161S0200000_28 aRunnableS161S0200000_28) {
        HpSpecactDecoupleHelper hpSpecactDecoupleHelper = (HpSpecactDecoupleHelper) aRunnableS161S0200000_28.l0;
        AbsFragment absFragment = (AbsFragment) aRunnableS161S0200000_28.l1;
        hpSpecactDecoupleHelper.getClass();
        HpSpecactDecoupleHelper.LIZ(absFragment);
    }

    public static final void run$0(ARunnableS161S0200000_28 aRunnableS161S0200000_28) {
        C1348700l5l c1348700l5l = (C1348700l5l) aRunnableS161S0200000_28.l0;
        QModel qModel = (QModel) aRunnableS161S0200000_28.l1;
        c1348700l5l.getClass();
        if (qModel != null) {
            c1348700l5l.LJJIJIL((VideoItemParams) qModel);
        }
    }

    public static final void run$2(ARunnableS161S0200000_28 aRunnableS161S0200000_28) {
        Context context = (Context) aRunnableS161S0200000_28.l0;
        Activity activity = (Activity) aRunnableS161S0200000_28.l1;
        Intent intent = new Intent(context, (Class<?>) PluginDialogBlankActivity.class);
        if (activity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, intent);
            activity.overridePendingTransition(0, 0);
        }
    }

    public static final void run$1(ARunnableS161S0200000_28 aRunnableS161S0200000_28) {
        C21607219aV c21607219aV = (C21607219aV) aRunnableS161S0200000_28.l0;
        Drawable drawable = (Drawable) aRunnableS161S0200000_28.l1;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c21607219aV.c, R.id.share_container);
        c21607219aV.B = true;
        c21607219aV.C = true;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().scaleX(0.0f).scaleY(0.0f).setDuration(300L).withEndAction(new ARunnableS84S0300000_28(c21607219aV, drawable, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 1)).start();
    }

    public static final void run$4(ARunnableS161S0200000_28 aRunnableS161S0200000_28) throws JSONException {
        C19348610g5 c19348610g5 = (C19348610g5) aRunnableS161S0200000_28.l0;
        JSONObject jSONObject = (JSONObject) aRunnableS161S0200000_28.l1;
        c19348610g5.LIZIZ.getClass();
        if (!TextUtils.isEmpty(null)) {
            try {
                c19348610g5.LIZIZ.getClass();
                jSONObject.put("task_id", (Object) null);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.ut.pro38", "lam4profro4", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static final void run$7(ARunnableS161S0200000_28 aRunnableS161S0200000_28) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        final DiggLayout diggLayout = (DiggLayout) aRunnableS161S0200000_28.l0;
        final ImageView imageView = (ImageView) aRunnableS161S0200000_28.l1;
        diggLayout.getClass();
        OvershootInterpolator overshootInterpolator = new OvershootInterpolator();
        C2231971CHg c2231971CHgLIZ = C2231971CHg.LIZ(1.0f, 3, imageView);
        final C2231971CHg c2231971CHgLIZ2 = C2231971CHg.LIZ(1.0f, 4, imageView);
        c2231971CHgLIZ.LIZJ(overshootInterpolator);
        c2231971CHgLIZ2.LIZJ(overshootInterpolator);
        c2231971CHgLIZ.LIZIZ(300L);
        c2231971CHgLIZ2.LIZIZ(300L);
        AnimatorListenerAdapter animatorListenerAdapter = new AnimatorListenerAdapter() { // from class: X.0kYj
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
                Animator animator2 = c2231971CHgLIZ2.LIZ;
                if (animator2 != null) {
                    TimonTransmit.android_animation_Animator_removeListener(animator2, this);
                }
                final DiggLayout diggLayout2 = diggLayout;
                final ImageView imageView2 = imageView;
                diggLayout2.getClass();
                DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator();
                float fNextInt = (diggLayout2.e.nextInt(10) + 20.0f) / 10.0f;
                C2231971CHg c2231971CHgLIZ3 = C2231971CHg.LIZ(fNextInt, 3, imageView2);
                C2231971CHg c2231971CHgLIZ4 = C2231971CHg.LIZ(fNextInt, 4, imageView2);
                c2231971CHgLIZ3.LIZJ(decelerateInterpolator);
                c2231971CHgLIZ4.LIZJ(decelerateInterpolator);
                c2231971CHgLIZ3.LIZIZ(300L);
                c2231971CHgLIZ4.LIZIZ(300L);
                final C2231971CHg c2231971CHgLIZ5 = C2231971CHg.LIZ(0.0f, 11, imageView2);
                c2231971CHgLIZ5.LIZJ(decelerateInterpolator);
                c2231971CHgLIZ5.LIZIZ(300L);
                int iDip2Px = (int) UIUtils.dip2Px(diggLayout2.b, 50.0f);
                float f = -(diggLayout2.e.nextInt(iDip2Px) + iDip2Px);
                C2231971CHg c2231971CHgLIZ6 = C2231971CHg.LIZ((float) (f * Math.tan((imageView2.getRotation() * 3.141592653589793d) / 360.0d)), 0, imageView2);
                C2231971CHg c2231971CHgLIZ7 = C2231971CHg.LIZ(f, 1, imageView2);
                c2231971CHgLIZ6.LIZJ(decelerateInterpolator);
                c2231971CHgLIZ7.LIZJ(decelerateInterpolator);
                c2231971CHgLIZ6.LIZIZ(300L);
                c2231971CHgLIZ7.LIZIZ(300L);
                AnimatorListenerAdapter animatorListenerAdapter2 = new AnimatorListenerAdapter() { // from class: X.0kYi
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator3) {
                        Animator animator4 = c2231971CHgLIZ5.LIZ;
                        if (animator4 != null) {
                            TimonTransmit.android_animation_Animator_removeListener(animator4, this);
                        }
                        if (((LinkedList) diggLayout2.a).size() < 3) {
                            ((LinkedList) diggLayout2.a).add(imageView2);
                        }
                        imageView2.setImageDrawable(null);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(diggLayout2, imageView2);
                    }
                };
                Animator animator3 = c2231971CHgLIZ5.LIZ;
                if (animator3 != null) {
                    TimonTransmit.android_animation_Animator_addListener(animator3, animatorListenerAdapter2);
                }
                c2231971CHgLIZ3.LIZLLL();
                c2231971CHgLIZ4.LIZLLL();
                c2231971CHgLIZ5.LIZLLL();
                c2231971CHgLIZ6.LIZLLL();
                c2231971CHgLIZ7.LIZLLL();
            }
        };
        Animator animator = c2231971CHgLIZ2.LIZ;
        if (animator != null) {
            TimonTransmit.android_animation_Animator_addListener(animator, animatorListenerAdapter);
        }
        c2231971CHgLIZ.LIZLLL();
        c2231971CHgLIZ2.LIZLLL();
    }

    public static final void run$3(ARunnableS161S0200000_28 aRunnableS161S0200000_28) throws JSONException {
        C19348610g5 c19348610g5 = (C19348610g5) aRunnableS161S0200000_28.l0;
        JSONObject jSONObject = (JSONObject) aRunnableS161S0200000_28.l1;
        c19348610g5.getClass();
        try {
            c19348610g5.LIZIZ.getClass();
            if (!TextUtils.isEmpty(null)) {
                c19348610g5.LIZIZ.getClass();
                jSONObject.put("task_id", (Object) null);
            }
            jSONObject.put("card_type", "card");
            jSONObject.put("impr_id", c19348610g5.LIZIZ.LJJIII);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.ut.pro38", "lam18folv3frec39", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static final void run$5(ARunnableS161S0200000_28 aRunnableS161S0200000_28) {
        C1349060l6L c1349060l6L = (C1349060l6L) aRunnableS161S0200000_28.l0;
        Aweme aweme = (Aweme) aRunnableS161S0200000_28.l1;
        if (!c1349060l6L.LIZ.isFinishing() && !c1349060l6L.LIZ.isDestroyed()) {
            c1349060l6L.LIZ.Z3();
            if (aweme != null && C21629519e6.LJJJJLL(aweme)) {
                if (aweme.getStatus() != null && aweme.getStatus().awemeEditInfo != null && Objects.equals(Integer.valueOf(aweme.getStatus().awemeEditInfo.buttonStatus), 0)) {
                    c1349060l6L.LIZ.getClass();
                    Hive.INSTANCE.loadServiceByUser(IExternalService.class, "PublishVideoJumpActivity", new AObjectS741S0100000_18(aweme, 4));
                    c1349060l6L.LIZ.finish();
                    return;
                } else {
                    c1349060l6L.LIZ.Z3();
                    DuxToastV2.INSTANCE.LJIIIIZZ(c1349060l6L.LIZ, "作品已达修改次数上限");
                    c1349060l6L.LIZ.finish();
                    return;
                }
            }
            c1349060l6L.LIZ.Z3();
            DuxToastV2.INSTANCE.LJIIIIZZ(c1349060l6L.LIZ, "不是视频作者，无权限操作");
            c1349060l6L.LIZ.finish();
        }
    }

    public ARunnableS161S0200000_28(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
