package X;

import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataRepository;

/* renamed from: X.0vJR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741580vJR<TTaskResult, TContinuationResult> implements Continuation {
    public static final C1741580vJR<TTaskResult, TContinuationResult> a = new C1741580vJR<>();

    @Override // bolts.Continuation
    public final Object then(Task task) {
        SelfEmojiDataRepository.a.onGetSelfEmojis(null);
        return null;
    }
}
