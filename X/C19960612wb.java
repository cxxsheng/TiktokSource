package X;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.infra.TriggerConfig;
import com.ss.android.ugc.aweme.ml.infra.TriggerEvent;
import com.ss.ugc.clientai.core.api.SmartInputData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12wb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19960612wb {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.util.Map r3, java.lang.String r4, X.AbstractC19939512tC r5) {
        /*
            r2 = 0
            if (r5 == 0) goto L1a
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.LJIIJJI()
            if (r0 == 0) goto L1a
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getAuthor()
            if (r0 == 0) goto L1a
            java.lang.String r1 = r0.getNickname()
            if (r1 == 0) goto L1a
            java.lang.String r0 = "predict_nick_name"
            r3.put(r0, r1)
        L1a:
            if (r4 == 0) goto L52
            if (r5 == 0) goto L20
            java.lang.String r2 = r5.LIZIZ
        L20:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)
            if (r0 == 0) goto L52
            r2 = 1
        L27:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.lang.String r0 = "use_event_item_id"
            r3.put(r0, r1)
            if (r5 == 0) goto L36
            java.lang.String r1 = r5.LIZIZ
            if (r1 != 0) goto L39
        L36:
            r1 = r4
            if (r1 == 0) goto L48
        L39:
            java.lang.String r0 = "awemeId"
            r3.put(r0, r1)
            java.lang.String r0 = "aweme_id"
            r3.put(r0, r1)
            java.lang.String r0 = "item_id"
            r3.put(r0, r1)
        L48:
            if (r2 != 0) goto L51
            if (r4 == 0) goto L51
            java.lang.String r0 = "org_aweme_id"
            r3.put(r0, r4)
        L51:
            return
        L52:
            r2 = 0
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19960612wb.LIZIZ(java.util.Map, java.lang.String, X.12tC):void");
    }

    public static void LIZ(TriggerConfig trigger, TriggerEvent event, C19948512ue c19948512ue, SmartInputData inputData) {
        String strLJIIIZ;
        Aweme awemeLJIIJJI;
        Aweme awemeLJIIJJI2;
        String str;
        Iterable<String> fieldList;
        JsonElement jsonElement;
        String asString;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        Map<String, Object> mapImportantMap = inputData.importantMap();
        mapImportantMap.put("all_trigger_times", Integer.valueOf(trigger.getTriggerTimes()));
        mapImportantMap.put("cur_event_trigger_times", Integer.valueOf(event.getRunTimes()));
        mapImportantMap.put("cur_trigger_event_name", event.getEvent());
        mapImportantMap.put("cur_trigger_event_type", event.getType().toString());
        long jCurrentTimeMillis = 0;
        if (trigger.getLastTriggerTime() > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - trigger.getLastTriggerTime();
        }
        mapImportantMap.put("last_run_gap", Long.valueOf(jCurrentTimeMillis));
        String fields = event.getFields();
        if (c19948512ue != null && fields != null) {
            if (Intrinsics.areEqual(fields, "all")) {
                fieldList = c19948512ue.LIZ();
            } else {
                fieldList = event.getFieldList();
            }
            if (fieldList != null) {
                for (String str2 : fieldList) {
                    Object objLIZIZ = c19948512ue.LIZIZ(str2);
                    if (objLIZIZ != null) {
                        JsonObject fieldNameMap = event.getFieldNameMap();
                        if (fieldNameMap != null && (jsonElement = fieldNameMap.get(str2)) != null && (asString = jsonElement.getAsString()) != null) {
                            str2 = asString;
                        }
                        mapImportantMap.put(str2, objLIZIZ);
                    }
                }
            }
        }
        int i = C19961412wj.LIZ[event.getType().ordinal()];
        Aweme awemeLJIIJJI3 = null;
        String str3 = null;
        Aweme awemeLJIIJJI4 = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4 && i != 5) {
                        return;
                    }
                    AbstractC19939512tC abstractC19939512tC = AbstractC19939512tC.LJIILJJIL;
                    if (abstractC19939512tC != null) {
                        awemeLJIIJJI2 = abstractC19939512tC.LJIIJJI();
                    } else {
                        awemeLJIIJJI2 = null;
                    }
                    inputData.LJII = awemeLJIIJJI2;
                    if (abstractC19939512tC != null) {
                        str = abstractC19939512tC.LJFF;
                    } else {
                        str = null;
                    }
                    inputData.LIZIZ = str;
                    LIZIZ(mapImportantMap, null, abstractC19939512tC);
                    return;
                }
                if (c19948512ue == null) {
                    return;
                }
                String strLJIIIZ2 = c19948512ue.LJIIIZ("awemeId");
                if (strLJIIIZ2 == null && (strLJIIIZ2 = c19948512ue.LJIIIZ("aweme_id")) == null) {
                    strLJIIIZ2 = c19948512ue.LJIIIZ("item_id");
                }
                AbstractC19939512tC abstractC19939512tCLIZJ = C19939612tD.LIZJ(strLJIIIZ2);
                if (abstractC19939512tCLIZJ == null && (abstractC19939512tCLIZJ = AbstractC19939512tC.LJIILJJIL) == null) {
                    awemeLJIIJJI = null;
                } else {
                    awemeLJIIJJI = abstractC19939512tCLIZJ.LJIIJJI();
                }
                inputData.LJII = awemeLJIIJJI;
                String strLJIIIZ3 = c19948512ue.LJIIIZ("enterType");
                if (strLJIIIZ3 == null) {
                    String strLJIIIZ4 = c19948512ue.LJIIIZ("enter_from");
                    if (strLJIIIZ4 == null) {
                        if (abstractC19939512tCLIZJ != null) {
                            str3 = abstractC19939512tCLIZJ.LJFF;
                        }
                    } else {
                        str3 = strLJIIIZ4;
                    }
                } else {
                    str3 = strLJIIIZ3;
                }
                inputData.LIZIZ = str3;
                LIZIZ(mapImportantMap, strLJIIIZ2, abstractC19939512tCLIZJ);
                return;
            }
            if (c19948512ue == null) {
                return;
            }
            Aweme awemeLIZ = C19947612uV.LIZ(c19948512ue);
            if ((awemeLIZ == null || (strLJIIIZ = awemeLIZ.getAid()) == null) && (strLJIIIZ = c19948512ue.LJIIIZ("awemeId")) == null) {
                strLJIIIZ = c19948512ue.LJIIIZ("aweme_id");
            }
            AbstractC19939512tC abstractC19939512tCLIZIZ = C19939612tD.LIZIZ(awemeLIZ, strLJIIIZ);
            if (abstractC19939512tCLIZIZ != null || (abstractC19939512tCLIZIZ = AbstractC19939512tC.LJIILJJIL) != null) {
                awemeLJIIJJI4 = abstractC19939512tCLIZIZ.LJIIJJI();
            }
            inputData.LJII = awemeLJIIJJI4;
            String strLJIIIZ5 = c19948512ue.LJIIIZ("enterType");
            if (strLJIIIZ5 == null) {
                strLJIIIZ5 = c19948512ue.LJIIIZ("enter_from");
            }
            inputData.LIZIZ = strLJIIIZ5;
            LIZIZ(mapImportantMap, strLJIIIZ, abstractC19939512tCLIZIZ);
            return;
        }
        if (c19948512ue == null) {
            return;
        }
        String strLIZJ = C19948812uh.LIZJ(c19948512ue);
        AbstractC19939512tC abstractC19939512tCLIZJ2 = C19939612tD.LIZJ(strLIZJ);
        if (abstractC19939512tCLIZJ2 != null || (abstractC19939512tCLIZJ2 = AbstractC19939512tC.LJIILJJIL) != null) {
            awemeLJIIJJI3 = abstractC19939512tCLIZJ2.LJIIJJI();
        }
        inputData.LJII = awemeLJIIJJI3;
        String strLJIIIZ6 = c19948512ue.LJIIIZ("enterType");
        if (strLJIIIZ6 == null) {
            strLJIIIZ6 = c19948512ue.LJIIIZ("enter_from");
        }
        inputData.LIZIZ = strLJIIIZ6;
        LIZIZ(mapImportantMap, strLIZJ, abstractC19939512tCLIZJ2);
    }
}
