package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KyA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C538950KyA {
    public static final C538950KyA LIZIZ = C538970KyC.LIZ;
    public SharedPreferences LIZ;

    public C538950KyA() {
        IMusicExternalServiceKt.LIZ().LJI().LIZ(new InterfaceC538990KyE() { // from class: X.0KyB
            @Override // X.InterfaceC538990KyE
            public final void LLJLLL(int i) {
                if (i != 1 && i != 2) {
                    return;
                }
                String curUserId = IMusicExternalServiceKt.LIZ().LJI().getCurUserId();
                C538950KyA c538950KyA = this.LIZ;
                Context application = IMusicExternalServiceKt.LIZ().LIZIZ().getApplication();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("collect_music_");
                sb.append(curUserId);
                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(application, StringBuilderCache.release(sb), 0);
                Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
                c538950KyA.LIZ = sharedPreferences;
            }
        });
        Context application = IMusicExternalServiceKt.LIZ().LIZIZ().getApplication();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("collect_music_");
        sb.append(IMusicExternalServiceKt.LIZ().LJI().getCurUserId());
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(application, StringBuilderCache.release(sb), 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "getSharedPreferences(...)");
        this.LIZ = sharedPreferences;
    }
}
