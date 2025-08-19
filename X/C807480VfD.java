package X;

import android.content.Context;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.popview.pizza.PopViewClickType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VfD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807480VfD {
    public final Context LIZ;
    public final String LIZIZ;
    public final C807390Vf4 LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public boolean LJFF;
    public boolean LJI;

    public final void LIZ(C807390Vf4 c807390Vf4, PopViewClickType popViewClickType, String str) {
        if (this.LJI) {
            return;
        }
        this.LJI = true;
        if (popViewClickType != null) {
            C856560XcB.LIZIZ.LIZIZ(this.LIZIZ, popViewClickType);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        eventMapBuilderNewBuilder.appendParam("task_id", c807390Vf4.LJ());
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("bind_type", c807390Vf4.LIZ());
        eventMapBuilderNewBuilder.appendParam("panel_type", "bottom_window");
        eventMapBuilderNewBuilder.appendParam("is_pre_red_dot", this.LJ ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("click_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("creds_bind_guide_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.account.credential.pop.AccountCredentialPopTask", "com.ss.android.ugc.aweme.account.credential.pop.AccountCredentialPopTask$ShowDialogAction", "mobClickOnlyOnce", "(Lcom/ss/android/ugc/aweme/account/model/AccountCredentialGuideRuleModel$PopTask;Lcom/ss/android/ugc/aweme/popview/pizza/PopViewClickType;Ljava/lang/String;)V", "0");
    }

    public C807480VfD(Context context, String pizzaPopTaskId, C807390Vf4 popTask, String pageScene, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pizzaPopTaskId, "pizzaPopTaskId");
        Intrinsics.checkNotNullParameter(popTask, "popTask");
        Intrinsics.checkNotNullParameter(pageScene, "pageScene");
        this.LIZ = context;
        this.LIZIZ = pizzaPopTaskId;
        this.LIZJ = popTask;
        this.LIZLLL = pageScene;
        this.LJ = z;
    }
}
