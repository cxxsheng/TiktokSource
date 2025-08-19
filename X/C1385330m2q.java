package X;

import android.content.Context;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m2q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385330m2q {
    public static final /* synthetic */ int LIZIZ = 0;
    public C0GU1 LIZ;

    public final C0GU1 LIZ(Context context) {
        if (this.LIZ == null) {
            this.LIZ = AVServiceImpl.LIZ().effectService().createMvEffectPlatform(context.getApplicationContext());
        }
        C0GU1 c0gu1 = this.LIZ;
        Intrinsics.checkNotNull(c0gu1);
        return c0gu1;
    }
}
