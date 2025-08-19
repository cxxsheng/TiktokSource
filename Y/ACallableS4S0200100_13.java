package Y;

import X.C0MPJ;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ShareMergeMsgDbModel;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes6.dex */
public class ACallableS4S0200100_13 implements Callable {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS4S0200100_13 aCallableS4S0200100_13) {
        List<ShareMergeMsgDbModel> list = (List) aCallableS4S0200100_13.l0;
        long j = aCallableS4S0200100_13.j2;
        ShareMergeDataManager shareMergeDataManager = (ShareMergeDataManager) aCallableS4S0200100_13.l1;
        for (ShareMergeMsgDbModel shareMergeMsgDbModel : list) {
            shareMergeMsgDbModel.setRequestTime(j);
            C0MPJ.LIZ(shareMergeDataManager.LIZ).LIZ(shareMergeMsgDbModel);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS4S0200100_13 aCallableS4S0200100_13) {
        List<Message> list = (List) aCallableS4S0200100_13.l0;
        ShareMergeDataManager shareMergeDataManager = (ShareMergeDataManager) aCallableS4S0200100_13.l1;
        long j = aCallableS4S0200100_13.j2;
        for (Message message : list) {
            shareMergeDataManager.LIZ(message);
            ShareMergeMsgDbModel shareMergeMsgDbModel = new ShareMergeMsgDbModel();
            shareMergeMsgDbModel.setMsgId(message.getMsgId());
            shareMergeMsgDbModel.setCardConversationId(shareMergeDataManager.LIZJ);
            shareMergeMsgDbModel.setMsg(message);
            shareMergeMsgDbModel.setCreateTime(message.getCreatedAt());
            shareMergeMsgDbModel.setRequestTime(j);
            shareMergeMsgDbModel.LJFF = shareMergeDataManager.LIZ.getMsgId();
            C0MPJ.LIZ(shareMergeDataManager.LIZ).LIZ(shareMergeMsgDbModel);
        }
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACallableS4S0200100_13(long r2, com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager r4, java.util.List r5, int r6) {
        /*
            r1 = this;
            r1.$t = r6
            if (r6 == 0) goto Lf
            r0 = r1
            r0.l0 = r5
            r0.j2 = r2
            r0.l1 = r4
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r5
            r0.l1 = r4
            r0.j2 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS4S0200100_13.<init>(long, com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager, java.util.List, int):void");
    }
}
