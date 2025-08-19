package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.familiar.story.consumers.StoryBottomStrongGuideWorker;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rvp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715860Rvp implements InterfaceC715850Rvo {
    @Override // X.InterfaceC715850Rvo
    public final List<AbstractC715900Rvt<? extends InterfaceC715850Rvo>> LIZ(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new StoryBottomStrongGuideWorker(diContainer));
        return arrayList;
    }
}
