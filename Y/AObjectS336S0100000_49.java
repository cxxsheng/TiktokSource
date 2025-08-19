package Y;

import X.C0B3N;
import X.C1606010rmm;
import X.C1EMA;
import X.C1EMZ;
import X.C2284921EOx;
import X.C264250AHc;
import X.InterfaceC2284941EOz;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.ec.core.widget.price.PriceBuilder;
import com.bytedance.android.ec.core.widget.price.PriceFormatter;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.livecommerce.view.ECPriceView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.shopping.widget.PriceView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.aweme.paas.CallScope;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;

/* loaded from: classes46.dex */
public class AObjectS336S0100000_49 implements Function1 {
    public final int $t;
    public Object l0;

    public static final Object invoke$1(AObjectS336S0100000_49 aObjectS336S0100000_49, Object obj) {
        return ScreenUtils.lambda$getFixedScreenWidth$2((Context) aObjectS336S0100000_49.l0, (CallScope) obj);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public AObjectS336S0100000_49(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS336S0100000_49 aObjectS336S0100000_49, Object obj) {
        C1EMZ c1emz = (C1EMZ) aObjectS336S0100000_49.l0;
        CallScope callScope = (CallScope) obj;
        c1emz.getClass();
        callScope.on(2, new ARunnableS170S0000000_49(0));
        return callScope.onDefault(new ARunnableS385S0100000_49(c1emz, 4));
    }

    public static final Object invoke$2(AObjectS336S0100000_49 aObjectS336S0100000_49, Object obj) {
        ECPriceView eCPriceView = (ECPriceView) aObjectS336S0100000_49.l0;
        PriceBuilder priceBuilder = (PriceBuilder) obj;
        priceBuilder.setPriceInFen(Long.valueOf(PriceFormatter.convertPriceFromStringToLong(eCPriceView.h)));
        priceBuilder.getTextView().setTextSize(0, eCPriceView.f6873m);
        priceBuilder.setBasePriceTextSize(eCPriceView.f6873m);
        priceBuilder.setPriceBold(eCPriceView.B);
        priceBuilder.setPriceTextColor(eCPriceView.e);
        if (eCPriceView.F) {
            float f = eCPriceView.n;
            if (f != 0.0f) {
                priceBuilder.setPriceDecimalTextSizeRatio(f / eCPriceView.f6873m);
            }
        } else {
            priceBuilder.setPriceDecimalTextSizeRatio(1.0f);
        }
        float f2 = eCPriceView.l;
        if (f2 != 0.0f) {
            priceBuilder.setYuanSymbolTextSizeRatio(f2 / eCPriceView.f6873m);
        }
        priceBuilder.setHideYuanSymbol(eCPriceView.g);
        priceBuilder.setYuanSymbolMarginRight((int) eCPriceView.y);
        priceBuilder.setYuanSymbolBold(eCPriceView.D);
        if (eCPriceView.E) {
            priceBuilder.setShowStrikeThrough(true);
        }
        priceBuilder.setStrikeThroughColor(eCPriceView.e);
        priceBuilder.setStrikeThroughThickness(eCPriceView.A);
        priceBuilder.setPrefixTextColor(eCPriceView.e);
        priceBuilder.setPrefixTextSizeRatio(eCPriceView.f6874t / eCPriceView.f6873m);
        priceBuilder.setPrefixMarginRight((int) eCPriceView.z);
        if (eCPriceView.B) {
            priceBuilder.setPrefixTextBold(false);
        }
        priceBuilder.setSuffixTextColor(eCPriceView.e);
        priceBuilder.setSuffixTextSizeRatio(eCPriceView.w / eCPriceView.f6873m);
        if (eCPriceView.B) {
            priceBuilder.setSuffixTextBold(false);
        }
        if (eCPriceView.r) {
            priceBuilder.setAutoResize(true);
            return null;
        }
        return null;
    }

    public static final Object invoke$3(AObjectS336S0100000_49 aObjectS336S0100000_49, Object obj) {
        PriceView priceView = (PriceView) aObjectS336S0100000_49.l0;
        PriceBuilder priceBuilder = (PriceBuilder) obj;
        priceBuilder.setPriceInFen(Long.valueOf(PriceFormatter.convertPriceFromStringToLong(priceView.h)));
        priceBuilder.setPriceTextColor(priceView.e);
        priceView.setTextSize(0, priceView.k);
        priceBuilder.setBasePriceTextSize(priceView.k);
        float f = priceView.j;
        if (f == 0.0f) {
            priceBuilder.setYuanSymbolTextSizeRatio(0.8f);
        } else {
            priceBuilder.setYuanSymbolTextSizeRatio(f / priceView.k);
        }
        priceBuilder.setYuanSymbolBold(priceView.p);
        priceBuilder.setPriceBold(priceView.o);
        if (priceView.r) {
            float f2 = priceView.l;
            if (f2 == 0.0f) {
                priceBuilder.setPriceDecimalTextSizeRatio(0.8f);
            } else {
                priceBuilder.setPriceDecimalTextSizeRatio(f2 / priceView.k);
            }
        } else {
            priceBuilder.setPriceDecimalTextSizeRatio(1.0f);
        }
        priceBuilder.setPrefixTextColor(priceView.e);
        priceBuilder.setHideYuanSymbol(priceView.g);
        priceBuilder.setYuanSymbolMarginRight((int) priceView.f7291m);
        if (priceView.q) {
            priceBuilder.setShowStrikeThrough(true);
        }
        priceBuilder.setStrikeThroughColor(priceView.e);
        priceBuilder.setStrikeThroughThickness(priceView.n);
        priceBuilder.setSuffixText(priceView.f7292t);
        priceBuilder.setSuffixTextColor(priceView.v);
        priceBuilder.setSuffixTextSizeRatio(priceView.u / priceView.k);
        return null;
    }

    public static final Object invoke$4(AObjectS336S0100000_49 aObjectS336S0100000_49, Object obj) {
        String str;
        String enterFromMerge;
        Uri uri;
        C2284921EOx c2284921EOx = (C2284921EOx) aObjectS336S0100000_49.l0;
        if (c2284921EOx.LJ != null) {
            HashMap map = new HashMap();
            map.put("show_source", c2284921EOx.LJFF);
            map.put("banner_id", String.valueOf(c2284921EOx.LJ.getId()));
            map.put("banner_page", "more_anchor");
            map.put("index", String.valueOf(c2284921EOx.LJII + 1));
            if (OrientationUtils.LJIIL()) {
                str = "landscape";
            } else {
                str = "portrait";
            }
            map.put("screen_direction", str);
            try {
                enterFromMerge = TTLiveService.getLiveService().getLiveOntologyRecord().getEnterFromMerge();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.f.ban.ada.ban14", "opwe", "java/lang/Exception", ProfileManager.VERSION);
                enterFromMerge = "drawer_null";
            }
            map.put("enter_from_merge", enterFromMerge);
            map.put("enter_method", "drawer_cover");
            C0B3N.LIZLLL("banner_click", map);
            if (!TextUtils.isEmpty(c2284921EOx.LJ.LIZLLL())) {
                InterfaceC2284941EOz interfaceC2284941EOz = c2284921EOx.LJI;
                if (interfaceC2284941EOz != null) {
                    c2284921EOx.LJ.getClass();
                    interfaceC2284941EOz.LIZ();
                }
                C264250AHc c264250AHc = c2284921EOx.LJ;
                if (c264250AHc != null && c264250AHc.LIZLLL() != null && (uri = Uri.parse(c2284921EOx.LJ.LIZLLL())) != null && "webcast_start_talkroom_match".equals(uri.getHost()) && ServiceManager.getService(ILiveActionHandler.class) != null) {
                    ((IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class)).handle(c2284921EOx.LIZLLL, c2284921EOx.LJ.LIZLLL());
                    if (c2284921EOx.LIZIZ != null) {
                        RxBus.LIZJ().LIZ(new C1EMA(0));
                        return null;
                    }
                    return null;
                }
                if (TTLiveService.getLiveService() != null) {
                    C1606010rmm.LIZIZ.action().handleSchema(c2284921EOx.LIZLLL, c2284921EOx.LJ.LIZLLL(), new Bundle());
                }
                if (c2284921EOx.LIZIZ == null) {
                    return null;
                }
                RxBus.LIZJ().LIZ(new C1EMA(0));
                return null;
            }
            return null;
        }
        return null;
    }
}
