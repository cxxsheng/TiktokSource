package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z93, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z93 implements Observer<Boolean> {
    public static final /* synthetic */ int c = 0;
    public final InterfaceC899130Z8y a;
    public final SearchPartShowLayout b;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        this.a.LIZ();
    }

    public C0Z93(FragmentActivity fragmentActivity, C899110Z8w c899110Z8w, C0Z91 c0z91) {
        MutableLiveData<Boolean> mutableLiveData;
        this.a = c899110Z8w;
        SearchPartShowLayout searchPartShowLayout = (SearchPartShowLayout) fragmentActivity.findViewById(R.id.xdp);
        if (searchPartShowLayout != null) {
            C1178010geS searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager();
            if (searchPartShowGestureHandleManager != null && (mutableLiveData = searchPartShowGestureHandleManager.LIZJ) != null) {
                mutableLiveData.observe(fragmentActivity, this);
            }
        } else {
            searchPartShowLayout = null;
        }
        this.b = searchPartShowLayout;
        if (c0z91 != null) {
            c0z91.setEnableSetInterceptor(new C0Z92() { // from class: X.0Z94
                @Override // X.C0Z92
                public final boolean LIZ() {
                    boolean zAreEqual;
                    C1178010geS searchPartShowGestureHandleManager2;
                    MutableLiveData<Boolean> mutableLiveData2;
                    SearchPartShowLayout searchPartShowLayout2 = this.LIZ.b;
                    if (searchPartShowLayout2 != null && (searchPartShowGestureHandleManager2 = searchPartShowLayout2.getSearchPartShowGestureHandleManager()) != null && (mutableLiveData2 = searchPartShowGestureHandleManager2.LIZJ) != null) {
                        zAreEqual = Intrinsics.areEqual(mutableLiveData2.getValue(), Boolean.FALSE);
                    } else {
                        zAreEqual = false;
                    }
                    return !zAreEqual;
                }
            });
        }
    }
}
