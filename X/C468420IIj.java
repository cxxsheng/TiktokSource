package X;

import android.graphics.Color;
import android.text.SpannableString;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.StreamAlphaSpanHandler$loop$1;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.common.spans.ForegroundAlphaSpan;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.0IIj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C468420IIj {
    public static boolean LJ;
    public static final long LIZ = 1000 / AnonymousClass0143.LIZIZ.LIZLLL();
    public static final CoroutineScope LIZIZ = CoroutineScopeKt.MainScope();
    public static final Map<String, C468410IIi> LIZJ = new LinkedHashMap();
    public static final Map<String, TextView> LIZLLL = new LinkedHashMap();
    public static final long LJFF = 300;

    public static void LIZ(String str) {
        TextView textView;
        int length;
        C468410IIi c468410IIi = (C468410IIi) ((LinkedHashMap) LIZJ).get(str);
        if (c468410IIi == null || (textView = (TextView) ((LinkedHashMap) LIZLLL).get(str)) == null) {
            return;
        }
        Map<Integer, Integer> map = c468410IIi.LIZJ;
        SpannableString spannableString = new SpannableString(c468410IIi.LIZ);
        List listSorted = CollectionsKt___CollectionsKt.sorted(CollectionsKt___CollectionsKt.toList(map.keySet()));
        int i = 0;
        for (Object obj : listSorted) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            int iIntValue = ((Number) obj).intValue();
            if (spannableString.length() > iIntValue) {
                if (i2 < listSorted.size()) {
                    length = RangesKt___RangesKt.coerceAtMost(((Number) listSorted.get(i2)).intValue(), spannableString.length());
                } else {
                    length = spannableString.length();
                }
                Integer num = map.get(Integer.valueOf(iIntValue));
                if (num != null) {
                    int iIntValue2 = num.intValue();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundAlphaSpan(Color.argb(iIntValue2, 0, 0, 0), iIntValue2), iIntValue, length, 17);
                }
            }
            i = i2;
        }
        textView.setText(spannableString);
    }

    public static void LIZIZ(TextView textView, CharSequence content, String messageId) {
        Intrinsics.checkNotNullParameter(messageId, "messageId");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (content.length() <= 0) {
            return;
        }
        Map<String, C468410IIi> map = LIZJ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        if (linkedHashMap.get(messageId) == null) {
            map.put(messageId, new C468410IIi(content));
            return;
        }
        C468410IIi c468410IIi = (C468410IIi) linkedHashMap.get(messageId);
        if (c468410IIi == null) {
            return;
        }
        CharSequence charSequence = c468410IIi.LIZ;
        CharSequence charSequenceSubSequence = charSequence.subSequence(0, charSequence.length() - c468410IIi.LIZIZ.length());
        if (content.length() > charSequenceSubSequence.length()) {
            c468410IIi.LIZJ.put(Integer.valueOf(charSequenceSubSequence.length()), 0);
        }
        c468410IIi.LIZ = content;
        c468410IIi.LIZIZ = "";
        if (c468410IIi.LIZJ.isEmpty()) {
            return;
        }
        LIZLLL.put(messageId, textView);
        LIZ(messageId);
        if (!LJ) {
            LJ = true;
            BuildersKt__Builders_commonKt.launch$default(LIZIZ, null, null, new StreamAlphaSpanHandler$loop$1(null), 3, null);
        }
    }
}
