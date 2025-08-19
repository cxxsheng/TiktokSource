package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712060uXp extends IMMobEvent {
    public final String LJI;
    public final String LJII;

    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727580uwr
    public final void report() {
        LIZJ("notice_type", this.LJI);
        LIZJ("action_type", this.LJII);
        String uid = PlatformAbility.LIZIZ.getAccount().getCurUser().getUid();
        if (uid == null) {
            uid = "";
        }
        LIZJ("user_id", uid);
        super.report();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1712060uXp(String cid, String noticeType, String actionType) {
        super("chat_bubble_notice", null, null, 6);
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(noticeType, "noticeType");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        this.LJI = noticeType;
        this.LJII = actionType;
        C1711890uXY c1711890uXYLJFF = C1754270vdu.LIZIZ().LJFF(cid);
        c1711890uXYLJFF.LIZLLL = true;
        LJ(c1711890uXYLJFF);
    }
}
