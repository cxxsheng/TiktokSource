package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.197Q, reason: invalid class name */
/* loaded from: classes40.dex */
public abstract class C197Q extends AbstractC1330370kcC implements Observer<C09BC> {
    public Aweme h;
    public Fragment i;

    @Override // X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1330370kcC
    public void onPause() {
        super.onPause();
    }

    @Override // X.AbstractC1330370kcC
    public void onResume() {
        super.onResume();
    }

    @Override // X.AbstractC1330370kcC
    public final void onCreate() {
        super.onCreate();
        LJIJJ();
    }

    public void LJIJJ() {
        C1318760kJT c1318760kJT = this.d;
        if (c1318760kJT != null) {
            c1318760kJT.al1("ad_feed_video_params", this, false);
        }
    }

    @Override // X.AbstractC1330370kcC
    public void onDestroy() {
        super.onDestroy();
        C1318760kJT c1318760kJT = this.d;
        if (c1318760kJT != null) {
            c1318760kJT.dl1(this);
        }
    }

    public void LJIJI(C929170aB6 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.h = params.LIZ;
        this.i = params.LIZIZ;
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: LJIJJLI, reason: merged with bridge method [inline-methods] */
    public void onChanged(C09BC c09bc) {
        String str;
        Object obj = null;
        if (c09bc != null && (str = c09bc.LIZ) != null && str.hashCode() == 1512987055 && str.equals("ad_feed_video_params")) {
            Object obj2 = c09bc.LIZIZ;
            if (obj2 != null) {
                obj = obj2;
            }
            C929170aB6 c929170aB6 = (C929170aB6) obj;
            if (c929170aB6 != null) {
                LJIJI(c929170aB6);
            }
        }
    }
}
