package X;

import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;

/* renamed from: X.0qpN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569180qpN extends BaseAdFeedLifecycleDispatcher {
    public int x;
    public C1566690qlM y;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJJL() {
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJLI() {
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1569180qpN(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    @Subscribe
    public final void onComplianceUserSelect(C1573630qwY params) throws JSONException {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        C1566690qlM c1566690qlM = this.y;
        if (c1566690qlM == null) {
            return;
        }
        int i = params.LIZ;
        this.x = i;
        if (i == 1 && params.LIZIZ == 45 && params.LIZJ == 1) {
            Aweme aweme = this.a.getAweme();
            AwemeRawAd awemeRawAdLIZIZ2 = null;
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C12YW.LIZJ("click_call", "compliance", awemeRawAdLIZIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ad_extra_data", c1566690qlM.LIZ.LIZ())));
            Aweme aweme2 = this.a.getAweme();
            if (aweme2 != null) {
                awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
            }
            C12YW.LJ(awemeRawAdLIZIZ2, "compliance", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("ad_extra_data", c1566690qlM.LIZ.LIZ())));
            C196Y.LIZIZ.LJIILIIL(this.a.getAweme(), "button", null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLZIJ(X.C1566690qlM r16) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1569180qpN.LJJJLZIJ(X.0qlM):void");
    }
}
