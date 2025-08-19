package X;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17C3, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17C3 {
    public final Context LIZ;
    public final FrameLayout LIZIZ;
    public IRoom LIZJ;
    public final MutableLiveData<C20977716wG> LIZLLL;
    public final MutableLiveData<Unit> LJ;

    public C17C3(Context context, FrameLayout container) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = context;
        this.LIZIZ = container;
        this.LIZLLL = new MutableLiveData<>();
        this.LJ = new MutableLiveData<>();
    }
}
