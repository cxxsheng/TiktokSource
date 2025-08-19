package com.bytedance.android.live.core.widget.text;

/* loaded from: classes27.dex */
public interface ILiveSpan {

    /* renamed from: com.bytedance.android.live.core.widget.text.ILiveSpan$-CC, reason: invalid class name */
    /* loaded from: classes45.dex */
    public final /* synthetic */ class CC {
        public static boolean $default$canIgnoreEmojiSpanReplace(ILiveSpan iLiveSpan) {
            return false;
        }
    }

    int LIZ();

    boolean canIgnoreEmojiSpanReplace();

    String getDesc();
}
