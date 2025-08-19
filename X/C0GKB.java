package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0GKB, reason: invalid class name */
/* loaded from: classes2.dex */
public interface C0GKB extends InterfaceC383470Ety {
    void BA0(C0GKO c0gko);

    Effect KH0();

    void LU0(Effect effect);

    void Pe0(Effect effect);

    void Re1();

    void Uo0(Effect effect);

    void Vr(String str, String str2, String str3);

    void ZP();

    void c8(Function0<Unit> function0);

    MutableLiveData iI();

    Object iY0(String str, Continuation<? super Effect> continuation);

    void onResponse(String str, String str2);

    void rv();

    MutableLiveData vj();

    boolean ym0();
}
