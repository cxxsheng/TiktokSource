package X;

import Y.AComparatorS84S0000000_33;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.horizon.playcontrol.IPhotosPlayStrategyProvider;
import com.ss.android.ugc.aweme.horizon.playcontrol.PhotosPlayControlBiz;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t7I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1657170t7I extends C1657300t7V {
    public final InterfaceC1657510t7q LJI;
    public final C1657190t7K LJII;

    public final InterfaceC1657240t7P LIZJ() {
        final InterfaceC1657510t7q interfaceC1657510t7q = this.LJI;
        return new InterfaceC1657240t7P(interfaceC1657510t7q) { // from class: X.0t7J
            public final InterfaceC1657510t7q LIZ;

            @Override // X.InterfaceC1657240t7P
            public final C1657490t7o LIZ() {
                return new C1657490t7o(this.LIZ);
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC1657510t7q, "chainLogNodeOwner");
                this.LIZ = interfaceC1657510t7q;
            }
        };
    }

    @Override // X.C1657300t7V
    public final List<IPhotosPlayStrategyProvider> LIZIZ() {
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_horizon_playcontrol_IPhotosPlayStrategyProvider = MonsterSingleTon.com_ss_android_ugc_aweme_horizon_playcontrol_IPhotosPlayStrategyProvider(true);
        Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_horizon_playcontrol_IPhotosPlayStrategyProvider, "getServices(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : setCom_ss_android_ugc_aweme_horizon_playcontrol_IPhotosPlayStrategyProvider) {
            IPhotosPlayStrategyProvider iPhotosPlayStrategyProvider = (IPhotosPlayStrategyProvider) obj;
            iPhotosPlayStrategyProvider.enable();
            PhotosPlayControlBiz bizType = iPhotosPlayStrategyProvider.getBizType();
            Intrinsics.checkNotNullParameter(bizType, "<this>");
            if (bizType.LIZ == PhotosPlayControlBiz.Page.Feed) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS84S0000000_33(2));
    }

    public final void LIZLLL() {
        C1657440t7j c1657440t7j = this.LIZ;
        C1657190t7K c1657190t7K = this.LJII;
        String str = "";
        if (Intrinsics.areEqual(C1657190t7K.class, InterfaceC1657270t7S.class)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CHECK YOUR CODE! type: ");
            sb.append(C1657190t7K.class);
            sb.append(", object: ");
            sb.append(c1657190t7K);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(StringBuilderCache.release(sb));
            String message = illegalArgumentException.getMessage();
            if (message == null) {
                message = "";
            }
            LogLevel logLevel = LogLevel.VERBOSE;
            EnsureManager.ensureNotReachHere(illegalArgumentException, "PhotosPlayContext: ".concat(message));
        }
        c1657440t7j.LIZ(C1657190t7K.class, c1657190t7K);
        C1657440t7j c1657440t7j2 = this.LIZ;
        C1657340t7Z c1657340t7Z = this.LIZJ;
        if (Intrinsics.areEqual(C1657340t7Z.class, InterfaceC1657270t7S.class)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CHECK YOUR CODE! type: ");
            sb2.append(C1657340t7Z.class);
            sb2.append(", object: ");
            sb2.append(c1657340t7Z);
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(StringBuilderCache.release(sb2));
            String message2 = illegalArgumentException2.getMessage();
            if (message2 != null) {
                str = message2;
            }
            LogLevel logLevel2 = LogLevel.VERBOSE;
            EnsureManager.ensureNotReachHere(illegalArgumentException2, "PhotosPlayContext: ".concat(str));
        }
        c1657440t7j2.LIZ(C1657340t7Z.class, c1657340t7Z);
        Iterator<T> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            ((IPhotosPlayStrategyProvider) it.next()).LIZ(this.LIZ);
        }
    }

    public C1657170t7I(InterfaceC1657510t7q chainLogNodeOwner) {
        Intrinsics.checkNotNullParameter(chainLogNodeOwner, "chainLogNodeOwner");
        this.LJI = chainLogNodeOwner;
        this.LJII = new C1657190t7K();
    }
}
