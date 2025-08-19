package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.quick.module.StaggerCardTextInfoContainerModule;
import com.ss.android.ugc.aweme.settings.FtStaggerDualColumnLargeFont;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YkL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC887100YkL implements InterfaceC887200YkV {
    public final View LIZ;
    public Integer LIZIZ;
    public InterfaceC887180YkT LIZJ;

    public final void LIZJ(C1178740gfd data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZJ = data;
    }

    public AbstractC887100YkL(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = rootView;
    }

    public final float LJ(Integer num) {
        C886760Yjn c886760Yjn = C886760Yjn.LIZ;
        Context context = this.LIZ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c886760Yjn.getClass();
        return C886760Yjn.LIZIZ(context, num);
    }

    public static int LIZLLL(float f) {
        float fLIZ;
        C886760Yjn.LIZ.getClass();
        if (FtStaggerDualColumnLargeFont.LIZ()) {
            fLIZ = C885050Yh2.LIZ();
        } else {
            fLIZ = 0.0f;
        }
        return (int) (((f * 4) / 3) + C850710XIs.LIZIZ(StaggerCardTextInfoContainerModule.j) + fLIZ);
    }
}
