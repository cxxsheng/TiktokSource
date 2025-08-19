package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SQp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C725360SQp {
    public final PackEditor LIZ;
    public final NLEEditor LIZIZ;
    public final Function0<C725320SQl> LIZJ;
    public final LinkedList<Pair<BaseOperation, INLEEditor>> LIZLLL;
    public C725410SQu LJ;
    public boolean LJFF;

    public final synchronized void LIZIZ() {
        if (!this.LJFF) {
            return;
        }
        LIZLLL("start | TransactionHelper.endTransactionCommit");
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZIZ.LIZJ();
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        Iterator<Pair<BaseOperation, INLEEditor>> it = this.LIZLLL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        long jCurrentTimeMillis3 = 0;
        long jCurrentTimeMillis4 = 0;
        while (it.hasNext()) {
            Pair<BaseOperation, INLEEditor> next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            Pair<BaseOperation, INLEEditor> pair = next;
            long jCurrentTimeMillis5 = System.currentTimeMillis();
            if (this.LIZJ != null) {
                pair.getFirst().LIZ(this.LIZJ.invoke());
            }
            jCurrentTimeMillis3 += System.currentTimeMillis() - jCurrentTimeMillis5;
            long jCurrentTimeMillis6 = System.currentTimeMillis();
            this.LIZ.LJIILL().LIZIZ(this.LIZ, pair.getSecond(), pair.getFirst());
            jCurrentTimeMillis4 += System.currentTimeMillis() - jCurrentTimeMillis6;
        }
        this.LIZLLL.clear();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("end   | TransactionHelper.endTransactionCommit | totalTime(");
        sb.append(jCurrentTimeMillis2 + jCurrentTimeMillis3 + jCurrentTimeMillis4);
        sb.append(") = commitTime(");
        sb.append(jCurrentTimeMillis2);
        sb.append(") + afterCommitTime(");
        sb.append(jCurrentTimeMillis3);
        sb.append(") + afterTraceTime(");
        sb.append(jCurrentTimeMillis4);
        sb.append(')');
        LIZLLL(StringBuilderCache.release(sb));
        this.LJ = new C725410SQu(4);
        this.LJFF = false;
    }

    public final synchronized void LIZ(C725410SQu config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (this.LJFF) {
            return;
        }
        this.LJ = config;
        this.LJFF = true;
        LIZLLL("end   | TransactionHelper.beginTransaction");
        this.LIZLLL.clear();
    }

    public final void LIZLLL(String str) {
        C725450SQy c725450SQy = C725450SQy.LIZIZ;
        if (this.LJ.LIZ >= 4) {
            C725390SQs.LIZIZ(str);
        } else {
            C725390SQs.LIZ(c725450SQy, str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C725360SQp(PackEditor packEditor, NLEEditor editor, Function0<? extends C725320SQl> function0) {
        Intrinsics.checkNotNullParameter(packEditor, "packEditor");
        Intrinsics.checkNotNullParameter(editor, "editor");
        this.LIZ = packEditor;
        this.LIZIZ = editor;
        this.LIZJ = function0;
        this.LIZLLL = new LinkedList<>();
        this.LJ = new C725410SQu(4);
    }

    public final synchronized boolean LIZJ(INLEEditor subEditor, BaseOperation operation, InterfaceC714670Rtu managerProxy) {
        Intrinsics.checkNotNullParameter(subEditor, "subEditor");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(managerProxy, "managerProxy");
        if (!this.LJFF) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start | TransactionHelper.intercept | ");
        sb.append(operation.LIZIZ);
        LIZLLL(StringBuilderCache.release(sb));
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LIZ.LJIILL().LIZJ(this.LIZ, subEditor, operation);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        operation.LIZJ = managerProxy;
        long jCurrentTimeMillis4 = System.currentTimeMillis() - jCurrentTimeMillis3;
        long jCurrentTimeMillis5 = System.currentTimeMillis();
        Function0<C725320SQl> function0 = this.LIZJ;
        if (function0 != null) {
            operation.LIZIZ(function0.invoke());
        }
        long jCurrentTimeMillis6 = System.currentTimeMillis() - jCurrentTimeMillis5;
        long jCurrentTimeMillis7 = System.currentTimeMillis();
        NLEModel nLEModelLJIIIZ = this.LIZIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        operation.LIZJ(nLEModelLJIIIZ);
        long jCurrentTimeMillis8 = System.currentTimeMillis() - jCurrentTimeMillis7;
        this.LIZLLL.add(new Pair<>(operation, subEditor));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("end   | TransactionHelper.intercept | ");
        sb2.append(operation.LIZIZ);
        sb2.append(" | totalTime(");
        sb2.append(jCurrentTimeMillis2 + jCurrentTimeMillis4 + jCurrentTimeMillis6 + jCurrentTimeMillis8);
        sb2.append(") = beforeTraceTime(");
        sb2.append(jCurrentTimeMillis2);
        sb2.append(") + initTime(");
        sb2.append(jCurrentTimeMillis4);
        sb2.append(") + beforeExecuteTime(");
        sb2.append(jCurrentTimeMillis6);
        sb2.append(") + executeNLETime(");
        sb2.append(jCurrentTimeMillis8);
        sb2.append(')');
        LIZLLL(StringBuilderCache.release(sb2));
        return true;
    }
}
