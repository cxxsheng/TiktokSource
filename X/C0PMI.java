package X;

import Y.AConsumerS102S0100000_15;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.broadcast.preview.ui.chooseuser.ChooseLimitUserRootFragment;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;
import com.bytedance.android.live.browser.jsbridge.base.LiveOpenRoomMemberLimitExemptionDialogResultModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.JsonObject;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0PMI, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PMI extends C0Q0I<JsonObject, LiveOpenRoomMemberLimitExemptionDialogResultModel> {
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        CompositeDisposable compositeDisposable = this.a;
        if (compositeDisposable != null) {
            compositeDisposable.clear();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext context) {
        InterfaceC1616790s4A<Unit> interfaceC1616790s4AMl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        User user;
        InterfaceC1162204Zt<List<User>> interfaceC1162204ZtOl1;
        List<User> value;
        StartLiveVisibilityContext startLiveVisibilityContext;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(StartLiveVisibilityContext.class);
        boolean z = c1627510sLSLJFF instanceof StartLiveVisibilityContext;
        IUser currentUser = null;
        T t2 = c1627510sLSLJFF;
        if (!z) {
            t2 = 0;
        }
        objectRef.element = t2;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
            currentUser = interfaceC1485280oe3User.getCurrentUser();
        }
        StartLiveVisibilityContext startLiveVisibilityContext2 = (StartLiveVisibilityContext) objectRef.element;
        boolean z2 = true;
        if (startLiveVisibilityContext2 != null && (interfaceC1162204ZtOl1 = startLiveVisibilityContext2.ol1()) != null && (value = interfaceC1162204ZtOl1.getValue()) != null && value.size() == 0 && (startLiveVisibilityContext = (StartLiveVisibilityContext) objectRef.element) != null) {
            startLiveVisibilityContext.Bl1();
        }
        C1441190nUw c1441190nUw = ChooseLimitUserRootFragment.Companion;
        StartLiveVisibilityContext startLiveVisibilityContext3 = (StartLiveVisibilityContext) objectRef.element;
        if (!(currentUser instanceof User) || (user = (User) currentUser) == null || user.getSecret() != 1) {
            z2 = false;
        }
        PreviewDataContext.c.getClass();
        StartLiveViewModel startLiveViewModel = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
        c1441190nUw.getClass();
        ChooseLimitUserRootFragment chooseLimitUserRootFragmentLIZ = C1441190nUw.LIZ(startLiveVisibilityContext3, 999, z2, startLiveViewModel);
        Context context2 = context.getContext();
        if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            chooseLimitUserRootFragmentLIZ.show(supportFragmentManager, "PreviewRoomMemberLimitExemptionMethod");
        }
        StartLiveVisibilityContext startLiveVisibilityContext4 = (StartLiveVisibilityContext) objectRef.element;
        if (startLiveVisibilityContext4 != null && (interfaceC1616790s4AMl1 = startLiveVisibilityContext4.ml1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AMl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(this, (C0PMI) objectRef, (Ref.ObjectRef<StartLiveVisibilityContext>) 11), 18))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.a);
        }
    }
}
