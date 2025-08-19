package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1309630k4k {
    public C1318760kJT a;
    public final Context b;
    public final View c;
    public Aweme d;
    public Fragment e;
    public String f;
    public MobParams g;
    public InterfaceC1309030k3m h;
    public boolean i;

    public abstract void LJIIIIZZ(View view);

    public abstract void LJIIIZ(C1318760kJT c1318760kJT);

    public abstract void LJIIJ();

    public void LJIIJJI() {
    }

    public void LJIIL() {
        this.i = true;
    }

    public AbstractC1309630k4k(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.b = context;
        this.c = view;
        LJIIIIZZ(view);
    }

    public void LJII(C1309640k4l c1309640k4l) {
        if (c1309640k4l != null) {
            this.d = c1309640k4l.LIZ;
            this.e = c1309640k4l.LIZIZ;
            this.f = c1309640k4l.LIZJ.getEnterFrom();
            this.g = c1309640k4l.LIZJ;
            this.h = c1309640k4l.LIZLLL;
        }
    }
}
