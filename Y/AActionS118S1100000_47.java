package Y;

import X.C2216651BiW;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.pager.FramePager;
import com.dragon.reader.lib.support.DefaultFrameController;
import com.dragon.reader.lib.util.ReaderLog;
import com.dragon.reader.lib.util.log.LogHelper;
import io.reactivex.functions.Action;

/* loaded from: classes43.dex */
public class AActionS118S1100000_47 implements Action {
    public final int $t;
    public Object l1;
    public String s0;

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

    public static final void run$1(AActionS118S1100000_47 aActionS118S1100000_47) {
        ((C2216651BiW) aActionS118S1100000_47.l1).LIZLLL.remove(aActionS118S1100000_47.s0);
    }

    public static final void run$0(AActionS118S1100000_47 aActionS118S1100000_47) {
        FramePager framePager = ((DefaultFrameController) aActionS118S1100000_47.l1).getFramePager();
        framePager.getClass();
        ReaderLog.info("MarkingHelper", "业务取消选中状态", new Object[0]);
        framePager.j.LJIIZILJ();
        ((DefaultFrameController) aActionS118S1100000_47.l1).getClient().getRawDataObservable().dispatch(new Object() { // from class: X.1Bhr
        });
        LogHelper logHelper = ((DefaultFrameController) aActionS118S1100000_47.l1).getLogHelper();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【重载】章节成功, cid=");
        sb.append(aActionS118S1100000_47.s0);
        logHelper.info(StringBuilderCache.release(sb));
    }

    public AActionS118S1100000_47(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
