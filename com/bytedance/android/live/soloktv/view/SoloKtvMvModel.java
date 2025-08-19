package com.bytedance.android.live.soloktv.view;

import X.C12M5;
import X.C1637570sbg;
import X.C652010Pb2;
import X.C945080aal;
import Y.AConsumerS93S0100000_5;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.soloktv.api.SoloMvApi;
import com.bytedance.android.live.soloktv.model.GetKaraokeBgMVListResponse;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class SoloKtvMvModel {
    public final int LIZ;
    public final String LIZIZ;
    public final Function1<ArrayList<KtvMVInfo>, Unit> LIZJ;
    public Long LIZLLL;
    public long LJ;
    public boolean LJFF;
    public Disposable LJI;
    public ArrayList<KtvMVInfo> LJII;
    public boolean LJIIIIZZ;

    public final void LIZ() {
        String str;
        if (this.LJFF && !this.LJIIIIZZ) {
            Disposable disposable = this.LJI;
            if (disposable != null) {
                disposable.dispose();
            }
            if (this.LJ == 0) {
                str = this.LIZIZ;
            } else {
                str = null;
            }
            this.LJIIIIZZ = true;
            Observable<C12M5<GetKaraokeBgMVListResponse>> karaokeBgMVList = ((SoloMvApi) LiveClient.get().getService(SoloMvApi.class)).getKaraokeBgMVList(this.LIZLLL, this.LJ, this.LIZ, str, 18);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.LJI = karaokeBgMVList.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 85), 14), new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 86), 14));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestRemoteMvList error. hasmore is false.");
        sb.append(this.LJIIIIZZ);
        C652010Pb2.LJFF(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SoloKtvMvModel(int i, String str, Function1<? super ArrayList<KtvMVInfo>, Unit> dataUpdateCb) {
        Intrinsics.checkNotNullParameter(dataUpdateCb, "dataUpdateCb");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = dataUpdateCb;
        this.LIZLLL = 0L;
        this.LJFF = true;
    }
}
