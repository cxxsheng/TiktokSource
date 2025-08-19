package X;

import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataRepository;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0vJN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class RunnableC1741540vJN implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List<Emoji> d;

    public RunnableC1741540vJN(int i, String str, List list, boolean z) {
        this.a = i;
        this.b = z;
        this.c = str;
        this.d = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 1:
                SelfEmojiDataRepository.a.y3(SelfEmojiDataRepository.f9692m, (Emoji) CollectionsKt___CollectionsKt.firstOrNull((List) this.d), this.b, this.c);
                break;
            case 2:
                SelfEmojiDataRepository.a.LLZZ(this.c, SelfEmojiDataRepository.f9692m, this.b);
                break;
            case 3:
                SelfEmojiDataRepository.a.l(this.c, SelfEmojiDataRepository.f9692m, this.b);
                break;
            case 4:
                SelfEmojiDataRepository.a.onGetSelfEmojis(SelfEmojiDataRepository.f9692m);
                break;
            case 5:
                SelfEmojiDataRepository selfEmojiDataRepository = SelfEmojiDataRepository.a;
                CopyOnWriteArrayList<Emoji> copyOnWriteArrayList = SelfEmojiDataRepository.f9692m;
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) this.d);
                selfEmojiDataRepository.p(this.c, this.b, copyOnWriteArrayList, mutableList);
                break;
            case 6:
                SelfEmojiDataRepository.a.C3(this.c, SelfEmojiDataRepository.f9692m, this.b);
                break;
        }
    }
}
