package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataOperationHelper;
import com.ss.android.ugc.aweme.emoji.model.EmojiResponse;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApi;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vJL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class RunnableC1741520vJL implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ long a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Map<String, String> f;
    public final /* synthetic */ String g;
    public final /* synthetic */ boolean h;

    public RunnableC1741520vJL(int i, long j, long j2, String str, String str2, String str3, Map map, boolean z) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = j2;
        this.e = i;
        this.f = map;
        this.g = str3;
        this.h = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        EmojiApi emojiApi = EmojiApiUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(this.a);
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        String str2 = this.b;
        String str3 = this.c;
        long j = this.d;
        int i = this.e;
        Map<String, String> map = this.f;
        String str4 = "";
        if (map == null || (str = map.get("sticker_info_source")) == null) {
            str = "";
        }
        Observable<EmojiResponse> observableRxCollectEmoji = emojiApi.rxCollectEmoji(1, strRelease, str2, str3, j, i, str);
        Intrinsics.checkNotNullExpressionValue(observableRxCollectEmoji, "rxCollectEmoji(...)");
        String str5 = this.g;
        if (str5 != null) {
            str4 = str5;
        }
        SelfEmojiDataOperationHelper.LJII(observableRxCollectEmoji, str4, this.h, this.f);
    }
}
