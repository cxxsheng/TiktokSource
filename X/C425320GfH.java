package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0GfH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425320GfH {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LJ(String str) {
        Map<String, String> mapLJIILJJIL = null;
        if (str != null) {
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("trans_metrics");
                if (jSONObjectOptJSONObject == null) {
                    return null;
                }
                mapLJIILJJIL = CreativeMonitorExperiment.LJIILJJIL(jSONObjectOptJSONObject);
                return mapLJIILJJIL;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.mon.bu.ef.CreativeBizEffectMobHelper", "handleServerTransParams", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
            }
        }
        return mapLJIILJJIL;
    }

    public static Map LIZ(Map map, boolean z) {
        String str;
        if (z) {
            str = "mv";
        } else {
            str = "prop";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str2 : map.keySet()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('_');
            sb.append(str2);
            linkedHashMap.put(StringBuilderCache.release(sb), String.valueOf(map.get(str2)));
        }
        return linkedHashMap;
    }

    public static Map LIZLLL(Object obj, String bizCoreMobEventName) {
        String bizExtra;
        Intrinsics.checkNotNullParameter(bizCoreMobEventName, "bizCoreMobEventName");
        if (obj instanceof GenericTemplate) {
            CKGenericTemplateModel genericTemplateModel = ((GenericTemplate) obj).getGenericTemplateModel();
            if (genericTemplateModel != null) {
                bizExtra = genericTemplateModel.getBizExtra();
            } else {
                bizExtra = null;
            }
            Map mapLJ = LJ(bizExtra);
            if (mapLJ == null || !(!mapLJ.isEmpty())) {
                return null;
            }
            return LIZ(mapLJ, !GenericTemplateExtKt.isEffectTypeOfGenericTemplate((Effect) obj));
        }
        if (obj instanceof CKGenericTemplateModel) {
            Map mapLJ2 = LJ(((CKGenericTemplateModel) obj).getBizExtra());
            if (mapLJ2 == null || !(!mapLJ2.isEmpty())) {
                return null;
            }
            return LIZ(mapLJ2, true);
        }
        if (obj instanceof TemplateResponseItem) {
            Map mapLJ3 = LJ(((TemplateResponseItem) obj).getBizExtra());
            if (mapLJ3 == null || !(!mapLJ3.isEmpty())) {
                return null;
            }
            return LIZ(mapLJ3, true);
        }
        if (obj instanceof Effect) {
            Map mapLJ4 = LJ(((Effect) obj).getBizExtra());
            if (mapLJ4 == null || !(!mapLJ4.isEmpty())) {
                return null;
            }
            return LIZ(mapLJ4, false);
        }
        if (obj instanceof NewFaceStickerBean) {
            Map mapLJ5 = LJ(((NewFaceStickerBean) obj).bizExtra);
            if (mapLJ5 == null || !(!mapLJ5.isEmpty())) {
                return null;
            }
            return LIZ(mapLJ5, false);
        }
        return new LinkedHashMap();
    }

    public static void LIZIZ(EventMapBuilder eventMapBuilder, String bizCoreMobEventName, Object obj) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(bizCoreMobEventName, "bizCoreMobEventName");
        Map<? extends String, ? extends String> mapLIZLLL = LIZLLL(obj, bizCoreMobEventName);
        if (mapLIZLLL != null) {
            eventMapBuilder.appendParam(mapLIZLLL);
        }
    }

    public static void LIZJ(String bizCoreMobEventName, String str, EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(bizCoreMobEventName, "bizCoreMobEventName");
        Map mapLJ = LJ(str);
        if (mapLJ != null && (!mapLJ.isEmpty())) {
            eventMapBuilder.appendParam(LIZ(mapLJ, true));
        }
    }
}
