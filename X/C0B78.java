package X;

import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0B78, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B78 {
    public final LinkedList<Object> LIZ;
    public final List<ILinkPlayerInfoBridge> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0B78(LinkedList<Object> infoList, List<? extends ILinkPlayerInfoBridge> aiGuestList) {
        Intrinsics.checkNotNullParameter(infoList, "infoList");
        Intrinsics.checkNotNullParameter(aiGuestList, "aiGuestList");
        this.LIZ = infoList;
        this.LIZIZ = aiGuestList;
    }
}
