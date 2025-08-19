package com.bytedance.android.ecom.arch.slice.action;

import X.C0CPQ;
import X.C0CRW;
import android.app.Activity;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ActionContext {
    public static final Companion Companion = new Companion();
    public final HashMap<String, Function0<IActionHandler<SlcCommonAction>>> LIZ = new HashMap<>();
    public final List<C0CRW> LIZIZ = new ArrayList();
    public final List<C0CPQ> LIZJ = new ArrayList();
    public Function3<? super ActionUIContext, ? super Map<String, ? extends Object>, ? super Integer, ? extends Map<String, ? extends Object>> LIZLLL;
    public final Activity LJ;
    public final FragmentManager LJFF;
    public final ISlcActionAbilityProvider LJI;

    public final Activity getActivity() {
        return this.LJ;
    }

    public final FragmentManager getFragmentManager() {
        return this.LJFF;
    }

    public final void setActionTemplateRunner(Function3<? super ActionUIContext, ? super Map<String, ? extends Object>, ? super Integer, ? extends Map<String, ? extends Object>> function3) {
        this.LIZLLL = function3;
    }

    public static final class Companion {
        public final void setActionContext(View view, ActionContext actionContext) {
            view.setTag(R.id.gq_, actionContext);
        }

        public final void setActionContext(Fragment fragment, ActionContext actionContext) {
            if (SlcDebug.isDebug() && fragment.getView() == null) {
                throw new IllegalStateException("fragment view is not created");
            }
            View view = fragment.getView();
            if (view != null) {
                ActionContext.Companion.setActionContext(view, actionContext);
            }
        }

        public final ActionContext getActionContext(Activity activity, View view) {
            Object tag;
            Window window;
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
            if (activity != null && (window = activity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                tag = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getTag(R.id.gq_);
            } else {
                tag = null;
            }
            if (!(tag instanceof ActionContext)) {
                tag = null;
            }
            ActionContext actionContext = (ActionContext) tag;
            if (actionContext != null) {
                return actionContext;
            }
            while (view != null) {
                Object tag2 = view.getTag(R.id.gq_);
                if (!(tag2 instanceof ActionContext)) {
                    tag2 = null;
                }
                actionContext = (ActionContext) tag2;
                Object parent = view.getParent();
                if (!(parent instanceof View)) {
                    parent = null;
                }
                view = (View) parent;
                if (actionContext != null) {
                    break;
                }
            }
            return actionContext;
        }

        public final void setActionContext(Activity activity, ActionContext actionContext) {
            Window window = activity.getWindow();
            Intrinsics.checkExpressionValueIsNotNull(window, "activity.window");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setTag(R.id.gq_, actionContext);
        }
    }

    public final void registerCustomActionHandler(String str, Function0<? extends IActionHandler<SlcCommonAction>> function0) {
        this.LIZ.put(str, function0);
    }

    public ActionContext(Activity activity, FragmentManager fragmentManager, ISlcActionAbilityProvider iSlcActionAbilityProvider) {
        this.LJ = activity;
        this.LJFF = fragmentManager;
        this.LJI = iSlcActionAbilityProvider;
    }

    public final void handleAction(IAction iAction, ActionUIContext actionUIContext, Map<String, ? extends Object> map) {
        if (iAction instanceof SlcCommonAction) {
            SlcCommonAction slcCommonAction = (SlcCommonAction) iAction;
            if (slcCommonAction.getHasDynamicProp()) {
                SlcCommonAction.Companion companion = SlcCommonAction.Companion;
                Map<String, ? extends Object> data = slcCommonAction.getData();
                Function3<? super ActionUIContext, ? super Map<String, ? extends Object>, ? super Integer, ? extends Map<String, ? extends Object>> function3 = this.LIZLLL;
                if (function3 == null) {
                    SlcDebug.assertNotPossible(null, (ActionContext$evalActionTemplate$1) new Function0<String>() { // from class: com.bytedance.android.ecom.arch.slice.action.ActionContext$evalActionTemplate$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ String invoke() {
                            return "没有调用ActionContext.setActionTemplateRunner";
                        }
                    });
                } else {
                    data = function3.invoke(actionUIContext, data, 2);
                }
                SlcCommonAction slcCommonActionFromMap = companion.fromMap(data);
                if (slcCommonActionFromMap != null) {
                    iAction = slcCommonActionFromMap;
                }
            }
        }
        if (iAction.getDisable()) {
            return;
        }
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            if (((C0CRW) it.next()).onIntercept()) {
                return;
            }
        }
        if (((ArrayList) this.LIZJ).isEmpty()) {
            LIZ(iAction, actionUIContext, map);
            return;
        }
        Iterator it2 = ((ArrayList) this.LIZJ).iterator();
        if (it2.hasNext()) {
            C0CPQ c0cpq = (C0CPQ) it2.next();
            new ActionContext$doProcessAsyncInterceptor$1(this, it2, iAction, actionUIContext);
            c0cpq.LIZ();
            return;
        }
        LIZ(iAction, actionUIContext, null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.ecom.arch.slice.action.IAction r12, com.bytedance.android.ecom.arch.slice.action.ActionUIContext r13, java.util.Map<java.lang.String, ? extends java.lang.Object> r14) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.action.ActionContext.LIZ(com.bytedance.android.ecom.arch.slice.action.IAction, com.bytedance.android.ecom.arch.slice.action.ActionUIContext, java.util.Map):void");
    }
}
