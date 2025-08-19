package com.bytedance.android.live.base.model.emoji;

import java.util.List;

/* loaded from: classes.dex */
public interface ISelfEmojiListener {
    void onAddSelfEmojis(List<Object> list, boolean z, String str);

    void onDeleteSelfEmojis(List<Object> list, boolean z, String str);

    void onGetSelfEmojis(List<Object> list);
}
