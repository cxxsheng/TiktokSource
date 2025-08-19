package com.bytedance.android.livehostapi.business;

import X.InterfaceC1578390r4E;
import android.graphics.drawable.Drawable;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import java.util.List;

@ServiceLookup("com.ss.android.ugc.aweme.live.livehostimpl.LiveHostEmoji")
/* loaded from: classes27.dex */
public interface IMiddleWareHostEmoji extends IService {

    public interface ISelfEmojiListener {
        void onAddSelfEmojis(List<InterfaceC1578390r4E> list, boolean z, String str);

        void onDeleteSelfEmojis(List<InterfaceC1578390r4E> list, boolean z, String str);

        void onGetSelfEmojis(List<InterfaceC1578390r4E> list);
    }

    Drawable getRealDrawable(String str);

    List<BaseEmoji> loadAllBaseEmoji();

    void registerSelfEmojiObserver(ISelfEmojiListener iSelfEmojiListener, String str);

    void unregisterSelfEmojiObserver(String str);
}
