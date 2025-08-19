package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.IBtmModel;
import com.bytedance.android.btm.api.model.TokenModel;
import com.bytedance.android.ec.common.api.ISkuLiveService;
import com.bytedance.android.ec.core.monitor.param.ECParamTrackerCenter;
import com.bytedance.android.ec.core.sku.SkuPerformanceOpt;
import com.bytedance.android.ec.model.sku.SkuCartResult;
import com.bytedance.android.ec.model.sku.SkuCheckResult;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuSchemaModel;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.sku.common.monitor.error.SkuErrorMonitorType;
import com.bytedance.android.shopping.sku.inner.container.SkuYataFragment;
import com.bytedance.android.shopping.sku.inner.container.SkuYataQueryFrom;
import com.bytedance.android.shopping.sku.inner.repo.SkuYataQueryFetcher;
import com.bytedance.android.shopping.sku.inner.slice.SkuYataTemplateManager;
import com.bytedance.android.shopping.sku.params.schema.SkuSchemaParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DgT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C349620DgT {
    public final FragmentManager LIZ;
    public final SkuParams LIZIZ;
    public final IBtmModel LIZJ;
    public final Object LIZLLL;
    public final Function2<SkuParams, Long, Unit> LJ;
    public final Function1<String, Unit> LJFF;
    public final Function1<SkuShowAndDismissState, Unit> LJI;
    public final Function1<SkuProductDetailInfo, Unit> LJII;
    public final Function1<SkuCartResult, Unit> LJIIIIZZ;
    public final Function1<SkuCheckResult, Unit> LJIIIZ;
    public final SkuSchemaModel LJIIJ;
    public final Function0<Unit> LJIIJJI;

    public final SkuYataFragment LIZ(FragmentManager fragmentManager) {
        ISkuLiveService iSkuLiveService;
        SkuSchemaParams skuSchemaParams;
        String str;
        String sourceBtmToken;
        Bundle arguments;
        C349910Dgw c349910Dgw;
        C349920Dgx c349920DgxLIZIZ;
        C349910Dgw c349910Dgw2;
        C349880Dgt c349880Dgt = SkuYataFragment.Companion;
        SkuParams skuParams = this.LIZIZ;
        IBtmModel iBtmModel = this.LIZJ;
        Object obj = this.LIZLLL;
        if (obj instanceof ISkuLiveService) {
            iSkuLiveService = (ISkuLiveService) obj;
        } else {
            iSkuLiveService = null;
        }
        C347930Ddk c347930Ddk = new C347930Ddk(skuParams, iSkuLiveService, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJJI);
        SkuSchemaModel skuSchemaModel = this.LJIIJ;
        if (skuSchemaModel instanceof SkuSchemaParams) {
            skuSchemaParams = (SkuSchemaParams) skuSchemaModel;
        } else {
            skuSchemaParams = null;
        }
        c349880Dgt.getClass();
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        String uniqueId = skuParams.getUniqueId();
        if (uniqueId == null) {
            uniqueId = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(uniqueId, "toString(...)");
        }
        ECParamTrackerCenter.LIZLLL("Sku", uniqueId);
        skuParams.setUniqueId(uniqueId);
        if (SkuPerformanceOpt.LIZ()) {
            new SkuYataQueryFetcher(uniqueId, skuParams, null, skuSchemaParams).LIZIZ(SkuYataQueryFrom.FIRST_SCREEN);
        }
        if (iBtmModel instanceof BtmModel) {
            sourceBtmToken = BtmSDK.INSTANCE.createJumpSourceBtmToken((BtmModel) iBtmModel);
            str = "BtmModel";
        } else if (iBtmModel instanceof TokenModel) {
            sourceBtmToken = ((TokenModel) iBtmModel).getSourceBtmToken();
            str = "TokenModel";
        } else {
            str = "null";
            sourceBtmToken = null;
        }
        if (iBtmModel == null && (c349920DgxLIZIZ = C349900Dgv.LIZIZ(skuParams.getMonitorId())) != null && (c349910Dgw2 = c349920DgxLIZIZ.LIZLLL) != null) {
            SkuErrorMonitorType skuErrorMonitorType = SkuErrorMonitorType.SERIOUS_BUSINESS_ERROR;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sourceBtmToken is null  btmModelTag:");
            sb.append(str);
            c349910Dgw2.LIZ(skuErrorMonitorType, StringBuilderCache.release(sb), null);
        }
        SkuYataFragment skuYataFragment = new SkuYataFragment();
        if (skuYataFragment.getArguments() == null) {
            arguments = new Bundle();
        } else {
            arguments = skuYataFragment.getArguments();
        }
        skuYataFragment.setArguments(arguments);
        Bundle arguments2 = skuYataFragment.getArguments();
        if (arguments2 != null) {
            arguments2.putSerializable("sku_params", skuParams);
            if (skuSchemaParams != null) {
                arguments2.putSerializable("sku_schema_params", skuSchemaParams);
            }
            arguments2.putString("source_btm_token", sourceBtmToken);
            arguments2.putString("session_id", uniqueId);
        }
        skuYataFragment.setSkuPanelAction(c347930Ddk);
        try {
            skuYataFragment.showNow(fragmentManager, "SkuYataFragmentPage");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sk.inn1.con.sku20", "s", "java/lang/Exception", ProfileManager.VERSION);
            C349920Dgx c349920DgxLIZIZ2 = C349900Dgv.LIZIZ(skuParams.getMonitorId());
            if (c349920DgxLIZIZ2 != null && (c349910Dgw = c349920DgxLIZIZ2.LIZLLL) != null) {
                SkuErrorMonitorType skuErrorMonitorType2 = SkuErrorMonitorType.CRASH;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SkuYataFragmentPage-fragment.showNow: ");
                sb2.append(e.getMessage());
                sb2.append(' ');
                c349910Dgw.LIZ(skuErrorMonitorType2, StringBuilderCache.release(sb2), null);
            }
        }
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        if (applicationContext != null) {
            SkuYataTemplateManager.LIZ(applicationContext);
        }
        return skuYataFragment;
    }

    public C349620DgT(FragmentManager fragmentManager, SkuParams skuParams, IBtmModel iBtmModel, ISkuLiveService iSkuLiveService, Function2 function2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, SkuSchemaModel skuSchemaModel, Function0 function0) {
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        this.LIZ = fragmentManager;
        this.LIZIZ = skuParams;
        this.LIZJ = iBtmModel;
        this.LIZLLL = iSkuLiveService;
        this.LJ = function2;
        this.LJFF = function1;
        this.LJI = function12;
        this.LJII = function13;
        this.LJIIIIZZ = function14;
        this.LJIIIZ = function15;
        this.LJIIJ = skuSchemaModel;
        this.LJIIJJI = function0;
    }
}
