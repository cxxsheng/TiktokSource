package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;

@ABKey("keva_thread_count_ab")
/* renamed from: X.0H9d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C440540H9d {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        AppContextManager.INSTANCE.getApplicationContext().getSharedPreferences("keva_thread_count_ab", 0).edit().putInt("count", ABManager.getInstance().getIntValue(true, "keva_thread_count_ab", 31744, 0)).apply();
    }
}
