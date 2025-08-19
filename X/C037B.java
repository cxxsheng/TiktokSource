package X;

import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.037B, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C037B implements C0W5X {
    public static final C037B a = new C037B();
    public static boolean b;
    public static boolean c;
    public static boolean d;

    @Override // X.C0W5X
    public final boolean S() {
        return false;
    }

    @Override // X.C0W5X
    public final void onFailed(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        b = false;
        if (!d) {
            c = false;
        }
    }

    @Override // X.C0W5X
    public final void onSuccess(PushSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        boolean zLLLLIIIILLL = settings.LLLLIIIILLL();
        b = zLLLLIIIILLL;
        if (!d) {
            c = zLLLLIIIILLL;
        }
    }
}
