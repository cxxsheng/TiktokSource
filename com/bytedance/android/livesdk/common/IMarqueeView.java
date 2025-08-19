package com.bytedance.android.livesdk.common;

import android.graphics.Paint;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public interface IMarqueeView {

    /* loaded from: classes12.dex */
    public interface MarqueeCallback {
        void onEnd();

        void onStart();
    }

    void cancelAnimation();

    View getA11yDescView();

    String getContent();

    String getOriginText();

    Paint getPaint();

    void scrollToOrigin();

    void setIncludeFontPadding(boolean z);

    void setMaxWidth(int i);

    void setScrollEnd(boolean z);

    void setSpeed(int i);

    void setTextColor(int i);

    void setTextSize(int i, float f);

    void setTextWithEllipsis(String str);

    void setTextWithEllipsisImmediately(String str);

    void setTextWithFading(String str);

    void setTextWithFadingMode(String str);

    void startMarqueeIfNeed(MarqueeCallback marqueeCallback);

    void startMarqueeIfNeed(Function1<? super Boolean, Unit> function1);

    void textNeedLeftEdge(boolean z);
}
