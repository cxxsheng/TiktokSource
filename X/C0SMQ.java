package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.Operation;
import com.ss.ugc.android.editor.core.listener.ActionType;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SMQ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SMQ {
    public static final String LIZ(C0SMR c0smr, Operation op, FragmentActivity context, Map actionMap) {
        String str;
        int i;
        Intrinsics.checkNotNullParameter(c0smr, "<this>");
        Intrinsics.checkNotNullParameter(op, "op");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(actionMap, "actionMap");
        Operation operation = Operation.UNDO;
        if (op == operation) {
            str = c0smr.LIZIZ;
        } else {
            str = c0smr.LIZJ;
        }
        if (op == operation) {
            i = R.string.__res_0x7f11022f;
        } else {
            i = R.string.__res_0x7f11021d;
        }
        String string = context.getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        Integer num = (Integer) actionMap.get(c0smr.LIZ);
        if (num != null) {
            int iIntValue = num.intValue();
            if (!Intrinsics.areEqual(c0smr.LIZ, ActionType.TRANSITION.getNameId())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(string);
                sb.append(": ");
                sb.append(context.getString(iIntValue));
                return StringBuilderCache.release(sb);
            }
            return str;
        }
        return "";
    }
}
