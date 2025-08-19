package com.bytedance.android.live.core.i18n;

import X.C0UP8;
import X.C1HPY;
import X.C1HPZ;
import X.C941030aUE;
import Y.AActionS609S0100000_51;
import Y.AConsumerS138S0100000_51;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.i18n.I18nUpdateManager;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.Query;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

/* loaded from: classes48.dex */
public final class I18nUpdateManager {
    public static final long[] LJIIIIZZ = {PageSessionHandleDelay.DEFAULT, 6000, 9000, 60000, 60000, 60000, 600000};
    public static I18nApi LJIIIZ;
    public final String LIZ;
    public final TransmitHandler LIZIZ;
    public C1HPZ LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public long LJFF;
    public long LJI;
    public Disposable LJII;

    /* loaded from: classes13.dex */
    public interface I18nApi {
        @GET("/webcast/setting/i18n/package/")
        Observable<C941030aUE<C0UP8>> update(@Query("locale") String str, @Query("cur_version") long j, @Header("x-tt-request-tag") String str2);
    }

    public final void LIZ(long j) {
        String str;
        if (!this.LIZLLL && !QmiHandler.hasMessages2(this.LIZIZ, 0)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j2 = this.LJFF;
            if (jElapsedRealtime > j2 && jElapsedRealtime - j2 < 60000) {
                return;
            }
            this.LJI = j;
            this.LIZLLL = true;
            if (LiveFlavorUtils.isDouyin) {
                str = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.live.core.i18n.I18nUpdateManager.2
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 0;
                    }
                }).second;
            } else {
                str = "";
            }
            this.LJII = LJIIIZ.update(this.LIZ, j, str).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS138S0100000_51(this, 4), new AConsumerS138S0100000_51(this, 5), new AActionS609S0100000_51(this, 1));
        }
    }

    public I18nUpdateManager(String str, C1HPY c1hpy) {
        Handler.Callback callback = new Handler.Callback() { // from class: X.1HPX
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                boolean z;
                try {
                    StackCarrier.replay(message);
                    if (message.what != 0) {
                        z = false;
                    } else {
                        I18nUpdateManager i18nUpdateManager = this.a;
                        i18nUpdateManager.LIZ(i18nUpdateManager.LJI);
                        z = true;
                    }
                    return z;
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        this.LJII = null;
        this.LIZ = str;
        this.LIZJ = c1hpy;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), callback);
        QmiHandler.setName2(transmitHandler, "I18nUpdateManager_<init>_handler");
        this.LIZIZ = transmitHandler;
        if (LJIIIZ == null) {
            LJIIIZ = (I18nApi) LiveClient.get().getService(I18nApi.class);
        }
    }
}
