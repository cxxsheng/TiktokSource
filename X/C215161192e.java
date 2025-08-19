package X;

import android.content.Context;
import android.view.ViewStub;
import android.widget.RelativeLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.192e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215161192e {
    public Context LIZ;
    public Aweme LIZIZ;
    public C21615119bm LIZJ;
    public C192U LIZLLL;
    public String LJ;
    public RelativeLayout LJFF;
    public C197K LJI;
    public ViewStub LJII;

    public final C192U LIZ() {
        C192U c192u = this.LIZLLL;
        if (c192u != null) {
            return c192u;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adMaskCallback");
        return null;
    }

    public final Aweme LIZIZ() {
        Aweme aweme = this.LIZIZ;
        if (aweme != null) {
            return aweme;
        }
        Intrinsics.throwUninitializedPropertyAccessException("aweme");
        return null;
    }

    public final String LIZJ() {
        String str = this.LJ;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("eventType");
        return null;
    }
}
