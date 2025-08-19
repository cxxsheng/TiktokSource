package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0Qb7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677540Qb7 {
    public static final Map<String, EventMapBuilder> LIZ = new LinkedHashMap();
    public static final Map<String, EventMapBuilder> LIZIZ = new LinkedHashMap();

    public static void LIZ(String effectId, EventMapBuilder eventMapBuilder) {
        Map<String, String> mapBuilder;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        EventMapBuilder eventMapBuilder2 = (EventMapBuilder) ((LinkedHashMap) LIZIZ).get(effectId);
        if (eventMapBuilder2 != null) {
            mapBuilder = eventMapBuilder2.builder();
        } else {
            mapBuilder = null;
        }
        eventMapBuilder.appendParam(mapBuilder);
    }

    public static void LIZIZ(String effectId, EventMapBuilder eventMapBuilder) {
        Map<String, String> mapBuilder;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        EventMapBuilder eventMapBuilder2 = (EventMapBuilder) ((LinkedHashMap) LIZ).get(effectId);
        if (eventMapBuilder2 != null) {
            mapBuilder = eventMapBuilder2.builder();
        } else {
            mapBuilder = null;
        }
        eventMapBuilder.appendParam(mapBuilder);
    }

    public static void LIZJ(String effectId, String str, String str2) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        ((LinkedHashMap) LIZIZ).clear();
        ((LinkedHashMap) LIZ).clear();
        if (str2 == null) {
            return;
        }
        try {
            HashMap map = (HashMap) C01ZR.LJ(new JSONObject(str2));
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) String.valueOf(map.get("to_record")), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) String.valueOf(map.get("to_publish")), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                Object value = entry.getValue();
                if (listSplit$default.contains(str3)) {
                    String string = value.toString();
                    LinkedHashMap linkedHashMap = (LinkedHashMap) LIZ;
                    Object eventMapBuilder = linkedHashMap.get(effectId);
                    if (eventMapBuilder == null) {
                        eventMapBuilder = new EventMapBuilder();
                        linkedHashMap.put(effectId, eventMapBuilder);
                    }
                    ((EventMapBuilder) eventMapBuilder).appendParam(str3, string);
                }
                if (listSplit$default2.contains(str3)) {
                    String string2 = value.toString();
                    LinkedHashMap linkedHashMap2 = (LinkedHashMap) LIZIZ;
                    Object eventMapBuilder2 = linkedHashMap2.get(effectId);
                    if (eventMapBuilder2 == null) {
                        eventMapBuilder2 = new EventMapBuilder();
                        linkedHashMap2.put(effectId, eventMapBuilder2);
                    }
                    ((EventMapBuilder) eventMapBuilder2).appendParam(str3, string2);
                }
            }
            if (str != null) {
                LinkedHashMap linkedHashMap3 = (LinkedHashMap) LIZIZ;
                Object eventMapBuilder3 = linkedHashMap3.get(effectId);
                if (eventMapBuilder3 == null) {
                    eventMapBuilder3 = new EventMapBuilder();
                    linkedHashMap3.put(effectId, eventMapBuilder3);
                }
                ((EventMapBuilder) eventMapBuilder3).appendParam("md5", str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.mob.EffectStaticParams", "setEffectParams", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
