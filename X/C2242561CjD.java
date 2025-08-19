package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.interaction.api.mentionfeed.IMentionFeedService;
import com.ss.android.ugc.aweme.interaction.mention.feed.service.MentionFeedServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CjD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242561CjD implements IMentionFeedService {
    public static final C2242561CjD LIZIZ = new C2242561CjD();
    public final /* synthetic */ IMentionFeedService LIZ = MentionFeedServiceImpl.LIZ();

    @Override // com.ss.android.ugc.aweme.interaction.api.mentionfeed.IMentionFeedService
    public final void LIZJ(Context context, Bundle bundle, String uid, String secUid, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        this.LIZ.LIZJ(context, bundle, uid, secUid, i);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mentionfeed.IMentionFeedService
    public final void LIZLLL(String str, String str2) {
        this.LIZ.LIZLLL(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mentionfeed.IMentionFeedService
    public final void LJ(FragmentActivity context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.LIZ.LJ(context, bundle);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mentionfeed.IMentionFeedService
    public final void LJFF(Context context, Bundle bundle, String aid, User fromUser, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(fromUser, "fromUser");
        this.LIZ.LJFF(context, bundle, aid, fromUser, i);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mentionfeed.IMentionFeedService
    public final void LJI(Integer num, Integer num2, C412990G1e c412990G1e) {
        this.LIZ.LJI(num, num2, c412990G1e);
    }

    @Override // com.ss.android.ugc.aweme.interaction.api.mentionfeed.IMentionFeedService
    public final void LJII(FragmentActivity context, Bundle bundle, String aid, User fromUser, String cid) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(fromUser, "fromUser");
        Intrinsics.checkNotNullParameter(cid, "cid");
        this.LIZ.LJII(context, bundle, aid, fromUser, cid);
    }
}
