package X;

import android.content.Context;
import android.view.View;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rLT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1589080rLT {
    public final String LIZ;
    public final InterfaceC1594660rUT LIZIZ;
    public final Context LIZJ;
    public final DataCenter LIZLLL;
    public Function0<? extends View> LJ;
    public Function1<? super C1592000rQB, Unit> LJFF;

    public C1589080rLT(String id, InterfaceC1594660rUT type, Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = id;
        this.LIZIZ = type;
        this.LIZJ = context;
        this.LIZLLL = dataCenter;
    }
}
