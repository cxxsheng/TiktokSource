package X;

import com.relax.relaxframework.ImageMode;
import com.relax.relaxframework.TapEvent;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0afz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948320afz {
    public final String LIZ;
    public final Function0<String> LIZIZ;
    public final ArrayList<InterfaceC949680aiB> LIZJ;
    public final ImageMode LIZLLL;
    public final Function1<? super TapEvent, Unit> LJ;
    public final Function1<? super TapEvent, Unit> LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;

    public C948320afz() {
        throw null;
    }

    public C948320afz(String src, Function0 function0, ArrayList arrayList, Function1 function1, Function1 function12, String str, String str2, int i) {
        function0 = (i & 2) != 0 ? null : function0;
        arrayList = (i & 4) != 0 ? null : arrayList;
        function1 = (i & 16) != 0 ? null : function1;
        function12 = (i & 32) != 0 ? null : function12;
        str = (i & 64) != 0 ? null : str;
        str2 = (i & 128) != 0 ? null : str2;
        Intrinsics.checkNotNullParameter(src, "src");
        this.LIZ = src;
        this.LIZIZ = function0;
        this.LIZJ = arrayList;
        this.LIZLLL = null;
        this.LJ = function1;
        this.LJFF = function12;
        this.LJI = str;
        this.LJII = str2;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
    }
}
