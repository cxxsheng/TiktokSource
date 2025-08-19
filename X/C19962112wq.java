package X;

import com.bytedance.android.ec.local.api.IECLocalLogApi;
import com.bytedance.android.ec.local.api.IECLocalService;
import com.bytedance.android.ec.sdk.helper.ECLocalService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12wq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19962112wq implements InterfaceC622080OLj {
    @Override // X.InterfaceC622080OLj
    public final void onExitRoom() {
    }

    @Override // X.InterfaceC622080OLj
    public final void LIZ(Map<String, String> enterParams, final Function1<? super C19898112mW, Unit> callback) {
        Intrinsics.checkNotNullParameter(enterParams, "enterParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        SmartService service = SmartServiceManager.Companion.instance().getService("smart_live_cart_preload");
        if (service != null && service.enable()) {
            SmartInputData smartInputData = new SmartInputData(0, 1, null);
            smartInputData.importantMap().putAll(enterParams);
            service.runAsync(smartInputData, new SmartService.Callback() { // from class: X.12wo
                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                public final void onSmartResult(SmartOutputData smartOutputData) {
                    float fFloatValue;
                    float fFloatValue2;
                    boolean z;
                    boolean z2 = false;
                    if (smartOutputData != null && smartOutputData.success()) {
                        Float value = smartOutputData.getValue();
                        if (value != null) {
                            fFloatValue = value.floatValue();
                        } else {
                            fFloatValue = -1.0f;
                        }
                        Float f = (Float) smartOutputData.getExtData("threshold");
                        float fFloatValue3 = 0.5f;
                        if (f != null) {
                            fFloatValue2 = f.floatValue();
                        } else {
                            fFloatValue2 = 0.5f;
                        }
                        Float f2 = (Float) smartOutputData.getExtData("view_threshold");
                        if (f2 != null) {
                            fFloatValue3 = f2.floatValue();
                        }
                        C19962112wq c19962112wq = this.LIZ;
                        if (fFloatValue >= fFloatValue2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (fFloatValue >= fFloatValue3) {
                            z2 = true;
                        }
                        C19898112mW c19898112mW = new C19898112mW(z, z2);
                        Function1<C19898112mW, Unit> function1 = callback;
                        Float fValueOf = Float.valueOf(fFloatValue);
                        Float fValueOf2 = Float.valueOf(fFloatValue2);
                        Float fValueOf3 = Float.valueOf(fFloatValue3);
                        c19962112wq.getClass();
                        C19962112wq.LIZLLL(c19898112mW, function1, fValueOf, fValueOf2, fValueOf3);
                        return;
                    }
                    C19962112wq c19962112wq2 = this.LIZ;
                    C19898112mW c19898112mW2 = new C19898112mW(false, false);
                    Function1<C19898112mW, Unit> function12 = callback;
                    c19962112wq2.getClass();
                    C19962112wq.LIZLLL(c19898112mW2, function12, null, null, null);
                }
            });
            return;
        }
        LIZLLL(new C19898112mW(false, false), callback, null, null, null);
    }

    @Override // X.InterfaceC622080OLj
    public final void LIZIZ(List promotionIdList, Map map, final Function1 callback) {
        Intrinsics.checkNotNullParameter(promotionIdList, "promotionIdList");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (map == null) {
            return;
        }
        SmartService service = SmartServiceManager.Companion.instance().getService("smart_live_cart_commodity_preload");
        if (service != null && service.enable()) {
            SmartInputData smartInputData = new SmartInputData(0, 1, null);
            Map<String, Object> mapImportantMap = smartInputData.importantMap();
            mapImportantMap.putAll(map);
            mapImportantMap.put("promotions", promotionIdList);
            service.runAsync(smartInputData, new SmartService.Callback() { // from class: X.12wp
                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                public final void onSmartResult(SmartOutputData smartOutputData) {
                    String string;
                    List list;
                    if (smartOutputData != null && smartOutputData.success()) {
                        Object extData = smartOutputData.getExtData("target_ids");
                        if (extData instanceof List) {
                            list = (List) extData;
                            if (list != null && (!list.isEmpty())) {
                                callback.invoke(new C622060OLh(true, list, null, 4));
                                return;
                            }
                        } else {
                            list = null;
                        }
                        callback.invoke(new C622060OLh(false, list, "targetIds is empty"));
                        return;
                    }
                    Function1<C622060OLh, Unit> function1 = callback;
                    if (smartOutputData == null || (string = Integer.valueOf(smartOutputData.getErrorCode()).toString()) == null) {
                        string = "";
                    }
                    function1.invoke(new C622060OLh(false, null, string, 2));
                }
            });
            return;
        }
        callback.invoke(new C622060OLh(false, null, "service disable", 2));
    }

    public static void LIZLLL(C19898112mW c19898112mW, Function1 function1, Float f, Float f2, Float f3) {
        IECLocalLogApi iECLocalLogApiLocalLog;
        String str;
        function1.invoke(c19898112mW);
        IECLocalService eCLocalService = ECLocalService.INSTANCE.getInstance();
        if (eCLocalService != null && (iECLocalLogApiLocalLog = eCLocalService.localLog()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("商列端智能预测结果：");
            String str2 = "";
            if (c19898112mW.LIZ) {
                str = "";
            } else {
                str = "不";
            }
            sb.append(str);
            sb.append("预加载数据,");
            if (!c19898112mW.LIZIZ) {
                str2 = "不";
            }
            sb.append(str2);
            sb.append("预加载布局");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("商列模型预测唤起商列概率为");
            sb2.append(f);
            sb2.append(",数据预加载阈值为");
            sb2.append(f2);
            sb2.append(",布局预加载阈值为");
            sb2.append(f3);
            sb2.append(",决策结果为 ");
            sb2.append(strRelease);
            iECLocalLogApiLocalLog.log(4, "LIVE_PROMOTION_LIST", StringBuilderCache.release(sb2));
        }
    }

    @Override // X.InterfaceC622080OLj
    public final void LIZJ(Map<String, String> map, String str, String str2, String str3, final Function4<? super Boolean, ? super Float, ? super Float, ? super String, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (map == null) {
            return;
        }
        SmartService service = SmartServiceManager.Companion.instance().getService("smart_live_popup_card_preload");
        if (service != null && service.enable()) {
            SmartInputData smartInputData = new SmartInputData(0, 1, null);
            Map<String, Object> mapImportantMap = smartInputData.importantMap();
            mapImportantMap.putAll(map);
            if (str != null) {
                mapImportantMap.put("promotion_id", str);
            }
            if (str2 != null) {
                mapImportantMap.put("product_id", str2);
            }
            if (str3 != null) {
                mapImportantMap.put("commodity_type", str3);
            }
            service.runAsync(smartInputData, new SmartService.Callback() { // from class: X.12wr
                @Override // com.ss.ugc.clientai.core.api.SmartService.Callback
                public final void onSmartResult(SmartOutputData smartOutputData) {
                    String string;
                    float fFloatValue;
                    float fFloatValue2;
                    String str4 = "";
                    if (smartOutputData != null && smartOutputData.success()) {
                        Float value = smartOutputData.getValue();
                        if (value != null) {
                            fFloatValue = value.floatValue();
                        } else {
                            fFloatValue = -1.0f;
                        }
                        Float f = (Float) smartOutputData.getExtData("threshold");
                        if (f != null) {
                            fFloatValue2 = f.floatValue();
                        } else {
                            fFloatValue2 = 0.5f;
                        }
                        if (fFloatValue >= fFloatValue2) {
                            callback.invoke(Boolean.TRUE, Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2), "");
                            return;
                        } else {
                            callback.invoke(Boolean.FALSE, Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2), "");
                            return;
                        }
                    }
                    Function4<Boolean, Float, Float, String, Unit> function4 = callback;
                    Boolean bool = Boolean.FALSE;
                    if (smartOutputData != null && (string = Integer.valueOf(smartOutputData.getErrorCode()).toString()) != null) {
                        str4 = string;
                    }
                    function4.invoke(bool, null, null, str4);
                }
            });
            return;
        }
        callback.invoke(Boolean.FALSE, null, null, "service disable");
    }
}
