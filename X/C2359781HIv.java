package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HIv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2359781HIv implements C1HJ5 {
    public final C0ZHL LIZ;
    public final C1HJC LIZIZ;

    @Override // X.C1HJ5
    public final C1HJC LIZ() {
        return this.LIZIZ;
    }

    @Override // X.C1HJ5
    public final Context getContext() {
        return this.LIZ.LIZ;
    }

    @Override // X.C1HJ5
    public final Fragment getFragment() {
        return this.LIZ.LIZIZ;
    }

    @Override // X.C1HJ5
    public final FragmentActivity ii() {
        return this.LIZ.LIZJ;
    }

    public C2359781HIv(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        this.LIZ = moduleContext;
        LogLevel logLevel = LogLevel.VERBOSE;
        this.LIZIZ = new C1HJC(moduleContext.LIZLLL);
    }
}
