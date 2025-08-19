package X;

import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.common.keyboard.KeyBoardResult;

/* renamed from: X.1HU9, reason: invalid class name */
/* loaded from: classes48.dex */
public interface C1HU9 {
    KeyBoardResult afterDraw(Context context, ViewGroup viewGroup);

    KeyBoardResult afterLayout(Context context, ViewGroup viewGroup, int i, int i2, int i3, int i4);

    KeyBoardResult onBeforeMeasure(Context context, int i);
}
