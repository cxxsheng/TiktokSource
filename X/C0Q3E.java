package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Q3E, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q3E {
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final C0Q3I LJI;
    public InterfaceC668390Q3m LJII;

    public final void LIZIZ() {
        View viewGQ;
        ViewGroup viewGroupLJIILLIIL;
        View viewGQ2;
        ALogger.i("MultiLinkDynamicWidget", "MultiLinkHybridCardManager onDestroy");
        InterfaceC668390Q3m interfaceC668390Q3m = this.LJII;
        if (interfaceC668390Q3m != null) {
            interfaceC668390Q3m.release();
            InterfaceC668390Q3m interfaceC668390Q3m2 = this.LJII;
            if (interfaceC668390Q3m2 != null && (viewGQ = interfaceC668390Q3m2.GQ()) != null && (viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(viewGQ)) != null) {
                InterfaceC668390Q3m interfaceC668390Q3m3 = this.LJII;
                if (interfaceC668390Q3m3 != null) {
                    viewGQ2 = interfaceC668390Q3m3.GQ();
                } else {
                    viewGQ2 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, viewGQ2);
            }
        }
    }

    public final InterfaceC668390Q3m LIZ(DataCenter dataCenter) {
        final Uri uriCreateLynxSchemeByUrl;
        InterfaceC668390Q3m c0q4a;
        InterfaceC668390Q3m interfaceC668390Q3m = this.LJII;
        if (interfaceC668390Q3m != null) {
            return interfaceC668390Q3m;
        }
        String strLIZ = C0Q47.LIZ(this.LIZJ, 0, 6);
        if (this.LIZLLL) {
            uriCreateLynxSchemeByUrl = Uri.parse(this.LIZIZ);
        } else {
            uriCreateLynxSchemeByUrl = AnnieHelper.createLynxSchemeByUrl(strLIZ);
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        String string = uriCreateLynxSchemeByUrl.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C0Q38.LJ(string, this.LJFF, this.LJ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx url: ");
        sb.append(strLIZ);
        ALogger.i("MultiLinkDynamicWidget", StringBuilderCache.release(sb));
        CommonLifecycle commonLifecycle = new CommonLifecycle() { // from class: X.0Q3F
            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onRelease() throws JSONException {
                super.onRelease();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("HybridCard onRelease, url:");
                sb2.append(this.LIZ.LIZJ);
                ALogger.i("MultiLinkDynamicWidget", StringBuilderCache.release(sb2));
                C0Q3I c0q3i = this.LIZ.LJI;
                if (c0q3i != null) {
                    c0q3i.onRelease();
                }
                String string2 = uriCreateLynxSchemeByUrl.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                C0Q3E c0q3e = this.LIZ;
                C0Q38.LJI(System.currentTimeMillis() - jCurrentTimeMillis, string2, c0q3e.LJFF, c0q3e.LJ);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadSuccess(View view) {
                super.onLoadSuccess(view);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("HybridCard load success:");
                sb2.append(this.LIZ.LIZJ);
                ALogger.i("MultiLinkDynamicWidget", StringBuilderCache.release(sb2));
                C0Q3I c0q3i = this.LIZ.LJI;
                if (c0q3i != null) {
                    c0q3i.onSuccess();
                }
                String string2 = uriCreateLynxSchemeByUrl.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                C0Q3E c0q3e = this.LIZ;
                C0Q38.LJFF(System.currentTimeMillis() - jCurrentTimeMillis, string2, c0q3e.LJFF, c0q3e.LJ);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onInnerFallback(int i, String errorMessage) throws JSONException {
                Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                super.onInnerFallback(i, errorMessage);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("HybridCard onInnerFallback errorMessage=");
                sb2.append(errorMessage);
                sb2.append(", url:");
                sb2.append(this.LIZ.LIZJ);
                ALogger.e("MultiLinkDynamicWidget", StringBuilderCache.release(sb2));
                C0Q3I c0q3i = this.LIZ.LJI;
                if (c0q3i != null) {
                    c0q3i.LIZ(errorMessage);
                }
                String string2 = uriCreateLynxSchemeByUrl.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                C0Q3E c0q3e = this.LIZ;
                C0Q38.LIZJ(System.currentTimeMillis() - jCurrentTimeMillis, "card_inner_error", i, string2, c0q3e.LJFF, c0q3e.LJ, errorMessage);
            }

            @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
            public final void onLoadFail(View view, String str, String str2) throws JSONException {
                super.onLoadFail(view, str, str2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("HybridCard load fail reason=");
                sb2.append(str2);
                sb2.append(", url:");
                sb2.append(this.LIZ.LIZJ);
                ALogger.e("MultiLinkDynamicWidget", StringBuilderCache.release(sb2));
                C0Q3I c0q3i = this.LIZ.LJI;
                if (c0q3i != null) {
                    c0q3i.onFail();
                }
                String string2 = uriCreateLynxSchemeByUrl.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                C0Q3E c0q3e = this.LIZ;
                C0Q38.LIZLLL(System.currentTimeMillis() - jCurrentTimeMillis, string2, c0q3e.LJFF, c0q3e.LJ, str2);
            }
        };
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (C0Q3H.LIZ.getValue().booleanValue()) {
            Context context = this.LIZ;
            Intrinsics.checkNotNull(uriCreateLynxSchemeByUrl);
            c0q4a = C1486600ogB.LIZ(context, uriCreateLynxSchemeByUrl, commonLifecycle, jCurrentTimeMillis2, dataCenter);
        } else {
            IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class);
            Context context2 = this.LIZ;
            Intrinsics.checkNotNull(uriCreateLynxSchemeByUrl);
            c0q4a = new C0Q4A(iBaseBrowserService.getHybridCard(context2, uriCreateLynxSchemeByUrl, commonLifecycle));
        }
        this.LJII = c0q4a;
        c0q4a.yp0(null, null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("create HybridCard, lynx url: ");
        sb2.append(strLIZ);
        ALogger.i("MultiLinkDynamicWidget", StringBuilderCache.release(sb2));
        return this.LJII;
    }

    public C0Q3E(Context mContext, String lynxSchema, String lynxUrl, boolean z, String mBizId, C0Q3I c0q3i) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(lynxSchema, "lynxSchema");
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        Intrinsics.checkNotNullParameter(mBizId, "mBizId");
        this.LIZ = mContext;
        this.LIZIZ = lynxSchema;
        this.LIZJ = lynxUrl;
        this.LIZLLL = z;
        this.LJ = mBizId;
        this.LJFF = "layer_element";
        this.LJI = c0q3i;
        LIZ(null);
    }
}
