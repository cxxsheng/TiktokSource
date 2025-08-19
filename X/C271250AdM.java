package X;

import androidx.recyclerview.widget.DiffUtil;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomBaseDynamicEmoji;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDummyEmoji;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AdM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C271250AdM extends DiffUtil.Callback {
    public final List<? extends TalkRoomBaseDynamicEmoji> a;
    public final List<? extends TalkRoomBaseDynamicEmoji> b;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        List<? extends TalkRoomBaseDynamicEmoji> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C271250AdM(List<? extends TalkRoomBaseDynamicEmoji> list, List<? extends TalkRoomBaseDynamicEmoji> newDatas) {
        Intrinsics.checkNotNullParameter(newDatas, "newDatas");
        this.a = list;
        this.b = newDatas;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji;
        List<? extends TalkRoomBaseDynamicEmoji> list = this.a;
        if (list != null) {
            talkRoomBaseDynamicEmoji = list.get(i);
        } else {
            talkRoomBaseDynamicEmoji = null;
        }
        TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji2 = this.b.get(i2);
        if (talkRoomBaseDynamicEmoji2 != null) {
            if (talkRoomBaseDynamicEmoji == null || talkRoomBaseDynamicEmoji.type != talkRoomBaseDynamicEmoji2.type) {
                return false;
            }
            if ((talkRoomBaseDynamicEmoji instanceof TalkRoomDummyEmoji) || (talkRoomBaseDynamicEmoji2 instanceof TalkRoomDummyEmoji) || talkRoomBaseDynamicEmoji.emojiId == talkRoomBaseDynamicEmoji2.emojiId) {
                return true;
            }
            return false;
        }
        if (talkRoomBaseDynamicEmoji2 == talkRoomBaseDynamicEmoji) {
            return true;
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji;
        IImageModel iImageModelEmojiImage;
        List<? extends TalkRoomBaseDynamicEmoji> list = this.a;
        if (list != null) {
            talkRoomBaseDynamicEmoji = list.get(i);
        } else {
            talkRoomBaseDynamicEmoji = null;
        }
        TalkRoomBaseDynamicEmoji talkRoomBaseDynamicEmoji2 = this.b.get(i2);
        if ((talkRoomBaseDynamicEmoji instanceof TalkRoomDummyEmoji) && (talkRoomBaseDynamicEmoji2 instanceof TalkRoomDummyEmoji)) {
            return true;
        }
        if (talkRoomBaseDynamicEmoji2 != null) {
            if (talkRoomBaseDynamicEmoji != null && !(talkRoomBaseDynamicEmoji instanceof TalkRoomDummyEmoji) && !(talkRoomBaseDynamicEmoji2 instanceof TalkRoomDummyEmoji) && Intrinsics.areEqual(talkRoomBaseDynamicEmoji.emojiName, talkRoomBaseDynamicEmoji2.emojiName) && (iImageModelEmojiImage = talkRoomBaseDynamicEmoji.emojiImage()) != null && iImageModelEmojiImage.equalsOnlyUri(talkRoomBaseDynamicEmoji2.emojiImage())) {
                return true;
            }
            return false;
        }
        if (talkRoomBaseDynamicEmoji2 == talkRoomBaseDynamicEmoji) {
            return true;
        }
        return false;
    }
}
