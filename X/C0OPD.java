package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.livesdk.livecommerce.skin.ECLiveSkinUtil;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinBaseViewUIConfig;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinTabUIConfig;
import com.bytedance.android.livesdk.livecommerce.skin.model.ECLiveSkinTextElement;
import com.bytedance.android.livesdk.livecommerce.skin.model.tab.ECLiveSkinTabEnhanceElement;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0OPD, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OPD {
    public final Integer LIZJ(int i, boolean z, boolean z2) {
        ECLiveSkinTextElement text;
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfigLIZ = LIZ(i, z, z2);
        if (eCLiveSkinBaseViewUIConfigLIZ != null && (text = eCLiveSkinBaseViewUIConfigLIZ.getText()) != null) {
            return Integer.valueOf(text.getFontSize());
        }
        return null;
    }

    public final Integer LIZLLL(int i, boolean z, boolean z2) {
        ECLiveSkinTextElement text;
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfigLIZ = LIZ(i, z, z2);
        if (eCLiveSkinBaseViewUIConfigLIZ != null && (text = eCLiveSkinBaseViewUIConfigLIZ.getText()) != null) {
            return Integer.valueOf(text.getFontWeight());
        }
        return null;
    }

    public final int[] LIZIZ(int i, boolean z, boolean z2) {
        ECLiveSkinTextElement text;
        List<String> color;
        ECLiveSkinBaseViewUIConfig eCLiveSkinBaseViewUIConfigLIZ = LIZ(i, z, z2);
        if (eCLiveSkinBaseViewUIConfigLIZ != null && (text = eCLiveSkinBaseViewUIConfigLIZ.getText()) != null && (color = text.getColor()) != null) {
            ArrayList arrayList = new ArrayList();
            for (String str : color) {
                ECColorUtils.INSTANCE.getClass();
                Integer numLIZIZ = ECColorUtils.LIZIZ(str);
                if (numLIZIZ != null) {
                    arrayList.add(Integer.valueOf(numLIZIZ.intValue()));
                }
            }
            return CollectionsKt___CollectionsKt.toIntArray(arrayList);
        }
        return null;
    }

    public static ECLiveSkinBaseViewUIConfig LIZ(int i, boolean z, boolean z2) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        ECLiveSkinUtil.LIZ.getClass();
        if (ECLiveSkinUtil.LJIIJ == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String str = (String) ECLiveSkinUtil.LJIIIZ.getValue();
            Intrinsics.checkNotNull(str);
            if (str.length() <= 0) {
                str = "{\"1\":{\"style\":{\"unselected\":{\"text\":{\"color\":[\"#FF7075\",\"#FF3344\"],\"font_size\":13,\"font_weight\":600}}}}}";
            }
            if (str.length() > 0) {
                JSONObject jSONObjectLIZ = ECLiveSkinUtil.LIZ(str, LiveAudienceAvatarConfig.DEFAULT);
                if (jSONObjectLIZ != null) {
                    Iterator<String> itKeys = jSONObjectLIZ.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        JSONObject jSONObjectOptJSONObject = jSONObjectLIZ.optJSONObject(next);
                        if (jSONObjectOptJSONObject != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) != null) {
                            try {
                                ECLiveSkinTabEnhanceElement eCLiveSkinTabEnhanceElement = (ECLiveSkinTabEnhanceElement) C19871112iA.LIZ.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, ECLiveSkinTabEnhanceElement.class);
                                if (eCLiveSkinTabEnhanceElement != null) {
                                    linkedHashMap.put(next, eCLiveSkinTabEnhanceElement);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ski.ecl1", "gtabenhski", "java/lang/Exception", ProfileManager.VERSION);
                                ECExceptionMonitor.ensureNotReachHere(e);
                            }
                        }
                    }
                }
                ECLiveSkinUtil.LJIIJ = linkedHashMap;
            }
        }
        Map<String, ECLiveSkinTabEnhanceElement> map = ECLiveSkinUtil.LJIIJ;
        if (map != null) {
            ECLiveSkinTabEnhanceElement eCLiveSkinTabEnhanceElement2 = (ECLiveSkinTabEnhanceElement) ((LinkedHashMap) map).get(String.valueOf(i));
            if (eCLiveSkinTabEnhanceElement2 != null) {
                if (!z) {
                    ECLiveSkinTabUIConfig style = eCLiveSkinTabEnhanceElement2.getStyle();
                    if (style == null) {
                        return null;
                    }
                    return style.getDisabled();
                }
                if (z2) {
                    ECLiveSkinTabUIConfig style2 = eCLiveSkinTabEnhanceElement2.getStyle();
                    if (style2 == null) {
                        return null;
                    }
                    return style2.getSelected();
                }
                ECLiveSkinTabUIConfig style3 = eCLiveSkinTabEnhanceElement2.getStyle();
                if (style3 == null) {
                    return null;
                }
                return style3.getUnselected();
            }
        }
        return null;
    }
}
