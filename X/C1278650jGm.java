package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0jGm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1278650jGm implements InterfaceC1775990wCw {
    public static final C1278650jGm LIZ = new C1278650jGm();

    @Override // X.InterfaceC1775990wCw
    public final int LIZ(String abKey, int i) {
        Intrinsics.checkNotNullParameter(abKey, "abKey");
        return ((Number) LJ(Integer.valueOf(i), abKey)).intValue();
    }

    @Override // X.InterfaceC1775990wCw
    public final boolean LIZIZ(String abKey, boolean z) {
        Intrinsics.checkNotNullParameter(abKey, "abKey");
        return ((Boolean) LJ(Boolean.valueOf(z), abKey)).booleanValue();
    }

    @Override // X.InterfaceC1775990wCw
    public final String LIZJ(String abKey, String defaultValue) {
        Intrinsics.checkNotNullParameter(abKey, "abKey");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return (String) LJ(defaultValue, abKey);
    }

    @Override // X.InterfaceC1775990wCw
    public final float LIZLLL(String abKey, float f) {
        Intrinsics.checkNotNullParameter(abKey, "abKey");
        return ((Number) LJ(Float.valueOf(f), abKey)).floatValue();
    }

    public static Object LJ(Object obj, String str) throws NumberFormatException {
        Object objFromJson;
        try {
            Intrinsics.checkNotNull(obj);
            Class<?> cls = obj.getClass();
            Object valueByKey = ConfigCenter.getInstance().getValueByKey(str);
            if (valueByKey == null) {
                return obj;
            }
            String string = valueByKey.toString();
            if (cls.isAssignableFrom(Integer.TYPE)) {
                objFromJson = Integer.valueOf(string);
            } else if (cls.isAssignableFrom(Boolean.TYPE)) {
                objFromJson = Boolean.valueOf(Boolean.parseBoolean(string));
            } else {
                objFromJson = string;
                if (!cls.isAssignableFrom(String.class)) {
                    if (cls.isAssignableFrom(Float.TYPE)) {
                        objFromJson = Float.valueOf(Float.parseFloat(string));
                    } else if (cls.isAssignableFrom(Double.TYPE)) {
                        objFromJson = Double.valueOf(string);
                    } else if (cls.isAssignableFrom(Long.TYPE)) {
                        objFromJson = Long.valueOf(string);
                    } else if (cls.isAssignableFrom(Byte.TYPE)) {
                        objFromJson = Byte.valueOf(string);
                    } else if (cls.isAssignableFrom(Short.TYPE)) {
                        objFromJson = Short.valueOf(string);
                    } else if (cls.isAssignableFrom(Character.TYPE)) {
                        Character orNull = StringsKt___StringsKt.getOrNull(string, 0);
                        objFromJson = orNull;
                        if (orNull == null) {
                            objFromJson = obj;
                        }
                    } else {
                        objFromJson = CukaieManifest.LJ().fromJson(string, (Class) cls);
                    }
                }
            }
            C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
            Objects.toString(objFromJson);
            c1776240wDL.LIZLLL("ILASettings");
            return objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.ila.ila6", "rea1gva", "java/lang/Exception", ProfileManager.VERSION);
            C1776240wDL.LIZJ.LJI("ILASettings", e);
            return obj;
        }
    }
}
