package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0PSh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC649360PSh {
    void Ip0(LifecycleOwner lifecycleOwner, Function1<? super C0PYK, Unit> function1);

    void M61(C649690PTo c649690PTo);

    boolean T01();

    long Vm();

    void Yg0(LifecycleOwner lifecycleOwner, Observer<C909610ZfY<C0PVZ, AbstractC650090PVc, AbstractC650250PVs>> observer, boolean z);

    void aQ(AbstractC650090PVc abstractC650090PVc, String str);

    void clearData();

    C0PVZ getCurState();

    C0PVZ getState();

    boolean isPaused();

    void oZ0(ArrayList arrayList, C649690PTo c649690PTo, boolean z);

    void tl(LifecycleOwner lifecycleOwner, Function1<? super Long, Unit> function1);
}
