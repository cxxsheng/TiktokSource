package Y;

import X.AbstractC19287710Rc;
import X.C0VO9;
import X.C10AP;
import X.C11F2;
import X.C11F5;
import X.C192368107n;
import X.C19295510Uc;
import X.C19340810ep;
import X.C414900G8n;
import X.InterfaceC19395910ni;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ProfileUrgeLiveExperiment;
import com.ss.android.ugc.aweme.favorites.ui.JediPoiCollectListFragment;
import com.ss.android.ugc.aweme.favorites.ui.NovelCollectListFragment;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.data.header.ActionHandler;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.section.appointment.PadChannelAppointmentSection;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.multi_row.PadChannelMultiRowGridSection;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.normal.PadChannelNormalSection;
import com.ss.android.ugc.aweme.profile.api.EnterpriseVerifyInfoApi;
import com.ss.android.ugc.aweme.profile.fansshake.CommitUrgeResponse;
import com.ss.android.ugc.aweme.profile.fansshake.UpdateUrgeResponse;
import com.ss.android.ugc.aweme.profile.model.CommitRemarkNameResponse;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditEnterpriseVerifyInfoActivity;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes33.dex */
public class AContinuationS683S0100000_38 implements Continuation {
    public final int $t;
    public Object l0;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            case 4:
                return then$4(this, task);
            case 5:
                return then$5(this, task);
            case 6:
                return then$6(this, task);
            case 7:
                return then$7(this, task);
            case 8:
                return then$8(this, task);
            case 9:
                return then$9(this, task);
            case 10:
                return then$10(this, task);
            case 11:
                return then$11(this, task);
            case 12:
                return then$12(this, task);
            case 13:
                return then$13(this, task);
            case 14:
                return then$14(this, task);
            default:
                return null;
        }
    }

    public AContinuationS683S0100000_38(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object then$1(AContinuationS683S0100000_38 aContinuationS683S0100000_38, Task task) {
        final ActionHandler actionHandler = (ActionHandler) aContinuationS683S0100000_38.l0;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.108H
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                actionHandler.LIZIZ();
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object then$13(AContinuationS683S0100000_38 aContinuationS683S0100000_38, Task task) {
        Function0<Unit> function0 = ((C10AP) aContinuationS683S0100000_38.l0).LIZ;
        if (function0 != null) {
            function0.invoke();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object then$14(AContinuationS683S0100000_38 aContinuationS683S0100000_38, Task task) {
        Function0<Unit> function0 = ((C10AP) aContinuationS683S0100000_38.l0).LIZ;
        if (function0 != null) {
            function0.invoke();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object then$2(AContinuationS683S0100000_38 aContinuationS683S0100000_38, Task task) {
        final PadChannelAppointmentSection padChannelAppointmentSection = (PadChannelAppointmentSection) aContinuationS683S0100000_38.l0;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.108w
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                padChannelAppointmentSection.LJIILJJIL();
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object then$3(AContinuationS683S0100000_38 aContinuationS683S0100000_38, Task task) {
        final PadChannelMultiRowGridSection padChannelMultiRowGridSection = (PadChannelMultiRowGridSection) aContinuationS683S0100000_38.l0;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.10AA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                padChannelMultiRowGridSection.LJIILJJIL();
            }
        });
        return Unit.INSTANCE;
    }

    public static final Object then$4(AContinuationS683S0100000_38 aContinuationS683S0100000_38, Task task) {
        final PadChannelNormalSection padChannelNormalSection = (PadChannelNormalSection) aContinuationS683S0100000_38.l0;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.10AN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                padChannelNormalSection.LJIILJJIL();
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object then$0(AContinuationS683S0100000_38 aContinuationS683S0100000_38, Task task) {
        T t2 = ((Ref.ObjectRef) aContinuationS683S0100000_38.l0).element;
        if ((t2 instanceof AbstractC19287710Rc) && !(t2 instanceof NovelCollectListFragment)) {
            if (((AbstractC19287710Rc) t2).LJJJZ()) {
                ((AbstractC19287710Rc) ((Ref.ObjectRef) aContinuationS683S0100000_38.l0).element).LJIILLIIL();
            }
        } else if (t2 instanceof JediPoiCollectListFragment) {
            ((Fragment) t2).setUserVisibleHint(true);
        }
        return Unit.INSTANCE;
    }

    public static final Object then$10(AContinuationS683S0100000_38 aContinuationS683S0100000_38, Task task) {
        if (C19295510Uc.LIZIZ((MyPandaFragment) aContinuationS683S0100000_38.l0)) {
            String str = ((MyPandaFragment) aContinuationS683S0100000_38.l0).q;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preCreateSettingFragment() 预加载侧边栏设置页面, thread: ");
            sb.append(ThreadMethodProxy.currentThread());
            StringBuilderCache.release(sb);
            PandaLog.LIZ(str);
            HomepageCommonService.LJII().LJJJJI(((MyPandaFragment) aContinuationS683S0100000_38.l0).getActivity());
        }
        return Unit.INSTANCE;
    }

    public static final Object then$5(AContinuationS683S0100000_38 aContinuationS683S0100000_38, Task task) {
        Function1 function1 = (Function1) aContinuationS683S0100000_38.l0;
        if (!task.isFaulted() && !task.isCancelled()) {
            CommitUrgeResponse commitUrgeResponse = (CommitUrgeResponse) task.getResult();
            if (commitUrgeResponse.status_code == 0) {
                function1.invoke(commitUrgeResponse.fansShakeData);
                return null;
            }
            function1.invoke(null);
            return null;
        }
        function1.invoke(null);
        return null;
    }

    public static final Object then$9(AContinuationS683S0100000_38 aContinuationS683S0100000_38, Task task) {
        C414900G8n c414900G8n = (C414900G8n) aContinuationS683S0100000_38.l0;
        c414900G8n.getClass();
        if (!C0VO9.LJ(task)) {
            C11F2 c11f2 = c414900G8n.LIZ;
            if (c11f2 != null) {
                task.getError();
                c11f2.LIZIZ();
            }
        } else {
            C11F5 c11f5 = (C11F5) task.getResult();
            C11F2 c11f22 = c414900G8n.LIZ;
            if (c11f22 != null) {
                if (c11f5 == null || c11f5.LIZ() == 0) {
                    c11f5 = null;
                }
                c11f22.LIZJ(c11f5);
                return null;
            }
        }
        return null;
    }

    public static final Object then$11(AContinuationS683S0100000_38 aContinuationS683S0100000_38, Task task) {
        String statusMsg;
        String statusMsg2;
        if (task != null && !task.isCancelled() && !task.isFaulted() && task.getResult() != null) {
            EnterpriseVerifyInfoApi.UpdateEnterpriseInfoResponse updateEnterpriseInfoResponse = (EnterpriseVerifyInfoApi.UpdateEnterpriseInfoResponse) task.getResult();
            if (updateEnterpriseInfoResponse != null && updateEnterpriseInfoResponse.getStatusCode() == 0) {
                String string = ((ProfileEditEnterpriseVerifyInfoActivity) aContinuationS683S0100000_38.l0).getString(R.string.__res_0x7f112c08);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                EventBusWrapper.post(new C192368107n(string));
            } else {
                EnterpriseVerifyInfoApi.UpdateEnterpriseInfoResponse updateEnterpriseInfoResponse2 = (EnterpriseVerifyInfoApi.UpdateEnterpriseInfoResponse) task.getResult();
                if (updateEnterpriseInfoResponse2 != null) {
                    statusMsg = updateEnterpriseInfoResponse2.getStatusMsg();
                } else {
                    statusMsg = null;
                }
                if (!TextUtils.isEmpty(statusMsg)) {
                    EnterpriseVerifyInfoApi.UpdateEnterpriseInfoResponse updateEnterpriseInfoResponse3 = (EnterpriseVerifyInfoApi.UpdateEnterpriseInfoResponse) task.getResult();
                    if (updateEnterpriseInfoResponse3 != null) {
                        statusMsg2 = updateEnterpriseInfoResponse3.getStatusMsg();
                    } else {
                        statusMsg2 = null;
                    }
                    Intrinsics.checkNotNull(statusMsg2);
                    EventBusWrapper.post(new C192368107n(statusMsg2));
                }
            }
            ((ProfileEditEnterpriseVerifyInfoActivity) aContinuationS683S0100000_38.l0).finish();
        }
        return null;
    }

    public static final Object then$6(AContinuationS683S0100000_38 aContinuationS683S0100000_38, Task task) {
        InterfaceC19395910ni interfaceC19395910ni = (InterfaceC19395910ni) aContinuationS683S0100000_38.l0;
        if (interfaceC19395910ni != null) {
            if (!task.isFaulted() && !task.isCancelled()) {
                CommitUrgeResponse commitUrgeResponse = (CommitUrgeResponse) task.getResult();
                int i = commitUrgeResponse.status_code;
                if (i == 0) {
                    if (ProfileUrgeLiveExperiment.LIZ()) {
                        interfaceC19395910ni.onSuccess(commitUrgeResponse.fansShakeData);
                        return null;
                    }
                    interfaceC19395910ni.onSuccess(commitUrgeResponse.can_send_gift);
                    return null;
                }
                interfaceC19395910ni.onFail(commitUrgeResponse.status_msg, i);
                return null;
            }
            if (!(task.getError() instanceof ApiServerException)) {
                return null;
            }
            interfaceC19395910ni.onFail(((ApiServerException) task.getError()).getErrorMsg(), ((ApiException) task.getError()).getErrorCode());
            return null;
        }
        return null;
    }

    public static final Object then$7(AContinuationS683S0100000_38 aContinuationS683S0100000_38, Task task) {
        InterfaceC19395910ni interfaceC19395910ni = (InterfaceC19395910ni) aContinuationS683S0100000_38.l0;
        if (!task.isFaulted() && !task.isCancelled()) {
            CommitUrgeResponse commitUrgeResponse = (CommitUrgeResponse) task.getResult();
            int i = commitUrgeResponse.status_code;
            if (i == 0) {
                if (interfaceC19395910ni != null) {
                    interfaceC19395910ni.onSuccess(commitUrgeResponse.can_send_gift);
                    return null;
                }
                return null;
            }
            if (interfaceC19395910ni == null) {
                return null;
            }
            interfaceC19395910ni.onFail(commitUrgeResponse.status_msg, i);
            return null;
        }
        if (!(task.getError() instanceof ApiServerException) || interfaceC19395910ni == null) {
            return null;
        }
        interfaceC19395910ni.onFail(((ApiServerException) task.getError()).getErrorMsg(), ((ApiException) task.getError()).getErrorCode());
        return null;
    }

    public static final Object then$8(AContinuationS683S0100000_38 aContinuationS683S0100000_38, Task task) {
        InterfaceC19395910ni interfaceC19395910ni = (InterfaceC19395910ni) aContinuationS683S0100000_38.l0;
        if (!task.isFaulted() && !task.isCancelled()) {
            UpdateUrgeResponse updateUrgeResponse = (UpdateUrgeResponse) task.getResult();
            int i = updateUrgeResponse.status_code;
            if (i == 0) {
                interfaceC19395910ni.onSuccess(updateUrgeResponse.LJJLIIIJLJLI());
                return null;
            }
            interfaceC19395910ni.onFail(updateUrgeResponse.status_msg, i);
            return null;
        }
        if (!(task.getError() instanceof ApiServerException)) {
            return null;
        }
        interfaceC19395910ni.onFail(((ApiServerException) task.getError()).getErrorMsg(), ((ApiException) task.getError()).getErrorCode());
        return null;
    }

    public static final Object then$12(AContinuationS683S0100000_38 aContinuationS683S0100000_38, Task task) {
        C19340810ep c19340810ep = (C19340810ep) aContinuationS683S0100000_38.l0;
        c19340810ep.getClass();
        if (!task.isFaulted() && !task.isCancelled()) {
            CommitRemarkNameResponse commitRemarkNameResponse = (CommitRemarkNameResponse) task.getResult();
            if (commitRemarkNameResponse.LIZ()) {
                String str = commitRemarkNameResponse.remarkName;
                c19340810ep.o = str;
                if (!TextUtils.isEmpty(str)) {
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam("action_type", "show");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_name_notice", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.MultilineInputFragment", "com.ss.android.ugc.aweme.profile.ui.MultilineInputFragment", "lambda$onViewCreated$1", "(Lbolts/Task;)Ljava/lang/Object;", "0");
                    c19340810ep.f.animate().alpha(0.0f).setDuration(150L);
                    c19340810ep.g.animate().alpha(1.0f).setDuration(50L).setStartDelay(150L);
                    c19340810ep.j.setClickable(true);
                    if (c19340810ep.o.length() > 13) {
                        c19340810ep.h.setText(String.format(c19340810ep.getString(R.string.__res_0x7f117af3), c19340810ep.o.substring(0, 13), "...\""));
                        return null;
                    }
                    c19340810ep.h.setText(String.format(c19340810ep.getString(R.string.__res_0x7f117af3), c19340810ep.o, "\""));
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
