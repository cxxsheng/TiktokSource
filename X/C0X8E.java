package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0X8E, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X8E {
    public static C0XAQ LIZ(String str) {
        DanmakuStruct danmakuStruct = new DanmakuStruct(null, null, null, 0L, null, 0, 0, 0, 0L, false, 0.0d, 0L, null, true, CollectionsKt__CollectionsKt.emptyList(), false);
        danmakuStruct.setOffsetTime(8000L);
        danmakuStruct.setText(str);
        danmakuStruct.setDanmakuTypeBits(2L);
        danmakuStruct.setHasEmoji(false);
        return new C0XAQ(R.drawable.__res_0x7f081ee4, true, danmakuStruct, str, 8000L, C0XA1.LIZLLL(2L), Double.MAX_VALUE, false, CollectionsKt__CollectionsKt.emptyList(), 258);
    }
}
