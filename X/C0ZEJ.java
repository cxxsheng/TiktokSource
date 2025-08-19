package X;

import android.content.Context;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.RenderPipelineManager;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZEJ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZEJ {
    public final CachalotContext LIZ;
    public final int LIZIZ;
    public final C900540ZEj LIZJ;
    public final RenderPipelineManager.IContext LIZLLL;
    public final C0ZEK LJ;

    public C0ZEJ(CachalotContext cachalotContext, int i, C900460ZEb frameRecycler, C900540ZEj cardRecycler, C0ZF7 layoutHelper) {
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        Intrinsics.checkNotNullParameter(frameRecycler, "frameRecycler");
        Intrinsics.checkNotNullParameter(cardRecycler, "cardRecycler");
        Intrinsics.checkNotNullParameter(layoutHelper, "layoutHelper");
        this.LIZ = cachalotContext;
        this.LIZIZ = i;
        this.LIZJ = cardRecycler;
        this.LIZLLL = cachalotContext.LJ;
        C0ZEK c0zek = (C0ZEK) ((LinkedHashMap) frameRecycler.LIZIZ).get(Integer.valueOf(i));
        if (c0zek != null) {
            frameRecycler.LIZIZ.remove(Integer.valueOf(i));
        } else {
            Context context = cachalotContext.LIZJ;
            layoutHelper.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            c0zek = new C0ZEK(context, i);
            c0zek.setLayoutScrollFlags(layoutHelper.LIZ);
        }
        this.LJ = c0zek;
    }
}
