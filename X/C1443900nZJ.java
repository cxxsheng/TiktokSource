package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.toolbar.PreviewToolbarApi;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.network.LiveClient;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS99S0110000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nZJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1443900nZJ extends C1904207Rd {
    public final RoomCreateInfo.ConfigItem r;
    public InterfaceC1950507dk s;

    @Override // X.C1904207Rd
    public final void LJFF() {
        boolean zLIZ;
        super.LJFF();
        if (C633240Olr.LIZ()) {
            RoomCreateInfo.ConfigItem configItem = this.r;
            zLIZ = C1443920nZL.LIZIZ(configItem.a, configItem.LIZ(), this.r.u);
        } else {
            RoomCreateInfo.ConfigItem configItem2 = this.r;
            zLIZ = C1443920nZL.LIZ(configItem2.a, configItem2.LIZ(), this.r.u);
        }
        this.k = zLIZ;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1443900nZJ(RoomCreateInfo.ConfigItem config, InterfaceC1950507dk ability) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(ability, "ability");
        String str = config.c;
        str = str == null ? "" : str;
        String str2 = config.k;
        super(config.l, false, false, str, str2 != null ? str2 : "", null, 120);
        this.r = config;
        this.s = ability;
    }

    public final void LJIIIIZZ(int i, boolean z) {
        String lowerCase;
        String str;
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_UPDATE_CREATE_INFO, null, this.d, null);
        c944660aa5LIZJ.LJIILIIL(i);
        String str2 = this.r.a;
        if (str2 != null) {
            lowerCase = str2.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = "";
        }
        c944660aa5LIZJ.LIZJ(lowerCase);
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        c944660aa5LIZJ.LIZLLL(str);
        c944660aa5LIZJ.LIZ().LIZ();
    }

    @Override // X.C1904207Rd
    public final void LIZLLL(C07RT holder, boolean z) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.n = z;
        RoomCreateInfo.ConfigItem configItem = this.r;
        C1443920nZL.LIZJ(configItem.a, configItem.u);
        holder.getClass();
        C1905207Rn.i2(holder, this);
        this.r.l = z;
        Disposable disposable = this.o;
        if (disposable != null) {
            disposable.dispose();
        }
        PreviewToolbarApi previewToolbarApi = (PreviewToolbarApi) LiveClient.get().getService(PreviewToolbarApi.class);
        String str = this.r.a;
        if (str == null) {
            str = "";
        }
        this.o = previewToolbarApi.updateCreateInfoRequest(str, z).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS99S0110000_30(this, z, 2), BalanceExecutionNormalLow.ID), new AConsumerS117S0100000_30((Function1) new ALambdaS99S0110000_30(this, z, 3), BalanceExecutionNormalLow.ID));
    }
}
