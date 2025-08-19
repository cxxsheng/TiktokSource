package X;

import com.ss.android.ugc.aweme.ad.base.ConvertPageType;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aAx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C929080aAx {
    public final C929100aAz LIZ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0aAz] */
    public C929080aAx(final Function0<? extends Aweme> getAwemeFun) {
        Intrinsics.checkNotNullParameter(getAwemeFun, "getAwemeFun");
        this.LIZ = new InterfaceC787820Uob() { // from class: X.0aAz
            @Override // X.InterfaceC787820Uob
            public final void S1(int i, ConvertPageType type) {
                Intrinsics.checkNotNullParameter(type, "type");
            }

            @Override // X.InterfaceC787820Uob
            public final void Gg(int i, long j, ConvertPageType type) {
                String requestId;
                Intrinsics.checkNotNullParameter(type, "type");
                Aweme awemeInvoke = getAwemeFun.invoke();
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeInvoke);
                if (awemeRawAdLIZIZ != null) {
                    this.getClass();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("rit", awemeRawAdLIZIZ.getRit());
                    eventMapBuilderNewBuilder.appendParam("cid", awemeRawAdLIZIZ.getCreativeId());
                    eventMapBuilderNewBuilder.appendParam("item_id", awemeRawAdLIZIZ.getGroupId());
                    if (awemeInvoke == null || (requestId = awemeInvoke.getRequestId()) == null) {
                        requestId = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("req_id", requestId);
                    eventMapBuilderNewBuilder.appendParam("is_hard_ad", awemeRawAdLIZIZ.isHardAd() ? 1 : 0);
                    eventMapBuilderNewBuilder.appendParam("page_type", C191V.LIZ(type));
                    eventMapBuilderNewBuilder.appendParam("duration", j);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_convert_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ad.base.ConvertPageStayTimeStatisticService", "com.ss.android.ugc.aweme.ad.base.ConvertPageStayTimeStatisticService$ConvertPageLogger", "logConvertPageStayTime", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Lcom/ss/android/ugc/aweme/feed/model/AwemeRawAd;Lcom/ss/android/ugc/aweme/ad/base/ConvertPageType;J)V", "0");
                }
            }
        };
    }
}
