package X;

import com.bytedance.android.live.api.IBaseUseHonor;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0raG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1598250raG extends AbstractC1599010rbU<C1598160ra7> {
    public final Deque<C1598160ra7> LIZJ;

    @Override // X.AbstractC1599010rbU
    public final Queue<C1598160ra7> LJII() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0ra7, java.lang.Object] */
    @Override // X.AbstractC1599010rbU
    public final C1598160ra7 LJIIIZ() {
        return ((LinkedList) this.LIZJ).pollFirst();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1598250raG(InterfaceC1599000rbT<C1598160ra7> danmakuReceiver) {
        super(danmakuReceiver);
        Intrinsics.checkNotNullParameter(danmakuReceiver, "danmakuReceiver");
        this.LIZJ = new LinkedList();
    }

    @Override // X.AbstractC1599010rbU
    public final void LJ(C1598160ra7 danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        ((LinkedList) this.LIZJ).add(danmaku);
        LJIIJ();
    }

    @Override // X.AbstractC1599010rbU
    public final void LIZIZ(C1598160ra7 c1598160ra7, InterfaceC1598320raN<C1598160ra7> notifier) {
        IBaseUseHonor userHonor;
        IImageModel honorBuffBadge;
        C1598160ra7 data = c1598160ra7;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(notifier, "notifier");
        IBaseUser user = data.LIZ.getUser();
        if (user != null && (userHonor = user.getUserHonor()) != null && (honorBuffBadge = userHonor.getHonorBuffBadge()) != null && honorBuffBadge.isValid()) {
            data.LIZ.setBadgeDrawable(LiveImageUtils.LJ(true, honorBuffBadge));
            if (honorBuffBadge.getHeight() > 0 && honorBuffBadge.getWidth() > 0) {
                data.LIZ.setBadgeHeight(C1621630sBy.LIZJ(honorBuffBadge.getHeight()));
                data.LIZ.setBadgeWidth(C1621630sBy.LIZJ(honorBuffBadge.getWidth()));
            } else {
                data.LIZ.setBadgeHeight(C1621630sBy.LIZJ(16.0f));
                data.LIZ.setBadgeWidth(C1621630sBy.LIZJ(32.0f));
            }
            notifier.LIZ(data);
            return;
        }
        notifier.LIZ(data);
    }
}
