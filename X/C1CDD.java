package X;

import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.AdCallback;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.IAdInterceptor;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.IAdOperateInterceptor;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.IInterceptorCleaner;
import com.bytedance.minigame.merge.appbase.service.protocol.ad.model.GameAdModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;

/* renamed from: X.1CDD, reason: invalid class name */
/* loaded from: classes43.dex */
public class C1CDD implements IAdOperateInterceptor, IInterceptorCleaner {
    public final Map<String, IAdInterceptor> LIZ = new ConcurrentHashMap();
    public final /* synthetic */ C1CDC LIZIZ;

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.IAdResultCallback
    public final void adLoaded(String str) {
        cleanInterceptor(str);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.IInterceptorCleaner
    public final void cleanInterceptor(String str) {
        ((ConcurrentHashMap) this.LIZ).remove(str);
    }

    public C1CDD(C1CDC c1cdc) {
        this.LIZIZ = c1cdc;
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.IAdOperateCallback
    public final boolean operate(GameAdModel gameAdModel, AdCallback<?> adCallback, String str) {
        IAdInterceptor iAdInterceptor = (IAdInterceptor) ((ConcurrentHashMap) this.LIZ).get(str);
        if (iAdInterceptor == null || !str.equals(iAdInterceptor.getAdType())) {
            return false;
        }
        return iAdInterceptor.operate(gameAdModel, adCallback, str);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ad.callback.IAdResultCallback
    public final Pair<Boolean, IAdInterceptor> fail(int i, String str, String str2, GameAdModel gameAdModel, Runnable runnable) {
        List<IAdInterceptor> list = this.LIZIZ.LIZIZ;
        IAdInterceptor iAdInterceptor = null;
        if (list != null && ((ArrayList) list).size() != 0) {
            int i2 = 0;
            boolean zIntercept = false;
            while (true) {
                if (i2 < ((ArrayList) this.LIZIZ.LIZIZ).size()) {
                    IAdInterceptor iAdInterceptor2 = (IAdInterceptor) ((ArrayList) this.LIZIZ.LIZIZ).get(i2);
                    if (str2.equals(iAdInterceptor2.getAdType()) && (zIntercept = iAdInterceptor2.intercept(i, str, gameAdModel, runnable))) {
                        iAdInterceptor = iAdInterceptor2;
                        ((ConcurrentHashMap) this.LIZ).put(str2, iAdInterceptor);
                        break;
                    }
                    i2++;
                } else {
                    cleanInterceptor(str2);
                    break;
                }
            }
            return new Pair<>(Boolean.valueOf(zIntercept), iAdInterceptor);
        }
        return new Pair<>(Boolean.FALSE, null);
    }
}
