package X;

import com.ss.android.ugc.aweme.setting.serverpush.model.PushSettings;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W5V, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W5V implements C0W5X {
    public static final C0W5V a = new C0W5V();
    public static PushSettings b;

    @Override // X.C0W5X
    public final boolean S() {
        return false;
    }

    @Override // X.C0W5X
    public final void onFailed(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // X.C0W5X
    public final void onSuccess(PushSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        b = settings;
    }
}
