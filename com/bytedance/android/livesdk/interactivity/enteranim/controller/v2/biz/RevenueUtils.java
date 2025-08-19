package com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz;

import X.C1486650ogG;
import X.C1604500rkL;
import X.C1604560rkR;
import X.InterfaceC1148640ft5;
import X.InterfaceC1576470r18;
import X.InterfaceC1640970shA;
import android.os.SystemClock;
import android.view.View;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.RevenueUtils;
import com.bytedance.android.livesdk.interactivity.enteranim.view.EnterAnimationView;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.SingleEmitter;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class RevenueUtils {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public boolean LIZLLL;
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(323));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(324));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(299));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(49));
    public final Map<Long, List<SingleEmitter<Pair<IAssetsModel, Boolean>>>> LJI = new LinkedHashMap();
    public final C1604500rkL LJII = new InterfaceC1640970shA() { // from class: X.0rkL
        @Override // X.InterfaceC1640970shA
        public final void LIZIZ() {
        }

        @Override // X.InterfaceC1640970shA
        public final void LIZ(List<? extends IAssetsModel> assetsModels) {
            Intrinsics.checkNotNullParameter(assetsModels, "assetsModels");
            RevenueUtils revenueUtils = this.LIZ;
            for (Map.Entry entry : ((LinkedHashMap) revenueUtils.LJI).entrySet()) {
                long jLongValue = ((Number) entry.getKey()).longValue();
                List list = (List) entry.getValue();
                IAssetsModel iAssetsModelWa = revenueUtils.LIZJ().Wa(jLongValue);
                if (iAssetsModelWa != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("asset model synced id=");
                    sb.append(iAssetsModelWa.getId());
                    ALogger.i("RevenueUtils", StringBuilderCache.release(sb));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ((SingleEmitter) it.next()).onSuccess(TuplesKt.to(iAssetsModelWa, Boolean.TRUE));
                    }
                    list.clear();
                }
            }
        }
    };

    static {
        new C1604560rkR();
    }

    public final IAssetsManager LIZJ() {
        return (IAssetsManager) this.LIZIZ.getValue();
    }

    @JvmStatic
    public static final void LJ(EnterAnimationView enterAnimationView, BaseEnterUserMessage baseEnterUserMessage) {
        Object obj;
        boolean z;
        IMemberMessage.IEffectConfigBean iEffectConfigBean = baseEnterUserMessage.LJIIJ;
        if (enterAnimationView != null && enterAnimationView.getContext() != null && iEffectConfigBean != null) {
            HashMap map = new HashMap();
            IImageModel textIconOverlay = iEffectConfigBean.getTextIconOverlay();
            String str = ProfileManager.VERSION;
            if (textIconOverlay == null || !textIconOverlay.isValid()) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("text_icon_overlay", obj);
            map.put("center_asse_id", String.valueOf(iEffectConfigBean.getCenterAnimAssetId()));
            IImageModel dynamicImage = iEffectConfigBean.getDynamicImage();
            if (dynamicImage == null || !dynamicImage.isValid()) {
                str = "0";
            }
            map.put("dynamic_image", str);
            map.put("mp4_anim_asset_id", String.valueOf(iEffectConfigBean.getCenterMP4AnimAssetId()));
            if (iEffectConfigBean.getDressId() != null) {
                z = true;
            } else {
                z = false;
            }
            map.put("is_dress", String.valueOf(z));
            map.put("dress_id", String.valueOf(iEffectConfigBean.getDressId()));
            map.put("enter_type", String.valueOf(iEffectConfigBean.getType()));
            IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager != null) {
                iPerformanceManager.onModuleStart("user_enter", map);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(final com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage r24, final X.C1604310rk2 r25) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.RevenueUtils.LIZLLL(com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage, X.0rk2):boolean");
    }

    @JvmStatic
    public static final void LIZ(String str, View view, BaseEnterUserMessage baseEnterUserMessage, long j) {
        if (view != null && view.getContext() != null && baseEnterUserMessage != null) {
            long jUptimeMillis = SystemClock.uptimeMillis() - j;
            JSONObject jSONObjectLIZ = C1604560rkR.LIZ(baseEnterUserMessage);
            BaseMonitor.LJIIL(jSONObjectLIZ, "status", 0);
            BaseMonitor.LJIILJJIL(jSONObjectLIZ, "anim_type", str);
            JSONObject jSONObject = new JSONObject();
            BaseMonitor.LJIILIIL(jSONObject, "duration", jUptimeMillis);
            InterfaceC1576470r18 privilegeSlardarMonitor = ((InterfaceC1148640ft5) C1486650ogG.LIZJ(InterfaceC1148640ft5.class)).getPrivilegeSlardarMonitor();
            String str2 = baseEnterUserMessage.LIZ;
            Intrinsics.checkNotNullExpressionValue(str2, "getUserId(...)");
            privilegeSlardarMonitor.LIZ(str2, jSONObjectLIZ, jSONObject);
        }
    }

    @JvmStatic
    public static final void LIZIZ(long j, int i, long j2, boolean z, int i2, String str, BaseEnterUserMessage baseEnterUserMessage, EnterAnimationView enterAnimationView) throws JSONException {
        if (enterAnimationView != null && enterAnimationView.getContext() != null && baseEnterUserMessage != null) {
            long jUptimeMillis = SystemClock.uptimeMillis() - j2;
            JSONObject jSONObjectLIZ = C1604560rkR.LIZ(baseEnterUserMessage);
            BaseMonitor.LJIIL(jSONObjectLIZ, "status", i2);
            BaseMonitor.LJIILJJIL(jSONObjectLIZ, "status_msg", str);
            BaseMonitor.LJIILIIL(jSONObjectLIZ, "load_resource_id", j);
            BaseMonitor.LJIIL(jSONObjectLIZ, "assets_type", i);
            BaseMonitor.LJIILJJIL(jSONObjectLIZ, "assets_is_downloaded", String.valueOf(z));
            JSONObject jSONObject = new JSONObject();
            BaseMonitor.LJIILIIL(jSONObject, "duration", jUptimeMillis);
            InterfaceC1576470r18 privilegeSlardarMonitor = ((InterfaceC1148640ft5) C1486650ogG.LIZJ(InterfaceC1148640ft5.class)).getPrivilegeSlardarMonitor();
            String str2 = baseEnterUserMessage.LIZ;
            Intrinsics.checkNotNullExpressionValue(str2, "getUserId(...)");
            privilegeSlardarMonitor.LJII(str2, jSONObjectLIZ, jSONObject);
        }
    }
}
