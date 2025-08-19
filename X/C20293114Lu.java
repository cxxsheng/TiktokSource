package X;

import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Lu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20293114Lu extends C1334770kjI {
    public volatile Aweme h;
    public final MutableLiveData<Boolean> b = new MutableLiveData<>();
    public final MutableLiveData<Boolean> c = new MutableLiveData<>();
    public final QArchLiveData<Boolean> d = new QArchLiveData<>();
    public final QArchLiveData<MotionEvent> e = new QArchLiveData<>();
    public final MutableLiveData<C395480FVv> f = new MutableLiveData<>();
    public final QArchLiveData<Object> g = new QArchLiveData<>();
    public final C395500FVx<Boolean> i = new C395500FVx<>(Boolean.FALSE);

    public final boolean Zk1() {
        Boolean value = this.d.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    public final void al1(Fragment owner, Observer observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.e.observe(owner, observer);
    }

    public final void bl1(Fragment owner, Observer observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.d.observe(owner, observer, true);
    }
}
