package X;

import X.C834990WiU;
import Y.AConsumerS107S0100000_20;
import Y.AFunctionS453S0100000_20;
import Y.AOSubscribeS90S0101000_12;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WiU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C834990WiU {
    public static final /* synthetic */ int LIZ = 0;

    public static Bitmap LIZLLL(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            Paint paint = new Paint();
            Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
            RectF rectF = new RectF(new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()));
            float fLIZ = C938603ev.LIZ(2);
            paint.setAntiAlias(true);
            canvas.drawARGB(0, 0, 0, 0);
            paint.setColor(ViewCompat.MEASURED_STATE_MASK);
            canvas.drawRoundRect(rectF, fLIZ, fLIZ, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(bitmap, new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight()), rect, paint);
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.tex71.ima109", "grou3cor3bit", "java/lang/Exception", ProfileManager.VERSION);
            return bitmap;
        }
    }

    public static Observable LIZJ(int i, UrlModel remoteUri) {
        Intrinsics.checkNotNullParameter(remoteUri, "remoteUri");
        Observable observableCreate = Observable.create(new AOSubscribeS90S0101000_12(remoteUri, i, 1));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    public static void LIZ(List list, final Spannable spannable, final float f, final TextView tv) {
        final float f2 = 4.0f;
        final float f3 = 14.0f;
        Intrinsics.checkNotNullParameter(tv, "tv");
        tv.setText(spannable);
        int i = 0;
        if (list.isEmpty()) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
        for (Object obj : listFilterNotNull) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            arrayList2.add(LIZJ(i, (UrlModel) obj));
            i = i2;
        }
        Observable.zip(arrayList2, new AFunctionS453S0100000_20(new ALambdaS896S0100000_12((List) arrayList, (List<String>) 1108), 3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new Function1<Unit, Unit>() { // from class: com.ss.android.ugc.aweme.utils.textview.ImageSpanUtil$buildPicturesTextSpan$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Unit unit) {
                C834990WiU.LJ(arrayList, spannable, f2, f2, f3, f, tv);
                return Unit.INSTANCE;
            }
        }, 84), new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(194), 84));
    }

    public static void LIZIZ(List list, final String str, final float f, final float f2, final TextView tv) {
        final float f3 = 4.0f;
        Intrinsics.checkNotNullParameter(tv, "tv");
        tv.setText(str);
        int i = 0;
        if (list.isEmpty()) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listFilterNotNull, 10));
        for (Object obj : listFilterNotNull) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            arrayList2.add(LIZJ(i, (UrlModel) obj));
            i = i2;
        }
        Observable.zip(arrayList2, new AFunctionS453S0100000_20(new ALambdaS896S0100000_12((List) arrayList, (List<String>) 1109), 3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new Function1<Unit, Unit>() { // from class: com.ss.android.ugc.aweme.utils.textview.ImageSpanUtil$buildPicturesTextSpan$7
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Unit unit) {
                C834990WiU.LJ(arrayList, new SpannableString(str), f3, f3, f, f2, tv);
                return Unit.INSTANCE;
            }
        }, 84), new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(195), 84));
    }

    public static void LJ(List list, Spannable spannable, float f, float f2, float f3, float f4, TextView textView) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Bitmap bitmap = (Bitmap) it.next();
            int iSp2px = (int) UIUtils.sp2px(textView.getContext(), f3);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, (int) (((iSp2px * 1.0f) / bitmap.getHeight()) * bitmap.getWidth()), iSp2px, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
            Bitmap bitmapLIZLLL = LIZLLL(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
            SpannableString spannableString = new SpannableString(ProfileManager.VERSION);
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C2188308b0 c2188308b0 = new C2188308b0(context, bitmapLIZLLL);
            if (list.indexOf(bitmap) == list.size() - 1) {
                c2188308b0.a = (int) UIUtils.dip2Px(textView.getContext(), f2);
            } else {
                c2188308b0.a = (int) C901003Xh.LIZ(f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, c2188308b0, 0, 1, 17);
            SpannableStringBuilder spannableStr = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) spannableString);
            Intrinsics.checkNotNull(spannableStr);
            Intrinsics.checkNotNullParameter(spannableStr, "spannableStr");
            if (new StaticLayout(spannableStr, textView.getPaint(), (int) f4, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount() == 1) {
                spannableStringBuilder.append((CharSequence) spannableString);
            }
        }
        if (spannable != null && spannable.length() > 0) {
            spannableStringBuilder.append((CharSequence) spannable);
        }
        textView.setText(spannableStringBuilder);
    }
}
