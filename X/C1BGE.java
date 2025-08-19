package X;

import android.view.View;
import com.ss.android.ugc.aweme.detail.extensions.anim.DetailFeedAnimConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BGE, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BGE extends DetailFeedAnimConfig {
    public final View LIZ;
    public final String LIZIZ;
    public final Boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final C1BHR LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1BGE(View viewToAnim, String str, boolean z, boolean z2, C1BHR c1bhr, int i) {
        Boolean bool;
        super(0);
        if ((i & 4) != 0) {
            bool = Boolean.FALSE;
        } else {
            bool = null;
        }
        z = (i & 8) != 0 ? true : z;
        z2 = (i & 16) != 0 ? true : z2;
        c1bhr = (i & 32) != 0 ? null : c1bhr;
        Intrinsics.checkNotNullParameter(viewToAnim, "viewToAnim");
        this.LIZ = viewToAnim;
        this.LIZIZ = str;
        this.LIZJ = bool;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = c1bhr;
    }
}
