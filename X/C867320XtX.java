package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XtX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C867320XtX extends QViewModel {
    public final QLiveData<C867370Xtc> a = C0Y5K.LIZ();
    public final QLiveData<Boolean> b = C0Y5K.LIZ();
    public final QLiveData<Boolean> c = C0Y5K.LIZ();
    public final QLiveData<Boolean> d = C0Y5K.LIZ();
    public AbstractC881080Yad e;

    public final void Yk1(AbstractC881080Yad abstractC881080Yad, final FragmentActivity fragmentActivity) {
        if (!Intrinsics.areEqual(abstractC881080Yad, this.e)) {
            if (fragmentActivity != null) {
                final AbstractC881080Yad abstractC881080Yad2 = this.e;
                DynamicTool.LIZJ(new Runnable() { // from class: X.0Xtk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        QLiveData<C886100Yij> qLiveData;
                        AbstractC881080Yad abstractC881080Yad3 = abstractC881080Yad2;
                        if (abstractC881080Yad3 != null && (qLiveData = abstractC881080Yad3.LIZ) != null) {
                            qLiveData.removeObservers(fragmentActivity);
                        }
                    }
                });
            }
            this.e = abstractC881080Yad;
        }
    }
}
