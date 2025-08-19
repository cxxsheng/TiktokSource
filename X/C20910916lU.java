package X;

import Y.AActionS602S0100000_43;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16lU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20910916lU extends C1627510sLS {
    public final InterfaceC20911116lW b;
    public final CompositeDisposable c;
    public C17G4 d;
    public C20909616lH e;
    public Integer f;
    public Integer g;
    public boolean h;
    public String i;
    public String j;
    public Map<String, String> k;

    public C20910916lU(InterfaceC20911116lW bizContainer) {
        Intrinsics.checkNotNullParameter(bizContainer, "bizContainer");
        this.b = bizContainer;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.c = compositeDisposable;
        this.j = "0";
        DisposableKt.bind(Yk1().subscribe(new AActionS602S0100000_43(this, 49)), compositeDisposable);
    }
}
