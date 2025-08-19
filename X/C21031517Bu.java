package X;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Bu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21031517Bu {
    public final Context LIZ;
    public final FrameLayout LIZIZ;
    public IRoom LIZJ;
    public final MutableLiveData<Unit> LIZLLL;
    public C17D9 LJ;
    public final MutableLiveData<Unit> LJFF;

    public C21031517Bu(Context context, FrameLayout container) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = context;
        this.LIZIZ = container;
        this.LIZLLL = new MutableLiveData<>();
        this.LJFF = new MutableLiveData<>();
    }
}
