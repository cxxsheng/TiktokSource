package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.10Uc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19295510Uc {
    public static final String LIZ(List<String> list) {
        Object next;
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (StringUtilsKt.isNonNullOrEmpty((String) next)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        String str = (String) next;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static final boolean LIZIZ(Fragment fragment) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        if (fragment.getActivity() != null) {
            FragmentActivity activity = fragment.getActivity();
            Boolean boolValueOf2 = null;
            if (activity != null) {
                boolValueOf = Boolean.valueOf(activity.isDestroyed());
            } else {
                boolValueOf = null;
            }
            if (!C098S.LIZIZ(boolValueOf)) {
                FragmentActivity activity2 = fragment.getActivity();
                if (activity2 != null) {
                    boolValueOf2 = Boolean.valueOf(activity2.isFinishing());
                }
                if (!C098S.LIZIZ(boolValueOf2) && fragment.isAdded()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public static final boolean LIZJ(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (i >= 0 && i < ((ArrayList) list).size()) {
            return true;
        }
        return false;
    }

    public static final void LIZLLL(final View view, final Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (AnonymousClass0194.LIZIZ.LIZIZ() && view != null) {
            TimonTransmit.android_view_View_postOnAnimation(view, new Runnable(view, block) { // from class: X.08CI
                public CallbackRunnable _d_p;
                public final int a;
                public final Function0<Unit> b;
                public final WeakReference<View> c;
                public int d;

                @Override // java.lang.Runnable
                public final void run() {
                    View view2 = this.c.get();
                    int i = this.d;
                    if (i < this.a && view2 != null) {
                        this.d = i + 1;
                        TimonTransmit.android_view_View_postOnAnimation(view2, this);
                    } else {
                        this.b.invoke();
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(block, "block");
                    this.a = 2;
                    this.b = block;
                    this.c = new WeakReference<>(view);
                }
            });
        } else {
            block.invoke();
        }
    }
}
