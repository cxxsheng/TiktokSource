package com.bytedance.android.gamecp.business.gamedetail.page.root;

import X.AbstractC19635411lF;
import X.C12CK;
import X.C19619511ig;
import X.C19632911kq;
import X.C936210aMS;
import Y.AActionS599S0100000_39;
import Y.AConsumerS126S0100000_39;
import Y.AFunctionS471S0100000_39;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.gamedetail.base.AudienceGamePromoteDetailApi;
import com.bytedance.android.gamecp.business.patch.GameApkMd5Manager;
import com.bytedance.android.gamecp.common.utils.NetworkUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes35.dex */
public final class GameDetailNetRequestImpl<R> extends AbstractC19635411lF<R> {
    @Override // X.AbstractC19635411lF
    public final Disposable LIZLLL() {
        int iIntValue;
        String str;
        String str2;
        String str3;
        Observable<R> observableObserveOn;
        Integer intOrNull;
        Long longOrNull = null;
        if (!NetworkUtils.LJ(C936210aMS.LIZ)) {
            LIZJ(new NetUnavailableException("net unavailable, early interrupt request"));
            return null;
        }
        C19619511ig c19619511ig = this.LIZ.LIZ;
        String str4 = c19619511ig.LJJJJLI;
        if (str4.length() > 0 && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str4)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        int i = c19619511ig.LJIIJ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        str = "";
                    } else {
                        str = "official_saas";
                    }
                } else {
                    str = "official";
                }
            } else {
                str = UGCMonitor.TYPE_VIDEO;
            }
        } else {
            str = "live";
        }
        if (c19619511ig.LJIIJJI.length() > 0) {
            str2 = c19619511ig.LJIIJJI;
        } else {
            String str5 = c19619511ig.LIZLLL;
            if (str5 == null || str5.length() <= 0) {
                str2 = "";
            } else {
                str2 = c19619511ig.LIZLLL;
            }
        }
        Lazy lazy = GameApkMd5Manager.LIZ;
        Pair pairLIZLLL = GameApkMd5Manager.LIZLLL(c19619511ig.LIZ, "GameDetailNetRequest.realRequest");
        if (pairLIZLLL == null || (str3 = (String) pairLIZLLL.getFirst()) == null) {
            str3 = "";
        }
        c19619511ig.LJJLL = str3;
        AudienceGamePromoteDetailApi audienceGamePromoteDetailApi = (AudienceGamePromoteDetailApi) C12CK.LIZ().LIZIZ(AudienceGamePromoteDetailApi.class);
        String str6 = c19619511ig.LIZ;
        String str7 = c19619511ig.LJ;
        String str8 = c19619511ig.LJIIL;
        if (str8 != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str8);
        }
        String str9 = c19619511ig.LIZIZ;
        String str10 = c19619511ig.LJJJJJL;
        String str11 = c19619511ig.LJJJJL;
        String str12 = c19619511ig.LJIJJ;
        int i2 = c19619511ig.LJIJJLI;
        String str13 = c19619511ig.LJIL;
        Integer num = c19619511ig.LJJII;
        String str14 = c19619511ig.LJJIIZ;
        String str15 = c19619511ig.LJJJ;
        C19632911kq c19632911kq = this.LIZ;
        String str16 = str2;
        Observable<R> observableSubscribeOn = audienceGamePromoteDetailApi.fetchGamePromoteDetail(str6, str, str16, str7, longOrNull, str9, str10, Integer.valueOf(iIntValue), str11, null, null, str12, Integer.valueOf(i2), str13, num, c19632911kq.LIZJ, str14, str15, c19632911kq.LIZIZ, null, str3).map(new AFunctionS471S0100000_39((Function1) new ALambdaS923S0100000_39(this, 277), 8)).subscribeOn(Schedulers.io());
        if (Intrinsics.areEqual(this.LIZ.LIZIZ, ProfileManager.VERSION)) {
            observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.from(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), true));
        } else {
            observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread());
        }
        return observableObserveOn.doFinally(new AActionS599S0100000_39(this, 6)).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 275), 58), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 276), 58));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GameDetailNetRequestImpl(C19632911kq request) {
        super(request);
        Intrinsics.checkNotNullParameter(request, "request");
    }
}
