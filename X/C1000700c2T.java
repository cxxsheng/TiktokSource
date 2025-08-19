package X;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0c2T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1000700c2T {
    public final View LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function0<Boolean> LJ;

    public C1000700c2T(View view, Function0 function0, Function0 function02, Function0 function03, Function0 function04, int i) {
        function0 = (i & 8) != 0 ? null : function0;
        function02 = (i & 16) != 0 ? null : function02;
        function03 = (i & 32) != 0 ? null : function03;
        function04 = (i & 64) != 0 ? null : function04;
        this.LIZ = view;
        this.LIZIZ = function0;
        this.LIZJ = function02;
        this.LIZLLL = function03;
        this.LJ = function04;
    }
}
