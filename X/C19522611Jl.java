package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.android.ttcjpaysdk.network.ITTCJPayCallback;
import com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ttcjpaysdk.code.skm.api.CJSkm;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.aweme.cjpay.preload.CJOuterPayRequester;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.service.business.PrivacyDialogBusinessService;
import com.ss.android.ugc.aweme.interfaces.IBootTypeChangeListener;
import com.ss.android.ugc.aweme.service.PerfServiceImpl;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.11Jl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19522611Jl implements CJOuterPayHostService {
    public final ConcurrentHashMap<WeakReference<Object>, WeakReference<Object>> a = new ConcurrentHashMap<>();

    @Override // com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService
    public final Activity[] getHostActivityStack() {
        return ActivityStack.getActivityStack();
    }

    @Override // com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService
    public final Activity getHostPreviousActivity() {
        return ActivityStack.getPreviousActivity();
    }

    @Override // com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService
    public final Activity[] getHostStartedActivities() {
        return ActivityStack.getStartedActivitys();
    }

    @Override // com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService
    public final boolean isAppBackGround() {
        return ActivityStack.isAppBackGround();
    }

    @Override // com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService
    public final boolean isExemptionPayTimeLock() {
        return C1314760kD1.LIZIZ.isExemptionPayTimeLock();
    }

    @Override // com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService
    public final boolean isUserAgreePrivacyPolicy() {
        return PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy();
    }

    @Override // com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService
    public final void addSplashADListener() {
        SplashAdServices.getSplashServiceV2().LJIJJLI();
        C1138960fdT.LIZ = true;
    }

    @Override // com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService
    public final Drawable getHostLoadingDrawable() {
        return CJHelper.LIZIZ().getHostApplication().getDrawable(R.drawable.uikit_loading_anim);
    }

    @Override // com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService
    public final boolean isPrefetching() {
        C19523211Jr.LIZ.getClass();
        return C19523211Jr.LJIILIIL.get();
    }

    @Override // com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService
    public final void removeSplashADListener() {
        SplashAdServices.getSplashServiceV2().LJIIL();
        C1138960fdT.LIZ = false;
    }

    @Override // com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService
    public final JSONObject getCacheExtra() {
        CJSkm.INSTANCE.getClass();
        CJSkm.LIZJ("getCacheExtra");
        if (CJSkm.LIZIZ()) {
            return CJSkm.LIZ().getCacheExtra();
        }
        return null;
    }

    @Override // com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService
    public final boolean isOuterBdPayNormal() {
        C19523211Jr.LIZ.getClass();
        if (!C19523211Jr.LJIIL) {
            return false;
        }
        String str = C19523211Jr.LJIIIZ;
        if (StringsKt__StringsJVMKt.equals(str, "credit_sign", true) || StringsKt__StringsJVMKt.equals(str, "Sign", true)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService
    public final void setBlockTimeLockPageShow(boolean z) {
        C1314760kD1.LIZIZ.setBlockTimeLockPageShow(z);
    }

    @Override // com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService
    public final void addHostTeenTimeLockListener(final CJOuterPayHostService.HostTeenTimeLockListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC1314900kDF interfaceC1314900kDF = new InterfaceC1314900kDF() { // from class: X.11HV
            @Override // X.InterfaceC1314900kDF
            public final void onTimeLockStart(int i) {
                listener.onTimeLockStart(i);
            }

            @Override // X.InterfaceC1314900kDF
            public final void onTimeLockStop(int i) {
                listener.onTimeLockStop(i);
            }
        };
        this.a.put(new WeakReference<>(listener), new WeakReference<>(interfaceC1314900kDF));
        C1314760kD1.LIZIZ.LJFF(interfaceC1314900kDF);
    }

    @Override // com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService
    public final void removeHostBootTypeChangeListener(CJOuterPayHostService.HostBootTypeChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Object objLIZ = LIZ(listener);
        if (objLIZ != null && (objLIZ instanceof IBootTypeChangeListener)) {
            PerfServiceImpl.LIZ().getBootInfo().removeBootTypeChangeListener((IBootTypeChangeListener) objLIZ);
        }
    }

    @Override // com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService
    public final void removeHostTeenTimeLockListener(CJOuterPayHostService.HostTeenTimeLockListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Object objLIZ = LIZ(listener);
        if (objLIZ != null && (objLIZ instanceof InterfaceC1314900kDF)) {
            C1314760kD1.LIZIZ.LIZ((InterfaceC1314900kDF) objLIZ);
        }
    }

    public final Object LIZ(Object obj) {
        Iterator<Map.Entry<WeakReference<Object>, WeakReference<Object>>> it = this.a.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<WeakReference<Object>, WeakReference<Object>> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Map.Entry<WeakReference<Object>, WeakReference<Object>> entry = next;
            Object obj2 = entry.getKey().get();
            if (obj2 == null) {
                it.remove();
            } else if (Intrinsics.areEqual(obj2, obj)) {
                return entry.getValue().get();
            }
        }
        return null;
    }

    @Override // com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService
    public final void addHostBootTypeChangeListener(final CJOuterPayHostService.HostBootTypeChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IBootTypeChangeListener iBootTypeChangeListener = new IBootTypeChangeListener() { // from class: X.11HW
            @Override // com.ss.android.ugc.aweme.interfaces.IBootTypeChangeListener
            public final void onBootTypeChanged(int i) {
                listener.onChange(i);
            }
        };
        this.a.put(new WeakReference<>(listener), new WeakReference<>(iBootTypeChangeListener));
        PerfServiceImpl.LIZ().getBootInfo().addBootTypeChangeListener(iBootTypeChangeListener);
    }

    @Override // com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService
    public final void clearPreloadCacheData(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        C19523211Jr.LIZ.getClass();
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear cache by ");
        sb.append(from);
        aLogServiceLIZJ.i("CJOuterPayPreloadHelper", StringBuilderCache.release(sb));
        C19523211Jr.LIZIZ.clear();
        C19523211Jr.LIZJ = null;
        C19523211Jr.LIZLLL = null;
        C19523211Jr.LJ = null;
    }

    @Override // com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService
    public final void hostShowPrivacyPolicyDialog(Activity activity, final DialogInterface.OnDismissListener dismissListener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(dismissListener, "dismissListener");
        if (PrivacyDialogBusinessService.LIZJ().enable()) {
            PrivacyDialogBusinessService.LIZJ().LIZ(activity, new InterfaceC833600WgF() { // from class: X.0WHG
                @Override // X.InterfaceC833600WgF
                public final void LIZ() {
                }

                @Override // X.InterfaceC833600WgF
                public final void LIZIZ(Activity activity2) {
                }

                @Override // X.InterfaceC833600WgF
                public final void LIZJ() {
                }

                @Override // X.InterfaceC833600WgF
                public final void LIZLLL(boolean z, Activity activity2) {
                }

                @Override // X.InterfaceC833600WgF
                public final void LJ() {
                }

                @Override // X.InterfaceC833600WgF
                public final void LJFF(Activity activity2) {
                }

                @Override // X.InterfaceC833600WgF
                public final void LJI(Activity activity2) {
                }

                @Override // X.InterfaceC833600WgF
                public final void LJII() {
                }

                @Override // X.InterfaceC833600WgF
                public final void LJIIIZ(Activity activity2, int i) {
                }

                @Override // X.InterfaceC833600WgF
                public final void onReject() {
                }

                @Override // X.InterfaceC833600WgF
                public final void LJIIIIZZ(String type) {
                    Intrinsics.checkNotNullParameter(type, "type");
                }

                @Override // X.InterfaceC833600WgF
                public final void onDismiss(DialogInterface dialogInterface) {
                    dismissListener.onDismiss(dialogInterface);
                }
            });
            return;
        }
        Dialog dialogShowPrivacyPolicyDialog = MainServiceImpl.createIMainServicebyMonsterPlugin(false).showPrivacyPolicyDialog(activity, false);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogShowPrivacyPolicyDialog, dismissListener);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogShowPrivacyPolicyDialog);
    }

    @Override // com.bytedance.caijing.sdk.biz.outerpay.api.host.CJOuterPayHostService
    public final boolean getOuterPayCacheData(String cacheKey, ITTCJPayCallback callback) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C19523211Jr.LIZ.getClass();
        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startGetCache, cacheKey is ");
        sb.append(cacheKey);
        aLogServiceLIZJ.i("CJOuterPayPreloadHelper", StringBuilderCache.release(sb));
        C19522811Jn<JSONObject> c19522811Jn = C19523211Jr.LIZIZ.get(cacheKey);
        if (c19522811Jn != null) {
            CJHelper.LIZJ().i("CJOuterPayPreloadHelper", "hit cache data, callback");
            JSONObject jSONObject = c19522811Jn.LIZ;
            JSONObject jSONObject2 = new JSONObject();
            KtSafeMethodExtensionKt.safePut(jSONObject2, "data", jSONObject);
            KtSafeMethodExtensionKt.safePut(jSONObject2, "pre_trade_cache_type", "local");
            callback.onResponse(jSONObject2);
            return true;
        }
        CJOuterPayRequester cJOuterPayRequester = C19523211Jr.LIZJ;
        if (cJOuterPayRequester != null) {
            if (Intrinsics.areEqual(cJOuterPayRequester.LIZ, cacheKey)) {
                CJHelper.LIZJ().i("CJOuterPayPreloadHelper", "reuse connection..");
                if (C19523211Jr.LIZLLL != null) {
                    C19523211Jr.LIZ(callback);
                    CJHelper.LIZJ().i("CJOuterPayPreloadHelper", "prefetch finished, callback result");
                    return true;
                }
                C19523211Jr.LJ = callback;
                CJHelper.LIZJ().i("CJOuterPayPreloadHelper", "prefetching, set callback and wait");
                return true;
            }
            ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("params not match ");
            sb2.append(cacheKey);
            sb2.append(',');
            sb2.append(cJOuterPayRequester.LIZ);
            aLogServiceLIZJ2.e("CJOuterPayPreloadHelper", StringBuilderCache.release(sb2));
        }
        CJHelper.LIZJ().i("CJOuterPayPreloadHelper", "no cache and request can reuse");
        return false;
    }
}
