package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.browser.GsonMap;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.UtilsKt;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.feed.drawerfeed.LynxScrollLayout;
import com.bytedance.android.livesdk.feed.drawerfeed.widget.FixedRatioRelativeLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0BIg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC290030BIg extends C0BF6<FeedItem> {
    public final ViewGroup c;
    public final View d;
    public HybridCard e;
    public final FixedRatioRelativeLayout f;
    public final ViewGroup g;
    public final View h;
    public FeedItem i;
    public final LynxScrollLayout j;

    public abstract Object getData();

    public abstract String getTag();

    public abstract float j2();

    public abstract int k2();

    public abstract String l2();

    public abstract String m2();

    public abstract ViewGroup p2();

    public abstract String q2();

    public final JsonObject o2() {
        JsonElement jsonTree = GsonProtectorUtils.toJsonTree(C0E5W.LIZJ, getData());
        if (jsonTree instanceof JsonObject) {
            return (JsonObject) jsonTree;
        }
        return null;
    }

    @Override // X.C0BF6
    public final void onViewAttachedToWindow() throws JSONException {
        this.a = true;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("visible", true);
            HybridCard hybridCard = this.e;
            if (hybridCard != null) {
                hybridCard.sendJsEvent("H5_visibilityChange", jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.f.dra5.vie.dra30", "ovatt1twi", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.e(getTag(), "onViewAttachedToWindow" + e);
        }
    }

    @Override // X.C0BF6
    public final void onViewDetachedFromWindow() throws JSONException {
        this.a = false;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("visible", false);
            HybridCard hybridCard = this.e;
            if (hybridCard != null) {
                hybridCard.sendJsEvent("H5_visibilityChange", jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.f.dra5.vie.dra30", "ovdet2fwi", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.e(getTag(), "onViewDetachedFromWindow" + e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC290030BIg(ViewGroup parent, View holderItemView) {
        super(holderItemView);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(holderItemView, "holderItemView");
        this.c = parent;
        this.d = holderItemView;
        FixedRatioRelativeLayout fixedRatioRelativeLayout = (FixedRatioRelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holderItemView, R.id.container);
        this.f = fixedRatioRelativeLayout;
        this.g = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holderItemView, R.id.r4d);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holderItemView, R.id.qau);
        this.j = (LynxScrollLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holderItemView, R.id.qa7);
        if (fixedRatioRelativeLayout != null) {
            fixedRatioRelativeLayout.setRatio(j2());
        }
    }

    @Override // X.C0BF6
    public final void bind(FeedItem feedItem, int i) {
        this.i = feedItem;
        FixedRatioRelativeLayout fixedRatioRelativeLayout = this.f;
        if (fixedRatioRelativeLayout != null) {
            ViewGroup.LayoutParams layoutParams = fixedRatioRelativeLayout.getLayoutParams();
            Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
            int iK2 = (int) (k2() / j2());
            if (layoutParams.width != k2() || layoutParams.height != iK2) {
                layoutParams.width = k2();
                layoutParams.height = iK2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(fixedRatioRelativeLayout, layoutParams);
            }
        }
        HybridCard hybridCard = this.e;
        GsonMap gsonMapLIZLLL = null;
        if (hybridCard != null) {
            Pair[] pairArr = new Pair[1];
            String strL2 = l2();
            JsonObject jsonObjectO2 = o2();
            if (jsonObjectO2 != null) {
                gsonMapLIZLLL = UtilsKt.LIZLLL(jsonObjectO2);
            }
            pairArr[0] = TuplesKt.to(strL2, gsonMapLIZLLL);
            hybridCard.updateData(MapsKt__MapsKt.hashMapOf(pairArr));
            return;
        }
        String strQ2 = q2();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(m2());
        sb.append("?initialProps=%5B%22operation_banner%22%5D");
        String strRelease = StringBuilderCache.release(sb);
        IBrowserService iBrowserService = (IBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
        final String strL22 = l2();
        iBrowserService.registerOrNotifyState(new AbstractC290090BIm<JsonObject>(strL22) { // from class: X.0BIk
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(strL22);
                Intrinsics.checkNotNullParameter(strL22, "key");
            }
        }, o2());
        Uri uriBuild = AnnieHelper.createLynxSchemeByUrl(strQ2).buildUpon().appendQueryParameter("fallback_url", strRelease).build();
        if (uriBuild == null) {
            return;
        }
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
        Context context = this.c.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        CommonLifecycle commonLifecycle = new CommonLifecycle() { // from class: X.0BIi
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) {
                super.onLoadSuccess(view);
                final AbstractC290030BIg abstractC290030BIg = this.LIZ;
                TimonTransmit.android_view_View_post(abstractC290030BIg.d, new Runnable() { // from class: X.0BIj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view2 = abstractC290030BIg.h;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                        ViewGroup viewGroupP2 = abstractC290030BIg.p2();
                        if (viewGroupP2 != null) {
                            viewGroupP2.setVisibility(0);
                        }
                    }
                });
                ALogger.i(this.LIZ.getTag(), "onLoadSuccess");
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final boolean onFallback(int i2, String errorMessage) {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                final AbstractC290030BIg abstractC290030BIg = this.LIZ;
                TimonTransmit.android_view_View_post(abstractC290030BIg.d, new Runnable() { // from class: X.0BIh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        View view = abstractC290030BIg.h;
                        if (view != null) {
                            view.setVisibility(0);
                        }
                        ViewGroup viewGroupP2 = abstractC290030BIg.p2();
                        if (viewGroupP2 != null) {
                            viewGroupP2.setVisibility(8);
                        }
                    }
                });
                String tag = this.LIZ.getTag();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onFallback  ");
                sb2.append(i2);
                sb2.append("   ");
                sb2.append(errorMessage);
                ALogger.e(tag, StringBuilderCache.release(sb2));
                return super.onFallback(i2, errorMessage);
            }
        };
        Bundle bundle = new Bundle();
        bundle.putInt("create_view_sync", 1);
        HybridCard hybridCard2 = iBaseBrowserService.getHybridCard(context, uriBuild, commonLifecycle, bundle);
        if (hybridCard2 == null) {
            return;
        }
        this.e = hybridCard2;
        String strQ22 = q2();
        Pair[] pairArr2 = new Pair[1];
        String strL23 = l2();
        JsonObject jsonObjectO22 = o2();
        if (jsonObjectO22 != null) {
            gsonMapLIZLLL = UtilsKt.LIZLLL(jsonObjectO22);
        }
        pairArr2[0] = TuplesKt.to(strL23, gsonMapLIZLLL);
        hybridCard2.load(strQ22, MapsKt__MapsKt.hashMapOf(pairArr2));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hybridCard2, new FrameLayout.LayoutParams(-1, -1));
        ViewGroup viewGroupP2 = p2();
        if (viewGroupP2 == null) {
            return;
        }
        viewGroupP2.addView(hybridCard2);
    }
}
