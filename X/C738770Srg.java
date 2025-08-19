package X;

import com.ss.android.ugc.tools.sticker.model.TextReadModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Srg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C738770Srg {
    public static C738780Srh LIZ;

    public static C738780Srh LIZ() {
        if (LIZ == null) {
            synchronized (C738780Srh.class) {
                if (LIZ == null) {
                    LIZ = new C738780Srh();
                }
            }
        }
        C738780Srh c738780Srh = LIZ;
        if (c738780Srh == null) {
            return new C738780Srh();
        }
        return c738780Srh;
    }

    public static void LIZIZ(List textList) {
        Intrinsics.checkNotNullParameter(textList, "textList");
        C738780Srh c738780Srh = LIZ;
        TextReadModel textReadModel = null;
        if (c738780Srh != null) {
            textReadModel = c738780Srh.a;
        }
        if ((textReadModel instanceof TextReadModel) && textReadModel != null) {
            textReadModel.setReadTextList(textList);
        }
    }
}
