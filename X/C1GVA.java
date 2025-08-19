package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.card.CardType;
import com.bytedance.android.ec.common.api.card.ICardManager;
import com.bytedance.android.ec.common.api.card.RequestCardParams;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.push.BuildConfig;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GVA, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GVA implements ICardManager {
    public final ArrayList<RequestCardParams> a = new ArrayList<>();

    public final boolean LIZ() {
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ec.common.api.card.ICardManager
    public final void release() {
        if (!LIZ()) {
            C0IT6.LIZJ.post(new Runnable() { // from class: X.1GVD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.release();
                }
            });
            return;
        }
        ECLogService.INSTANCE.tag("CardManager").d(BuildConfig.BUILD_TYPE);
        while (this.a.size() > 0) {
            this.a.remove(0).getHideCard().run();
        }
    }

    @Override // com.bytedance.android.ec.common.api.card.ICardManager
    public final void requestShow(final RequestCardParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (!LIZ()) {
            C0IT6.LIZJ.post(new Runnable() { // from class: X.1GVC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.requestShow(params);
                }
            });
            return;
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("CardManager");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestShow params: ");
        sb.append(params);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        LIZIZ(params.getCardType(), null);
        int size = this.a.size();
        if (size < 0) {
            return;
        }
        while (true) {
            size--;
            if (size < 0) {
                this.a.add(params);
                params.getShowCard().run();
                ECLogService.INSTANCE.tag("CardManager").d("requestShow queue is empty add and show");
                return;
            }
            RequestCardParams requestCardParams = this.a.get(size);
            Intrinsics.checkNotNullExpressionValue(requestCardParams, "get(...)");
            RequestCardParams requestCardParams2 = requestCardParams;
            if (params.getPriority() < requestCardParams2.getPriority()) {
                ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("CardManager");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("requestShow lastCard: ");
                sb2.append(requestCardParams2);
                sb2.append(" add queue");
                eCLoggerTag2.d(StringBuilderCache.release(sb2));
                this.a.add(size + 1, params);
                return;
            }
            if (params.getInterrupt()) {
                RequestCardParams requestCardParams3 = this.a.get(size);
                Intrinsics.checkNotNullExpressionValue(requestCardParams3, "get(...)");
                RequestCardParams requestCardParams4 = requestCardParams3;
                int iLIZIZ = LIZIZ(requestCardParams4.getCardType(), null);
                ECLogService.ECLogger eCLoggerTag3 = ECLogService.INSTANCE.tag("CardManager");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("requestShow removeCard:");
                sb3.append(requestCardParams4);
                sb3.append(" removeIndex:");
                sb3.append(iLIZIZ);
                eCLoggerTag3.d(StringBuilderCache.release(sb3));
            }
        }
    }

    @Override // com.bytedance.android.ec.common.api.card.ICardManager
    public final void requestHide(final CardType cardType, final Runnable runnable) {
        boolean z;
        RequestCardParams requestCardParams;
        Runnable showCard;
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        if (!LIZ()) {
            C0IT6.LIZJ.post(new Runnable() { // from class: X.1GVB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.requestHide(cardType, runnable);
                }
            });
            return;
        }
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("CardManager");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestHide cardType: ");
        sb.append(cardType);
        sb.append(" hideCard: ");
        if (runnable != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        int iLIZIZ = LIZIZ(cardType, runnable);
        ECLogService.ECLogger eCLoggerTag2 = eCLogService.tag("CardManager");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("requestHide index:");
        sb2.append(iLIZIZ);
        eCLoggerTag2.d(StringBuilderCache.release(sb2));
        if (iLIZIZ == 0 && (requestCardParams = (RequestCardParams) CollectionsKt___CollectionsKt.firstOrNull((List) this.a)) != null && (showCard = requestCardParams.getShowCard()) != null) {
            showCard.run();
        }
    }

    public final int LIZIZ(CardType cardType, Runnable runnable) {
        boolean z = false;
        int i = 0;
        while (i < this.a.size()) {
            RequestCardParams requestCardParams = this.a.get(i);
            Intrinsics.checkNotNullExpressionValue(requestCardParams, "get(...)");
            if (requestCardParams.getCardType() == cardType) {
                break;
            }
            i++;
        }
        if (i >= this.a.size()) {
            if (runnable != null) {
                runnable.run();
            }
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("CardManager");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeCard not find cardType: ");
            sb.append(cardType);
            sb.append(" hideCard:");
            if (runnable != null) {
                z = true;
            }
            sb.append(z);
            sb.append(" index:");
            sb.append(i);
            eCLoggerTag.d(StringBuilderCache.release(sb));
            return -1;
        }
        RequestCardParams requestCardParamsRemove = this.a.remove(i);
        Intrinsics.checkNotNullExpressionValue(requestCardParamsRemove, "removeAt(...)");
        RequestCardParams requestCardParams2 = requestCardParamsRemove;
        if (runnable != null) {
            runnable.run();
        } else {
            requestCardParams2.getHideCard().run();
        }
        ECLogService.ECLogger eCLoggerTag2 = ECLogService.INSTANCE.tag("CardManager");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("removeCard cardType: ");
        sb2.append(cardType);
        sb2.append(" removeCard:");
        sb2.append(requestCardParams2);
        sb2.append(" hideCard:");
        if (runnable != null) {
            z = true;
        }
        sb2.append(z);
        eCLoggerTag2.d(StringBuilderCache.release(sb2));
        return i;
    }
}
