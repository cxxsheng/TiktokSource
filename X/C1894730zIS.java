package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.TTDelayStateManager;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.urldispatcher.BaseDispatchAction;
import com.bytedance.frameworks.baselib.network.http.util.ProcessUtils;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.ttnet.priority.TTHttpCallPriorityControl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: X.0zIS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1894730zIS extends C1A54 {
    @Override // X.C1A54
    public final void LIZIZ() {
    }

    @Override // X.C1A54
    public final void LIZJ() {
    }

    @Override // X.C1A54
    public final TTHttpCallPriorityControl.ModeType LIZLLL() {
        return TTHttpCallPriorityControl.ModeType.DEFAULT;
    }

    @Override // com.bytedance.retrofit2.ttnet.IHttpCallThrottleControl
    public final void maybeDropRequestOrBlockingDelay(Request request) {
        long jLJ = LJ(request);
        Logger.debug();
        this.LIZ.LJ(request, true, false, jLJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int LJ(Request request) {
        String value;
        BaseDispatchAction.DispatchResultEnum dispatchResultEnum;
        String str;
        int iLIZJ;
        TTDelayStateManager.AppStartState appStartState;
        List<Header> listHeaders = request.headers("x-tt-request-tag");
        if (listHeaders == null || listHeaders.size() < 1 || TextUtils.isEmpty(listHeaders.get(0).getValue())) {
            value = "";
        } else {
            value = listHeaders.get(0).getValue();
        }
        C1894690zIO c1894690zIOLJI = C1894690zIO.LJI();
        String url = request.getUrl();
        c1894690zIOLJI.getClass();
        Logger.debug();
        if (!UrlUtils.isValidUrl(url)) {
            Logger.debug();
            return 0;
        }
        c1894690zIOLJI.LJI.readLock().lock();
        ArrayList arrayList = new ArrayList();
        arrayList.add(0, 0);
        Iterator it = ((ArrayList) c1894690zIOLJI.LJFF).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C02PR c02pr = (C02PR) it.next();
            Logger.debug();
            c02pr.getClass();
            Logger.debug();
            if (c02pr.LIZJ() && !TextUtils.isEmpty(url)) {
                Uri uri = Uri.parse(url);
                if (uri.getHost() != null && c02pr.LIZLLL(uri)) {
                    if (((HashMap) c02pr.LJIIZILJ).isEmpty()) {
                        arrayList.set(0, Integer.valueOf(c02pr.LJI()));
                        Logger.debug();
                        dispatchResultEnum = BaseDispatchAction.DispatchResultEnum.DISPATCH_DELAY;
                    } else if (!TTDelayStateManager.LIZIZ.get()) {
                        Logger.debug();
                        dispatchResultEnum = BaseDispatchAction.DispatchResultEnum.DISPATCH_NONE;
                    } else {
                        if ("".equals(value)) {
                            str = "s=0;p=0";
                        } else {
                            str = value;
                        }
                        HashMap map = new HashMap();
                        ArrayList arrayList2 = new ArrayList();
                        if (!C437290Gya.LIZIZ(str, ";", arrayList2)) {
                            dispatchResultEnum = BaseDispatchAction.DispatchResultEnum.DISPATCH_NONE;
                        } else {
                            Iterator it2 = arrayList2.iterator();
                            while (it2.hasNext()) {
                                Pair pair = (Pair) it2.next();
                                map.put(pair.first, pair.second);
                            }
                            TTDelayStateManager.AppStartState appStartState2 = TTDelayStateManager.AppStartState.NormalStart;
                            String string = Integer.toString(appStartState2.getValue());
                            if (TTDelayStateManager.LIZ != appStartState2) {
                                Logger.debug();
                                int i = C1894740zIT.LIZ[TTDelayStateManager.LIZ.ordinal()];
                                if (i != 1) {
                                    if (i != 2) {
                                        if (i != 3) {
                                            appStartState = TTDelayStateManager.LIZ;
                                        } else {
                                            long j = TTDelayStateManager.LIZJ.get();
                                            if ((System.currentTimeMillis() / 1000) - j > TTDelayStateManager.LJFF.get()) {
                                                TTDelayStateManager.LIZ = appStartState2;
                                            }
                                            appStartState = TTDelayStateManager.LIZ;
                                        }
                                    } else {
                                        long j2 = TTDelayStateManager.LIZJ.get();
                                        if ((System.currentTimeMillis() / 1000) - j2 > TTDelayStateManager.LJ.get()) {
                                            TTDelayStateManager.LIZ = appStartState2;
                                        }
                                        appStartState = TTDelayStateManager.LIZ;
                                    }
                                } else {
                                    long j3 = TTDelayStateManager.LIZJ.get();
                                    if ((System.currentTimeMillis() / 1000) - j3 > TTDelayStateManager.LIZLLL.get()) {
                                        TTDelayStateManager.LIZ = appStartState2;
                                    }
                                    appStartState = TTDelayStateManager.LIZ;
                                }
                                string = Integer.toString(appStartState.getValue());
                            }
                            map.put("s", string);
                            Context context = C1894690zIO.LJI().LIZ;
                            if (context != null) {
                                iLIZJ = ProcessUtils.LIZJ(context);
                            } else {
                                iLIZJ = 1;
                            }
                            map.put("p", Integer.toString(iLIZJ ^ 1));
                            Logger.debug();
                            dispatchResultEnum = BaseDispatchAction.DispatchResultEnum.DISPATCH_DELAY;
                            Iterator it3 = ((HashMap) c02pr.LJIIZILJ).entrySet().iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                Map.Entry entry = (Map.Entry) it3.next();
                                Object obj = map.get(entry.getKey());
                                if (obj == null) {
                                    dispatchResultEnum = BaseDispatchAction.DispatchResultEnum.DISPATCH_NONE;
                                    break;
                                }
                                if (!((Set) entry.getValue()).contains(obj)) {
                                    dispatchResultEnum = BaseDispatchAction.DispatchResultEnum.DISPATCH_NONE;
                                    break;
                                }
                            }
                            if (dispatchResultEnum == BaseDispatchAction.DispatchResultEnum.DISPATCH_DELAY) {
                                arrayList.set(0, Integer.valueOf(c02pr.LJI()));
                            }
                            Logger.debug();
                        }
                    }
                } else {
                    dispatchResultEnum = BaseDispatchAction.DispatchResultEnum.DISPATCH_NONE;
                }
            } else {
                arrayList.set(0, 0);
                dispatchResultEnum = BaseDispatchAction.DispatchResultEnum.DISPATCH_NONE;
            }
            if (dispatchResultEnum == BaseDispatchAction.DispatchResultEnum.DISPATCH_DELAY) {
                Logger.debug();
                break;
            }
        }
        c1894690zIOLJI.LJI.readLock().unlock();
        return ((Integer) arrayList.get(0)).intValue();
    }

    @Override // com.bytedance.retrofit2.ttnet.IHttpCallThrottleControl
    public final boolean maybeDropRequestOrAsyncDelay(Request request, Executor executor, Runnable runnable) {
        long jLJ = LJ(request);
        Logger.debug();
        return this.LIZ.LIZLLL(request, true, jLJ, runnable, executor);
    }
}
