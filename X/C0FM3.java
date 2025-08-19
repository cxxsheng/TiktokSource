package X;

import android.os.Build;
import android.util.LongSparseArray;
import android.view.translation.TranslationRequestValue;
import android.view.translation.TranslationResponseValue;
import android.view.translation.ViewTranslationRequest;
import android.view.translation.ViewTranslationResponse;
import androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsProperties;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;
import java.util.function.Consumer;
import kotlin.collections.LongIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0FM3, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FM3 {
    public static final C0FM3 LIZ = new C0FM3();

    public final void LIZJ(final AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, final LongSparseArray<ViewTranslationResponse> longSparseArray) {
        if (Build.VERSION.SDK_INT < 31) {
            return;
        }
        if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
            LIZ(androidComposeViewAccessibilityDelegateCompat, longSparseArray);
        } else {
            TimonTransmit.android_view_View_post(androidComposeViewAccessibilityDelegateCompat.a, new Runnable() { // from class: X.0FMh
                @Override // java.lang.Runnable
                public final void run() {
                    C0FM3.LIZ(androidComposeViewAccessibilityDelegateCompat, longSparseArray);
                }
            });
        }
    }

    public static void LIZ(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, final LongSparseArray longSparseArray) {
        TranslationResponseValue value;
        CharSequence text;
        C393130FMu c393130FMu;
        SemanticsNode semanticsNode;
        C392750FLi c392750FLi;
        Function1 function1;
        LongIterator longIterator = new LongIterator() { // from class: X.0FMg
            public int a;

            @Override // java.util.Iterator
            public final boolean hasNext() {
                if (this.a < longSparseArray.size()) {
                    return true;
                }
                return false;
            }

            @Override // kotlin.collections.LongIterator
            public final long nextLong() {
                LongSparseArray<Object> longSparseArray2 = longSparseArray;
                int i = this.a;
                this.a = i + 1;
                return longSparseArray2.keyAt(i);
            }
        };
        while (longIterator.hasNext()) {
            long jNextLong = longIterator.nextLong();
            ViewTranslationResponse viewTranslationResponse = (ViewTranslationResponse) longSparseArray.get(jNextLong);
            if (viewTranslationResponse != null && (value = viewTranslationResponse.getValue("android:text")) != null && (text = value.getText()) != null && (c393130FMu = androidComposeViewAccessibilityDelegateCompat.LJIIIZ().get(Integer.valueOf((int) jNextLong))) != null && (semanticsNode = c393130FMu.LIZ) != null && (c392750FLi = (C392750FLi) SemanticsConfigurationKt.LIZ(semanticsNode.LIZLLL, C392760FLj.LJIIIIZZ)) != null && (function1 = (Function1) c392750FLi.LIZIZ) != null) {
                function1.invoke(new C391850FHw(text.toString()));
            }
        }
    }

    public final void LIZIZ(AndroidComposeViewAccessibilityDelegateCompat androidComposeViewAccessibilityDelegateCompat, long[] jArr, int[] iArr, Consumer<ViewTranslationRequest> consumer) {
        SemanticsNode semanticsNode;
        String strLIZ;
        for (long j : jArr) {
            C393130FMu c393130FMu = androidComposeViewAccessibilityDelegateCompat.LJIIIZ().get(Integer.valueOf((int) j));
            if (c393130FMu != null && (semanticsNode = c393130FMu.LIZ) != null) {
                ViewTranslationRequest.Builder builder = new ViewTranslationRequest.Builder(androidComposeViewAccessibilityDelegateCompat.a.getAutofillId(), semanticsNode.LJI);
                List list = (List) SemanticsConfigurationKt.LIZ(semanticsNode.LIZLLL, SemanticsProperties.LJIJJ);
                if (list != null && (strLIZ = C393340FNp.LIZ(list, "\n", null, 62)) != null) {
                    builder.setValue("android:text", TranslationRequestValue.forText(new C391850FHw(strLIZ)));
                    consumer.accept(builder.build());
                }
            }
        }
    }
}
