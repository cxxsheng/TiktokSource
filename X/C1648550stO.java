package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0stO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1648550stO extends AbstractC1648540stN {
    public final IBaseUser LIZ;
    public final IBaseUser LIZIZ;
    public final Map<Integer, C1648300ssz> LIZJ;
    public final List<IBaseUser> LIZLLL;
    public final boolean LJ;
    public final ReceiverType LJFF;

    public /* synthetic */ C1648550stO(IBaseUser iBaseUser, IBaseUser iBaseUser2, Map map, ReceiverType receiverType) {
        this(iBaseUser, iBaseUser2, map, CollectionsKt__CollectionsKt.emptyList(), false, receiverType);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1648550stO(IBaseUser currentUser, IBaseUser defaultUser, Map<Integer, C1648300ssz> currentListMap, List<? extends IBaseUser> multiSendReceivers, boolean z, ReceiverType receiverType) {
        Intrinsics.checkNotNullParameter(currentUser, "currentUser");
        Intrinsics.checkNotNullParameter(defaultUser, "defaultUser");
        Intrinsics.checkNotNullParameter(currentListMap, "currentListMap");
        Intrinsics.checkNotNullParameter(multiSendReceivers, "multiSendReceivers");
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        this.LIZ = currentUser;
        this.LIZIZ = defaultUser;
        this.LIZJ = currentListMap;
        this.LIZLLL = multiSendReceivers;
        this.LJ = z;
        this.LJFF = receiverType;
    }
}
