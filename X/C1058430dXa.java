package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.keyboard.KeyboardFragment;
import com.ss.android.ugc.aweme.keyboard.KeyboardFragmentPanel;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dXa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1058430dXa {
    public static KeyboardFragment LIZ(FragmentActivity fragmentActivity, C1055080dSB keyboardConfig, Class panelClazz) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(keyboardConfig, "keyboardConfig");
        Intrinsics.checkNotNullParameter(panelClazz, "panelClazz");
        KeyboardFragment keyboardFragment = new KeyboardFragment();
        keyboardFragment.c = keyboardConfig;
        try {
            Object objNewInstance = panelClazz.getDeclaredConstructor(KeyboardFragment.class, FragmentActivity.class).newInstance(keyboardFragment, fragmentActivity);
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "newInstance(...)");
            keyboardFragment.k = (KeyboardFragmentPanel) objNewInstance;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ke.key12", "in", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("KeyboardFragment#initError: ");
            sb.append(e);
            C1053000dOp.LJFF(StringBuilderCache.release(sb));
            EnsureManager.ensureNotReachHere(e);
        }
        C1053000dOp.LJI("KeyboardFragment#init");
        return keyboardFragment;
    }
}
