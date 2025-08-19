package X;

import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;

/* renamed from: X.0aEd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931360aEd {
    public static final void LJ(View view) {
        if (view == null) {
            return;
        }
        view.setVisibility(0);
    }

    public static final float LIZ(float f) {
        return TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    public static final float LIZIZ(int i) {
        return TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    public static final void LIZJ(View view) {
        if (view == null) {
            return;
        }
        view.setVisibility(8);
    }

    public static final boolean LIZLLL(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public static final Integer LJFF(Boolean bool) {
        int i;
        if (bool == null) {
            return null;
        }
        if (bool.booleanValue()) {
            i = 1;
        } else {
            i = 0;
        }
        return Integer.valueOf(i);
    }

    public static final String LJI(Object obj) {
        String json = null;
        if (obj == null) {
            return null;
        }
        try {
            json = new Gson().toJson(obj);
            return json;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.en.ext5.ent48", "tjstrbgs", "java/lang/Exception", ProfileManager.VERSION);
            return json;
        }
    }
}
