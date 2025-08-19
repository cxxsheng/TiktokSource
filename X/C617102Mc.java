package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.common.circle.label.ICircleLabel;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Mc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C617102Mc {
    public static boolean LIZ(ICircleLabel iCircleLabel) throws SecurityException {
        ArrayList arrayList;
        try {
            Field[] declaredFields = iCircleLabel.getClass().getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            arrayList = new ArrayList();
            for (Field field : declaredFields) {
                if (field.getAnnotation(SerializedName.class) != null) {
                    arrayList.add(field);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.ci.lab.ici", "isempobj", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Field field2 = (Field) it.next();
                field2.setAccessible(true);
                if (field2.get(iCircleLabel) != null) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public static List<String> LIZIZ(ICircleLabel iCircleLabel) throws SecurityException {
        String strValue;
        try {
            Field[] declaredFields = iCircleLabel.getClass().getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            ArrayList arrayList = new ArrayList(declaredFields.length);
            for (Field field : declaredFields) {
                field.setAccessible(true);
                arrayList.add(field);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                SerializedName serializedName = (SerializedName) ((Field) it.next()).getAnnotation(SerializedName.class);
                if (serializedName != null) {
                    strValue = serializedName.value();
                } else {
                    strValue = null;
                }
                if (strValue != null) {
                    arrayList2.add(strValue);
                }
            }
            return arrayList2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.ci.lab.ici", "matkli", "java/lang/Exception", ProfileManager.VERSION);
            ALog.i("CircleManager", "matchKeyList error");
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }
}
