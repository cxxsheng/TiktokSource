package Y;

import X.C0SNU;
import X.C1G59;
import X.C732700Sht;
import X.C736460Snx;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.android.editor.components.base.EditorPlayground;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes10.dex */
public class AObjectS282S0000000_17 implements Observer {
    public final int $t;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public AObjectS282S0000000_17(int i) {
        this.$t = i;
    }

    public static final void onChanged$2(AObjectS282S0000000_17 aObjectS282S0000000_17, Object obj) {
        if (obj == null) {
            return;
        }
        int i = C0SNU.LIZ;
        throw null;
    }

    public AObjectS282S0000000_17(EditorPlayground editorPlayground, int i) {
        this.$t = i;
    }

    public static final void onChanged$0(AObjectS282S0000000_17 aObjectS282S0000000_17, Object obj) {
        C736460Snx t2 = (C736460Snx) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        C732700Sht tag = C732700Sht.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n                printerDealerViewObserver | from=");
        sb.append(t2.LIZ);
        sb.append(" | style=");
        sb.append(t2.LIZIZ);
        sb.append("\n                detail=");
        sb.append(t2);
        sb.append("\n            ");
        StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
    }

    public static final void onChanged$1(AObjectS282S0000000_17 aObjectS282S0000000_17, Object obj) {
        C736460Snx t2 = (C736460Snx) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        C732700Sht tag = C732700Sht.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n                printerSurfaceViewObserver | from=");
        sb.append(t2.LIZ);
        sb.append(" | style=");
        sb.append(t2.LIZIZ);
        sb.append("\n                detail=");
        sb.append(t2);
        sb.append("\n            ");
        StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
    }
}
