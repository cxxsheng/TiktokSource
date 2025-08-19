package X;

import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.privacy.ListViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DCD, reason: invalid class name */
/* loaded from: classes44.dex */
public class C1DCD extends ListViewModel<Object> {
    public static final /* synthetic */ int j = 0;
    public final List<User> e = new ArrayList();
    public final List<String> f;
    public final List<User> g;
    public final NextLiveData h;
    public int i;

    public C1DCD() {
        new ArrayList();
        new ArrayList();
        this.f = new ArrayList();
        new ArrayList();
        this.g = new ArrayList();
        this.h = new NextLiveData();
    }

    public static C970790bGE dl1(C1DCD c1dcd, Function2 onSuccess) {
        c1dcd.getClass();
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        return C1DCS.LIZ(new ALambdaS573S0200000_48((Function0) null, (Function0<Unit>) c1dcd, (C1DCD) 63), new ALambdaS520S0200000_48((Function1) null, (Function1<? super Throwable, Unit>) c1dcd, (C1DCD) 88), onSuccess);
    }
}
