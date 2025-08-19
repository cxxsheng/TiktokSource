package com.bytedance.android.livesdk.ktvimpl.base.util;

import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FragmentManagerHelper {
    public static final FragmentManagerHelper INSTANCE = new FragmentManagerHelper();
    public static volatile Field cacheField;

    public final boolean isExecutingActions(FragmentManager fragmentManager) throws IllegalAccessException, IllegalArgumentException {
        boolean zBooleanValue = false;
        if (fragmentManager != null) {
            try {
                if (cacheField == null) {
                    cacheField = Reflect.on((Class<?>) FragmentManager.class).exactField("mExecutingActions", Boolean.TYPE);
                }
                Field field = cacheField;
                Intrinsics.checkNotNull(field);
                Object obj = field.get(fragmentManager);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
                zBooleanValue = ((Boolean) obj).booleanValue();
                return zBooleanValue;
            } catch (IllegalAccessException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.uti.fra24", "isexe7act5", "java/lang/IllegalAccessException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return zBooleanValue;
    }
}
