package X;

import Y.AObjectS180S0100000_43;
import android.widget.FrameLayout;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1721, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1721 {
    public final FrameLayout LIZ;
    public final C21028217An LIZIZ;
    public final C172M LIZJ;
    public final Function0<Pair<Integer, Integer>> LIZLLL;
    public final MutableLiveData<String> LJ;
    public final MutableLiveData<JSONObject> LJFF;
    public final MutableLiveData<JSONObject> LJI;
    public final MutableLiveData<String> LJII;
    public final MutableLiveData<String> LJIIIIZZ;
    public final MutableLiveData<Boolean> LJIIIZ;
    public final AObjectS180S0100000_43 LJIIJ;
    public final AObjectS180S0100000_43 LJIIJJI;
    public boolean LJIIL;

    public AnonymousClass1721(FrameLayout lynxContainer, C21028317Ao viewState, C21028217An bridget, C172M service, Function0<Pair<Integer, Integer>> getPlayerWH) {
        Intrinsics.checkNotNullParameter(lynxContainer, "lynxContainer");
        Intrinsics.checkNotNullParameter(viewState, "viewState");
        Intrinsics.checkNotNullParameter(bridget, "bridget");
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(getPlayerWH, "getPlayerWH");
        this.LIZ = lynxContainer;
        this.LIZIZ = bridget;
        this.LIZJ = service;
        this.LIZLLL = getPlayerWH;
        this.LJ = new MutableLiveData<>();
        this.LJFF = new MutableLiveData<>();
        this.LJI = new MutableLiveData<>();
        this.LJII = new MutableLiveData<>();
        this.LJIIIIZZ = new MutableLiveData<>();
        this.LJIIIZ = new MutableLiveData<>(Boolean.FALSE);
        this.LJIIJ = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 2);
        this.LJIIJJI = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 3);
    }
}
