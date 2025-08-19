package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D0p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253121D0p {
    public final User LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final LifecycleOwner LIZLLL;
    public final Fragment LJ;
    public final C1D11 LJFF;
    public final Function1<Class<? extends InterfaceC2252981D0b>, Object> LJI;
    public final String LJII;
    public User LJIIIIZZ;
    public final Context LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2253121D0p) {
            return CheckNpe.checkEqual(((C2253121D0p) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SocialTabContext:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final User LIZIZ() {
        User user = this.LJIIIIZZ;
        if (user == null) {
            return this.LIZ;
        }
        return user;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2253121D0p(User userInit, boolean z, String enterFrom, LifecycleOwner lifecycleOwner, Fragment fragment, C1D11 config, Function1<? super Class<? extends InterfaceC2252981D0b>, ? extends Object> apiFinder) {
        Intrinsics.checkNotNullParameter(userInit, "userInit");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(apiFinder, "apiFinder");
        this.LIZ = userInit;
        this.LIZIZ = z;
        this.LIZJ = enterFrom;
        this.LIZLLL = lifecycleOwner;
        this.LJ = fragment;
        this.LJFF = config;
        this.LJI = apiFinder;
        String uid = LIZIZ().getUid();
        this.LJII = uid == null ? "" : uid;
        Context context = fragment.getContext();
        this.LJIIIZ = context == null ? AppContextManager.INSTANCE.getApplicationContext() : context;
    }
}
