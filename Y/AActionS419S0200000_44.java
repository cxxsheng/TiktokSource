package Y;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.textweblinkcard.TextWebLinkCardCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.weblink.TextWebLinkCardViewHolder;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImUrlParseToVideoExp;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import io.reactivex.functions.Action;

/* loaded from: classes40.dex */
public class AActionS419S0200000_44 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public static final void run$0(AActionS419S0200000_44 aActionS419S0200000_44) {
        if (ImUrlParseToVideoExp.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TextWebLinkCardViewHolder remove req ");
            sb.append(((Message) aActionS419S0200000_44.l0).getMsgId());
            IMLog.LIZ(StringBuilderCache.release(sb));
            ((TextWebLinkCardCellUI) aActionS419S0200000_44.l1).parseRequestCtrMap.remove(Long.valueOf(((Message) aActionS419S0200000_44.l0).getMsgId()));
        }
    }

    public static final void run$1(AActionS419S0200000_44 aActionS419S0200000_44) {
        if (ImUrlParseToVideoExp.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TextWebLinkCardViewHolder remove req ");
            sb.append(((Message) aActionS419S0200000_44.l0).getMsgId());
            IMLog.LIZ(StringBuilderCache.release(sb));
            ((TextWebLinkCardViewHolder) aActionS419S0200000_44.l1).X4.remove(Long.valueOf(((Message) aActionS419S0200000_44.l0).getMsgId()));
        }
    }

    public AActionS419S0200000_44(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
