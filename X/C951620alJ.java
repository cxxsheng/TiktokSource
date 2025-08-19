package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0alJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951620alJ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, Context context) {
        ViewModelProvider viewModelProviderLIZIZ;
        C951700alR c951700alR;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        if ((context instanceof FragmentActivity) && (viewModelProviderLIZIZ = C951690alQ.LIZIZ((FragmentActivity) context, null, true)) != null && (c951700alR = (C951700alR) viewModelProviderLIZIZ.get(C951700alR.class)) != null) {
            c951700alR.f = i;
            QArchLiveData<Boolean> qArchLiveData = c951700alR.a;
            if (i == 3) {
                z = true;
            } else {
                z = false;
            }
            qArchLiveData.postValue(Boolean.valueOf(z));
        }
    }
}
