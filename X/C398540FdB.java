package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.group.viewmodel.RecommendGroupInviteViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FdB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398540FdB implements C1GP7 {
    public final /* synthetic */ RecommendGroupInviteViewModel LIZ;

    @Override // X.C1GP7
    public final void LIZLLL() {
    }

    @Override // X.C1GP7
    public final void LJ() {
    }

    @Override // X.C1GP7
    public final TimeUnit LIZJ() {
        return TimeUnit.HOURS;
    }

    @Override // X.C1GP7
    public final Long LIZ() {
        return 24L;
    }

    @Override // X.C1GP7
    public final Long LIZIZ() {
        return Long.MAX_VALUE;
    }

    @Override // X.C1GP7
    public final void onFail() {
        this.LIZ.Zk1().setValue(2);
    }

    @Override // X.C1GP7
    public final boolean show() {
        this.LIZ.Zk1().setValue(1);
        return false;
    }

    @Override // X.C1GP7
    public final String getKey() {
        String conversationId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RECOMMEND_INVITE_FREQUENCY_KEY_");
        SessionInfo sessionInfo = this.LIZ.d;
        if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
            conversationId = "";
        }
        sb.append(conversationId);
        return StringBuilderCache.release(sb);
    }

    public C398540FdB(RecommendGroupInviteViewModel recommendGroupInviteViewModel) {
        this.LIZ = recommendGroupInviteViewModel;
    }

    @Override // X.C1GP7
    public final void LJFF(C1GPA storageModel) {
        Intrinsics.checkNotNullParameter(storageModel, "storageModel");
    }
}
