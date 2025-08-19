package X;

import Y.ACallableS405S0100000_18;
import Y.AContinuationS304S0200000_18;
import android.app.Application;
import bolts.Task;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TU3, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TU3 extends C0TU4 {
    public final List<FrameItem> LJFF;
    public BackgroundVideo LJI;

    public C0TU3() {
        throw null;
    }

    @Override // X.C0TU9
    public final String LIZ() {
        return "extract_image_group";
    }

    @Override // X.C0TU4
    public final void LJFF() {
        super.LJFF();
    }

    @Override // X.C0TU4
    public final void LJII() {
        super.LJII();
    }

    @Override // X.C0TU4
    public final List<C0TRS> LIZIZ() {
        ArrayList arrayList;
        List<FrameItem> list = this.LJFF;
        if (list != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((FrameItem) it.next()).getPath());
            }
        } else {
            arrayList = null;
        }
        ArrayList<C0TRS> arrayListLIZ = C751570TTk.LIZ(arrayList);
        if (arrayListLIZ == null) {
            return new ArrayList();
        }
        return arrayListLIZ;
    }

    @Override // X.C0TU4
    public final void LJI(C0TUA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        super.LJI(listener);
        if (!C0TU4.LIZJ()) {
            return;
        }
        Task.callInBackground(new ACallableS405S0100000_18(this, 13)).continueWith(new AContinuationS304S0200000_18(listener, this, 16));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0TU3(Application application, List srcImageList) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(srcImageList, "srcImageList");
        this.LJFF = srcImageList;
        this.LJI = null;
    }
}
