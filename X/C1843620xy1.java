package X;

import android.graphics.Rect;
import com.ss.android.ugc.aweme.im.picker.params.TitleLeftRenderState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xy1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1843620xy1 {
    public final String LIZ;
    public final InterfaceC572490MQq LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final C1841570xui LJ;
    public final TitleLeftRenderState LJFF;
    public final Rect LJI;
    public final Integer LJII;
    public final boolean LJIIIIZZ;

    public C1843620xy1(String title, InterfaceC572490MQq interfaceC572490MQq, C1841570xui c1841570xui, TitleLeftRenderState titleLeftRender, int i) {
        boolean z;
        boolean z2;
        title = (i & 1) != 0 ? "" : title;
        interfaceC572490MQq = (i & 2) != 0 ? null : interfaceC572490MQq;
        if ((i & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        c1841570xui = (i & 16) != 0 ? null : c1841570xui;
        titleLeftRender = (i & 32) != 0 ? TitleLeftRenderState.LEFT_BACK : titleLeftRender;
        boolean z3 = (i & 256) != 0;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(titleLeftRender, "titleLeftRender");
        this.LIZ = title;
        this.LIZIZ = interfaceC572490MQq;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = c1841570xui;
        this.LJFF = titleLeftRender;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = z3;
    }
}
