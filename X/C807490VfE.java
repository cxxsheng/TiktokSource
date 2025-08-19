package X;

import Y.ACListenerS18S0200000_4;
import Y.ACListenerS32S0200000_19;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelSingleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.credential.AccountCredentialPopManager;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0VfE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807490VfE extends AbstractC19824012aZ<DialogFragment> {
    public final String e = "personal_homepage";

    public final C807390Vf4 LJFF() {
        String uid;
        List<C807390Vf4> listLIZJ;
        C0VWM c0vwmShouldShow;
        Boolean boolValueOf;
        boolean z;
        String scene = this.e;
        Intrinsics.checkNotNullParameter(scene, "scene");
        ConcurrentHashMap<String, C807370Vf2> concurrentHashMap = AccountCredentialPopManager.LIZ;
        User curUser = AccountProxyService.userService().getCurUser();
        Object obj = null;
        if (curUser != null) {
            uid = curUser.getUid();
        } else {
            uid = null;
        }
        C807370Vf2 c807370Vf2 = concurrentHashMap.get(uid);
        if (c807370Vf2 == null || (listLIZJ = c807370Vf2.LIZJ()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listLIZJ) {
            List<C807500VfF> listLIZLLL = ((C807390Vf4) obj2).LIZLLL();
            if (listLIZLLL != null) {
                if ((listLIZLLL instanceof Collection) && listLIZLLL.isEmpty()) {
                    z = false;
                    boolValueOf = Boolean.valueOf(z);
                } else {
                    Iterator<T> it = listLIZLLL.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((C807500VfF) it.next()).LIZJ(), scene)) {
                            z = true;
                            break;
                        }
                    }
                    z = false;
                    boolValueOf = Boolean.valueOf(z);
                }
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZIZ(boolValueOf)) {
                arrayList.add(obj2);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            String strLJ = ((C807390Vf4) next).LJ();
            if (strLJ == null) {
                strLJ = "";
            }
            C0VWT c0vwtLIZ = C807340Vez.LIZ(strLJ, "pop_type");
            if (c0vwtLIZ != null && (c0vwmShouldShow = c0vwtLIZ.shouldShow()) != null && c0vwmShouldShow.LIZ) {
                obj = next;
                break;
            }
        }
        return (C807390Vf4) obj;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LJFF() != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AccountCredentialPopManager.LIZLLL("pop_trigger", new InterfaceC370550EXy() { // from class: X.0VfI
            @Override // X.InterfaceC370550EXy
            public final void onLoadFail() {
                C549160LYx.LIZ(this.LIZ, false);
            }

            @Override // X.InterfaceC370550EXy
            public final void onLoadSuccess() {
                boolean z;
                C807490VfE c807490VfE = this.LIZ;
                if (c807490VfE.LJFF() != null) {
                    z = true;
                } else {
                    z = false;
                }
                C549160LYx.LIZ(c807490VfE, z);
            }
        });
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Intrinsics.areEqual(this.e, "personal_homepage")) {
            return C19512111Fk.LIZIZ.isProfileTabShowing();
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        boolean z;
        Object next;
        DuxInfoPanelDoubleBtnActionView.Style style;
        String strLIZJ;
        String strLIZJ2;
        DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView;
        DuxInfoPanelSingleBtnActionView.Style style2;
        String strLIZJ3;
        Intrinsics.checkNotNullParameter(context, "context");
        C807390Vf4 c807390Vf4LJFF = LJFF();
        String strLIZJ4 = null;
        if (c807390Vf4LJFF == null) {
            IllegalStateException illegalStateException = new IllegalStateException("无有效弹窗");
            Lazy lazy = AccountLog.LIZ;
            String stackTraceString = Log.getStackTraceString(illegalStateException);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            AccountLog.LIZ(6, "AwemeAccount", stackTraceString);
        } else {
            if (Intrinsics.areEqual(this.e, "personal_homepage") && (AccountCredentialPopManager.LIZJ || AccountCredentialPopManager.LIZLLL)) {
                z = true;
            } else {
                z = false;
            }
            Context context2 = context.LIZ;
            String str = getStateWrapper().LIZIZ;
            if (str == null) {
                str = "";
            }
            final C807480VfD c807480VfD = new C807480VfD(context2, str, c807390Vf4LJFF, this.e, z);
            List<C807500VfF> listLIZLLL = c807480VfD.LIZJ.LIZLLL();
            if (listLIZLLL != null) {
                Iterator<T> it = listLIZLLL.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C807500VfF) next).LIZJ(), c807480VfD.LIZLLL)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C807500VfF c807500VfF = (C807500VfF) next;
                if (c807500VfF != null) {
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                    DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(c807480VfD.LIZ, 0);
                    ALambdaS492S0200000_19 aLambdaS492S0200000_19 = new ALambdaS492S0200000_19(c807480VfD, (C807480VfD) objectRef, (Ref.ObjectRef<DuxBasicPanel>) 68);
                    C807510VfG c807510VfGLIZ = c807500VfF.LIZ();
                    if (c807510VfGLIZ != null) {
                        strLIZJ4 = c807510VfGLIZ.LIZJ();
                    }
                    if (TextUtils.isEmpty(strLIZJ4)) {
                        C807510VfG c807510VfGLIZLLL = c807500VfF.LIZLLL();
                        if (c807510VfGLIZLLL != null && Intrinsics.areEqual(c807510VfGLIZLLL.LIZ(), Boolean.TRUE)) {
                            style2 = DuxInfoPanelSingleBtnActionView.Style.PRIMARY;
                        } else {
                            style2 = DuxInfoPanelSingleBtnActionView.Style.SECONDARY;
                        }
                        DuxInfoPanelSingleBtnActionView duxInfoPanelSingleBtnActionView = new DuxInfoPanelSingleBtnActionView(c807480VfD.LIZ, style2);
                        C807510VfG c807510VfGLIZLLL2 = c807500VfF.LIZLLL();
                        if (c807510VfGLIZLLL2 == null || (strLIZJ3 = c807510VfGLIZLLL2.LIZJ()) == null) {
                            strLIZJ3 = "";
                        }
                        duxInfoPanelSingleBtnActionView.setBtnText(strLIZJ3);
                        duxInfoPanelSingleBtnActionView.setBtnOnClickListener(new ACListenerS18S0200000_4(c807500VfF, aLambdaS492S0200000_19, 88));
                        duxInfoPanelDoubleBtnActionView = duxInfoPanelSingleBtnActionView;
                    } else {
                        C807510VfG c807510VfGLIZLLL3 = c807500VfF.LIZLLL();
                        if (c807510VfGLIZLLL3 != null && Intrinsics.areEqual(c807510VfGLIZLLL3.LIZ(), Boolean.TRUE)) {
                            style = DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY;
                        } else {
                            style = DuxInfoPanelDoubleBtnActionView.Style.ONLY_SECONDARY;
                        }
                        DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView2 = new DuxInfoPanelDoubleBtnActionView(c807480VfD.LIZ, style, false, 12);
                        C807510VfG c807510VfGLIZ2 = c807500VfF.LIZ();
                        if (c807510VfGLIZ2 == null || (strLIZJ = c807510VfGLIZ2.LIZJ()) == null) {
                            strLIZJ = "";
                        }
                        duxInfoPanelDoubleBtnActionView2.configLeftBtn(strLIZJ, new ACListenerS18S0200000_4(c807500VfF, aLambdaS492S0200000_19, 89));
                        C807510VfG c807510VfGLIZLLL4 = c807500VfF.LIZLLL();
                        if (c807510VfGLIZLLL4 == null || (strLIZJ2 = c807510VfGLIZLLL4.LIZJ()) == null) {
                            strLIZJ2 = "";
                        }
                        duxInfoPanelDoubleBtnActionView2.configRightBtn(strLIZJ2, new ACListenerS18S0200000_4(c807500VfF, aLambdaS492S0200000_19, 90));
                        duxInfoPanelDoubleBtnActionView = duxInfoPanelDoubleBtnActionView2;
                    }
                    duxInfoPanelView.setBottomActionView(duxInfoPanelDoubleBtnActionView, true);
                    String strLJFF = c807500VfF.LJFF();
                    if (strLJFF == null) {
                        strLJFF = "";
                    }
                    duxInfoPanelView.setTitle(strLJFF);
                    String strLIZIZ = c807500VfF.LIZIZ();
                    if (strLIZIZ == null) {
                        strLIZIZ = "";
                    }
                    duxInfoPanelView.setDesc(strLIZIZ);
                    builder.content(duxInfoPanelView);
                    builder.LJIILL = true;
                    builder.allowHeaderFloating(true);
                    builder.autoSwitchDayNight(false);
                    builder.header(new BasicPanelDefaultHeader(c807480VfD.LIZ, new ACListenerS32S0200000_19(c807480VfD, objectRef, 18), null, false, false, 20, null));
                    builder.adaptNavBarColor(true, null);
                    builder.LIZ(new C1EDE() { // from class: X.0VfH
                        @Override // X.C1EDE
                        public final void LIZJ(View bottomSheet, float f) {
                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                        }

                        @Override // X.C1EDE
                        public final void LIZLLL(View bottomSheet, int i) {
                            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            if (i == 5) {
                                C807480VfD c807480VfD2 = c807480VfD;
                                c807480VfD2.LIZ(c807480VfD2.LIZJ, null, "close");
                                C807480VfD c807480VfD3 = c807480VfD;
                                PopViewCloseType popViewCloseType = PopViewCloseType.PULL_DOWN;
                                if (!c807480VfD3.LJFF) {
                                    c807480VfD3.LJFF = true;
                                    C856560XcB.LIZIZ.LIZ(c807480VfD3.LIZIZ, popViewCloseType);
                                }
                            }
                        }
                    });
                    builder.LJJIIZ = new ACListenerS32S0200000_19(c807480VfD, objectRef, 19);
                    builder.LJIIJ = new ALambdaS850S0100000_19(c807480VfD, 378);
                    builder.LJIIZILJ = new DialogInterface.OnShowListener() { // from class: X.0Vf7
                        @Override // android.content.DialogInterface.OnShowListener
                        public final void onShow(DialogInterface dialogInterface) {
                            String strLJ = c807480VfD.LIZJ.LJ();
                            if (strLJ == null) {
                                strLJ = "";
                            }
                            C0VWT c0vwtLIZ = C807340Vez.LIZ(strLJ, "pop_type");
                            if (c0vwtLIZ != null) {
                                c0vwtLIZ.onShow();
                            }
                            AccountCredentialPopManager.LJ();
                        }
                    };
                    ?? Build = builder.build();
                    objectRef.element = Build;
                    Context context3 = c807480VfD.LIZ;
                    Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                    Build.show(((FragmentActivity) context3).getSupportFragmentManager(), "");
                    C807390Vf4 c807390Vf4 = c807480VfD.LIZJ;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
                    eventMapBuilderNewBuilder.appendParam("task_id", c807390Vf4.LJ());
                    eventMapBuilderNewBuilder.appendParam("enter_from", c807480VfD.LIZLLL);
                    eventMapBuilderNewBuilder.appendParam("bind_type", c807390Vf4.LIZ());
                    eventMapBuilderNewBuilder.appendParam("panel_type", "bottom_window");
                    eventMapBuilderNewBuilder.appendParam("is_pre_red_dot", c807480VfD.LJ ? 1 : 0);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("creds_bind_guide_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.account.credential.pop.AccountCredentialPopTask", "com.ss.android.ugc.aweme.account.credential.pop.AccountCredentialPopTask$ShowDialogAction", "mobShow", "(Lcom/ss/android/ugc/aweme/account/model/AccountCredentialGuideRuleModel$PopTask;)V", "0");
                    return objectRef.element;
                }
            }
        }
        return null;
    }
}
