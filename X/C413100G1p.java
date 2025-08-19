package X;

import Y.AConsumerS97S0100000_9;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.basic.experiment.NearbyFmpThreadSwitchOptExperiment;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingRequestCallable;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0G1p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C413100G1p extends C0G80<NearbySettingResponse> {
    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null && objArr.length == 1) {
            return true;
        }
        return false;
    }

    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message.obj instanceof NearbySettingResponse) {
            super.handleMsg(message);
            return;
        }
        resetLoadingStatus(message);
        Object obj = message.obj;
        if (obj instanceof Exception) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
            List<InterfaceC410620Fwf> list = this.mNotifyListeners;
            if (list != null) {
                Iterator<InterfaceC410620Fwf> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onFailed((Exception) message.obj);
                }
                return;
            }
            return;
        }
        if (needInterceptHandleData()) {
            return;
        }
        Object obj2 = message.obj;
        if (!(obj2 instanceof Observable)) {
            return;
        }
        ((Observable) obj2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9(this, 8), new AConsumerS97S0100000_9(this, 9));
    }

    @Override // X.C0G80
    public final boolean sendRequest(Object... objArr) {
        if (!super.sendRequest(objArr)) {
            return false;
        }
        C993750brG c993750brG = (C993750brG) objArr[0];
        if (((Number) NearbyFmpThreadSwitchOptExperiment.LIZ.getValue()).intValue() == 1) {
            C1008460cEz c1008460cEzLIZIZ = C1008460cEz.LIZIZ();
            WeakHandler weakHandler = this.mHandler;
            NearbySettingRequestCallable nearbySettingRequestCallable = new NearbySettingRequestCallable(c993750brG, NearbyPageType.TAB_NEARBY);
            if (!c1008460cEzLIZIZ.LIZ) {
                synchronized (c1008460cEzLIZIZ) {
                    if (c1008460cEzLIZIZ.LIZIZ == null) {
                        c1008460cEzLIZIZ.LIZIZ = ThreadPoolHelper.getIOExecutor();
                        c1008460cEzLIZIZ.LIZ = true;
                    }
                }
            }
            if (c1008460cEzLIZIZ.LIZIZ != null) {
                c1008460cEzLIZIZ.LIZIZ.execute(new RunnableC284840AzH(nearbySettingRequestCallable, weakHandler));
            }
            return true;
        }
        C1008460cEz.LIZIZ().LIZ(this.mHandler, new NearbySettingRequestCallable(c993750brG, NearbyPageType.TAB_NEARBY), 0);
        return true;
    }
}
