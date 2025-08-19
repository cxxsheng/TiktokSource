package X;

import com.bytedance.ies.ugc.aweme.dito.data.DitoActionModel;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zkD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1911940zkD {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final DitoActionModel LIZ;
    public final String LIZIZ;
    public final BaseDitoModel<?> LIZJ;
    public final Map<String, Object> LIZLLL;
    public final Function1<C1917650ztQ<Object>, Unit> LJ;
    public final String LJFF;
    public final Map<String, Object> LJI;
    public final Map<String, Object> LJII;

    static {
        new C1911930zkC();
    }

    public /* synthetic */ C1911940zkD(DitoActionModel ditoActionModel, String str, BaseDitoModel baseDitoModel) {
        this(ditoActionModel, str, baseDitoModel, new LinkedHashMap(), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1911940zkD(DitoActionModel actionModel, String str, BaseDitoModel<?> baseDitoModel, Map<String, ? extends Object> extMap, Function1<? super C1917650ztQ<Object>, Unit> function1) {
        Intrinsics.checkNotNullParameter(actionModel, "actionModel");
        Intrinsics.checkNotNullParameter(extMap, "extMap");
        this.LIZ = actionModel;
        this.LIZIZ = str;
        this.LIZJ = baseDitoModel;
        this.LIZLLL = extMap;
        this.LJ = function1;
        this.LJFF = actionModel.getType();
        this.LJI = actionModel.getDitoParams();
        this.LJII = actionModel.getParams();
    }
}
