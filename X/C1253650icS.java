package X;

import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0icS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1253650icS {
    public static final ArrayList<ActivityInfo> LIZ = new ArrayList<>();

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public static void LIZ(ResolveInfo resolveInfo) {
        if (resolveInfo == null) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        String str = "";
        objectRef.element = "";
        ActivityInfo activityInfo = resolveInfo.activityInfo;
        ?? r1 = str;
        if (activityInfo != null) {
            String str2 = activityInfo.name;
            r1 = str;
            if (str2 != null) {
                r1 = str2;
            }
        }
        objectRef.element = r1;
        if (r1.length() > 0) {
            LIZ.add(resolveInfo.activityInfo);
            C305600Brf.LIZ(new Runnable() { // from class: X.0icT
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    C1253650icS.LIZIZ((String) objectRef.element);
                }
            }, PageSessionHandleDelay.DEFAULT);
        }
    }

    public static void LIZIZ(String str) {
        String str2;
        if (str.length() == 0) {
            return;
        }
        ArrayList<ActivityInfo> arrayList = LIZ;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            AbstractC1252760ib1 abstractC1252760ib1LIZ = C1250900iY1.LIZ();
            ActivityInfo activityInfo = arrayList.get(i);
            if (activityInfo != null) {
                str2 = activityInfo.name;
            } else {
                str2 = null;
            }
            if (abstractC1252760ib1LIZ.LIZ(str2, str)) {
                if (i >= 0 && i < arrayList.size()) {
                    arrayList.remove(i);
                    return;
                }
                return;
            }
        }
    }
}
