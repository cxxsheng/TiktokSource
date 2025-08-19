package X;

import com.bytedance.android.live.base.model.message.ITextFormat;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rHw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1586890rHw {
    public List<RenderPiece> LIZ = new ArrayList();
    public C1587540rIz LIZIZ;
    public ITextFormat LIZJ;

    public final void LIZLLL(RenderPiece renderPiece) {
        this.LIZ.add(0, renderPiece);
    }

    public final void LJ(List list) {
        this.LIZ.addAll(0, list);
    }

    public final C1586890rHw LIZ(Function1<? super C1586890rHw, C1586890rHw> f) {
        Intrinsics.checkNotNullParameter(f, "f");
        return f.invoke(this);
    }

    public final void LIZIZ(RenderPiece renderPiece) {
        if (renderPiece == null) {
            return;
        }
        this.LIZ.add(renderPiece);
    }

    public final void LIZJ(List list) {
        if (list == null) {
            return;
        }
        this.LIZ.addAll(list);
    }
}
