package X;

import android.os.Bundle;
import android.view.View;
import com.bytedance.common.ultra.danmaku.DanmakuContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XBc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848730XBc {
    public final C848910XBu<InterfaceC848920XBv> LIZ;
    public final DanmakuContext LIZIZ;
    public final String LIZJ;
    public final List<C848720XBb> LIZLLL;
    public final Bundle LJ;
    public Integer LJFF;

    public final C848720XBb LIZ() {
        int iGenerateViewId;
        C848910XBu<InterfaceC848920XBv> c848910XBu = this.LIZ;
        String type = this.LIZJ;
        c848910XBu.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        Object obj = ((LinkedHashMap) c848910XBu.LIZ).get(type);
        Intrinsics.checkNotNull(obj);
        C848720XBb c848720XBbLIZ = ((InterfaceC848920XBv) obj).LIZ(this.LIZIZ, this.LJ);
        Integer num = this.LJFF;
        if (num != null) {
            iGenerateViewId = num.intValue();
        } else {
            iGenerateViewId = View.generateViewId();
        }
        c848720XBbLIZ.LIZLLL = iGenerateViewId;
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNull(c848720XBbLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.CellGroup");
            AbstractC848710XBa abstractC848710XBa = (AbstractC848710XBa) c848720XBbLIZ;
            next.getClass();
            if (abstractC848710XBa.LJIIIIZZ) {
                ((ArrayList) abstractC848710XBa.LJII).add(next);
            } else {
                "Cannot add cell after measure".toString();
                throw new IllegalArgumentException("Cannot add cell after measure");
            }
        }
        return c848720XBbLIZ;
    }

    public C848730XBc(C848910XBu<InterfaceC848920XBv> registry, DanmakuContext context, String name) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = registry;
        this.LIZIZ = context;
        this.LIZJ = name;
        this.LIZLLL = new ArrayList();
        this.LJ = new Bundle();
    }

    public final void LIZIZ(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, Integer num) {
        this.LJFF = num;
        this.LJ.putInt("width", i);
        this.LJ.putInt("height", i2);
        this.LJ.putInt("marginLeft", i3);
        this.LJ.putInt("marginTop", i4);
        this.LJ.putInt("marginRight", i5);
        this.LJ.putInt("marginBottom", i6);
        this.LJ.putInt("paddingLeft", i7);
        this.LJ.putInt("paddingTop", i8);
        this.LJ.putInt("paddingRight", i9);
        this.LJ.putInt("paddingBottom", i10);
    }

    public static void LIZJ(C848730XBc c848730XBc, String str, Integer num, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, Function1 function1, int i11) {
        int i12 = i9;
        int i13 = i8;
        int i14 = i7;
        int i15 = i6;
        int i16 = i5;
        Integer num2 = num;
        int i17 = i3;
        int i18 = i;
        AFLambdaS378S0000000_20 builder = function1;
        int i19 = i4;
        if ((i11 & 1) != 0) {
            num2 = null;
        }
        int i20 = -2;
        if ((i11 & 2) != 0) {
            i18 = -2;
        }
        if ((i11 & 4) == 0) {
            i20 = i2;
        }
        int i21 = 0;
        if ((i11 & 8) != 0) {
            i17 = 0;
        }
        if ((i11 & 16) != 0) {
            i19 = 0;
        }
        if ((i11 & 32) != 0) {
            i16 = 0;
        }
        if ((i11 & 64) != 0) {
            i15 = 0;
        }
        if ((i11 & 128) != 0) {
            i14 = 0;
        }
        if ((i11 & 256) != 0) {
            i13 = 0;
        }
        if ((i11 & 512) != 0) {
            i12 = 0;
        }
        if ((i11 & 1024) == 0) {
            i21 = i10;
        }
        if ((i11 & 2048) != 0) {
            builder = AFLambdaS378S0000000_20.get$arr$(123);
        }
        c848730XBc.getClass();
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(builder, "builder");
        C848730XBc c848730XBc2 = new C848730XBc(c848730XBc.LIZ, c848730XBc.LIZIZ, str);
        builder.invoke(c848730XBc2);
        c848730XBc2.LIZIZ(i18, i20, i17, i19, i16, i15, i14, i13, i12, i21, num2);
        ((ArrayList) c848730XBc.LIZLLL).add(c848730XBc2.LIZ());
    }
}
