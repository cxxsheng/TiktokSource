package X;

import com.ss.android.ugc.aweme.im.picker.data.processor.provider.FilterScope;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LUI, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LUI<DataType> implements C0LU9<DataType> {
    public final FilterScope LIZ;
    public final Function1<DataType, String> LIZIZ;
    public final Set<String> LIZJ;
    public final Set<String> LIZLLL;
    public final Set<String> LJ;

    @Override // X.C0LU9
    public final Object LIZLLL(C0LUJ c0luj, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0LUI(FilterScope filterScope, Function1<? super DataType, String> idGetter) {
        Intrinsics.checkNotNullParameter(filterScope, "filterScope");
        Intrinsics.checkNotNullParameter(idGetter, "idGetter");
        this.LIZ = filterScope;
        this.LIZIZ = idGetter;
        this.LIZJ = new LinkedHashSet();
        this.LIZLLL = new LinkedHashSet();
        this.LJ = new LinkedHashSet();
    }

    @Override // X.C0LU9
    public final Object LIZIZ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
        Set<String> set;
        if (c0luj.LIZIZ()) {
            return Unit.INSTANCE;
        }
        if (c0luj.LIZ()) {
            set = this.LIZLLL;
        } else {
            set = this.LIZJ;
        }
        this.LJ.clear();
        FilterScope filterScope = this.LIZ;
        if (filterScope == FilterScope.SEGMENT) {
            set.clear();
        } else if (filterScope == FilterScope.PAGE && c0luj.LIZLLL() == 0 && !c0luj.LIZJ()) {
            set.clear();
        }
        return Unit.INSTANCE;
    }

    @Override // X.C0LU9
    public final Object LIZ(C0LUJ c0luj, DataType datatype, Continuation<? super Boolean> continuation) {
        Set<String> set;
        boolean z;
        if (c0luj.LIZ()) {
            set = this.LIZLLL;
        } else {
            set = this.LIZJ;
        }
        String strInvoke = this.LIZIZ.invoke(datatype);
        if (!set.contains(strInvoke) && !this.LJ.contains(strInvoke)) {
            this.LJ.add(strInvoke);
            z = true;
        } else {
            z = false;
        }
        return Boxing.boxBoolean(z);
    }

    @Override // X.C0LU9
    public final Object LIZJ(C0LUJ c0luj, List<? extends DataType> list, Continuation<? super Unit> continuation) {
        Set<String> set;
        if (c0luj.LIZ()) {
            set = this.LIZLLL;
        } else {
            set = this.LIZJ;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Object objInvoke = this.LIZIZ.invoke(it.next());
            if (objInvoke != null) {
                arrayList.add(objInvoke);
            }
        }
        set.addAll(arrayList);
        return Unit.INSTANCE;
    }
}
