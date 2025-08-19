package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.interaction.api.mention.unreadmention.IUnreadMentionService;
import com.ss.android.ugc.aweme.interaction.mention.unreadmention.UnreadMentionServiceImpl;
import com.ss.ugc.aweme.FastReplyComment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dvC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1073070dvC implements IUnreadMentionService {
    public static final C1073070dvC LIZIZ = new C1073070dvC();
    public final /* synthetic */ IUnreadMentionService LIZ;

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.unreadmention.IUnreadMentionService
    public final boolean LIZ(Aweme aweme, String str) {
        return this.LIZ.LIZ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.unreadmention.IUnreadMentionService
    public final FastReplyComment LIZIZ(Aweme aweme) {
        return this.LIZ.LIZIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.unreadmention.IUnreadMentionService
    public final void LIZJ(C1073060dvB param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ.LIZJ(param);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mention.unreadmention.IUnreadMentionService
    public final RelationLabelUser LIZLLL(Aweme aweme) {
        return this.LIZ.LIZLLL(aweme);
    }

    public C1073070dvC() {
        IUnreadMentionService iUnreadMentionServiceLJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUnreadMentionService.class, false);
        if (serviceFromMap != null) {
            iUnreadMentionServiceLJ = (IUnreadMentionService) serviceFromMap;
        } else {
            iUnreadMentionServiceLJ = UnreadMentionServiceImpl.LJ();
        }
        this.LIZ = iUnreadMentionServiceLJ;
    }
}
