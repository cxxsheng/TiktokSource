package X;

import android.app.Activity;
import android.content.Context;
import android.widget.SeekBar;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.payment.adcharge.PlayletDetailGuideResponse;
import com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.service.PaymentUtilsService;
import com.ss.android.ugc.aweme.playlet.api.CampaignAdExtra;
import com.ss.android.ugc.playerkit.model.MediaError;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u3V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1693260u3V implements IPaymentUtilsService {
    public static final C1693260u3V LIZIZ = new C1693260u3V();
    public final /* synthetic */ IPaymentUtilsService LIZ;

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final void LIZ(Aweme aweme, Object obj, boolean z, long j, long j2, int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LIZ.LIZ(aweme, obj, z, j, j2, i, errorMsg);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final void LIZIZ(Activity activity, Fragment fragment, boolean z) {
        this.LIZ.LIZIZ(activity, fragment, z);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final boolean LIZJ(String str) {
        return this.LIZ.LIZJ(str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final void LIZLLL(Aweme aweme, String enterFrom, String previousPage, String str) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        this.LIZ.LIZLLL(aweme, enterFrom, previousPage, str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final int LJ(String str) {
        return this.LIZ.LJ(str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final void LJFF(Aweme aweme, String str, String eventName, Map param) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ.LJFF(aweme, str, eventName, param);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final boolean LJI(Aweme aweme, MediaError mediaError) {
        return this.LIZ.LJI(aweme, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final Object LJII(String str) {
        return this.LIZ.LJII(str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final void LJIIIIZZ(String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        this.LIZ.LJIIIIZZ(awemeId);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final Object LJIIIZ(String str) {
        return this.LIZ.LJIIIZ(str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final boolean LJIIJ(Object obj) {
        return this.LIZ.LJIIJ(obj);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final void LJIIJJI(Aweme aweme, TicketEntrance ticketEntrance, VideoItemParams videoItemParams) {
        this.LIZ.LJIIJJI(aweme, ticketEntrance, videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final int LJIIL(int i, Aweme aweme) {
        return this.LIZ.LJIIL(i, aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final boolean LJIILIIL() {
        return this.LIZ.LJIILIIL();
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final void LJIILJJIL(String str, InterfaceC2332408yF callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LJIILJJIL(str, callback);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final InterfaceC1297420jl3 LJIILL(Aweme aweme, FeedParam feedParam, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.LJIILL(aweme, feedParam, context);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final boolean LJIILLIIL(Context context, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return this.LIZ.LJIILLIIL(context, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final void LJIIZILJ(String str, String str2) {
        this.LIZ.LJIIZILJ(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final boolean LJIJ(Aweme aweme, String str) {
        return this.LIZ.LJIJ(aweme, str);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final void LJIJI() {
        this.LIZ.LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final void LJIJJ() {
        this.LIZ.LJIJJ();
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final boolean LJIJJLI() {
        return this.LIZ.LJIJJLI();
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final int LJIL(Aweme aweme, SeekBar seekBar, String enterFrom, QLiveData<Integer> qLiveData) {
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return this.LIZ.LJIL(aweme, seekBar, enterFrom, qLiveData);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final JsEventSubscriber LJJ(C1693620u45 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.LIZ.LJJ(listener);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final InterfaceC1672340tVl LJJI(Fragment fragment, Object obj, Context context) {
        return this.LIZ.LJJI(fragment, obj, context);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final boolean LJJIFFI(Aweme aweme) {
        return this.LIZ.LJJIFFI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
    public final Observable<PlayletDetailGuideResponse> getPlayletDetailGuide(String spuId, String contentId, long j, String str, long j2, int i, CampaignAdExtra campaignAdExtra, long j3, int i2) {
        Intrinsics.checkNotNullParameter(spuId, "spuId");
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        return this.LIZ.getPlayletDetailGuide(spuId, contentId, j, str, j2, i, campaignAdExtra, j3, i2);
    }

    public C1693260u3V() {
        IPaymentUtilsService iPaymentUtilsServiceLJJII;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPaymentUtilsService.class, false);
        if (serviceFromMap != null) {
            iPaymentUtilsServiceLJJII = (IPaymentUtilsService) serviceFromMap;
        } else {
            iPaymentUtilsServiceLJJII = PaymentUtilsService.LJJII();
        }
        this.LIZ = iPaymentUtilsServiceLJJII == null ? new IPaymentUtilsService() { // from class: X.0u3Q
            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final void LIZ(Aweme aweme, Object obj, boolean z, long j, long j2, int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final void LIZIZ(Activity activity, Fragment fragment, boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final boolean LIZJ(String str) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final void LIZLLL(Aweme aweme, String enterFrom, String previousPage, String str) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(previousPage, "previousPage");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final int LJ(String str) {
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final void LJFF(Aweme aweme, String str, String eventName, Map param) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(param, "param");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final boolean LJI(Aweme aweme, MediaError mediaError) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final Object LJII(String str) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final void LJIIIIZZ(String awemeId) {
                Intrinsics.checkNotNullParameter(awemeId, "awemeId");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final Object LJIIIZ(String str) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final boolean LJIIJ(Object obj) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final void LJIIJJI(Aweme aweme, TicketEntrance ticketEntrance, VideoItemParams videoItemParams) {
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final int LJIIL(int i, Aweme aweme) {
                return 0;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final boolean LJIILIIL() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final void LJIILJJIL(String str, InterfaceC2332408yF callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final InterfaceC1297420jl3 LJIILL(Aweme aweme, FeedParam feedParam, Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return null;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final boolean LJIILLIIL(Context context, String enterFrom) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final void LJIIZILJ(String str, String str2) {
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final boolean LJIJ(Aweme aweme, String str) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final void LJIJI() {
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final void LJIJJ() {
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final boolean LJIJJLI() {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final int LJIL(Aweme aweme, SeekBar seekBar, String enterFrom, QLiveData<Integer> qLiveData) {
                Intrinsics.checkNotNullParameter(seekBar, "seekBar");
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                return -1;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final JsEventSubscriber LJJ(C1693620u45 listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                return null;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final InterfaceC1672340tVl LJJI(Fragment fragment, Object obj, Context context) {
                return null;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final boolean LJJIFFI(Aweme aweme) {
                return false;
            }

            @Override // com.ss.android.ugc.aweme.payment.api.IPaymentUtilsService
            public final Observable<PlayletDetailGuideResponse> getPlayletDetailGuide(String spuId, String contentId, long j, String str, long j2, int i, CampaignAdExtra campaignAdExtra, long j3, int i2) {
                Intrinsics.checkNotNullParameter(spuId, "spuId");
                Intrinsics.checkNotNullParameter(contentId, "contentId");
                return null;
            }
        } : iPaymentUtilsServiceLJJII;
    }
}
