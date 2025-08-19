package X;

import Y.ACListenerS1S0201000_2;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.EasyReflectKt;
import com.bytedance.commerce.base.view.ILayoutParamsEnv;
import com.bytedance.commerce.base.view.MarginLayoutParamsEnv;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.following.experiment.SpecialFollowLiveDotExperiment;
import com.ss.android.ugc.aweme.following.ui.adapter.FollowingListUtils$LiveAnimatorManager;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.profile.model.User;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10z1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public class C19466010z1 extends C19465910z0 {
    public final /* synthetic */ C19457610xf A;
    public final View z;

    @Override // X.C19465910z0, X.AbstractC19466110z2
    public String j2() {
        return "follow_recent_update";
    }

    @Override // X.C19465910z0, X.AbstractC19466110z2
    public final int k2() {
        return 25;
    }

    @Override // X.C19465910z0, X.AbstractC19466110z2
    public final int l2() {
        return 25;
    }

    public final void F2(User user) {
        if (((Boolean) SpecialFollowLiveDotExperiment.LIZ.getValue()).booleanValue()) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C928750aAQ.LJ(context, user, this.A.y.getPayload().LJ);
        } else {
            Context context2 = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C928750aAQ.LJFF(context2, user, this.A.y.getPayload().LJ, "following", null);
        }
    }

    @Override // X.C19465910z0, X.AbstractC19466110z2
    public final void o2(User user) throws IllegalAccessException, NoSuchMethodException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(user, "user");
        this.f.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        TextView textView = this.f;
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C19466210z3.LIZJ(context, textView, false);
        x2(user, "");
        CharSequence text = this.f.getText();
        if (text != null && text.length() != 0) {
            this.f.setVisibility(0);
        } else {
            this.f.setVisibility(8);
        }
        View secondaryInfoContainer = this.z;
        Intrinsics.checkNotNullExpressionValue(secondaryInfoContainer, "secondaryInfoContainer");
        try {
            Constructor constructor = MarginLayoutParamsEnv.class.getConstructor(ViewGroup.LayoutParams.class);
            Object[] objArr = new Object[1];
            ViewGroup.LayoutParams layoutParams = secondaryInfoContainer.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = EasyReflectKt.__generateDefaultLayoutParams(secondaryInfoContainer);
            }
            objArr[0] = layoutParams;
            Object objNewInstance = constructor.newInstance(objArr);
            Intrinsics.checkExpressionValueIsNotNull(objNewInstance, "constructor.newInstance(…tLayoutParams()\n        )");
            ILayoutParamsEnv iLayoutParamsEnv = (ILayoutParamsEnv) objNewInstance;
            ((MarginLayoutParamsEnv) iLayoutParamsEnv).setMarginTop(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(secondaryInfoContainer, iLayoutParamsEnv.getTarget());
        } catch (NoSuchMethodException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.rec19.unr1.unr2", "hdes1bsta1", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C19465910z0
    public void v2(User item) {
        int size;
        AnimatorSet animatorSet;
        ViewParent parent;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        int i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        int i2;
        Intrinsics.checkNotNullParameter(item, "item");
        super.v2(item);
        AvatarImageWithVerify avatarImageWithVerify = this.h;
        Intrinsics.checkNotNullExpressionValue(avatarImageWithVerify, "<get-avatarIv>(...)");
        ViewParent parent2 = null;
        FrameLayout frameLayout = null;
        C03OY.LIZ(UnitUtils.dp2px(56.0d), avatarImageWithVerify, null);
        FrameLayout frameLayout2 = this.i;
        Intrinsics.checkNotNullExpressionValue(frameLayout2, "<get-avatarArea>(...)");
        C03OY.LIZ(UnitUtils.dp2px(66.0d), frameLayout2, null);
        FrameLayout frameLayout3 = this.j;
        Intrinsics.checkNotNullExpressionValue(frameLayout3, "<get-liveContainer>(...)");
        C03OY.LIZ(UnitUtils.dp2px(64.0d), frameLayout3, null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.j, R.id.avatar_live_tag);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        C03OY.LIZ(UnitUtils.dp2px(40.0d), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, Integer.valueOf(UnitUtils.dp2px(17.0d)));
        this.itemView.requestLayout();
        C140Q c140q = C140Q.b;
        String uid = item.getUid();
        if (uid == null) {
            uid = "";
        }
        Set<C19470910zo<String>> setQuery = c140q.query(uid);
        int i3 = 0;
        if (setQuery != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : setQuery) {
                if (((C19470910zo) obj).LIZJ) {
                    arrayList.add(obj);
                }
            }
            size = arrayList.size();
        } else {
            size = 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS1S0201000_2(size, this, item, 28));
        A2(size, item);
        if (AbstractC19466110z2.h2(item)) {
            this.j.setVisibility(0);
            u2(item);
            boolean zLIZJ = C928750aAQ.LIZJ(item);
            FrameLayout frameLayout4 = this.j;
            if (frameLayout4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout4, R.id.bfb)) != null) {
                if (zLIZJ) {
                    i2 = R.drawable.__res_0x7f084f15;
                } else {
                    i2 = R.drawable.__res_0x7f084ef1;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundResource(i2);
            }
            FrameLayout frameLayout5 = this.j;
            if (frameLayout5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout5, R.id.avatar_live_tag)) != null) {
                if (zLIZJ) {
                    i = R.drawable.__res_0x7f0813f2;
                } else {
                    i = R.drawable.__res_0x7f0813f1;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(i);
            }
            if (!C3192015n.LIZ) {
                FrameLayout liveContainer = this.j;
                Intrinsics.checkNotNullExpressionValue(liveContainer, "liveContainer");
                if (this.f3968m == null) {
                    Context context = this.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C10931049e c10931049e = new C10931049e(context);
                    if (zLIZJ) {
                        c10931049e.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0075FF"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#15B1F4"));
                    } else {
                        c10931049e.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF1764"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ED3495"));
                    }
                    int iDp2px = UnitUtils.dp2px(2.0d);
                    c10931049e.setPadding(iDp2px, iDp2px, iDp2px, iDp2px);
                    c10931049e.setId(R.id.jfg);
                    SceneContextHookUtil.setViewInvokePoint(c10931049e, "com.ss.android.ugc.aweme.following.ui.viewholder.AbsFollowingItemViewHolder.prepareLiveAnimation()");
                    this.f3968m = c10931049e;
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams.width = UnitUtils.dp2px(66.0d);
                    layoutParams.height = UnitUtils.dp2px(66.0d);
                    layoutParams.gravity = 17;
                    liveContainer.addView(this.f3968m, layoutParams);
                }
                ViewGroup[] viewGroupArr = new ViewGroup[3];
                C10931049e c10931049e2 = this.f3968m;
                Intrinsics.checkNotNull(c10931049e2);
                ViewParent parent3 = c10931049e2.getParent();
                if (!(parent3 instanceof ViewGroup)) {
                    parent3 = null;
                }
                viewGroupArr[0] = parent3;
                C10931049e c10931049e3 = this.f3968m;
                Intrinsics.checkNotNull(c10931049e3);
                ViewParent parent4 = c10931049e3.getParent().getParent();
                if (!(parent4 instanceof ViewGroup)) {
                    parent4 = null;
                }
                viewGroupArr[1] = parent4;
                C10931049e c10931049e4 = this.f3968m;
                Intrinsics.checkNotNull(c10931049e4);
                ViewParent parent5 = c10931049e4.getParent().getParent().getParent();
                if (!(parent5 instanceof ViewGroup)) {
                    parent5 = null;
                }
                viewGroupArr[2] = parent5;
                int i4 = 0;
                do {
                    C1041703vY c1041703vY = viewGroupArr[i4];
                    if (c1041703vY != 0) {
                        c1041703vY.setClipChildren(false);
                        c1041703vY.setClipToPadding(false);
                    }
                    i4++;
                } while (i4 < 3);
                FrameLayout frameLayout6 = this.j;
                if (frameLayout6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout6, R.id.bfb)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                Map<FrameLayout, C1832090xfQ> map = FollowingListUtils$LiveAnimatorManager.LIZ;
                FrameLayout frameLayout7 = this.j;
                if (frameLayout7 != null) {
                    parent = frameLayout7.getParent();
                } else {
                    parent = null;
                }
                if (parent instanceof FrameLayout) {
                    frameLayout = (FrameLayout) parent;
                }
                FollowingListUtils$LiveAnimatorManager.LIZ(frameLayout);
                return;
            }
            return;
        }
        FrameLayout liveContainer2 = this.j;
        Intrinsics.checkNotNullExpressionValue(liveContainer2, "liveContainer");
        ViewGroup[] viewGroupArr2 = new ViewGroup[2];
        ViewParent parent6 = liveContainer2.getParent();
        if (!(parent6 instanceof ViewGroup)) {
            parent6 = null;
        }
        viewGroupArr2[0] = parent6;
        ViewParent parent7 = liveContainer2.getParent().getParent();
        if (!(parent7 instanceof ViewGroup)) {
            parent7 = null;
        }
        viewGroupArr2[1] = parent7;
        do {
            C1041703vY c1041703vY2 = viewGroupArr2[i3];
            if (c1041703vY2 != 0) {
                c1041703vY2.setClipChildren(true);
                c1041703vY2.setClipToPadding(true);
            }
            i3++;
        } while (i3 < 2);
        Map<FrameLayout, C1832090xfQ> map2 = FollowingListUtils$LiveAnimatorManager.LIZ;
        FrameLayout frameLayout8 = this.j;
        if (frameLayout8 != null) {
            parent2 = frameLayout8.getParent();
        }
        if ((parent2 instanceof FrameLayout) && parent2 != null) {
            FollowingListUtils$LiveAnimatorManager.LIZ.remove(parent2);
        }
        if (FollowingListUtils$LiveAnimatorManager.LIZ.isEmpty() && (animatorSet = (AnimatorSet) FollowingListUtils$LiveAnimatorManager.LIZIZ.getValue()) != null) {
            animatorSet.cancel();
        }
        this.j.setVisibility(8);
    }

    @Override // X.C19465910z0
    public void A2(int i, User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        C2(i, user);
    }

    @Override // X.C19465910z0, X.AbstractC19466110z2
    public final void p2(View view, final User user) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(user, "user");
        if (AbstractC19466110z2.h2(user)) {
            final ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL.isLiveAvailable()) {
                F2(user);
                return;
            }
            final LiveLogParam liveLogParamLJI = LiveLogParamUtilKt.LJI(user);
            liveLogParamLJI.LIZ = j2();
            liveLogParamLJI.LIZIZ = "following";
            iLiveOuterServiceLLLLLLIL.LLIILZL();
            C2329561G0p.LIZ.LJ(new InterfaceC2270331Dmu() { // from class: X.0a9X
                @Override // X.InterfaceC2270331Dmu
                public final void onSuccess() {
                    this.LIZ.F2(user);
                }

                @Override // X.InterfaceC2270331Dmu
                public final void onFail(int i) {
                    liveLogParamLJI.LIZ(Integer.valueOf(i), "error_code");
                    iLiveOuterServiceLLLLLLIL.LLIIIJ();
                    C921650Zyy.LIZ.LIZIZ("livesdk_plugin_dialog_load_fail", liveLogParamLJI);
                }
            }, null);
            return;
        }
        r2(view, user);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19466010z1(C19457610xf c19457610xf, View view, FragmentActivity lifecycle, String previousPage) {
        super(c19457610xf, view, lifecycle, previousPage);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        this.A = c19457610xf;
        this.itemView.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
        this.z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xle);
    }
}
