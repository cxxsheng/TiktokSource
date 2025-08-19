package X;

import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.utility.ServiceManager;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0oas, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final /* synthetic */ class C1483310oas implements SingleOnSubscribe {
    public final /* synthetic */ String LIZ;

    public /* synthetic */ C1483310oas(String str) {
        this.LIZ = str;
    }

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(final SingleEmitter emitter) {
        IBaseBrowserService iBaseBrowserService;
        InterfaceC1302630jtS interfaceC1302630jtSCreateRedirectProcessor;
        String str = this.LIZ;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "webcast_redirect", false, 2, (Object) null)) {
            C1F5J c1f5jLIZIZ = C1483450ob6.LIZIZ(str);
            if (c1f5jLIZIZ != null && (iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class)) != null && (interfaceC1302630jtSCreateRedirectProcessor = iBaseBrowserService.createRedirectProcessor()) != null) {
                interfaceC1302630jtSCreateRedirectProcessor.LIZ(c1f5jLIZIZ, new InterfaceC19788512Ns() { // from class: X.0ob8
                    @Override // X.InterfaceC19788512Ns
                    public final void onSuccess(String finalSchema) {
                        Intrinsics.checkNotNullParameter(finalSchema, "finalSchema");
                        emitter.onSuccess(finalSchema);
                    }

                    @Override // X.InterfaceC19788512Ns
                    public final void onFail(int i, String msg) {
                        Intrinsics.checkNotNullParameter(msg, "msg");
                        emitter.onError(C21129117fa.LIZJ(msg, null));
                    }
                });
                return;
            }
            return;
        }
        emitter.onSuccess(str);
    }
}
