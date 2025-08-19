package X;

import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0tne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1683430tne {
    public Function0<? extends View> LIZ;
    public Function0<Unit> LIZIZ;
    public Function1<? super Bundle, Unit> LIZJ;
    public View.OnClickListener LIZLLL;
    public Triple<Integer, Integer, Float> LJ;
    public int LJFF;
    public Integer LJI;
    public Integer LJII;
    public boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public boolean LJIIJ;
    public long LJIIJJI;
    public Function1<? super String, Unit> LJIIL;

    public C1683430tne() {
        Integer numValueOf = Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT);
        this.LJ = new Triple<>(numValueOf, numValueOf, null);
        this.LJFF = 15;
        this.LJIIIIZZ = true;
        this.LJIIIZ = true;
        this.LJIIJJI = 1000L;
    }
}
