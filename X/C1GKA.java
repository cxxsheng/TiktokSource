package X;

import android.content.Context;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GKA, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GKA implements InterfaceC315720CJb<LinkCheckResult>, InterfaceC315710CJa<LinkCheckResult> {
    public final C1GK9 LIZ;
    public final InterfaceC315720CJb<LinkCheckResult> LIZIZ;
    public InterfaceC315710CJa<LinkCheckResult> LIZJ;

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

    @Override // X.InterfaceC315720CJb
    public final void LIZIZ(InterfaceC315710CJa<LinkCheckResult> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.LIZJ = consumer;
        InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb = this.LIZIZ;
        if (interfaceC315720CJb != null) {
            interfaceC315720CJb.LIZIZ(this);
        } else {
            onResult(null);
        }
    }

    @Override // X.InterfaceC315710CJa
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final void onResult(LinkCheckResult linkCheckResult) {
        if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isLogin()) {
            InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = this.LIZJ;
            if (interfaceC315710CJa == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consumer");
                interfaceC315710CJa = null;
            }
            interfaceC315710CJa.onResult(null);
            return;
        }
        IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
        Context context = this.LIZ.LIZ;
        MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
        builder.setMsg(C1621630sBy.LJJIII(R.string.__res_0x7f11a237));
        builder.setSource("interact");
        builder.setFromType(0);
        iMiddlewareUserCenterUser.login(context, builder.build()).subscribe(new LiveEmptyObserver<IBaseUser>() { // from class: X.1GK8
            @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
            public final void onComplete() {
                super.onComplete();
                InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa2 = this.a.LIZJ;
                if (interfaceC315710CJa2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consumer");
                    interfaceC315710CJa2 = null;
                }
                interfaceC315710CJa2.onResult(null);
            }

            @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa2 = this.a.LIZJ;
                if (interfaceC315710CJa2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("consumer");
                    interfaceC315710CJa2 = null;
                }
                C1GK9 c1gk9 = this.a.LIZ;
                int i = c1gk9.LIZJ;
                OperateType operateType = c1gk9.LIZIZ;
                BaseCheckException.CheckType checkType = BaseCheckException.CheckType.Login;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("login failed, message: ");
                sb.append(e.getMessage());
                interfaceC315710CJa2.LIZ(new BaseCheckException(i, operateType, checkType, StringBuilderCache.release(sb), e));
            }
        });
    }

    public C1GKA(C1GK9 createConfig, InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb) {
        Intrinsics.checkNotNullParameter(createConfig, "createConfig");
        this.LIZ = createConfig;
        this.LIZIZ = interfaceC315720CJb;
    }
}
