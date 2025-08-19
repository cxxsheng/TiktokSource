package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.feed.subtitle.SubtitleAndTranslationExp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0Wt7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C841580Wt7 {
    public final DuxTextView LIZ;
    public RunnableC841590Wt8 LIZIZ;

    public C841580Wt7(DuxTextView subtitleTv) {
        Intrinsics.checkNotNullParameter(subtitleTv, "subtitleTv");
        this.LIZ = subtitleTv;
    }

    /* JADX WARN: Type inference failed for: r9v0, types: [X.0Wt8, java.lang.Runnable] */
    public final void LIZ(final int i, long j, final String text) {
        int iLastIndexOf$default;
        Intrinsics.checkNotNullParameter(text, "text");
        if (((C841570Wt6) SubtitleAndTranslationExp.LIZIZ.getValue()).LIZLLL() == 0) {
            RunnableC841590Wt8 runnableC841590Wt8 = this.LIZIZ;
            if (runnableC841590Wt8 != null) {
                TimonTransmit.android_view_View_removeCallbacks(this.LIZ, runnableC841590Wt8);
                this.LIZIZ = null;
            }
            if (j > 0 && i != 0) {
                int iMin = (Math.min(i - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 270, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) * 2;
                float fMeasureText = this.LIZ.getPaint().measureText(text);
                float f = iMin;
                if (fMeasureText < f) {
                    this.LIZ.setText(text);
                    return;
                }
                int i2 = ((int) ((fMeasureText / f) + 0.2f)) + 1;
                final Ref.IntRef intRef = new Ref.IntRef();
                intRef.element = text.length() / i2;
                if (C23646098f.LIZIZ() == 2 && (iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) text, " ", intRef.element, false, 4, (Object) null)) != -1) {
                    intRef.element = iLastIndexOf$default;
                }
                String strSubstring = text.substring(0, intRef.element);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                this.LIZ.setText(strSubstring);
                long j2 = j / i2;
                final long j3 = j - j2;
                ?? r9 = new Runnable() { // from class: X.0Wt8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C841580Wt7 c841580Wt7 = this.a;
                        String str = text;
                        String strSubstring2 = str.substring(intRef.element, str.length());
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        c841580Wt7.LIZ(i, j3, strSubstring2);
                        this.a.LIZIZ = null;
                    }
                };
                this.LIZIZ = r9;
                TimonTransmit.android_view_View_postDelayed(this.LIZ, r9, j2);
                return;
            }
            this.LIZ.setText(text);
            return;
        }
        this.LIZ.setText(text);
    }
}
