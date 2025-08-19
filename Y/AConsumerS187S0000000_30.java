package Y;

import X.AbstractC212611182c;
import X.C1430760nE7;
import X.C1478990oTu;
import X.C1481370oXk;
import X.C1989907k6;
import X.C941030aUE;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.wallet.model.WalletCheckOrderOriginalResult;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.module.RoomService;
import com.bytedance.android.livesdk.schema.LiveActionHandlerImpl;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import io.reactivex.functions.Consumer;

/* loaded from: classes25.dex */
public class AConsumerS187S0000000_30 implements Consumer {
    public final int $t;

    public static final void accept$1(AConsumerS187S0000000_30 aConsumerS187S0000000_30, Object obj) {
        RoomService.lambda$inviteUserForGame$1((C1989907k6) obj);
    }

    public static final void accept$2(AConsumerS187S0000000_30 aConsumerS187S0000000_30, Object obj) {
        RoomService.lambda$inviteUserForGame$2((Throwable) obj);
    }

    public static final void accept$4(AConsumerS187S0000000_30 aConsumerS187S0000000_30, Object obj) {
        LiveActionHandlerImpl.lambda$postReportReason$0((C941030aUE) obj);
    }

    public static final void accept$5(AConsumerS187S0000000_30 aConsumerS187S0000000_30, Object obj) {
        LiveActionHandlerImpl.lambda$postReportReason$1((Throwable) obj);
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws ApiServerException {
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
            case 4:
                accept$4(this, obj);
                break;
            case 5:
                accept$5(this, obj);
                break;
            case 6:
                accept$6(this, obj);
                break;
            case 7:
                accept$7(this, obj);
                break;
            case 8:
                accept$8(this, obj);
                break;
            case 9:
                accept$9(this, obj);
                break;
            case 10:
                accept$10(this, obj);
                break;
        }
    }

    public AConsumerS187S0000000_30(int i) {
        this.$t = i;
    }

    public static final void accept$6(AConsumerS187S0000000_30 aConsumerS187S0000000_30, Object obj) {
        ((Throwable) obj).getMessage();
    }

    public static final void accept$7(AConsumerS187S0000000_30 aConsumerS187S0000000_30, Object obj) {
        ((Throwable) obj).getMessage();
    }

    public static final void accept$8(AConsumerS187S0000000_30 aConsumerS187S0000000_30, Object obj) {
        ((C1481370oXk) obj).LIZ();
    }

    public static final void accept$3(AConsumerS187S0000000_30 aConsumerS187S0000000_30, Object obj) {
        ALogger.e("LivePerformanceDefence", "sync effect error for [$effect]", (Throwable) obj);
    }

    public static final void accept$0(AConsumerS187S0000000_30 aConsumerS187S0000000_30, Object obj) {
        Throwable th = (Throwable) obj;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        LiveTraceLogger.inst().getClass();
        AbstractC212611182c.LJFF("ttlive_vs_drawer", th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$10(AConsumerS187S0000000_30 aConsumerS187S0000000_30, Object obj) throws ApiServerException {
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        if (c1430760nE7.statusCode != 0) {
            ApiServerException apiServerException = new ApiServerException(c1430760nE7.statusCode);
            apiServerException.setExtra(GsonProtectorUtils.toJson(new GsonBuilder().create(), c1430760nE7.extra));
            T t2 = c1430760nE7.data;
            if (t2 != 0) {
                apiServerException.setErrorMsg(((C1478990oTu) t2).LIZ());
                apiServerException.setPrompt(((C1478990oTu) c1430760nE7.data).LIZLLL());
                throw apiServerException;
            }
            throw apiServerException;
        }
    }

    public static final void accept$9(AConsumerS187S0000000_30 aConsumerS187S0000000_30, Object obj) throws ApiServerException {
        WalletCheckOrderOriginalResult walletCheckOrderOriginalResult = (WalletCheckOrderOriginalResult) obj;
        if (walletCheckOrderOriginalResult.statusCode == 0 && (walletCheckOrderOriginalResult.getStatus() != 0 || walletCheckOrderOriginalResult.statusCode != 0)) {
            return;
        }
        ApiServerException apiServerException = new ApiServerException(walletCheckOrderOriginalResult.statusCode);
        apiServerException.setExtra(GsonProtectorUtils.toJson(new GsonBuilder().create(), walletCheckOrderOriginalResult.extra));
        throw apiServerException;
    }
}
