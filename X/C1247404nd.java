package X;

import android.content.Context;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowActivity;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04nd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1247404nd {
    public final Context LIZ;
    public String LIZIZ;
    public String LIZJ;
    public final boolean LIZLLL;
    public Function0<Unit> LJ;
    public Function1<? super Integer, Unit> LJFF;
    public final Map<Integer, Pair<Integer, Function0<Unit>>> LJI;

    public C1247404nd(BaseAccountFlowActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZLLL = true;
        this.LJI = new LinkedHashMap();
    }
}
