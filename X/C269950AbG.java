package X;

import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AbG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269950AbG {
    @Deprecated(message = "后续不要在使用这个方法", replaceWith = @ReplaceWith(expression = "直接拿具体业务context", imports = {}))
    public static final C0PS0 LIZLLL(boolean z) {
        if (z) {
            int i = C648950PQs.g;
            return C269920AbD.LIZ();
        }
        int i2 = C648360POl.g;
        return C269790Ab0.LIZ();
    }

    @Deprecated(message = "后续不要在使用这个方法", replaceWith = @ReplaceWith(expression = "直接拿具体业务context", imports = {}))
    public static final MusicPanel LIZ(KtvContext ktvContext) {
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        C0PS0 c0ps0LIZLLL = LIZLLL(ktvContext.Gl1());
        if (c0ps0LIZLLL != null) {
            return c0ps0LIZLLL.cl1();
        }
        return null;
    }

    @Deprecated(message = "后续不要在使用这个方法", replaceWith = @ReplaceWith(expression = "直接拿具体业务context", imports = {}))
    public static final List<MusicPanel> LIZJ(KtvContext ktvContext) {
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        C0PS0 c0ps0LIZLLL = LIZLLL(ktvContext.Gl1());
        if (c0ps0LIZLLL != null) {
            return c0ps0LIZLLL.fl1();
        }
        return null;
    }

    @Deprecated(message = "后续不要在使用这个方法", replaceWith = @ReplaceWith(expression = "直接拿具体业务context", imports = {}))
    public static final int LJ(KtvContext ktvContext) {
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        C0PS0 c0ps0LIZLLL = LIZLLL(ktvContext.Gl1());
        if (c0ps0LIZLLL != null) {
            return ((ArrayList) c0ps0LIZLLL.dl1()).size();
        }
        return 0;
    }

    @Deprecated(message = "后续不要在使用这个方法", replaceWith = @ReplaceWith(expression = "直接拿具体业务context", imports = {}))
    public static final List<MusicPanel> LIZIZ(KtvContext ktvContext) {
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        C0PS0 c0ps0LIZLLL = LIZLLL(ktvContext.Gl1());
        if (c0ps0LIZLLL != null) {
            List<MusicPanel> listAl1 = c0ps0LIZLLL.al1();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listAl1) {
                if (!((MusicPanel) obj).isSelfSeeing()) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }
}
