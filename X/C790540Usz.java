package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;

/* renamed from: X.0Usz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790540Usz<T> implements Observer {
    public static final C790540Usz<T> a = new C790540Usz<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        FpsMonitorFactory.Companion.create("ad_action").stop();
    }
}
