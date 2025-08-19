package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jfm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294150jfm {
    /* JADX WARN: Removed duplicated region for block: B:32:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZLLL(java.lang.String r8) {
        /*
            r4 = 0
            if (r8 != 0) goto L4
            return r4
        L4:
            boolean r0 = kotlin.text.StringsKt.isBlank(r8)
            r7 = 1
            r0 = r0 ^ 1
            r3 = 0
            if (r0 == 0) goto L66
            int r6 = r8.length()
            int r6 = r6 - r7
            r5 = 0
            r2 = 0
        L15:
            if (r5 > r6) goto L39
            if (r2 != 0) goto L37
            r0 = r5
        L1a:
            char r1 = r8.charAt(r0)
            r0 = 32
            int r0 = kotlin.jvm.internal.Intrinsics.compare(r1, r0)
            if (r0 > 0) goto L35
            r0 = 1
        L27:
            if (r2 != 0) goto L30
            if (r0 != 0) goto L2d
            r2 = 1
            goto L15
        L2d:
            int r5 = r5 + 1
            goto L15
        L30:
            if (r0 == 0) goto L39
            int r6 = r6 + (-1)
            goto L15
        L35:
            r0 = 0
            goto L27
        L37:
            r0 = r6
            goto L1a
        L39:
            int r0 = r6 + 1
            java.lang.CharSequence r0 = r8.subSequence(r5, r0)
            java.lang.String r2 = r0.toString()
            java.lang.String r0 = "{"
            r1 = 2
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r2, r0, r3, r1, r4)
            if (r0 == 0) goto L55
            java.lang.String r0 = "}"
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r2, r0, r3, r1, r4)
            if (r0 == 0) goto L55
            goto L67
        L55:
            java.lang.String r0 = "["
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r2, r0, r3, r1, r4)
            if (r0 == 0) goto L66
            java.lang.String r0 = "]"
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r2, r0, r3, r1, r4)
            if (r0 == 0) goto L66
            goto L67
        L66:
            r7 = 0
        L67:
            if (r7 != 0) goto L6a
            return r8
        L6a:
            com.google.gson.JsonParser r0 = new com.google.gson.JsonParser     // Catch: java.lang.Exception -> L88
            r0.<init>()     // Catch: java.lang.Exception -> L88
            com.google.gson.JsonElement r0 = r0.parse(r8)     // Catch: java.lang.Exception -> L88
            com.google.gson.JsonObject r1 = r0.getAsJsonObject()     // Catch: java.lang.Exception -> L88
            com.google.gson.GsonBuilder r0 = new com.google.gson.GsonBuilder     // Catch: java.lang.Exception -> L88
            r0.<init>()     // Catch: java.lang.Exception -> L88
            r0.setPrettyPrinting()     // Catch: java.lang.Exception -> L88
            com.google.gson.Gson r0 = r0.create()     // Catch: java.lang.Exception -> L88
            java.lang.String r8 = r0.toJson(r1)     // Catch: java.lang.Exception -> L88
            return r8
        L88:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sd.deb.msg5.ms.typ2"
            java.lang.String r2 = "ggsforstr2"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1294150jfm.LIZLLL(java.lang.String):java.lang.String");
    }

    public static Object LIZIZ(String value, Field field) {
        String name;
        String name2;
        Intrinsics.checkNotNullParameter(value, "value");
        List<String> list = C1294160jfn.LIZ;
        Class<?> type = field.getType();
        if (type != null) {
            name = type.getName();
        } else {
            name = null;
        }
        if (CollectionsKt___CollectionsKt.contains(list, name)) {
            return LIZ(value, field);
        }
        List<String> list2 = C1294160jfn.LIZIZ;
        Class<?> type2 = field.getType();
        if (type2 != null) {
            name2 = type2.getName();
        } else {
            name2 = null;
        }
        if (!CollectionsKt___CollectionsKt.contains(list2, name2)) {
            return null;
        }
        return LIZJ(value, field);
    }

    public static Object LIZJ(String str, Field field) {
        String name;
        String name2;
        Class<?> type;
        Class<?> type2;
        if (field == null) {
            name = null;
        } else {
            try {
                name = field.getName();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.deb.msg5.ms.typ2", "con1objty", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        if (Intrinsics.areEqual(name, "attachments")) {
            Type type3 = new TypeToken<ArrayList<Attachment>>() { // from class: X.0jfo
            }.getType();
            Intrinsics.checkNotNullExpressionValue(type3, "getType(...)");
            return GsonUtil.LJFF(str, type3);
        }
        if (field == null) {
            name2 = null;
        } else {
            name2 = field.getName();
        }
        if (Intrinsics.areEqual(name2, "settingInfo")) {
            return GsonUtil.LJ(ConversationSettingInfo.class, str);
        }
        if (field == null) {
            type = null;
        } else {
            type = field.getType();
        }
        Objects.toString(type);
        if (field == null) {
            type2 = null;
        } else {
            type2 = field.getType();
        }
        return GsonUtil.LJ(type2, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x0004  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object LIZ(java.lang.String r6, java.lang.reflect.Field r7) {
        /*
            r5 = 0
            if (r7 == 0) goto L4
            goto L6
        L4:
            r1 = r5
            goto L10
        L6:
            java.lang.Class r0 = r7.getType()     // Catch: java.lang.Exception -> L89
            if (r0 == 0) goto L4
            java.lang.String r1 = r0.getName()     // Catch: java.lang.Exception -> L89
        L10:
            java.lang.Class r0 = java.lang.Integer.TYPE     // Catch: java.lang.Exception -> L89
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Exception -> L89
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L89
            if (r0 == 0) goto L25
            int r0 = java.lang.Integer.parseInt(r6)     // Catch: java.lang.Exception -> L89
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Exception -> L89
            return r6
        L25:
            java.lang.Class r0 = java.lang.Long.TYPE     // Catch: java.lang.Exception -> L89
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Exception -> L89
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L89
            if (r0 == 0) goto L3a
            long r0 = java.lang.Long.parseLong(r6)     // Catch: java.lang.Exception -> L89
            java.lang.Long r6 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L89
            return r6
        L3a:
            java.lang.Class r0 = java.lang.Short.TYPE     // Catch: java.lang.Exception -> L89
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Exception -> L89
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L89
            if (r0 == 0) goto L4f
            short r0 = java.lang.Short.parseShort(r6)     // Catch: java.lang.Exception -> L89
            java.lang.Short r6 = java.lang.Short.valueOf(r0)     // Catch: java.lang.Exception -> L89
            return r6
        L4f:
            java.lang.Class r0 = java.lang.Float.TYPE     // Catch: java.lang.Exception -> L89
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Exception -> L89
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L89
            if (r0 == 0) goto L64
            float r0 = java.lang.Float.parseFloat(r6)     // Catch: java.lang.Exception -> L89
            java.lang.Float r6 = java.lang.Float.valueOf(r0)     // Catch: java.lang.Exception -> L89
            return r6
        L64:
            java.lang.Class r0 = java.lang.Double.TYPE     // Catch: java.lang.Exception -> L89
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Exception -> L89
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L89
            if (r0 == 0) goto L79
            double r0 = java.lang.Double.parseDouble(r6)     // Catch: java.lang.Exception -> L89
            java.lang.Double r6 = java.lang.Double.valueOf(r0)     // Catch: java.lang.Exception -> L89
            return r6
        L79:
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            java.lang.String r0 = r0.getName()     // Catch: java.lang.Exception -> L89
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L89
            if (r0 == 0) goto L95
            r6.toString()     // Catch: java.lang.Exception -> L89
            return r6
        L89:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.i.sd.deb.msg5.ms.typ2"
            java.lang.String r2 = "con14basty"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L95:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1294150jfm.LIZ(java.lang.String, java.lang.reflect.Field):java.lang.Object");
    }
}
