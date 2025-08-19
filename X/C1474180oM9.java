package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.openplatform.impl.base.api.OpenPlatformApi;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS112S1200000_30;
import kotlin.jvm.internal.ALambdaS58S1300000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0oM9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1474180oM9 extends AbstractC1465370o7w {
    public final Map<String, C1475220oNp> a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1474180oM9(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.a = new LinkedHashMap();
    }

    public final C1474170oM8 LJI(String appId, String method) {
        List<C1475180oNl> list;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(method, "method");
        C1475220oNp c1475220oNp = (C1475220oNp) ((LinkedHashMap) this.a).get(appId);
        if (c1475220oNp != null && (list = c1475220oNp.LIZIZ) != null) {
            for (C1475180oNl c1475180oNl : list) {
                if (Intrinsics.areEqual(method, c1475180oNl.LIZ)) {
                    return new C1474170oM8(c1475180oNl.LIZIZ, c1475180oNl.LIZJ);
                }
            }
            return null;
        }
        return null;
    }

    public final void LJII(Function1 onSuccess, String appId, Function0 function0) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        if (!StringsKt__StringsKt.isBlank(appId) && !Intrinsics.areEqual(appId, "null")) {
            C268930AZc.LIZJ("BootConfigContextService", "requestBootConfig begin");
            Object obj = ((LinkedHashMap) this.a).get(appId);
            if (obj != null) {
                C268930AZc.LIZJ("BootConfigContextService", "requestBootConfig success, hit cache");
                onSuccess.invoke(obj);
                return;
            }
            if (((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).isMpInSandboxMode(appId) && !new SSettingKey<Boolean>() { // from class: X.0OoW
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue().booleanValue()) {
                C1475220oNp c1475220oNp = new C1475220oNp();
                c1475220oNp.LJII = Boolean.TRUE;
                onSuccess.invoke(c1475220oNp);
                return;
            } else {
                Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
                Observable<C12M5<C1475220oNp>> bootConfig = ((OpenPlatformApi) C1474120oM3.LIZIZ().LIZ(OpenPlatformApi.class)).getBootConfig(appId, getOpenPlatformContext().f);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Disposable disposableSubscribe = bootConfig.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS112S1200000_30(this, (C1474180oM9) appId, (String) onSuccess, (Function1<? super C1475220oNp, Unit>) 7), 379), new AConsumerS117S0100000_30((Function1) new ALambdaS58S1300000_30(this, (C1474180oM9) appId, (String) function0, (Function0<Unit>) onSuccess, (Function1<? super C1475220oNp, Unit>) 1), 379));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                autoDispose(disposableSubscribe);
                return;
            }
        }
        C268930AZc.LIZIZ("BootConfigContextService", "requestBootConfig fail: appId is empty", new Throwable());
        if (function0 != null) {
            function0.invoke();
        }
    }
}
