package X;

import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.AdCardServiceImpl;
import com.ss.android.ugc.aweme.commercialize.IAdCardService;
import com.ss.android.ugc.aweme.commercialize.abtest.AdDisableUnusedTraceExp;
import com.ss.android.ugc.aweme.commercialize.depend.AdCardDependManager;
import com.ss.android.ugc.aweme.commercialize.utils.AdCardTraceLogger;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CardStruct;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1957, reason: invalid class name */
/* loaded from: classes40.dex */
public abstract class AnonymousClass1957 extends AnonymousClass1956 {
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC215243195i f4489t;
    public int u;
    public int v;

    @Override // X.AnonymousClass1956, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AnonymousClass1956
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // X.AnonymousClass1956
    public final void onCreate() {
        CardStruct cardStructLJIJJ;
        IAdCardService iAdCardServiceLIZ;
        super.onCreate();
        if (AdCardDependManager.LIZIZ.LIZ() != null) {
            cardStructLJIJJ = CommonAdDataBaseUtils.LJIJJ(this.b);
        } else {
            cardStructLJIJJ = null;
        }
        if (cardStructLJIJJ != null && (iAdCardServiceLIZ = AdCardServiceImpl.LIZ()) != null && iAdCardServiceLIZ.isUseNoBackgroundCloseBtn(cardStructLJIJJ)) {
            this.v = R.drawable.__res_0x7f083231;
        }
        if (this.b.isLive()) {
            this.v = R.drawable.__res_0x7f083237;
        }
        if (this.b.isAd() && this.b.isLive() && AwemeRawAdExtensions.LIZIZ(this.b).getLiveCardStyle() == 3) {
            this.v = R.drawable.__res_0x7f08323b;
        }
        if (cardStructLJIJJ.getCloseBtnStyle() == 1) {
            this.v = R.drawable.__res_0x7f083236;
        }
        this.c.initCloseBtnRes(this.v);
        this.c.onAdCardActionReady();
    }

    public void LJIILJJIL(C1567880qnH c1567880qnH) {
        String cardUrl;
        CardStruct cardStructLJIIZILJ;
        InterfaceC215243195i interfaceC215243195i = this.f4489t;
        if (interfaceC215243195i != null) {
            AnonymousClass1955 anonymousClass1955 = ((C215240195f) interfaceC215243195i).LIZ;
            anonymousClass1955.getClass();
            if (AdCardDependManager.LIZIZ.LIZ() != null && (cardStructLJIIZILJ = CommonAdDataBaseUtils.LJIIZILJ(anonymousClass1955.LIZLLL)) != null) {
                cardUrl = cardStructLJIIZILJ.getCardUrl();
            } else {
                cardUrl = "";
            }
            C195K c195k = anonymousClass1955.LJIIJ;
            if (c195k != null) {
                c195k.loadUrl(String.format(Locale.getDefault(), "javascript:window.modalLoadStatusEvent({'modal_url': '%s', 'status': %d})", cardUrl, Integer.valueOf(c1567880qnH.LIZ)));
            }
            if (anonymousClass1955.LJJIJIIJI != -532) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("show pending top page click show for ");
                sb.append(anonymousClass1955.LJJIJIIJI);
                StringBuilderCache.release(sb);
                AnonymousClass1938 anonymousClass1938 = AnonymousClass1938.LIZ;
                anonymousClass1955.LJIILL(anonymousClass1955.LJJIJIIJI);
            }
        }
        if (c1567880qnH.LJI) {
            this.c.setCloseBtnVisibility(8);
        }
    }

    @Override // X.AnonymousClass1956
    public void onReceiveCardStatusEvent(C1567880qnH c1567880qnH) {
        boolean z;
        boolean z2;
        C215237195c c215237195c;
        super.onReceiveCardStatusEvent(c1567880qnH);
        if (!LIZIZ(c1567880qnH.LJ)) {
            return;
        }
        this.s = c1567880qnH.LIZ;
        if (!TextUtils.isEmpty(c1567880qnH.LIZLLL)) {
            this.i = c1567880qnH.LIZLLL;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("render success: ");
        if (this.s == 1) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        LJ(StringBuilderCache.release(sb));
        LJIILJJIL(c1567880qnH);
        if (c1567880qnH.LIZIZ == 1 && !AdDisableUnusedTraceExp.LIZ()) {
            if (this.s == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                c215237195c = new C215237195c(0, null, null);
            } else {
                c215237195c = new C215237195c(1, null, "render fail");
            }
            AdCardTraceLogger.LIZ.LJFF(this.b, c215237195c);
        }
    }

    public AnonymousClass1957(Context context, Aweme aweme, C195K c195k) {
        super(context, aweme, c195k);
    }

    public static void LJIILL(int i, String label, String str, Aweme aweme, int i2, String str2) {
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        Intrinsics.checkNotNullParameter(label, "label");
        C1570200qr1 c1570200qr1LIZIZ = C1572940qvR.LIZIZ("draw_ad", label, awemeRawAdLIZIZ, str);
        if (i != 0) {
            c1570200qr1LIZIZ.LJIILIIL.LIZJ(Integer.valueOf(i), "result");
            c1570200qr1LIZIZ.LJIILIIL.LIZJ(Integer.valueOf(i2), "err_code");
            c1570200qr1LIZIZ.LIZ(str2, MiPushCommandMessage.KEY_REASON);
        }
        c1570200qr1LIZIZ.LIZIZ();
    }
}
