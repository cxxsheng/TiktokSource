package X;

import Y.AConsumerS95S0100000_7;
import Y.AFunctionS441S0100000_7;
import Y.AOSubscribeS8S1001000_7;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS0S1200002_7;
import kotlin.jvm.internal.ALambdaS128S1100000_2;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Cu6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332590Cu6 {
    public static final HashMap<String, WeakReference<Bitmap>> LIZ = new HashMap<>();

    public static SpannableStringBuilder LIZIZ(List list, String str, float f, float f2, TextView textView) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Bitmap bitmap = (Bitmap) it.next();
            if (!bitmap.isRecycled()) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, (int) Math.ceil(((r3 * 1.0f) / bitmap.getHeight()) * bitmap.getWidth()), C1800306uc.LIZ(f2), true);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                SpannableString spannableString = new SpannableString(" ");
                Context context = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C2188708b4 c2188708b4 = new C2188708b4(context, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
                c2188708b4.a = C1800306uc.LIZ(f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c2188708b4, 0, 1, 17);
                spannableStringBuilder.append((CharSequence) spannableString);
            }
        }
        if (str != null) {
            spannableStringBuilder.append((CharSequence) str);
        }
        if (!ECLiveABUtils.INSTANCE.getLIST_FPS_OPT_CONFIG().getEnableOpt()) {
            textView.setText(spannableStringBuilder);
        }
        return spannableStringBuilder;
    }

    @JvmStatic
    public static final Disposable LIZ(List<? extends ECUrlModel> pictures, final String str, final float f, final float f2, final TextView tv, boolean z) {
        Bitmap bitmap;
        Object objFirstOrNull;
        Intrinsics.checkNotNullParameter(pictures, "pictures");
        Intrinsics.checkNotNullParameter(tv, "tv");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = pictures.iterator();
        while (it.hasNext()) {
            List<String> urlList = ((ECUrlModel) it.next()).getUrlList();
            if (urlList != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList)) != null) {
                arrayList.add(objFirstOrNull);
            }
        }
        if (arrayList.isEmpty()) {
            if (ECLiveABUtils.INSTANCE.getLIST_FPS_OPT_CONFIG().getEnableOpt()) {
                tv.setText(str);
                return null;
            }
            LIZIZ(CollectionsKt__CollectionsKt.emptyList(), str, f, f2, tv);
            return null;
        }
        final ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            WeakReference<Bitmap> weakReference = LIZ.get(it2.next());
            if (weakReference != null && (bitmap = weakReference.get()) != null) {
                arrayList2.add(bitmap);
            } else {
                arrayList2 = new ArrayList();
                break;
            }
        }
        if (arrayList2.size() == arrayList.size()) {
            if (ECLiveABUtils.INSTANCE.getLIST_FPS_OPT_CONFIG().getEnableOpt()) {
                Intrinsics.checkNotNull(Single.fromCallable(new Callable() { // from class: X.0Cu5
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return C332590Cu6.LIZIZ(arrayList2, str, f, f2, tv);
                    }
                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(tv, 52), 12), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(42), 12)));
                return null;
            }
            LIZIZ(arrayList2, str, f, f2, tv);
            return null;
        }
        if (z) {
            if (TextUtils.isEmpty(tv.getText().toString())) {
                tv.setText(str);
            }
        } else {
            TimonTransmit.android_view_View_postDelayed(tv, new Runnable() { // from class: X.03Vk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        if (TextUtils.isEmpty(tv.getText().toString())) {
                            tv.setText(str);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.liv.fou.ECSpanUtil$buildPicturesTextSpan$4", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }, 250L);
        }
        int i = 0;
        if (ECLiveABUtils.INSTANCE.getLIST_FPS_OPT_CONFIG().getEnableOpt()) {
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Object next = it3.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                Observable observableOnErrorReturn = Observable.create(new AOSubscribeS8S1001000_7((String) next, i, 1)).onErrorReturn(new AFunctionS441S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(43), 1));
                Intrinsics.checkNotNullExpressionValue(observableOnErrorReturn, "onErrorReturn(...)");
                arrayList3.add(observableOnErrorReturn);
                i = i2;
            }
            Observable observableZip = Observable.zip(arrayList3, new AFunctionS441S0100000_7((Function1) new ALambdaS0S1200002_7(arrayList2, str, f, f2, tv, 4), 1));
            Intrinsics.checkNotNullExpressionValue(observableZip, "zip(...)");
            return SchedulerUtilKt.io2main(observableZip).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(tv, 53), 12), new AConsumerS95S0100000_7((Function1) new ALambdaS128S1100000_2(tv, str, 2), 12));
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            Object next2 = it4.next();
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Observable observableOnErrorReturn2 = Observable.create(new AOSubscribeS8S1001000_7((String) next2, i, 1)).onErrorReturn(new AFunctionS441S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(43), 1));
            Intrinsics.checkNotNullExpressionValue(observableOnErrorReturn2, "onErrorReturn(...)");
            arrayList4.add(observableOnErrorReturn2);
            i = i3;
        }
        Observable observableZip2 = Observable.zip(arrayList4, new AFunctionS441S0100000_7((Function1) new ALambdaS891S0100000_7(arrayList2, (List<C0D3Q>) 51), 1));
        Intrinsics.checkNotNullExpressionValue(observableZip2, "zip(...)");
        return SchedulerUtilKt.io2main(observableZip2).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS0S1200002_7(arrayList2, str, f, f2, tv, 3), 12), new AConsumerS95S0100000_7((Function1) new ALambdaS128S1100000_2(tv, str, 1), 12));
    }
}
