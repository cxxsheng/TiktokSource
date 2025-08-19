package X;

import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.broadcast.api.IMiddlewareBroadcastService;
import com.bytedance.android.live.broadcast.api.scope.BroadcastGlobalScope;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.api.LinkCameraApi;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.plugin_api.LivePluginSPIManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CJV, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CJV implements InterfaceC315720CJb<LinkCheckResult>, InterfaceC315710CJa<LinkCheckResult> {
    public final C0CJX LIZ;
    public final InterfaceC315720CJb<LinkCheckResult> LIZIZ;
    public InterfaceC315710CJa<LinkCheckResult> LIZJ;
    public boolean LIZLLL;

    public final void LIZJ() {
        long id;
        if (this.LIZLLL) {
            return;
        }
        this.LIZLLL = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0CJX c0cjx = this.LIZ;
        InteractLinkFullLinkMonitor.LJJLIIIJLLLLLLLZ(c0cjx.LIZJ, c0cjx.LJFF);
        LinkCameraApi linkCameraApi = (LinkCameraApi) LiveClient.get().getService(LinkCameraApi.class);
        IRoom iRoom = this.LIZ.LJ;
        if (iRoom != null) {
            id = iRoom.getId();
        } else {
            id = 0;
        }
        long j = KtExtFunsKt.parseLong(this.LIZ.LJFF);
        C0CJX c0cjx2 = this.LIZ;
        String str = c0cjx2.LJFF;
        int i = c0cjx2.LIZJ;
        String str2 = c0cjx2.LJI;
        if (str2 == null) {
            str2 = "";
        }
        ((InterfaceC1419010mvA) linkCameraApi.updateLinkTypeApply(id, j, str, i, false, str2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ(C1295704vQ.LIZIZ(this.LIZ.LIZ)))).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(this, jCurrentTimeMillis, 50), 135), new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(this, jCurrentTimeMillis, 51), 135));
    }

    @Override // X.InterfaceC315710CJa
    public final void LIZ(BaseCheckException exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = this.LIZJ;
        if (interfaceC315710CJa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
            interfaceC315710CJa = null;
        }
        interfaceC315710CJa.LIZ(exception);
    }

    @Override // X.InterfaceC315710CJa
    public final void onResult(LinkCheckResult linkCheckResult) {
        final LinkCheckResult linkCheckResult2 = linkCheckResult;
        LivePluginSPIManager.LJFF.getClass();
        C2320471Fla c2320471Fla = (C2320471Fla) LivePluginSPIManager.LIZLLL(IMiddlewareBroadcastService.class);
        c2320471Fla.LJ(new C04QC<IMiddlewareBroadcastService>(linkCheckResult2) { // from class: X.0C7F
            @Override // X.C04QC
            public final void onSuccess(IMiddlewareBroadcastService service, String track) {
                Intrinsics.checkNotNullParameter(service, "service");
                Intrinsics.checkNotNullParameter(track, "track");
                ScopeManager scopeManager = ScopeManager.LIZ;
                BroadcastGlobalScope.Companion companion = BroadcastGlobalScope.Companion;
                scopeManager.getClass();
                C0C79 c0c79 = (C0C79) ScopeManager.LJFF(companion, C0C79.class);
                if (c0c79 != null && c0c79.isOpen()) {
                    C0C79 c0c792 = (C0C79) ScopeManager.LJFF(companion, C0C79.class);
                    if (c0c792 != null) {
                        c0c792.init();
                    }
                } else {
                    ((IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IMiddlewareBroadcastService.class)).init();
                }
                this.LIZ.LIZJ();
            }
        });
        c2320471Fla.LIZ.LIZ();
        c2320471Fla.LJI();
        c2320471Fla.requireByUser("ServerCameraChecker");
    }

    @Override // X.InterfaceC315720CJb
    public final void LIZIZ(InterfaceC315710CJa<LinkCheckResult> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.LIZJ = consumer;
        InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb = this.LIZIZ;
        if (interfaceC315720CJb != null) {
            interfaceC315720CJb.LIZIZ(this);
            return;
        }
        ScopeManager scopeManager = ScopeManager.LIZ;
        BroadcastGlobalScope.Companion companion = BroadcastGlobalScope.Companion;
        scopeManager.getClass();
        C0C79 c0c79 = (C0C79) ScopeManager.LJFF(companion, C0C79.class);
        if (c0c79 != null && c0c79.isOpen()) {
            C0C79 c0c792 = (C0C79) ScopeManager.LJFF(companion, C0C79.class);
            if (c0c792 != null) {
                c0c792.init();
            }
        } else {
            ((IMiddlewareBroadcastService) C1566205xx.LIZ.LIZIZ(IMiddlewareBroadcastService.class)).init();
        }
        LIZJ();
    }

    public C0CJV(C0CJX createConfig, InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb) {
        Intrinsics.checkNotNullParameter(createConfig, "createConfig");
        this.LIZ = createConfig;
        this.LIZIZ = interfaceC315720CJb;
    }
}
