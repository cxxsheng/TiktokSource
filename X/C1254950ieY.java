package X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import com.ss.android.ugc.aweme.feed.snapshot.SurfaceSnapShotAB;
import com.ss.android.ugc.aweme.services.MainServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ieY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254950ieY implements InterfaceC1254360idb {
    public static final C1254950ieY LIZ = new C1254950ieY();
    public static volatile boolean LIZIZ;

    @Override // X.InterfaceC1254360idb
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC1254360idb
    public final boolean LIZ(Context who, Intent intent, ResolveInfo resolveInfo) {
        String str;
        Intrinsics.checkNotNullParameter(who, "who");
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (SurfaceSnapShotAB.LIZIZ() && SurfaceSnapShotAB.LIZ().getPlayStrategy() == 3 && resolveInfo != null) {
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            if (activityInfo != null) {
                str = activityInfo.name;
            } else {
                str = null;
            }
            if (MainServiceImpl.createIMainServicebyMonsterPlugin(false).isMainPage(str)) {
                intent.putExtra("KEY_IS_INNER_START_MAIN_ACTIVITY", true);
            }
        }
        return false;
    }
}
