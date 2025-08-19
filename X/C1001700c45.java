package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.guide.AppWidgetResourceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS105S1200000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;

/* renamed from: X.0c45, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001700c45 {
    public static final C1001700c45 LIZ = new C1001700c45();
    public static final Regex LIZIZ = new Regex("(\\[Color:#([0-9A-Fa-f]{6})\\](.*?)\\[/Color\\])|(\\[icon:url=(.*?)\\])");

    public static void LIZ(Context context, TextView textView, String input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(textView, "textView");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MatchResult matchResult : Regex.findAll$default(LIZIZ, input, 0, 2, null)) {
            if (matchResult.getGroups().get(5) != null) {
                MatchGroup matchGroup = matchResult.getGroups().get(5);
                Intrinsics.checkNotNull(matchGroup);
                linkedHashSet.add(matchGroup.getValue());
            }
        }
        AppWidgetResourceManager.LIZ(CollectionsKt___CollectionsKt.toList(linkedHashSet), new ALambdaS105S1200000_23(textView, context, input, 1));
    }

    public static void LIZIZ(Context context, String str, TextView textView, Map map) {
        Object objCreateFailure;
        ArrayList arrayList = new ArrayList();
        int last = 0;
        for (MatchResult matchResult : Regex.findAll$default(LIZIZ, str, 0, 2, null)) {
            if (matchResult.getRange().getFirst() > last) {
                String strSubstring = str.substring(last, matchResult.getRange().getFirst());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                arrayList.add(new C965000b6t(strSubstring, null));
            }
            if (matchResult.getGroups().get(1) != null) {
                MatchGroup matchGroup = matchResult.getGroups().get(2);
                Intrinsics.checkNotNull(matchGroup);
                String value = matchGroup.getValue();
                MatchGroup matchGroup2 = matchResult.getGroups().get(3);
                Intrinsics.checkNotNull(matchGroup2);
                String value2 = matchGroup2.getValue();
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('#');
                    sb.append(value);
                    objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb)));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Integer numValueOf = Integer.valueOf(ViewCompat.MEASURED_STATE_MASK);
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = numValueOf;
                }
                arrayList.add(new C965000b6t(value2, Integer.valueOf(((Number) objCreateFailure).intValue())));
            } else if (matchResult.getGroups().get(4) != null) {
                MatchGroup matchGroup3 = matchResult.getGroups().get(5);
                Intrinsics.checkNotNull(matchGroup3);
                arrayList.add(new C965020b6v(matchGroup3.getValue()));
            }
            last = matchResult.getRange().getLast() + 1;
        }
        if (last < str.length()) {
            String strSubstring2 = str.substring(last);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            arrayList.add(new C965000b6t(strSubstring2, null));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC965010b6u abstractC965010b6u = (AbstractC965010b6u) it.next();
            if (abstractC965010b6u instanceof C965000b6t) {
                int length = spannableStringBuilder.length();
                C965000b6t c965000b6t = (C965000b6t) abstractC965010b6u;
                spannableStringBuilder.append((CharSequence) c965000b6t.LIZ);
                Integer num = c965000b6t.LIZIZ;
                if (num != null) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(num.intValue()), length, spannableStringBuilder.length(), 0);
                }
            } else if (abstractC965010b6u instanceof C965020b6v) {
                int length2 = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) " ");
                arrayList2.add(TuplesKt.to(Integer.valueOf(length2), abstractC965010b6u));
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            int iIntValue = ((Number) pair.getFirst()).intValue();
            Bitmap bitmap = (Bitmap) map.get(((C965020b6v) pair.getSecond()).LIZ);
            if (bitmap != null) {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), bitmap);
                bitmapDrawable.setBounds(0, 0, bitmapDrawable.getIntrinsicWidth(), bitmapDrawable.getIntrinsicHeight());
                spannableStringBuilder.setSpan(new ImageSpan(bitmapDrawable, 1), iIntValue, iIntValue + 1, 0);
            }
        }
        textView.setText(spannableStringBuilder);
    }
}
