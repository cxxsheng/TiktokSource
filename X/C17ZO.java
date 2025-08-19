package X;

import Y.AObjectS4S0000100_43;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.recharge.platform.model.DiamondExtraInfo;
import com.bytedance.android.live.recharge.platform.model.DiamondExtraListResult;
import com.bytedance.android.live.recharge.platform.model.RechargeBannerInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.17ZO, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17ZO extends AbstractC21160417kd {
    public final CompositeDisposable i;
    public boolean j;
    public boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public DiamondExtraListResult f4430m;
    public C17MI n;

    @Override // X.AbstractC21160417kd
    public final void Kg(long j) {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d40a5;
    }

    @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.i.clear();
        this.j = false;
        this.k = false;
        Lg();
    }

    public final void Lg() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.containerView);
        ViewGroup containerView = this.containerView;
        Intrinsics.checkNotNullExpressionValue(containerView, "containerView");
        UtilityKotlinExtentionsKt.LJIJI(containerView);
        C17MI c17mi = this.n;
        if (c17mi != null) {
            c17mi.dispose();
        }
        this.n = null;
    }

    public final void th() {
        boolean z;
        DiamondExtraListResult diamondExtraListResult;
        List<DiamondExtraInfo> diamondExtraList;
        C17NE<?> c17neM8;
        View viewMd;
        ViewGroup.LayoutParams layoutParams;
        List<DiamondExtraInfo> diamondExtraList2;
        long validEndTime;
        Integer intOrNull;
        View hybridView;
        C17NE<?> c17neM82;
        String queryParameter;
        if (this.context == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bannerUrlReady=");
        sb.append(this.j);
        sb.append(", bannerDataReady=");
        sb.append(this.k);
        C20878916gK.LJ("ttlive_recharge", StringBuilderCache.release(sb));
        if (this.j && this.k) {
            String str = this.l;
            int iIntValue = 0;
            if (str != null && str.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            long validEndTime2 = 0;
            ViewGroup.LayoutParams layoutParams2 = null;
            if (!z && (diamondExtraListResult = this.f4430m) != null && (diamondExtraList = diamondExtraListResult.getDiamondExtraList()) != null && !diamondExtraList.isEmpty()) {
                if (this.n != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("hybrid card exists, card=");
                    sb2.append(this.n);
                    C20878916gK.LJ("ttlive_recharge", StringBuilderCache.release(sb2));
                    return;
                }
                String str2 = this.l;
                HashMap map = new HashMap();
                map.put("type", ProfileManager.VERSION);
                map.put("entrance", "2");
                map.put("banner_data", GsonProtectorUtils.toJson(GsonHelper.get(), this.f4430m));
                map.put("live_recharge_banner_opt_enable", "true");
                String string = "";
                if (str2 != null) {
                    Uri uri = Uri.parse(str2);
                    ArrayList arrayList = new ArrayList();
                    arrayList.add("url");
                    arrayList.add("fallback_url");
                    Uri.Builder builderBuildUpon = C1147750fre.LIZIZ(uri, arrayList).buildUpon();
                    if (TextUtils.isEmpty(uri.getQueryParameter("url"))) {
                        queryParameter = "";
                    } else {
                        queryParameter = uri.getQueryParameter("url");
                    }
                    builderBuildUpon.appendQueryParameter("url", C1147750fre.LIZ(queryParameter, map));
                    String queryParameter2 = uri.getQueryParameter("fallback_url");
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        Uri uri2 = Uri.parse(queryParameter2);
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add("url");
                        Uri.Builder builderBuildUpon2 = C1147750fre.LIZIZ(uri2, arrayList2).buildUpon();
                        if (!TextUtils.isEmpty(uri2.getQueryParameter("url"))) {
                            string = uri2.getQueryParameter("url");
                        }
                        builderBuildUpon2.appendQueryParameter("url", C1147750fre.LIZ(string, map));
                        builderBuildUpon.appendQueryParameter("fallback_url", builderBuildUpon2.toString());
                    }
                    string = builderBuildUpon.toString();
                }
                Uri uri3 = Uri.parse(string);
                String queryParameter3 = uri3.getQueryParameter("url");
                if (queryParameter3 != null && !StringsKt__StringsKt.isBlank(queryParameter3)) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (((Boolean) C21146617iP.LJIJJLI.getValue(null, C21146617iP.LIZ[19])).booleanValue()) {
                        C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
                        Context context = this.context;
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        this.n = c17ai.IC0(context, uri3, new AObjectS4S0000100_43(jCurrentTimeMillis, 5));
                    } else {
                        C17AI c17ai2 = (C17AI) C1486800ogV.LIZ(C17AI.class);
                        Context context2 = this.context;
                        Intrinsics.checkNotNullExpressionValue(context2, "context");
                        this.n = c17ai2.bD(context2, uri3, new AObjectS4S0000100_43(jCurrentTimeMillis, 6));
                    }
                    C17MI c17mi = this.n;
                    if (c17mi != null && (c17neM82 = c17mi.m8()) != null) {
                        c17neM82.registerMethod("live.closeRechargeBanner", new BaseStatefulMethod.Provider() { // from class: X.17N4
                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                            public final BaseStatefulMethod provideMethod() {
                                final C17ZO c17zo = this.a;
                                return new AbstractC1410290mh6<C1416940mrp, Object>() { // from class: X.17N3
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                    public final void invoke(Object obj, CallContext context3) {
                                        C1416940mrp params = (C1416940mrp) obj;
                                        Intrinsics.checkNotNullParameter(params, "params");
                                        Intrinsics.checkNotNullParameter(context3, "context");
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("dismiss from Lynx, reason=");
                                        sb3.append(params.LIZ());
                                        C20878916gK.LIZIZ("ttlive_recharge", StringBuilderCache.release(sb3), null);
                                        Preference preference = C17N1.LJFF;
                                        KProperty<?>[] kPropertyArr = C17N1.LIZ;
                                        preference.setValue(null, kPropertyArr[4], 0L);
                                        C17N1.LJI.setValue(null, kPropertyArr[5], 0);
                                        c17zo.Lg();
                                    }
                                };
                            }
                        });
                    }
                    C17MI c17mi2 = this.n;
                    if (c17mi2 != null) {
                        C17NE<?> c17neM83 = c17mi2.m8();
                        if (c17neM83 != null && (hybridView = c17neM83.getHybridView()) != null) {
                            hybridView.setFocusable(false);
                        }
                        c17mi2.Md().setFocusable(false);
                    }
                    ViewGroup viewGroup = this.containerView;
                    if (viewGroup != null) {
                        C17MI c17mi3 = this.n;
                        if (c17mi3 != null) {
                            viewMd = c17mi3.Md();
                        } else {
                            viewMd = null;
                        }
                        viewGroup.addView(viewMd);
                        viewGroup.setFocusable(false);
                        UtilityKotlinExtentionsKt.LJIL(viewGroup);
                        ViewGroup viewGroup2 = this.containerView;
                        if (viewGroup2 != null && (layoutParams = viewGroup2.getLayoutParams()) != null) {
                            String queryParameter4 = uri3.getQueryParameter("height");
                            if (queryParameter4 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter4)) != null) {
                                iIntValue = intOrNull.intValue();
                            }
                            layoutParams.height = C1621630sBy.LIZJ(iIntValue);
                            DiamondExtraListResult diamondExtraListResult2 = this.f4430m;
                            if (diamondExtraListResult2 != null && (diamondExtraList2 = diamondExtraListResult2.getDiamondExtraList()) != null) {
                                loop0: while (true) {
                                    validEndTime2 = 0;
                                    for (DiamondExtraInfo diamondExtraInfo : diamondExtraList2) {
                                        RechargeBannerInfo rechargeBannerInfo = diamondExtraInfo.getRechargeBannerInfo();
                                        if (rechargeBannerInfo != null) {
                                            validEndTime = rechargeBannerInfo.getValidEndTime();
                                        } else {
                                            validEndTime = 0;
                                        }
                                        if (validEndTime > validEndTime2) {
                                            RechargeBannerInfo rechargeBannerInfo2 = diamondExtraInfo.getRechargeBannerInfo();
                                            if (rechargeBannerInfo2 != null) {
                                                validEndTime2 = rechargeBannerInfo2.getValidEndTime();
                                            }
                                        }
                                    }
                                }
                            }
                            Preference preference = C17N1.LJI;
                            KProperty<?>[] kPropertyArr = C17N1.LIZ;
                            preference.setValue(null, kPropertyArr[5], Integer.valueOf(iIntValue));
                            C17N1.LJFF.setValue(null, kPropertyArr[4], Long.valueOf(validEndTime2));
                            layoutParams2 = layoutParams;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams2);
                    }
                    C17MI c17mi4 = this.n;
                    if (c17mi4 != null && (c17neM8 = c17mi4.m8()) != null) {
                        c17neM8.load();
                        return;
                    }
                    return;
                }
                C20878916gK.LIZIZ("ttlive_recharge", "dismiss banner, url is empty", null);
                Lg();
                return;
            }
            Lg();
            Preference preference2 = C17N1.LJFF;
            KProperty<?>[] kPropertyArr2 = C17N1.LIZ;
            preference2.setValue(null, kPropertyArr2[4], 0L);
            C17N1.LJI.setValue(null, kPropertyArr2[5], 0);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("dismiss banner, bannerLynxUrl=");
            sb3.append(this.l);
            sb3.append(", diamondExtraList=");
            sb3.append(this.f4430m);
            sb3.append(", bannerLynxUrl=");
            sb3.append(this.l);
            C20878916gK.LIZIZ("ttlive_recharge", StringBuilderCache.release(sb3), null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C17ZO(C21157217k7 dialogContext) {
        super(dialogContext);
        Intrinsics.checkNotNullParameter(dialogContext, "dialogContext");
        this.i = new CompositeDisposable();
    }

    @Override // X.AbstractC21160417kd
    public final void Jg(InterfaceC21156717k2 dealSet) {
        Intrinsics.checkNotNullParameter(dealSet, "dealSet");
        this.l = dealSet.LJIIJJI();
        this.j = true;
        th();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0181  */
    @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r15) {
        /*
            Method dump skipped, instructions count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C17ZO.onLoad(java.lang.Object[]):void");
    }
}
