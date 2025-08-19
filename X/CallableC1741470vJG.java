package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataRepository;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;

/* renamed from: X.0vJG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class CallableC1741470vJG<V> implements Callable {
    public static final CallableC1741470vJG<V> a = new CallableC1741470vJG<>();

    @Override // java.util.concurrent.Callable
    public final Object call() {
        CopyOnWriteArrayList<Emoji> copyOnWriteArrayList = SelfEmojiDataRepository.f9692m;
        if (!(!copyOnWriteArrayList.isEmpty()) && !((ArrayList) SelfEmojiDataRepository.h).isEmpty()) {
            SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
            List listLIZJ = C2177331A3c.LIZJ(Emoji.class, SelfEmojiDataRepository.LJ());
            copyOnWriteArrayList.clear();
            copyOnWriteArrayList.addAll(listLIZJ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EmoticonSourceManager 收藏表情数据本地拉取, size = ");
            sb.append(copyOnWriteArrayList.size());
            IMLog.i("SelfEmojiDataRepository", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }
}
