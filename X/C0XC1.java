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

/* renamed from: X.0XC1, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XC1 {
    public final C848910XBu<C0XCO> LIZ;
    public final DanmakuContext LIZIZ;
    public final String LIZJ;
    public final List<C0XC3> LIZLLL;
    public final Bundle LJ;
    public Integer LJFF;

    public final C0XC3 LIZ() {
        int iGenerateViewId;
        C848910XBu<C0XCO> c848910XBu = this.LIZ;
        String type = this.LIZJ;
        c848910XBu.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        Object obj = ((LinkedHashMap) c848910XBu.LIZ).get(type);
        Intrinsics.checkNotNull(obj);
        C0XC3 c0xc3LIZ = ((C0XCO) obj).LIZ(this.LIZIZ, this.LJ);
        Integer num = this.LJFF;
        if (num != null) {
            iGenerateViewId = num.intValue();
        } else {
            iGenerateViewId = View.generateViewId();
        }
        c0xc3LIZ.LIZLLL = iGenerateViewId;
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.checkNotNull(c0xc3LIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.CellGroup");
            C0XC2 c0xc2 = (C0XC2) c0xc3LIZ;
            next.getClass();
            if (c0xc2.LJIIIIZZ) {
                ((ArrayList) c0xc2.LJII).add(next);
            } else {
                "Cannot add cell after measure".toString();
                throw new IllegalArgumentException("Cannot add cell after measure");
            }
        }
        return c0xc3LIZ;
    }

    public C0XC1(C848910XBu<C0XCO> registry, DanmakuContext context, String name) {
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

    public static void LIZJ(C0XC1 c0xc1, String str, Integer num, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, Function1 function1, int i11) {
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
            builder = AFLambdaS378S0000000_20.get$arr$(122);
        }
        c0xc1.getClass();
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(builder, "builder");
        C0XC1 c0xc12 = new C0XC1(c0xc1.LIZ, c0xc1.LIZIZ, str);
        builder.invoke(c0xc12);
        c0xc12.LIZIZ(i18, i20, i17, i19, i16, i15, i14, i13, i12, i21, num2);
        ((ArrayList) c0xc1.LIZLLL).add(c0xc12.LIZ());
    }
}
