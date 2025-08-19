package X;

import android.net.Uri;
import android.os.SystemClock;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.model.sku.SkuSceneType;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;
import com.bytedance.android.ecom.arch.slice.action.utils.ExtensionsKt;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.api.sku.ISkuStandardCallBack;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0D1C, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D1C implements ISkuStandardCallBack {
    public final AnchorV4VM LIZ;
    public final Uri LIZIZ;
    public boolean LIZJ;

    @Override // com.bytedance.android.shopping.api.sku.ISkuStandardCallBack
    public final void LIZ() {
    }

    @Override // com.bytedance.android.shopping.api.sku.ISkuStandardCallBack
    public final void refreshDetailInfoCallback(SkuProductDetailInfo skuProductDetailInfo) {
        String choosePanelText;
        String choosePanelText2;
        String[] specArray;
        Object orNull;
        String[] selectSkuKeys;
        CommonMeta commonMetaBl1 = this.LIZ.bl1();
        if (commonMetaBl1 != null && commonMetaBl1.getSkuSpecInfo() != null) {
            CommonMeta commonMetaBl12 = this.LIZ.bl1();
            if (commonMetaBl12 != null) {
                choosePanelText2 = commonMetaBl12.getChoosePanelText();
            } else {
                choosePanelText2 = null;
            }
            if (StringUtilsKt.isNonNullOrEmpty(choosePanelText2)) {
                AnchorV4VM anchorV4VM = this.LIZ;
                if (!anchorV4VM.p1) {
                    anchorV4VM.Ml1(skuProductDetailInfo);
                    return;
                }
            }
            if (skuProductDetailInfo == null || (specArray = skuProductDetailInfo.getSpecArray()) == null) {
                return;
            }
            int length = specArray.length;
            int i = 0;
            int i2 = 0;
            while (i2 < length) {
                String str = specArray[i2];
                int i3 = i + 1;
                SkuRestoreState skuRestoreState = this.LIZ.k;
                if (skuRestoreState != null && (selectSkuKeys = skuRestoreState.getSelectSkuKeys()) != null) {
                    orNull = ArraysKt___ArraysKt.getOrNull(selectSkuKeys, i);
                } else {
                    orNull = null;
                }
                if (!Intrinsics.areEqual(orNull, str) || this.LIZJ) {
                    AnchorV4VM anchorV4VM2 = this.LIZ;
                    SkuRestoreState skuRestoreState2 = anchorV4VM2.k;
                    if (skuRestoreState2 != null) {
                        String[] specArray2 = skuProductDetailInfo.getSpecArray();
                        Intrinsics.checkNotNull(specArray2);
                        skuRestoreState2.setSelectSkuKeys(specArray2);
                        anchorV4VM2.Gl1(skuRestoreState2, !ECExperiments.LJJIJIL());
                    } else {
                        String[] specArray3 = skuProductDetailInfo.getSpecArray();
                        Intrinsics.checkNotNull(specArray3);
                        SkuRestoreState skuRestoreState3 = new SkuRestoreState(specArray3.length);
                        String[] specArray4 = skuProductDetailInfo.getSpecArray();
                        Intrinsics.checkNotNull(specArray4);
                        skuRestoreState3.setSelectSkuKeys(specArray4);
                        anchorV4VM2.Gl1(skuRestoreState3, !ECExperiments.LJJIJIL());
                    }
                    this.LIZ.Ml1(skuProductDetailInfo.copy(skuProductDetailInfo.skuBigImageUrl, skuProductDetailInfo.skuPrice, skuProductDetailInfo.epInfo, skuProductDetailInfo.skuName, true, skuProductDetailInfo.specArray, skuProductDetailInfo.needRefreshFromServer));
                    this.LIZJ = false;
                }
                i2++;
                i = i3;
            }
            return;
        }
        CommonMeta commonMetaBl13 = this.LIZ.bl1();
        if (commonMetaBl13 != null) {
            choosePanelText = commonMetaBl13.getChoosePanelText();
        } else {
            choosePanelText = null;
        }
        if (!StringUtilsKt.isNonNullOrEmpty(choosePanelText)) {
            return;
        }
        this.LIZ.Ml1(skuProductDetailInfo);
    }

    @Override // com.bytedance.android.shopping.api.sku.ISkuStandardCallBack
    public final void showAndDismissListener(SkuShowAndDismissState showAndDismissState) {
        String strOptString;
        SkuRestoreState restoreState;
        Intrinsics.checkNotNullParameter(showAndDismissState, "showAndDismissState");
        if (!showAndDismissState.isShow()) {
            SkuRestoreState restoreState2 = showAndDismissState.getRestoreState();
            if (restoreState2 != null) {
                this.LIZ.qm1(restoreState2, true);
                this.LIZ.gm1(restoreState2);
            }
            if (ECExperiments.LJJIJIL()) {
                AnchorV4VM anchorV4VM = this.LIZ;
                if (!Intrinsics.areEqual(anchorV4VM.o3, anchorV4VM.pl1().LJIJ)) {
                    AnchorV4VM anchorV4VM2 = this.LIZ;
                    anchorV4VM2.Zl1(false);
                    anchorV4VM2.o3 = null;
                    anchorV4VM2.cm1("sku_select_finish", null);
                }
            }
            SkuSceneType skuSceneType = SkuSceneType.INSTANCE;
            JSONObject jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(this.LIZIZ.getQueryParameter("biz_context"));
            if (jSONObjectOrNull != null) {
                strOptString = jSONObjectOrNull.optString("action_type");
            } else {
                strOptString = null;
            }
            if (SkuSceneType.tag2SceneType$default(skuSceneType, 0L, Integer.valueOf(ExtensionsKt.asInt(strOptString, 0)), false, null, false, 28, null) != 102 && ((restoreState = showAndDismissState.getRestoreState()) == null || restoreState.getBackType() != 1)) {
                this.LIZ.sm1(CollectionsKt__CollectionsJVMKt.listOf("top_right_report"));
                InterfaceC327940Cmb interfaceC327940Cmb = this.LIZ.P1;
                if (interfaceC327940Cmb != null) {
                    interfaceC327940Cmb.LJIIIZ();
                }
            }
            JSONObject jSONObject = new JSONObject();
            KtSafeMethodExtensionKt.safePut(jSONObject, "identifier", this.LIZ.c);
            KtSafeMethodExtensionKt.safePut(jSONObject, "hide", ProfileManager.VERSION);
            ECLiveHybridUtil.enqueueEvent("ecom_pdp_sku_panel_status_change", jSONObject);
            return;
        }
        AnchorV4VM anchorV4VM3 = this.LIZ;
        anchorV4VM3.o3 = anchorV4VM3.pl1().LJIJ;
        JSONObject jSONObject2 = new JSONObject();
        KtSafeMethodExtensionKt.safePut(jSONObject2, "identifier", this.LIZ.c);
        KtSafeMethodExtensionKt.safePut(jSONObject2, "hide", "0");
        ECLiveHybridUtil.enqueueEvent("ecom_pdp_sku_panel_status_change", jSONObject2);
    }

    public C0D1C(AnchorV4VM anchorV4VM, Uri uri) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = anchorV4VM;
        this.LIZIZ = uri;
        this.LIZJ = false;
    }

    @Override // com.bytedance.android.shopping.api.sku.ISkuStandardCallBack
    public final void adLogCallBack(SkuParams skuParams, long j) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        C334620CxN c334620CxN = C334620CxN.LIZ;
        ECAdLogExtra adLogExtra = skuParams.getAdLogExtra();
        String promotionId = skuParams.getPromotionId();
        CommonMeta commonMetaBl1 = this.LIZ.bl1();
        if (commonMetaBl1 != null) {
            numValueOf = Integer.valueOf((int) commonMetaBl1.getPromotionSource());
        } else {
            numValueOf = null;
        }
        Long lValueOf = Long.valueOf(j);
        long jUptimeMillis = SystemClock.uptimeMillis() - skuParams.getResumeTime();
        c334620CxN.getClass();
        C334620CxN.LIZIZ(adLogExtra, promotionId, numValueOf, lValueOf, jUptimeMillis, "large_stabilization");
    }
}
