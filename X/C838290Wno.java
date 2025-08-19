package X;

import android.text.Layout;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Wno, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C838290Wno {
    /* JADX WARN: Type inference failed for: r0v4, types: [T, X.0Wnn] */
    public static final void LIZ(final DuxTextView duxTextView, final String content, final String componentName, final C838250Wnk uiSpan) {
        Intrinsics.checkNotNullParameter(duxTextView, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        Intrinsics.checkNotNullParameter(uiSpan, "uiSpan");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new ViewTreeObserver.OnPreDrawListener() { // from class: X.0Wnn
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(duxTextView.getViewTreeObserver(), objectRef.element);
                Layout layout = duxTextView.getLayout();
                if (layout != null && layout.getEllipsisCount(duxTextView.getLineCount() - 1) > 0) {
                    String strSubstring = content;
                    int width = (duxTextView.getWidth() - duxTextView.getPaddingStart()) - duxTextView.getPaddingEnd();
                    int lineStart = layout.getLineStart(duxTextView.getMaxLines() - 1);
                    int lineEnd = layout.getLineEnd(duxTextView.getMaxLines() - 1) - componentName.length();
                    float f = width;
                    try {
                        float fMeasureText = f - duxTextView.getPaint().measureText(strSubstring, lineStart, lineEnd);
                        ReplacementSpan replacementSpan = uiSpan;
                        TextPaint paint = duxTextView.getPaint();
                        String str = componentName;
                        float fMeasureText2 = duxTextView.getPaint().measureText("…") + replacementSpan.getSize(paint, str, 0, str.length(), null);
                        int i = 0;
                        while (fMeasureText < fMeasureText2) {
                            strSubstring = strSubstring.substring(0, lineEnd - i);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            fMeasureText = f - duxTextView.getPaint().measureText(strSubstring, lineStart, strSubstring.length());
                            i++;
                        }
                        if (i == 0) {
                            strSubstring = strSubstring.substring(0, lineEnd - 1);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strSubstring);
                        sb.append((char) 8230);
                        sb.append(componentName);
                        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, uiSpan, spannableString.length() - componentName.length(), spannableString.length(), 33);
                        duxTextView.setText(spannableString);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.b2.sma24.SmartExtUtilsKt$ellipsizeForComponentInfo$1", "com_ss_android_ugc_aweme_im_business_chat_feature_b2c_smartassistant_SmartExtUtilsKt$ellipsizeForComponentInfo$1__onPreDraw$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        C559630LqQ.LJI(e, false, false, 14);
                    }
                }
                OnPreDrawLancet.cancelCount = 0;
                return true;
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(duxTextView.getViewTreeObserver(), (ViewTreeObserver.OnPreDrawListener) objectRef.element);
    }
}
