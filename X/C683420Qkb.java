package X;

import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.familiar.story.consumers.FamiliarRecordBegForStayWorker;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qkb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683420Qkb implements InterfaceC683390QkY {
    public final ShortVideoContext LIZ;
    public final boolean LIZIZ;
    public final View LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function0<Unit> LJ;

    @Override // X.InterfaceC683390QkY
    public final List<AbstractC683410Qka<? extends InterfaceC683390QkY>> LIZ(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new FamiliarRecordBegForStayWorker(diContainer));
        return arrayList;
    }

    public C683420Qkb(ShortVideoContext shortVideoContext, boolean z, View view, Function0<Unit> reShoot, Function0<Unit> exitRecord) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(reShoot, "reShoot");
        Intrinsics.checkNotNullParameter(exitRecord, "exitRecord");
        this.LIZ = shortVideoContext;
        this.LIZIZ = z;
        this.LIZJ = view;
        this.LIZLLL = reShoot;
        this.LJ = exitRecord;
    }
}
