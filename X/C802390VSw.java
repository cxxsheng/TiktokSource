package X;

import Y.AConsumerS106S0100000_19;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.network.NetworkProxyAccount;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS89S0110000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import org.reactivestreams.Publisher;

/* renamed from: X.0VSw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802390VSw {
    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    public static final void LIZ(C802380VSv c802380VSv) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        NetworkProxyAccount networkProxyAccount = NetworkProxyAccount.LIZ;
        Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("dst_account_group_id", "0"));
        networkProxyAccount.getClass();
        NetworkProxyAccount.LIZLLL("/user/get/switch/sync_profile/", mapMapOf).LJIILL(new Function() { // from class: X.0VOX
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                final String response = (String) obj;
                Intrinsics.checkNotNullParameter(response, "response");
                return new Publisher() { // from class: X.0VOW
                    @Override // org.reactivestreams.Publisher
                    public final void subscribe(InterfaceC1631510sRu<? super JSONObject> interfaceC1631510sRu) {
                        try {
                            interfaceC1631510sRu.onNext(new JSONObject(response));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.n.ies1.ToutiaoUserProfileSyncApiKt$getUserSyncProfileSwitchState$2$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "aweme-account-throwable");
                            interfaceC1631510sRu.onNext(null);
                        }
                    }
                };
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19((InterfaceC802400VSx) c802380VSv, 380), 101), new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19((InterfaceC802400VSx) c802380VSv, 381), 101));
    }

    public static final void LIZIZ(int i, boolean z) {
        int i2;
        int i3 = 1;
        if (z) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        if (i == 0) {
            i3 = 0;
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("status", Integer.valueOf(i3));
        eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("error_desc", Integer.valueOf(i2));
        TerminalMonitor.monitorStatusRate("monitor_tt_avatar_sync_switch", i3, eventJsonBuilderNewBuilder.build());
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, kotlin.Unit] */
    public static final void LIZJ(InterfaceC802400VSx interfaceC802400VSx, boolean z) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        NetworkProxyAccount networkProxyAccount = NetworkProxyAccount.LIZ;
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("target_switch_status", String.valueOf(z)), TuplesKt.to("dst_account_group_id", "0"), TuplesKt.to("need_name_conflict", "true"));
        networkProxyAccount.getClass();
        NetworkProxyAccount.LJII("/user/update/switch/sync_profile/", mapMapOf).LJIILL(new Function() { // from class: X.0VOZ
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                final String response = (String) obj;
                Intrinsics.checkNotNullParameter(response, "response");
                return new Publisher() { // from class: X.0VOY
                    @Override // org.reactivestreams.Publisher
                    public final void subscribe(InterfaceC1631510sRu<? super JSONObject> interfaceC1631510sRu) {
                        try {
                            interfaceC1631510sRu.onNext(new JSONObject(response));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.n.ies1.ToutiaoUserProfileSyncApiKt$updateUserSyncProfileSwitchState$2$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(th, "aweme-account-throwable");
                            interfaceC1631510sRu.onNext(null);
                        }
                    }
                };
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS89S0110000_19(interfaceC802400VSx, z, 1), 101), new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(interfaceC802400VSx, 382), 101));
    }
}
