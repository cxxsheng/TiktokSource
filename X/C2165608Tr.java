package X;

import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.08Tr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2165608Tr {
    public Function0<? extends View> LIZ;
    public Function0<Unit> LIZIZ;
    public Function1<? super Bundle, Unit> LIZJ;
    public View.OnClickListener LIZLLL;
    public Function0<Unit> LJ;
    public Function0<Unit> LJFF;
    public Triple<Integer, Integer, Float> LJI;
    public int LJII;
    public Integer LJIIIIZZ;
    public Integer LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public long LJIIL;
    public Function1<? super String, Unit> LJIILIIL;

    public C2165608Tr() {
        Integer numValueOf = Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT);
        this.LJI = new Triple<>(numValueOf, numValueOf, null);
        this.LJII = 15;
        this.LJIIJ = true;
        this.LJIIL = 1000L;
    }
}
