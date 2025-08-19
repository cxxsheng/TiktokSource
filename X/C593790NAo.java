package X;

import android.view.ViewGroup;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.ec.hybrid.anniex.ECLynxAnnieXCompat;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.bridge.ECBridgeMethodFinder;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxAnnieXBridgeRegistry;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.service.ECLynxAnnieXService;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.tasm.TemplateData;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NAo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593790NAo implements C0N19 {
    public static final C593790NAo LIZ = new C593790NAo();

    public final boolean LIZ(ECLynxLoadParam param, C593800NAp processParams) {
        String itemId;
        C593870NAw c593870NAw;
        C0NB3 c0nb3;
        String str;
        ECLynxCard eCLynxCard;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(processParams, "processParams");
        String strLJI = C593860NAv.LJI(C593860NAv.LJ(param));
        Lazy lazy = ECLynxAnnieXService.LIZ;
        String sceneId = param.LJIJ;
        String str2 = param.LJFF;
        ECHybridListItemVO eCHybridListItemVO = param.LJJIIJZLJL;
        Pair pair = null;
        if (eCHybridListItemVO != null) {
            itemId = eCHybridListItemVO.getItemId();
        } else {
            itemId = null;
        }
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        if (str2 != null && strLJI != null) {
            String strLJIIIZ = ECLynxAnnieXService.LJIIIZ(sceneId, str2, itemId);
            String schema = ECLynxAnnieXService.LJIIJ(strLJIIIZ, strLJI);
            synchronized (ECLynxAnnieXService.LJI) {
                List list = (List) ECLynxAnnieXService.LJFF().get(strLJIIIZ);
                if (list != null) {
                    list.remove(strLJI);
                }
            }
            AnnieXLynxModel annieXLynxModelLJIIJJI = ECLynxAnnieXCompat.LJIIJJI(schema);
            if (annieXLynxModelLJIIJJI != null) {
                Intrinsics.checkNotNullParameter(schema, "schema");
                AnnieXLynxView annieXLynxViewLIZ = AnnieXApiKt.LIZ(AnnieX.INSTANCE, "annie_ecommerce", schema);
                if (annieXLynxViewLIZ != null) {
                    pair = new Pair(annieXLynxModelLJIIJJI, annieXLynxViewLIZ);
                }
            }
        }
        if (pair == null) {
            return false;
        }
        AnnieXLynxModel annieXLynxModel = (AnnieXLynxModel) pair.getFirst();
        AnnieXLynxView annieXLynxView = (AnnieXLynxView) pair.getSecond();
        Object obj = annieXLynxModel.LJ;
        if (!(obj instanceof C593870NAw) || (c593870NAw = (C593870NAw) obj) == null) {
            return false;
        }
        int i = c593870NAw.LJIIJ;
        if (i > 0 && i != UIUtils.getScreenWidth(param.LIZIZ)) {
            return false;
        }
        Lazy lazy2 = ECMallLogUtil.LIZ;
        C0NB9 c0nb9 = C0NB9.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECLynxAnnieXPreloadCache: cacheParam.sceneId=");
        sb.append(c593870NAw.LIZLLL);
        sb.append(", param.itemType=");
        sb.append(param.LJIIZILJ);
        sb.append(", param.sceneID=");
        sb.append(param.LJIJ);
        sb.append(' ');
        ECMallLogUtil.LIZLLL(c0nb9, StringBuilderCache.release(sb));
        String str3 = c593870NAw.LJIIJJI;
        processParams.getClass();
        Intrinsics.checkNotNullParameter(str3, "<set-?>");
        processParams.LJ = str3;
        processParams.LIZIZ(param);
        IECLynxCardLifeCycle iECLynxCardLifeCycle = param.LJIIJJI;
        if (iECLynxCardLifeCycle != null) {
            C0NBG c0nbg = c593870NAw.LJI;
            if (c0nbg == null) {
                return false;
            }
            c0nbg.LIZ(iECLynxCardLifeCycle);
        }
        C593910NBa c593910NBa = new C593910NBa(param.LJIIJJI);
        processParams.LJFF = c593910NBa;
        C0NBY c0nby = c593870NAw.LJFF;
        if (c0nby == null) {
            return false;
        }
        ((ArrayList) c0nby.g).add(c593910NBa);
        C593900NAz c593900NAz = c593870NAw.LIZ;
        c593900NAz.LJFF = param.LJJII;
        c593900NAz.LJI = param.LJJIIZ;
        processParams.LJI = c593900NAz;
        processParams.LJIILIIL = c593870NAw.LJ;
        ECLynxAnnieXCompat.LJIILJJIL(annieXLynxModel, processParams);
        processParams.LIZJ = annieXLynxView;
        processParams.LIZLLL = true;
        processParams.LJIILJJIL = c593870NAw.LJII;
        if (!processParams.LIZ() || (c0nb3 = c593870NAw.LJIIIIZZ) == null) {
            return false;
        }
        c0nb3.LIZ = processParams;
        ECLynxAnnieXBridgeRegistry eCLynxAnnieXBridgeRegistry = c593870NAw.LJIIIZ;
        if (eCLynxAnnieXBridgeRegistry == null) {
            return false;
        }
        Map<String, IDLXBridgeMethod> map = param.LJIILL;
        if (map != null) {
            ECBridgeMethodFinder eCBridgeMethodFinder = eCLynxAnnieXBridgeRegistry.LIZ;
            if (eCBridgeMethodFinder.LIZIZ == null) {
                eCBridgeMethodFinder.LIZIZ = new LinkedHashMap();
            }
            Map<String, IDLXBridgeMethod> map2 = eCLynxAnnieXBridgeRegistry.LIZ.LIZIZ;
            if (map2 != null) {
                map2.putAll(map);
            }
        }
        eCLynxAnnieXBridgeRegistry.LIZ(processParams);
        String str4 = c593870NAw.LJ;
        C590420Myz c590420Myz = C590420Myz.LIZ;
        Map<String, Object> map3 = param.LJIILIIL;
        Map<String, Object> map4 = param.LJIIL;
        c590420Myz.getClass();
        Map data = C590420Myz.LIZIZ(str4, map3, map4);
        ECMallLogUtil.LIZLLL(c0nb9, "--------Preload GlobProps---------");
        for (Map.Entry entry : ((LinkedHashMap) data).entrySet()) {
            Lazy lazy3 = ECMallLogUtil.LIZ;
            C0NB9 c0nb92 = C0NB9.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("key=");
            sb2.append((String) entry.getKey());
            sb2.append(", value=");
            sb2.append(entry.getValue());
            ECMallLogUtil.LIZLLL(c0nb92, StringBuilderCache.release(sb2));
        }
        Lazy lazy4 = ECLynxAnnieXCompat.LIZ;
        Intrinsics.checkNotNullParameter(data, "data");
        AnnieXLynxView annieXLynxView2 = processParams.LIZJ;
        if (annieXLynxView2 != null) {
            TemplateData templateDataFromMap = TemplateData.fromMap(data);
            Intrinsics.checkNotNullExpressionValue(templateDataFromMap, "fromMap(...)");
            annieXLynxView2.updateGlobalProps(templateDataFromMap);
            annieXLynxView2.sendEvent("globalPropsUpdated", null, true);
        }
        ViewGroup viewGroup = param.LIZJ;
        ViewGroup.LayoutParams layoutParams = param.LJIILJJIL;
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -2);
        }
        viewGroup.addView(annieXLynxView, layoutParams);
        if (!Intrinsics.areEqual(param.LIZ, "cache") && (str = param.LJII) != null && (eCLynxCard = param.LJJIIJ) != null) {
            eCLynxCard.LJIIIIZZ(str, param.LJJIIJZLJL, param.LIZJ);
        }
        annieXLynxView.startLynxRuntime();
        annieXLynxView.sendGlobalEvent("startLynxRuntime", new JavaOnlyArray());
        Lazy lazy5 = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C0NB9.LIZIZ, "loadByPreLoadCache: startLynxRuntime itemType=" + c593870NAw.LIZIZ + ", schema=" + c593870NAw.LJ);
        return true;
    }
}
