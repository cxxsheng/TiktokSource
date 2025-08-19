package X;

import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.Participant;

/* renamed from: X.14mg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final /* synthetic */ class RunnableC20408714mg implements Runnable {
    public final /* synthetic */ Participant a;
    public final /* synthetic */ Member b;

    public /* synthetic */ RunnableC20408714mg(Member member, Participant participant) {
        this.a = participant;
        this.b = member;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Participant participant = this.a;
        Member member = this.b;
        String str = participant.group_symbol;
        if (str != null) {
            member.setGroupSymbol(str);
        }
        String str2 = participant.biz_role;
        if (str2 != null) {
            member.setBizRole(str2);
        }
    }
}
