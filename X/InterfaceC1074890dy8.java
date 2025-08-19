package X;

import android.view.View;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.base.IBaseEmojiView;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.Map;

/* renamed from: X.0dy8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1074890dy8 {
    boolean interceptEmojiClick(String str, int i);

    void onBigEmojiClick(View view, BaseEmoji baseEmoji, int i, int i2, Map<String, ? extends Object> map);

    void onBigEmojiShow(Emoji emoji, int i, int i2);

    void onEmojiClick(String str, int i);

    void onEmojiSearchClick();

    void onSendMsg();

    void searchGifWithWord(IBaseEmojiView iBaseEmojiView, String str, int i, String str2);
}
