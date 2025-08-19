package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.school.detail.data.model.SchoolDetailFlowParam;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e3m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1078390e3m {
    @JvmStatic
    public static SchoolDetailFlowParam LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        SchoolDetailFlowParam schoolDetailFlowParam = ((C1078400e3n) ViewModelProviders.of(activity).get(C1078400e3n.class)).b;
        if (schoolDetailFlowParam == null) {
            return new SchoolDetailFlowParam();
        }
        return schoolDetailFlowParam;
    }
}
