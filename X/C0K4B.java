package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import java.util.List;

/* renamed from: X.0K4B, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0K4B extends ViewModel implements ByteXGenericLifecycleObserver {
    public boolean a = true;
    public final List<String> b;
    public final MutableLiveData<List<IMContact>> c;
    public final MutableLiveData<Boolean> d;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public C0K4B() {
        List<String> listLJLLI;
        ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
        if (iLiveOuterServiceLLLLLLIL != null) {
            listLJLLI = iLiveOuterServiceLLLLLLIL.LJLLI();
        } else {
            listLJLLI = null;
        }
        this.b = listLJLLI;
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
    }
}
