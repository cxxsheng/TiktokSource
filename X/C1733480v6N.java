package X;

import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v6N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1733480v6N {
    public final ConcurrentHashMap<String, Long> LIZ;
    public final ConcurrentHashMap<String, GroupActiveInfo> LIZIZ;
    public final ConcurrentHashMap<String, Long> LIZJ;

    public /* synthetic */ C1733480v6N(ConcurrentHashMap concurrentHashMap, ConcurrentHashMap concurrentHashMap2) {
        this(concurrentHashMap, concurrentHashMap2, new ConcurrentHashMap());
    }

    public C1733480v6N(ConcurrentHashMap<String, Long> result, ConcurrentHashMap<String, GroupActiveInfo> conversation, ConcurrentHashMap<String, Long> notFriendResult) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(notFriendResult, "notFriendResult");
        this.LIZ = result;
        this.LIZIZ = conversation;
        this.LIZJ = notFriendResult;
    }
}
