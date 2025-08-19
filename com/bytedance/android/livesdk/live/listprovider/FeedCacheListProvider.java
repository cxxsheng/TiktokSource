package com.bytedance.android.livesdk.live.listprovider;

import X.C1713006gX;
import X.C917970Zt2;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import android.os.Bundle;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.feature.config.LiveFeatureConfig;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.utils.personalfeed.PersonalizedFeedUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS57S1000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class FeedCacheListProvider {
    public static final ConcurrentHashMap<String, Object> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Disposable> LIZIZ = new ConcurrentHashMap<>();

    public static void LIZIZ(long j, String enterFromMerge) {
        Intrinsics.checkNotNullParameter(enterFromMerge, "enterFromMerge");
        if (PersonalizedFeedUtils.isPersonalOpen()) {
            PersonalizedFeedUtils.LIZ.getClass();
            if (PersonalizedFeedUtils.LIZ().LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(enterFromMerge);
                sb.append('_');
                sb.append(j);
                String strRelease = StringBuilderCache.release(sb);
                LIZ.remove(strRelease);
                Disposable disposableRemove = LIZIZ.remove(strRelease);
                if (disposableRemove != null) {
                    disposableRemove.dispose();
                }
            }
        }
    }

    public static void LIZ(long j, Bundle args) {
        Intrinsics.checkNotNullParameter(args, "args");
        if (PersonalizedFeedUtils.canRequestPersonalizedFeed(args, "single_request")) {
            PersonalizedFeedUtils.LIZ.getClass();
            if (PersonalizedFeedUtils.LIZ().LIZ()) {
                ConcurrentHashMap<String, Object> concurrentHashMap = LIZ;
                concurrentHashMap.clear();
                ConcurrentHashMap<String, Disposable> concurrentHashMap2 = LIZIZ;
                concurrentHashMap2.clear();
                Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(args);
                SettingKey<LiveFeatureConfig> settingKey = C917970Zt2.LIZ;
                String string = "";
                String string2 = args.getString("live.intent.extra.ENTER_LIVE_SOURCE", "");
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                if (enterLiveExtra != null) {
                    string2 = enterLiveExtra.getString("enter_from_merge", "");
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    string = enterLiveExtra.getString("enter_method", "");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(string2);
                sb.append('_');
                sb.append(string);
                String sourceKey = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(string2);
                sb2.append('-');
                sb2.append(string);
                String enterSource = StringBuilderCache.release(sb2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(sourceKey);
                sb3.append('_');
                sb3.append(j);
                String strRelease = StringBuilderCache.release(sb3);
                Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
                Intrinsics.checkNotNullParameter(enterSource, "enterSource");
                C1713006gX.LIZLLL().getClass();
                Observable observableDoOnNext = ((FeedApi) LiveClient.get().getService(FeedApi.class)).feed(sourceKey, enterSource, 1L, 1, j, 2L, "cache").map(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(247), 38)).doOnNext(new AConsumerS94S0100000_6((Function1) AFLambdaS357S0000000_5.get$arr$(BuildConfig.VERSION_CODE), 400));
                Intrinsics.checkNotNullExpressionValue(observableDoOnNext, "doOnNext(...)");
                Observable observableShare = observableDoOnNext.share();
                Disposable disposableSubscribe = observableShare.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS57S1000000_6(strRelease, 12), 400));
                concurrentHashMap.put(strRelease, observableShare);
                concurrentHashMap2.put(strRelease, disposableSubscribe);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("create observable for ");
                sb4.append(strRelease);
                ALogger.i("FeedCacheListProvider", StringBuilderCache.release(sb4));
            }
        }
    }
}
