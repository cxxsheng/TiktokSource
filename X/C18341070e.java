package X;

import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.070e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18341070e implements C070Z {
    public final C18342070f LIZ;

    public final C18342070f LIZIZ() {
        C18342070f fragment = this.LIZ;
        Intrinsics.checkNotNullExpressionValue(fragment, "fragment");
        return fragment;
    }

    @Override // X.C070Z
    public final void LIZ(IBaseUser iBaseUser) {
        this.LIZ.uV((User) ModelUtilsKt.LIZ(User.class, iBaseUser));
    }

    public C18341070e(String str, String str2, IBaseUser iBaseUser, long j, boolean z) {
        User user = (User) ModelUtilsKt.LIZ(User.class, iBaseUser);
        C18342070f c18342070f = new C18342070f();
        c18342070f.j = str;
        c18342070f.k = str2;
        c18342070f.l = j;
        c18342070f.h = user;
        c18342070f.f1234m = z;
        this.LIZ = c18342070f;
    }
}
