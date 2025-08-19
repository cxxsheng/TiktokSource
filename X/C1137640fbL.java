package X;

import android.app.Activity;
import androidx.lifecycle.Observer;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.luckybird.pendant.service.LuckyPageSceneServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fbL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137640fbL<T> implements Observer {
    public static final C1137640fbL<T> a = new C1137640fbL<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C1016980cSj p0 = (C1016980cSj) obj;
        Intrinsics.checkNotNullParameter(p0, "p0");
        LuckyPageSceneServiceImpl luckyPageSceneServiceImpl = LuckyPageSceneServiceImpl.LIZ;
        String str = p0.LIZIZ;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        luckyPageSceneServiceImpl.getClass();
        LuckyPageSceneServiceImpl.LJIIJJI(currentActivity, str);
    }
}
