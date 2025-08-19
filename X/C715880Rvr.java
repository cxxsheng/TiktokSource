package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rvr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715880Rvr implements InterfaceC715850Rvo {
    public final VideoPublishEditModel LIZ;

    public C715880Rvr(VideoPublishEditModel editModel) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        this.LIZ = editModel;
    }

    @Override // X.InterfaceC715850Rvo
    public final List<AbstractC715900Rvt<? extends InterfaceC715850Rvo>> LIZ(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new C715890Rvs(diContainer));
        return arrayList;
    }
}
