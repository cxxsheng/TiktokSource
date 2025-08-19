package X;

import com.bytedance.jedi.model.ext.cache.guava.LruCache;
import com.ss.android.ugc.aweme.story.api.model.UserStory;
import com.ss.android.ugc.aweme.story.repo.lifefeed.LifeFeedRepository;
import com.ss.android.ugc.aweme.story.repo.storydetail.UserStoryRepository;

/* renamed from: X.15Ex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20530015Ex {
    public static final AnonymousClass1132 LIZ;
    public static final AnonymousClass1132 LIZIZ;
    public static final UserStoryRepository LIZJ;

    /* JADX WARN: Type inference failed for: r1v0, types: [X.1132] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.1132] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0lda] */
    static {
        ?? r3 = new LruCache<String, UserStory>() { // from class: X.0lda
        };
        ?? r2 = new C346040Dah<UserStory>() { // from class: X.1132
        };
        LIZ = r2;
        ?? r1 = new C346040Dah<UserStory>() { // from class: X.1132
        };
        LIZIZ = r1;
        new LifeFeedRepository(r2, r3);
        new LifeFeedRepository(r1, r3);
        LIZJ = new UserStoryRepository(r3);
    }
}
