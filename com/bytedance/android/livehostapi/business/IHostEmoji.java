package com.bytedance.android.livehostapi.business;

import android.content.Context;
import com.bytedance.android.livehostapi.business.model.emoji.SelfEmoji;

/* loaded from: classes44.dex */
public interface IHostEmoji extends IMiddleWareHostEmoji {
    void addSelfEmoji(Context context, SelfEmoji selfEmoji);

    void manageSelfEmoji(Context context);

    void previewSelfEmoji(Context context, SelfEmoji selfEmoji);
}
