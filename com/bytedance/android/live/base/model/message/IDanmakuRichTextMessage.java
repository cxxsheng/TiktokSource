package com.bytedance.android.live.base.model.message;

import android.text.Spannable;

/* loaded from: classes27.dex */
public interface IDanmakuRichTextMessage extends IRichTextMessage {
    String getDefaultContent();

    Spannable getRenderSpan();

    IText getRichTextContent();

    void setRenderSpan(Spannable spannable);
}
