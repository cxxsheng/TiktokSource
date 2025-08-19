package X;

import Y.AConsumerS106S0100000_19;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.live.feedpage.CheckUserLiveStatusResponse;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UmI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786390UmI {
    public static final /* synthetic */ int LIZ = 0;

    public static Disposable LIZ(final long j, final Function1 onSuccess, final Function1 fallback) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(fallback, "fallback");
        final long j2 = 560;
        Disposable disposableSubscribe = ((LiveStateManagerV2) C786380UmH.LIZIZ()).LJI().checkUserLiveStatus(String.valueOf(j), String.valueOf(560L), ProfileManager.VERSION, ProfileManager.VERSION, "", "", (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashJumpUtils$checkUserLiveStatus$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second, "", "").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new Function1<CheckUserLiveStatusResponse, Unit>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashJumpUtils$checkUserLiveStatus$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            /* JADX WARN: Removed duplicated region for block: B:38:0x0099  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00ae  */
            @Override // kotlin.jvm.functions.Function1
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.live.feedpage.CheckUserLiveStatusResponse r12) {
                /*
                    r11 = this;
                    com.ss.android.ugc.aweme.live.feedpage.CheckUserLiveStatusResponse r12 = (com.ss.android.ugc.aweme.live.feedpage.CheckUserLiveStatusResponse) r12
                    long r0 = r2
                    long r3 = r4
                    kotlin.jvm.functions.Function1<java.lang.Long, kotlin.Unit> r6 = r6
                    kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit> r5 = r7
                    r8 = 0
                    if (r12 == 0) goto Lb5
                    java.util.List r2 = r12.getData()
                    if (r2 == 0) goto Lb5
                    int r2 = r12.status_code
                    if (r2 == 0) goto L23
                    int r0 = r12.error_code
                    java.lang.String r0 = java.lang.String.valueOf(r0)
                    r5.invoke(r0)
                L20:
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L23:
                    java.util.List r2 = r12.getData()     // Catch: java.lang.Exception -> L9f
                    java.util.Iterator r7 = r2.iterator()     // Catch: java.lang.Exception -> L9f
                    boolean r2 = r7.hasNext()     // Catch: java.lang.Exception -> L9f
                    if (r2 == 0) goto Lae
                    java.lang.Object r7 = r7.next()     // Catch: java.lang.Exception -> L9f
                    X.0UXu r7 = (X.C778190UXu) r7     // Catch: java.lang.Exception -> L9f
                    if (r7 == 0) goto Lae
                    long r9 = r7.LIZ()     // Catch: java.lang.Exception -> L9f
                    int r2 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                    if (r2 != 0) goto Lae
                    java.util.List r0 = r7.LIZIZ()
                    if (r0 == 0) goto Lae
                    java.util.List r0 = r7.LIZIZ()
                    boolean r0 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r0)
                    if (r0 != 0) goto Lae
                    java.util.List r0 = r7.LIZIZ()
                    if (r0 == 0) goto L99
                    java.util.Iterator r9 = r0.iterator()
                L5b:
                    boolean r0 = r9.hasNext()
                    if (r0 == 0) goto L71
                    java.lang.Object r7 = r9.next()
                    r0 = r7
                    com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus r0 = (com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus) r0
                    long r1 = r0.LIZLLL()
                    int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
                    if (r0 != 0) goto L5b
                    r8 = r7
                L71:
                    com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus r8 = (com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus) r8
                    if (r8 == 0) goto L99
                    int r0 = r8.getLiveStatus()
                    if (r0 != 0) goto L81
                    java.lang.String r0 = "not_on_live"
                    r5.invoke(r0)
                    goto L20
                L81:
                    long r3 = r8.LIZJ()
                    r1 = 0
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 > 0) goto L91
                    java.lang.String r0 = "room_id_null"
                    r5.invoke(r0)
                    goto L20
                L91:
                    java.lang.Long r0 = java.lang.Long.valueOf(r3)
                    r6.invoke(r0)
                    goto L20
                L99:
                    java.lang.String r0 = "user_id_not_match"
                    r5.invoke(r0)
                    goto L20
                L9f:
                    r4 = move-exception
                    java.lang.String r3 = "c.b.ie.u.aw.com1.spl.uti.spl61"
                    java.lang.String r2 = "ochuslivstares1"
                    java.lang.String r1 = "java/lang/Exception"
                    java.lang.String r0 = "1"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
                Lae:
                    java.lang.String r0 = "live_data_null"
                    r5.invoke(r0)
                    goto L20
                Lb5:
                    java.lang.String r0 = "data_null"
                    r5.invoke(r0)
                    goto L20
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashJumpUtils$checkUserLiveStatus$2.invoke(java.lang.Object):java.lang.Object");
            }
        }, 28), new AConsumerS106S0100000_19((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashJumpUtils$checkUserLiveStatus$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                String message;
                Throwable th2 = th;
                Function1<String, Unit> function1 = fallback;
                if (th2 == null || (message = th2.getMessage()) == null) {
                    message = BgAudioManagerClient.API_CALLBACK_EXCEPTION;
                }
                function1.invoke(message);
                return Unit.INSTANCE;
            }
        }, 28));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
