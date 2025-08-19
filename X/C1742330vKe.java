package X;

import Y.AConsumerS121S0100000_34;
import android.content.Context;
import android.content.Intent;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.experiment.SelfEmojiPageLoadSetting;
import com.ss.android.ugc.aweme.emoji.store.StoreManager;
import com.ss.android.ugc.aweme.emoji.store.model.response.ResourcesListAggregationResponse;
import com.ss.android.ugc.aweme.emoji.store.store.EmojiStoreActivity;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vKe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1742330vKe {
    public static void LIZ(Context context, EmojiChooseParams emojiChooseParams) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (emojiChooseParams != null && emojiChooseParams.revenueVipEmoji) {
            C1741020vIX c1741020vIX = C1741020vIX.LIZ;
            Task.callInBackground(new Callable() { // from class: X.0vIT
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ResourcesListAggregationResponse resourcesListAggregationResponseLIZIZ;
                    boolean z;
                    List<String> errorScenes;
                    BDNetworkTagContextProviderAdapter bDNetworkTagContextProviderAdapter = new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.emoji.emoticonpanel.page.store.StoreEmojiDataManager$requestDataForce$1$provider$1
                        @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                        public final int triggerType() {
                            return 1;
                        }
                    };
                    boolean z2 = false;
                    try {
                        int i = C1741210vIq.LIZ;
                        int iLIZJ = SelfEmojiPageLoadSetting.LIZ().LIZJ();
                        if (PlatformAbility.LIZIZ.getAccount().getCurUser().elfEmojiStatus == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        resourcesListAggregationResponseLIZIZ = StoreManager.LIZIZ("STORE", i, bDNetworkTagContextProviderAdapter, iLIZJ, z);
                        if (resourcesListAggregationResponseLIZIZ != null && resourcesListAggregationResponseLIZIZ.status_code == 0 && ((errorScenes = resourcesListAggregationResponseLIZIZ.getErrorScenes()) == null || !errorScenes.contains("STORE"))) {
                            z2 = true;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.em.emo1.pag.sto.StoreEmojiDataManager$requestDataForce$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("request Store Emoji Data Error: ");
                        sb.append(e.getMessage());
                        IMLog.LIZJ(StringBuilderCache.release(sb));
                        resourcesListAggregationResponseLIZIZ = null;
                    }
                    C1741020vIX.LIZ.LJ(resourcesListAggregationResponseLIZIZ, z2);
                    EventBusWrapper.post(new C1741860vJt(-1L, 4));
                    return Unit.INSTANCE;
                }
            });
        }
        Observable.create(new ObservableOnSubscribe() { // from class: X.0vKd
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<ResourcesListAggregationResponse> emmiter) {
                Intrinsics.checkNotNullParameter(emmiter, "emmiter");
                ResourcesListAggregationResponse resourcesListAggregationResponseLIZJ = StoreManager.LIZJ(0);
                if (resourcesListAggregationResponseLIZJ != null) {
                    emmiter.onNext(resourcesListAggregationResponseLIZJ);
                }
                emmiter.onComplete();
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(AFLambdaS392S0000000_34.get$arr$(10), 16), new AConsumerS121S0100000_34(AFLambdaS377S0000000_19.get$arr$(313), 16));
        C1742570vL2.LJ("enter_emoji_store_perf");
        Intent intent = new Intent(context, (Class<?>) EmojiStoreActivity.class);
        intent.putExtra("emoji_choose_params", emojiChooseParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }
}
