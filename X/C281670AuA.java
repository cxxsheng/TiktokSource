package X;

import android.content.Context;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AuA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281670AuA {
    public final Context LIZ;
    public final FragmentManager LIZIZ;
    public final FrameLayout LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Bundle LJFF;
    public final InterfaceC282570Avc LJI;
    public IRoom LJII;
    public Bundle LJIIIIZZ;

    public C281670AuA(Context context, FragmentManager fragmentManager, FrameLayout container, String roomId, String uniqueKey, Bundle bundle, InterfaceC282570Avc interfaceC282570Avc) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.LIZ = context;
        this.LIZIZ = fragmentManager;
        this.LIZJ = container;
        this.LIZLLL = roomId;
        this.LJ = uniqueKey;
        this.LJFF = bundle;
        this.LJI = interfaceC282570Avc;
    }
}
