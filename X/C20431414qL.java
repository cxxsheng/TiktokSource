package X;

import com.bytedance.im.core.model.Member;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.14qL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20431414qL {

    @SerializedName("user_id")
    public Long LIZ;

    @SerializedName("sec_uid")
    public String LIZIZ;

    @SerializedName("im_user_info")
    public IMUser LIZJ;

    @SerializedName("sort_order")
    public Long LIZLLL;

    @SerializedName("role")
    public Integer LJ;

    @SerializedName(MiPushMessage.KEY_ALIAS)
    public String LJFF;

    public final Long LIZIZ() {
        return this.LIZ;
    }

    public final IMMember LIZ() {
        long jLongValue;
        int iIntValue;
        IMMember iMMember = new IMMember();
        iMMember.setImUser(this.LIZJ);
        Member member = new Member();
        Long l = this.LIZ;
        long jLongValue2 = 0;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        member.setUid(jLongValue);
        member.setSecUid(this.LIZIZ);
        Long l2 = this.LIZLLL;
        if (l2 != null) {
            jLongValue2 = l2.longValue();
        }
        member.setSortOrder(jLongValue2);
        member.setAlias(this.LJFF);
        Integer num = this.LJ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        member.setRole(iIntValue);
        iMMember.setMember(member);
        return iMMember;
    }
}
