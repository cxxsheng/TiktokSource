package Y;

import X.C2215611Bgq;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.interfaces.IReaderConfig;
import com.dragon.reader.lib.model.DataResult;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.support.DefaultFrameController;
import com.dragon.reader.lib.support.navigation.IRedirectProcessor;
import com.dragon.reader.lib.util.log.LogHelper;
import io.reactivex.Completable;
import io.reactivex.functions.Function;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class AFunctionS471S0200000_47 implements Function {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Function
    public final Object apply(Object obj) {
        switch (this.$t) {
            case 0:
                return apply$0(this, obj);
            case 1:
                return apply$1(this, obj);
            default:
                return null;
        }
    }

    public static final Object apply$0(AFunctionS471S0200000_47 aFunctionS471S0200000_47, Object obj) {
        Throwable th = (Throwable) obj;
        IRedirectProcessor iRedirectProcessor = (IRedirectProcessor) aFunctionS471S0200000_47.l1;
        if (iRedirectProcessor instanceof C2215611Bgq) {
            ((DefaultFrameController) aFunctionS471S0200000_47.l0).compareAndSetRedirectModel(null, ((C2215611Bgq) iRedirectProcessor).LIZJ);
        }
        return new DataResult(null, th);
    }

    public static final Object apply$1(AFunctionS471S0200000_47 aFunctionS471S0200000_47, Object obj) {
        LogHelper logHelper = ((DefaultFrameController) aFunctionS471S0200000_47.l0).getLogHelper();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("准备附近数据 current = ");
        sb.append((IDragonPage) aFunctionS471S0200000_47.l1);
        sb.append(" 被中断了，turnMode = ");
        IReaderConfig readerConfig = ((DefaultFrameController) aFunctionS471S0200000_47.l0).getClient().getReaderConfig();
        Intrinsics.checkExpressionValueIsNotNull(readerConfig, "client.readerConfig");
        sb.append(readerConfig.getPageTurnMode());
        sb.append(", error = ");
        sb.append(Log.getStackTraceString((Throwable) obj));
        logHelper.warn(StringBuilderCache.release(sb));
        return Completable.complete();
    }

    public AFunctionS471S0200000_47(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
