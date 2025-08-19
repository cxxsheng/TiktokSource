package Y;

import android.content.BroadcastReceiver;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.support.DefaultFrameController;
import com.dragon.reader.lib.util.log.LogHelper;
import io.reactivex.functions.Action;

/* loaded from: classes43.dex */
public class AActionS421S0200000_47 implements Action {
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

    public static final void run$0(AActionS421S0200000_47 aActionS421S0200000_47) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver((Context) aActionS421S0200000_47.l0, (BroadcastReceiver) aActionS421S0200000_47.l1);
    }

    public static final void run$1(AActionS421S0200000_47 aActionS421S0200000_47) {
        LogHelper logHelper = ((DefaultFrameController) aActionS421S0200000_47.l0).getLogHelper();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【加载】章节成功, cid=");
        sb.append(((IDragonPage) aActionS421S0200000_47.l1).getChapterId());
        logHelper.info(StringBuilderCache.release(sb));
    }

    public AActionS421S0200000_47(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
