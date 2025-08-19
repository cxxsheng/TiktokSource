package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS592S0200000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RTw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C700730RTw extends C0RUI<C0RQZ, Void> {
    public final C0RTU LIZIZ;
    public final Function4<String, String, Function1<? super String, Unit>, Function2<? super String, ? super Exception, Unit>, Unit> LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C700730RTw(C0RTU resourceFileManager, Function4<? super String, ? super String, ? super Function1<? super String, Unit>, ? super Function2<? super String, ? super Exception, Unit>, Unit> downloadRunner) {
        super(0);
        Intrinsics.checkNotNullParameter(resourceFileManager, "resourceFileManager");
        Intrinsics.checkNotNullParameter(downloadRunner, "downloadRunner");
        this.LIZIZ = resourceFileManager;
        this.LIZJ = downloadRunner;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0RTx] */
    @Override // X.C0RUI
    public final C700740RTx LIZ(Object obj, final String taskID) {
        final C0RQZ param = (C0RQZ) obj;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(taskID, "taskID");
        final C0RTU c0rtu = this.LIZIZ;
        final Function4<String, String, Function1<? super String, Unit>, Function2<? super String, ? super Exception, Unit>, Unit> function4 = this.LIZJ;
        return new C0RUD<C0RQZ, Void>(c0rtu, taskID, param, function4) { // from class: X.0RTx
            public final C0RTU LJ;
            public final Function4<String, String, Function1<? super String, Unit>, Function2<? super String, ? super Exception, Unit>, Unit> LJFF;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0RUD
            public final boolean LIZJ() {
                return this.LJ.LJII((C0RQZ) this.LIZ);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0RUD
            public final void LIZIZ(C0RUE callback) {
                Intrinsics.checkNotNullParameter(callback, "callback");
                String str = ((C0RQZ) this.LIZ).LIZJ().LIZIZ().get(0);
                String strLJFF = this.LJ.LJFF((C0RQZ) this.LIZ);
                Function4<String, String, Function1<? super String, Unit>, Function2<? super String, ? super Exception, Unit>, Unit> function42 = this.LJFF;
                Intrinsics.checkNotNull(str);
                function42.invoke(str, strLJFF, new ALambdaS489S0200000_16(this, (C700740RTx) callback, (C0RUC<C0RQZ, Void>) 283), new ALambdaS592S0200000_16(this, (C700740RTx) callback, (C0RUC<C0RQZ, Void>) 12));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(taskID, param);
                Intrinsics.checkNotNullParameter(c0rtu, "resourceFileManager");
                Intrinsics.checkNotNullParameter(taskID, "mTaskId");
                Intrinsics.checkNotNullParameter(param, "mParam");
                Intrinsics.checkNotNullParameter(function4, "downloadRunner");
                this.LJ = c0rtu;
                this.LJFF = function4;
            }
        };
    }
}
