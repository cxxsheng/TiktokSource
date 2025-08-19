package com.bytedance.android.live.profit.privilege.service;

import X.C07VH;
import X.C1641000shD;
import X.C20878916gK;
import X.C21206317s2;
import X.C2481609hD;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641580si9;
import X.InterfaceC1642330sjM;
import Y.AConsumerS119S0100000_32;
import Y.AObjectS169S0100000_32;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.message.model.ITaskRewardToastMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PrivilegeFuncService implements C07VH {
    public static final long f;
    public final InterfaceC1642330sjM a;
    public final InterfaceC1641580si9 b;
    public final CompositeDisposable c;
    public final NextLiveData<ITaskRewardToastMessage> d;
    public final AObjectS169S0100000_32 e;

    static {
        long j;
        if (C1641000shD.LIZ()) {
            j = 1;
        } else {
            j = -1;
        }
        f = j;
    }

    @Override // X.C07VH
    public final void onStop() {
        this.c.dispose();
        this.d.removeObserver(this.e);
    }

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC1641580si9 interfaceC1641580si9 = this.b;
        C2481609hD.LIZIZ.getClass();
        RxUtilKt.LIZIZ(interfaceC1641580si9.i91(C2481609hD.LJJIIJ, false, null).subscribe(new AConsumerS119S0100000_32((Function1) new AnonymousClass1(this), 50)), this.c);
        if (this.a.getContext() instanceof LifecycleOwner) {
            NextLiveData<ITaskRewardToastMessage> nextLiveData = this.d;
            Object context = this.a.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            nextLiveData.observe((LifecycleOwner) context, this.e);
        }
    }

    /* renamed from: com.bytedance.android.live.profit.privilege.service.PrivilegeFuncService$onStart$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, PrivilegeFuncService.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            PrivilegeFuncService privilegeFuncService = (PrivilegeFuncService) this.receiver;
            privilegeFuncService.getClass();
            try {
                if (p0 instanceof ITaskRewardToastMessage) {
                    privilegeFuncService.d.setValue(p0);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.pro9.privilege.se.PrivilegeFuncService", "ome", "java/lang/Throwable", ProfileManager.VERSION);
                C20878916gK.LIZJ("PrivilegeDataService", th);
            }
        }
    }

    public PrivilegeFuncService(C21206317s2 repository, InterfaceC1642330sjM roomDataService, InterfaceC1641580si9 roomMessageService) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(roomMessageService, "roomMessageService");
        this.a = roomDataService;
        this.b = roomMessageService;
        this.c = new CompositeDisposable();
        this.d = new NextLiveData<>();
        this.e = new AObjectS169S0100000_32(this, 1);
    }
}
