package X;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0NvG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C613590NvG {
    public final String LIZ;
    public final Integer LIZIZ;
    public final Map<String, String> LIZJ;
    public final Function0<String> LIZLLL;
    public final C605700NiX LJ;
    public final Function0<Unit> LJFF;

    public C613590NvG(String str, Integer num, Map map, Function0 function0, C605700NiX c605700NiX, Function0 function02, int i) {
        str = (i & 1) != 0 ? null : str;
        num = (i & 2) != 0 ? null : num;
        map = (i & 4) != 0 ? null : map;
        function0 = (i & 8) != 0 ? null : function0;
        c605700NiX = (i & 16) != 0 ? null : c605700NiX;
        function02 = (i & 64) != 0 ? null : function02;
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = map;
        this.LIZLLL = function0;
        this.LJ = c605700NiX;
        this.LJFF = function02;
    }
}
