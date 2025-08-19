package X;

import X.C0DUQ;
import Y.AConsumerS95S0100000_7;
import Y.AFunctionS441S0100000_7;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.helper.ECFrescoService;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.utility.UIUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS0S1200002_7;
import kotlin.jvm.internal.ALambdaS112S0101000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DUP, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DUP {
    public static final /* synthetic */ int LIZ = 0;

    public static Disposable LIZ(List list, String str, TextView tv) {
        Intrinsics.checkNotNullParameter(tv, "tv");
        tv.setText(str);
        final int i = 0;
        if (list.isEmpty()) {
            LIZIZ(CollectionsKt__CollectionsKt.emptyList(), str, 4.0f, 14.0f, tv);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
        for (Object obj : listFilterNotNull) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final ECUrlModel eCUrlModel = (ECUrlModel) obj;
            Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.commerce.sdk.util.SpanUtil$createBitmapTask$1
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<C0DUQ> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    ECFrescoService.INSTANCE.loadBitmapSynchronized(eCUrlModel, 0, 0, new ALambdaS112S0101000_7(emitter, (ObservableEmitter<C0DUQ>) i, 16));
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            arrayList2.add(observableCreate);
            i = i2;
        }
        return Observable.zip(arrayList2, new AFunctionS441S0100000_7((Function1) new ALambdaS891S0100000_7(arrayList, (List<C0D3Q>) 521), 35)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS0S1200002_7(arrayList, str, 4.0f, 14.0f, tv, 5), 107), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(324), 107));
    }

    public static void LIZIZ(List list, String str, float f, float f2, TextView textView) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Bitmap bitmap = (Bitmap) it.next();
            int iDip2Px = (int) UIUtils.dip2Px(textView.getContext(), f2);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, (int) (((iDip2Px * 1.0f) / bitmap.getHeight()) * bitmap.getWidth()), iDip2Px, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
            SpannableString spannableString = new SpannableString(" ");
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C2188208az c2188208az = new C2188208az(context, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
            if (list.indexOf(bitmap) == list.size() - 1) {
                c2188208az.a = (int) UIUtils.dip2Px(textView.getContext(), f);
            } else {
                c2188208az.a = DimensUtilKt.getDp(Float.valueOf(2.0f));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c2188208az, 0, 1, 17);
            spannableStringBuilder.append((CharSequence) spannableString);
        }
        if (str != null && str.length() > 0) {
            spannableStringBuilder.append((CharSequence) str);
        }
        textView.setText(spannableStringBuilder);
    }
}
