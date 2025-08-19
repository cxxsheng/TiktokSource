package Y;

import X.C2216161Bhj;
import X.C2216181Bhl;
import X.C2216651BiW;
import X.C2216661BiX;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.drawlevel.view.AbsReaderLayout;
import com.dragon.reader.lib.model.DataResult;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.support.DefaultFrameController;
import com.dragon.reader.lib.support.framechange.IFrameChange;
import com.dragon.reader.lib.util.log.LogHelper;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class AConsumerS291S0200000_47 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
        }
    }

    public static final void accept$3(AConsumerS291S0200000_47 aConsumerS291S0200000_47, Object obj) {
        Throwable it = (Throwable) obj;
        C2216651BiW c2216651BiW = (C2216651BiW) aConsumerS291S0200000_47.l0;
        C2216661BiX c2216661BiX = (C2216661BiX) aConsumerS291S0200000_47.l1;
        Intrinsics.checkExpressionValueIsNotNull(it, "it");
        c2216651BiW.LJI(c2216661BiX, it);
    }

    public static final void accept$0(AConsumerS291S0200000_47 aConsumerS291S0200000_47, Object obj) {
        Integer num = (Integer) obj;
        if (num.intValue() > 0) {
            AbsReaderLayout absReaderLayout = (AbsReaderLayout) aConsumerS291S0200000_47.l1;
            num.intValue();
            absReaderLayout.getClass();
            ((ReaderClient) aConsumerS291S0200000_47.l0).getReaderConfig().setConcaveHeight(num.intValue());
            ((AbsReaderLayout) aConsumerS291S0200000_47.l1).onFixConcave(num.intValue());
        }
    }

    public static final void accept$2(AConsumerS291S0200000_47 aConsumerS291S0200000_47, Object obj) {
        LogHelper logHelper = ((DefaultFrameController) aConsumerS291S0200000_47.l0).getLogHelper();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("开始【加载】章节, cid=");
        sb.append(((IDragonPage) aConsumerS291S0200000_47.l1).getChapterId());
        logHelper.info(StringBuilderCache.release(sb));
    }

    public static final void accept$1(AConsumerS291S0200000_47 aConsumerS291S0200000_47, Object obj) {
        String chapterId;
        DataResult<IDragonPage> dataResult = (DataResult) obj;
        IDragonPage iDragonPage = dataResult.data;
        LogHelper logHelper = ((DefaultFrameController) aConsumerS291S0200000_47.l0).getLogHelper();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[dispatchLoadingTask]accept ");
        Integer numValueOf = null;
        if (iDragonPage != null) {
            chapterId = iDragonPage.getChapterId();
        } else {
            chapterId = null;
        }
        sb.append(chapterId);
        sb.append(',');
        if (iDragonPage != null) {
            numValueOf = Integer.valueOf(iDragonPage.getIndex());
        }
        sb.append(numValueOf);
        sb.append(' ');
        sb.append((IFrameChange) aConsumerS291S0200000_47.l1);
        logHelper.info(StringBuilderCache.release(sb));
        ((DefaultFrameController) aConsumerS291S0200000_47.l0).disposeLoadingTaskResult(dataResult, (IFrameChange) aConsumerS291S0200000_47.l1);
        DefaultFrameController defaultFrameController = (DefaultFrameController) aConsumerS291S0200000_47.l0;
        C2216181Bhl c2216181Bhl = new C2216181Bhl();
        defaultFrameController.LJIIZILJ();
        defaultFrameController.getClient().getRawDataObservable().dispatch(c2216181Bhl);
        DefaultFrameController defaultFrameController2 = (DefaultFrameController) aConsumerS291S0200000_47.l0;
        defaultFrameController2.dispatchFrameReset(new C2216161Bhj(defaultFrameController2.LJIILIIL()[1], (IFrameChange) aConsumerS291S0200000_47.l1));
    }

    public AConsumerS291S0200000_47(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l0 = obj2;
    }
}
