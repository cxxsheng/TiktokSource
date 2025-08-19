package com.bytedance.android.ec.common.impl.debugtool;

import X.C335700Cz7;
import X.C335760CzD;
import android.content.Context;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class BottomV2Dialog extends BaseConfigDialog {
    @Override // com.bytedance.android.ec.common.impl.debugtool.BaseConfigDialog
    public LinkedHashMap<String, Object> loadSetting() {
        Object objFromJson = GsonUtil.fromJson(GsonUtil.toJson(C335700Cz7.LIZ()), (Class<Object>) LinkedHashMap.class);
        if (objFromJson instanceof LinkedHashMap) {
            return (LinkedHashMap) objFromJson;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomV2Dialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final String buildToast(C335760CzD c335760CzD) {
        if (Intrinsics.areEqual(c335760CzD.LIZ, "enable_force_change")) {
            Object obj = c335760CzD.LIZIZ;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) obj).booleanValue()) {
                return "请重新打开商详";
            }
            return "配置已更新";
        }
        return "配置已更新";
    }

    @Override // com.bytedance.android.ec.common.impl.debugtool.BaseConfigDialog
    public C335760CzD buildSettingItem(String key, Object value) {
        String str;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (Intrinsics.areEqual(key, "enable_force_change")) {
            str = "强制修改底部样式";
        } else if (Intrinsics.areEqual(key, "force_slice")) {
            str = "slice 底部";
        } else {
            str = null;
        }
        return new C335760CzD(key, value, str);
    }

    @Override // com.bytedance.android.ec.common.impl.debugtool.BaseConfigDialog
    public void onSettingUpdate(C335760CzD item, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        Intrinsics.checkNotNullParameter(map, "map");
        ECSPService eCSPService = ECSPService.INSTANCE;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        eCSPService.putString("pdp_bottom_nav_config", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(getContext(), buildToast(item), 0));
    }
}
