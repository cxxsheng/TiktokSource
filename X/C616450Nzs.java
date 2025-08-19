package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nzs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616450Nzs {
    public final View LIZ;

    public C616450Nzs(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = rootView;
    }

    public final <V extends View> V LIZ(AbstractC616440Nzr uniqueId) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        ViewGroup view = (V) this.LIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!Intrinsics.areEqual(view.getTag(R.id.haz), uniqueId)) {
            if (uniqueId instanceof C616430Nzq) {
                view = (V) C616460Nzt.LIZ(view, ((C616430Nzq) uniqueId).LIZIZ);
            } else if (uniqueId instanceof C616420Nzp) {
                List<String> list = ((C616420Nzp) uniqueId).LIZIZ;
                if (!list.isEmpty()) {
                    for (String str : list) {
                        if (!(view instanceof ViewGroup)) {
                            if (!Intrinsics.areEqual(view.getTag(R.id.haz), str)) {
                                view = null;
                                break;
                            }
                        } else {
                            ViewGroup viewGroup = view;
                            int childCount = viewGroup.getChildCount();
                            int i = 0;
                            while (true) {
                                if (i < childCount) {
                                    View childAt = viewGroup.getChildAt(i);
                                    if (childAt != null && Intrinsics.areEqual(childAt.getTag(R.id.haz), str)) {
                                        view = (V) childAt;
                                        break;
                                    }
                                    i++;
                                } else if (Intrinsics.areEqual(view.getTag(R.id.haz), str)) {
                                }
                            }
                        }
                    }
                } else {
                    view = null;
                    break;
                }
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        if (view instanceof View) {
            return view;
        }
        return null;
    }
}
