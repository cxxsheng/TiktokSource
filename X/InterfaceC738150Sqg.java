package X;

import android.content.Context;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.gamora.editor.v2.sticker.interact2.runtime.sticker.hashtag.HashTagSticker;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Sqg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC738150Sqg extends InterfaceC383470Ety, InterfaceC738860Srp, InterfaceC741650SwK {
    C734710Sl8 LJJIIZI();

    List<HashTagSticker> LJLLI();

    void LLLJ(String str);

    HashTagSticker V3(HashTagSticker hashTagSticker, HashtagStruct hashtagStruct);

    int getType();

    void mK0(HashTagSticker hashTagSticker);

    void to0(HashTagSticker hashTagSticker, boolean z);

    HashTagSticker wi0(Context context, HashtagStruct hashtagStruct, StickerMobParams stickerMobParams, String str, Function1<? super C733290Siq, C733290Siq> function1);

    void zc1(HashTagSticker hashTagSticker, boolean z);
}
