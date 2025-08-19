package X;

import android.text.Selection;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.widget.EditText;
import com.ss.android.ugc.aweme.emoji.view.IntegrateSpan;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vNG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743950vNG {
    public static final void LIZ(EditText editText) {
        List watchers;
        Intrinsics.checkNotNullParameter(editText, "<this>");
        if (!C1862420ySL.LIZIZ) {
            return;
        }
        if (C1862420ySL.LJI) {
            watchers = CollectionsKt__CollectionsJVMKt.listOf(new SpanWatcher() { // from class: X.1CUE
                @Override // android.text.SpanWatcher
                public final void onSpanAdded(Spannable text, Object what, int i, int i2) {
                    Intrinsics.checkNotNullParameter(text, "text");
                    Intrinsics.checkNotNullParameter(what, "what");
                }

                @Override // android.text.SpanWatcher
                public final void onSpanRemoved(Spannable text, Object what, int i, int i2) {
                    Intrinsics.checkNotNullParameter(text, "text");
                    Intrinsics.checkNotNullParameter(what, "what");
                }

                @Override // android.text.SpanWatcher
                public final void onSpanChanged(Spannable text, Object obj, int i, int i2, int i3, int i4) {
                    IntegrateSpan[] integrateSpanArr;
                    IntegrateSpan[] integrateSpanArr2;
                    Intrinsics.checkNotNullParameter(text, "text");
                    if (obj == Selection.SELECTION_END && i2 != i3 && (integrateSpanArr2 = (IntegrateSpan[]) text.getSpans(i3, i4, IntegrateSpan.class)) != null && integrateSpanArr2.length != 0) {
                        IntegrateSpan integrateSpan = integrateSpanArr2[0];
                        int spanStart = text.getSpanStart(integrateSpan);
                        int spanEnd = text.getSpanEnd(integrateSpan);
                        if (Math.abs(i3 - spanEnd) <= Math.abs(i3 - spanStart)) {
                            spanStart = spanEnd;
                        }
                        Selection.setSelection(text, Selection.getSelectionStart(text), spanStart);
                    }
                    if (obj == Selection.SELECTION_START && i2 != i3 && (integrateSpanArr = (IntegrateSpan[]) text.getSpans(i3, i4, IntegrateSpan.class)) != null && integrateSpanArr.length != 0) {
                        IntegrateSpan integrateSpan2 = integrateSpanArr[0];
                        int spanStart2 = text.getSpanStart(integrateSpan2);
                        int spanEnd2 = text.getSpanEnd(integrateSpan2);
                        if (Math.abs(i3 - spanEnd2) <= Math.abs(i3 - spanStart2)) {
                            spanStart2 = spanEnd2;
                        }
                        Selection.setSelection(text, spanStart2, Selection.getSelectionEnd(text));
                    }
                }
            });
        } else {
            watchers = CollectionsKt__CollectionsKt.emptyList();
        }
        Intrinsics.checkNotNullParameter(watchers, "watchers");
        editText.setEditableFactory(new C1743930vNE(watchers));
    }
}
