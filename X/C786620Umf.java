package X;

import X.C786620Umf;
import X.C786640Umh;
import Y.AConsumerS99S0100000_12;
import Y.AFunctionS445S0100000_12;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS26S2000000_19;
import kotlin.jvm.internal.ALambdaS40S2100000_19;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Umf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786620Umf {
    public static Pair<String, ? extends Drawable> LIZ;
    public static String LIZIZ;
    public static Disposable LIZJ;
    public static C786630Umg LIZLLL;
    public static final BehaviorSubject<C786640Umh> LJ;

    static {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Drawable drawable;
        if (TextUtils.isEmpty(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("dylite_lucky_bag_tips_repo", 1).getString("background_url", ""))) {
            Context context = AppContextManager.INSTANCE.getApplicationContext();
            Intrinsics.checkNotNullParameter(context, "context");
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060d5f);
            Context context2 = AppContextManager.INSTANCE.getApplicationContext();
            Intrinsics.checkNotNullParameter(context2, "context");
            drawable = ContextCompat.getDrawable(context2, R.drawable.__res_0x7f08230e);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = 0;
            drawable = null;
        }
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("dylite_lucky_bag_tips_repo", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        BehaviorSubject<C786640Umh> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(new C786640Umh(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, drawable, Integer.valueOf(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getInt("left_margin", -9))));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        LJ = behaviorSubjectCreateDefault;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("dylite_lucky_bag_tips_repo", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2, "getRepo(...)");
        String string = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.getString("background_url", "");
        String string2 = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.getString("text_color_str", "");
        int i = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo2.getInt("left_margin", 0);
        if (!TextUtils.isEmpty(string)) {
            LIZ(Integer.valueOf(i), string, string2, "cold_recover");
        }
    }

    public static void LIZ(final Integer num, final String str, final String str2, final String enterTag) {
        Observable map;
        Intrinsics.checkNotNullParameter(enterTag, "enterTag");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C786630Umg c786630Umg = new C786630Umg(str, str2, num, enterTag);
        String str3 = null;
        if (Intrinsics.areEqual(c786630Umg, LIZLLL)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TipsNineHelper loadNinePatchResourceWithTextColor same enter:");
            sb.append(enterTag);
            sb.append(" pre:");
            C786630Umg c786630Umg2 = LIZLLL;
            if (c786630Umg2 != null) {
                str3 = c786630Umg2.LIZLLL;
            }
            sb.append(str3);
            ALog.i("gold_entrance", StringBuilderCache.release(sb));
            return;
        }
        LIZLLL = c786630Umg;
        if (LIZJ != null && (!r0.isDisposed())) {
            Disposable disposable = LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
            LIZJ = null;
        }
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        final Pair<String, ? extends Drawable> pair = LIZ;
        if (pair != null && (Intrinsics.areEqual(pair.getFirst(), str) || TextUtils.isEmpty(str))) {
            map = Observable.create(new ObservableOnSubscribe() { // from class: X.024H
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Drawable> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    emitter.onNext(pair.getSecond());
                    emitter.onComplete();
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            Intrinsics.checkNotNull(map);
        } else {
            map = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.goldbooster.entrance.download.TipsNineHelper$loadNinePatchResourceWithTextColor$2
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(final ObservableEmitter<Bitmap> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    DataSource<CloseableReference<PooledByteBuffer>> dataSourceFetchEncodedImage = Fresco.getImagePipeline().fetchEncodedImage(ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build(), null);
                    final String str4 = str;
                    dataSourceFetchEncodedImage.subscribe(new BaseDataSubscriber<CloseableReference<PooledByteBuffer>>() { // from class: com.ss.android.ugc.aweme.goldbooster.entrance.download.TipsNineHelper$loadNinePatchResourceWithTextColor$2.2
                        @Override // com.facebook.datasource.BaseDataSubscriber
                        public final void onFailureImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                            ObservableEmitter<Bitmap> observableEmitter = emitter;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("load ");
                            sb2.append(str4);
                            sb2.append(" fail");
                            observableEmitter.onError(new IllegalAccessException(StringBuilderCache.release(sb2)));
                        }

                        @Override // com.facebook.datasource.BaseDataSubscriber
                        public final void onNewResultImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                            CloseableReference<PooledByteBuffer> result;
                            if (dataSource != null && dataSource.isFinished() && dataSource.getResult() != null && (result = dataSource.getResult()) != null && result.get() != null) {
                                CloseableReference<PooledByteBuffer> result2 = dataSource.getResult();
                                Intrinsics.checkNotNull(result2);
                                Observable<R> map2 = Observable.just(result2.get()).subscribeOn(Schedulers.io()).map(new AFunctionS445S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(292), 13));
                                final ObservableEmitter<Bitmap> observableEmitter = emitter;
                                final String str5 = str4;
                                AConsumerS99S0100000_12 aConsumerS99S0100000_12 = new AConsumerS99S0100000_12((Function1) new Function1<Bitmap, Unit>() { // from class: com.ss.android.ugc.aweme.goldbooster.entrance.download.TipsNineHelper$loadNinePatchResourceWithTextColor$2$2$onNewResultImpl$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
                                        Bitmap bitmap2 = bitmap;
                                        if (bitmap2 != null) {
                                            observableEmitter.onNext(bitmap2);
                                            observableEmitter.onComplete();
                                        } else {
                                            ObservableEmitter<Bitmap> observableEmitter2 = observableEmitter;
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("load null ");
                                            sb2.append(str5);
                                            observableEmitter2.onError(new IllegalAccessException(StringBuilderCache.release(sb2)));
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }, 39);
                                final ObservableEmitter<Bitmap> observableEmitter2 = emitter;
                                map2.subscribe(aConsumerS99S0100000_12, new AConsumerS99S0100000_12((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.goldbooster.entrance.download.TipsNineHelper$loadNinePatchResourceWithTextColor$2$2$onNewResultImpl$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                                        observableEmitter2.onError(th);
                                        return Unit.INSTANCE;
                                    }
                                }, 39));
                            }
                        }
                    }, UiThreadImmediateExecutorService.getInstance());
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS445S0100000_12((Function1) new ALambdaS40S2100000_19(applicationContext, str2, str, 4), 13));
            Intrinsics.checkNotNull(map);
        }
        LIZJ = map.subscribe(new AConsumerS99S0100000_12((Function1) new Function1<Drawable, Unit>() { // from class: com.ss.android.ugc.aweme.goldbooster.entrance.download.TipsNineHelper$loadNinePatchResourceWithTextColor$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
                int iIntValue;
                Drawable drawable2 = drawable;
                BehaviorSubject<C786640Umh> behaviorSubject = C786620Umf.LJ;
                String str4 = str2;
                Context context = AppContextManager.INSTANCE.getApplicationContext();
                Intrinsics.checkNotNullParameter(context, "context");
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060d5f);
                if (!TextUtils.isEmpty(str4)) {
                    try {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str4);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.go.ent.do.tip3", "gtecol", "java/lang/Throwable", ProfileManager.VERSION);
                        ALog.e("gold_entrance", "TipsNineHelper getTextColor " + th);
                    }
                }
                behaviorSubject.onNext(new C786640Umh(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, drawable2, num));
                if (!Intrinsics.areEqual(enterTag, "cold_recover")) {
                    Pair<String, ? extends Drawable> pair2 = C786620Umf.LIZ;
                    String str5 = str;
                    String str6 = C786620Umf.LIZIZ;
                    Integer num2 = num;
                    String str7 = enterTag;
                    Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("dylite_lucky_bag_tips_repo", 1);
                    Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
                    if (str5 == null) {
                        str5 = "";
                    }
                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeString("background_url", str5);
                    if (str6 == null) {
                        str6 = "";
                    }
                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeString("text_color_str", str6);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeInt("left_margin", iIntValue);
                    kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeString("enter_tag", str7);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(enterTag);
                sb2.append(" setTipsBackground ");
                sb2.append(str);
                sb2.append(" success ");
                ALog.i("gold_entrance", StringBuilderCache.release(sb2));
                return Unit.INSTANCE;
            }
        }, 39), new AConsumerS99S0100000_12((Function1) new ALambdaS26S2000000_19(enterTag, str, 4), 39));
    }
}
