package X;

import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.android.ugc.aweme.poi.virgo.VirgoCharacterType;
import com.ss.android.ugc.aweme.smart.PoiClientSmartServiceImpl;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Em, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20528915Em implements InterfaceC20528815El {
    public final List<InterfaceC20529015En> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC20529015En[]{new InterfaceC20529015En() { // from class: X.15Eo
        public final VirgoCharacterType LIZ = VirgoCharacterType.Opti;

        @Override // X.InterfaceC20529015En
        public final VirgoCharacterType getType() {
            return this.LIZ;
        }

        @Override // X.InterfaceC20528815El
        public final <T> boolean LIZ(String key, T t2, VirgoCharacterType virgoCharacterType) {
            Intrinsics.checkNotNullParameter(key, "key");
            return PoiClientSmartServiceImpl.LJII().LIZIZ(t2, key);
        }

        @Override // X.InterfaceC20528715Ek
        public final <T> T LIZJ(String key, T t2, VirgoCharacterType virgoCharacterType) {
            Intrinsics.checkNotNullParameter(key, "key");
            return (T) PoiClientSmartServiceImpl.LJII().LJFF(t2, key);
        }
    }, new AbstractC20529415Er() { // from class: X.15Ep
        public final VirgoCharacterType LIZ = VirgoCharacterType.IES;

        @Override // X.InterfaceC20529015En
        public final VirgoCharacterType getType() {
            return this.LIZ;
        }

        @Override // X.InterfaceC20528715Ek
        public final <T> T LIZJ(String key, T t2, VirgoCharacterType virgoCharacterType) {
            Intrinsics.checkNotNullParameter(key, "key");
            return (T) PoiClientSmartServiceImpl.LJII().LJ(t2, key);
        }
    }, new AbstractC20529415Er() { // from class: X.15Eq
        public final VirgoCharacterType LIZ = VirgoCharacterType.Pitaya;

        @Override // X.InterfaceC20529015En
        public final VirgoCharacterType getType() {
            return this.LIZ;
        }

        @Override // X.InterfaceC20528715Ek
        public final <T> T LIZJ(String key, T t2, VirgoCharacterType virgoCharacterType) {
            Intrinsics.checkNotNullParameter(key, "key");
            return (T) PoiClientSmartServiceImpl.LJII().LJI(t2, key);
        }
    }, new InterfaceC20529015En() { // from class: X.15Es
        public final VirgoCharacterType LIZ = VirgoCharacterType.Smart;
        public InterfaceC912590ZkM LIZIZ;

        @Override // X.InterfaceC20529015En
        public final VirgoCharacterType getType() {
            return this.LIZ;
        }

        @Override // X.InterfaceC20528815El
        public final <T> boolean LIZ(String key, T t2, VirgoCharacterType virgoCharacterType) {
            InterfaceC912590ZkM featureManager;
            Intrinsics.checkNotNullParameter(key, "key");
            if (this.LIZIZ == null) {
                IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                if (iFeatureService != null) {
                    featureManager = iFeatureService.getFeatureManager();
                } else {
                    featureManager = null;
                }
                this.LIZIZ = featureManager;
            }
            InterfaceC912590ZkM interfaceC912590ZkM = this.LIZIZ;
            if (interfaceC912590ZkM != null) {
                return interfaceC912590ZkM.LJIILL(key, t2, FeatureType.DYNAMIC);
            }
            return false;
        }

        @Override // X.InterfaceC20528715Ek
        public final <T> T LIZJ(String key, T t2, VirgoCharacterType virgoCharacterType) {
            T t3;
            InterfaceC912590ZkM featureManager;
            Intrinsics.checkNotNullParameter(key, "key");
            if (this.LIZIZ == null) {
                IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                if (iFeatureService != null) {
                    featureManager = iFeatureService.getFeatureManager();
                } else {
                    featureManager = null;
                }
                this.LIZIZ = featureManager;
            }
            InterfaceC912590ZkM interfaceC912590ZkM = this.LIZIZ;
            if (interfaceC912590ZkM != null && (t3 = (T) interfaceC912590ZkM.getFeature(key, t2)) != null) {
                return t3;
            }
            return t2;
        }
    }});

    @Override // X.InterfaceC20528815El
    public final <T> boolean LIZ(String key, T t2, VirgoCharacterType virgoCharacterType) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (virgoCharacterType != null) {
            for (T t3 : this.LIZ) {
                if (virgoCharacterType == ((InterfaceC20529015En) t3).getType()) {
                    return ((InterfaceC20528815El) t3).LIZ(key, t2, null);
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        Iterator<InterfaceC20529015En> it = this.LIZ.iterator();
        while (it.hasNext()) {
            if (it.next().LIZ(key, t2, null)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC20528715Ek
    public final <T> T LIZJ(String key, T t2, VirgoCharacterType virgoCharacterType) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (virgoCharacterType != null) {
            for (T t3 : this.LIZ) {
                if (virgoCharacterType == ((InterfaceC20529015En) t3).getType()) {
                    return (T) ((InterfaceC20528715Ek) t3).LIZJ(key, t2, null);
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        Iterator<InterfaceC20529015En> it = this.LIZ.iterator();
        while (it.hasNext()) {
            T t4 = (T) it.next().LIZJ(key, t2, null);
            if (t4 != null) {
                return t4;
            }
        }
        return t2;
    }
}
