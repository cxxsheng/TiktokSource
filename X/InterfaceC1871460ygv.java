package X;

import android.graphics.Typeface;
import com.bytedance.locallife.tempo2.log.LogMonitor;

/* renamed from: X.0ygv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public interface InterfaceC1871460ygv extends InterfaceC1871030ygE {
    void LJIILJJIL(boolean z);

    void LJIILL(String str, LogMonitor logMonitor);

    int getMeasureHeight();

    int getMeasureWidth();

    CharSequence getText();

    void measure(int i, int i2);

    void setFontScale(float f);

    void setFontSize(float f);

    void setFontWeight(String str);

    void setHasClickSpan(boolean z);

    void setMaxLines(int i);

    void setShaderDrawer(InterfaceC1872950yjK interfaceC1872950yjK);

    void setText(CharSequence charSequence);

    void setTextAlign(String str);

    void setTextColor(int i);

    void setTextDecoration(String str);

    void setTextOverFlow(String str);

    void setTypeface(Typeface typeface);

    void setVisibility(int i);
}
