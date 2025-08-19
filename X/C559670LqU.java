package X;

import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;

/* renamed from: X.0LqU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C559670LqU extends AbstractC1857320yK7 {
    public long LIZJ;
    public long LIZLLL;
    public String LJ;
    public String LJFF;
    public UrlModel LJI;
    public boolean LJII;
    public final int LJIIIIZZ;
    public int LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public long LJIIL;
    public IMUser LJIILIIL;
    public ConversationCoreInfo LJIILJJIL;
    public int LJIILL;
    public String LJIILLIIL;
    public C0MF3 LJIIZILJ;
    public boolean LJIJ;
    public int LJIJI;

    public C559670LqU() {
        int i = IMEnum.ConversationType.SINGLE_CHAT;
        this.LJIIIIZZ = i;
        this.LJIIIZ = i;
    }

    public final Integer LIZIZ() {
        if (this.LJIIL > 0) {
            return Integer.valueOf((int) ((System.currentTimeMillis() - this.LJIIL) / 60000));
        }
        return null;
    }

    public final String toString() {
        String simpleString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConversationResult(conversationId=");
        sb.append(this.LJ);
        sb.append(", showType=");
        sb.append(this.LJIIIIZZ);
        sb.append(", conversationType=");
        sb.append(this.LJIIIZ);
        sb.append(", uid=");
        sb.append(this.LJIIJ);
        sb.append(", secUid=");
        sb.append(this.LJIIJJI);
        sb.append(", activeTs=");
        sb.append(this.LJIIL);
        sb.append(", user=");
        IMUser iMUser = this.LJIILIIL;
        String name = null;
        if (iMUser != null) {
            simpleString = iMUser.toSimpleString();
        } else {
            simpleString = null;
        }
        sb.append(simpleString);
        sb.append(", groupName=");
        ConversationCoreInfo conversationCoreInfo = this.LJIILJJIL;
        if (conversationCoreInfo != null) {
            name = conversationCoreInfo.getName();
        }
        sb.append(name);
        sb.append(", lastMsgOrderIndex=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
