package X;

import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yXs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865850yXs {
    public final /* synthetic */ Fragment LIZ;

    public final Fragment LIZ() {
        ActivityResultCaller activityResultCaller = this.LIZ;
        Intrinsics.checkNotNull(activityResultCaller, "null cannot be cast to non-null type com.ss.android.ugc.aweme.tetris.page.provider.ITetrisPageInfoProvider");
        return ((InterfaceC1853410yDo) activityResultCaller).getFragmentByName("NOTIFICATION");
    }

    public C1865850yXs(Fragment fragment) {
        this.LIZ = fragment;
    }
}
