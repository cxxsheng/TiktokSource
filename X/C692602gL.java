package X;

import android.content.res.Resources;
import android.os.Build;
import com.bytedance.mira.core.MiraResourcesManager;
import com.bytedance.mira.log.MiraLogger;
import java.lang.reflect.Field;

/* renamed from: X.02gL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C692602gL {
    public static void LIZIZ(Object obj) {
        Object obj2;
        try {
            Object obj3 = C02TL.LIZ(Resources.class, "mTypedArrayPool").get(obj);
            do {
            } while (C02TI.LIZ(obj3.getClass(), "acquire", new Class[0]).invoke(obj3, new Object[0]) != null);
        } catch (Throwable th) {
            MiraLogger.LJFF("mira/load", "ResCacheUtil pruneResourceCaches acquire failed.", th);
        }
        if (Build.VERSION.SDK_INT > 23) {
            try {
                obj = C02TL.LIZ(Resources.class, "mResourcesImpl").get(obj);
            } catch (Throwable th2) {
                MiraLogger.LJFF("mira/load", "ResCacheUtil pruneResourceCaches get res.mResourcesImpl failed.", th2);
            }
        }
        try {
            obj2 = C02TL.LIZ(obj.getClass(), "mAccessLock").get(obj);
        } catch (Throwable th3) {
            MiraLogger.LJFF("mira/load", "ResCacheUtil pruneResourceCaches get res.mAccessLock failed.", th3);
        }
        if (obj2 == null) {
            obj2 = MiraResourcesManager.class;
        }
        synchronized (obj2) {
            LIZ(obj, "mDrawableCache");
            LIZ(obj, "mColorDrawableCache");
            LIZ(obj, "mColorStateListCache");
            LIZ(obj, "mAnimatorCache");
            LIZ(obj, "mStateListAnimatorCache");
            if (obj.getClass().getName().equals("com.huawei.android.content.res.ResourcesEx") || obj.getClass().getName().equals("android.content.res.ResourcesEx")) {
                LIZ(obj, "mCacheColorInfoList");
                LIZ(obj, "mDrawableCacheEx");
            }
        }
    }

    public static void LIZ(Object obj, String str) {
        try {
            Field fieldLIZ = C02TL.LIZ(obj.getClass(), str);
            if (fieldLIZ == null) {
                fieldLIZ = C02TL.LIZ(Resources.class, str);
            }
            Object obj2 = fieldLIZ.get(obj);
            for (Class<?> type = fieldLIZ.getType(); type != null; type = type.getSuperclass()) {
                try {
                    C02TI.LIZ(type, "onConfigurationChange", Integer.TYPE).invoke(obj2, -1);
                    return;
                } catch (Throwable th) {
                    MiraLogger.LJFF("mira/load", "ResCacheUtil pruneResourceCache onConfigurationChange failed.", th);
                }
            }
        } catch (Throwable th2) {
            MiraLogger.LJFF("mira/load", "ResCacheUtil pruneResourceCache failed.", th2);
        }
    }
}
