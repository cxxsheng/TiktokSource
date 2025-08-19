package X;

import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CI6, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CI6 {
    public final ILinkPlayerInfoBridge LIZ;
    public final C0CI3 LIZIZ;
    public final C315640CIt LIZJ;
    public final Map<String, Object> LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkUserMergeData(linkPlayerInfo=");
        sb.append(this.LIZ);
        sb.append(", rtcUserInfo=");
        sb.append(this.LIZIZ);
        sb.append(", seiLinkerInfo=");
        sb.append(this.LIZJ);
        sb.append(", extInfos=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return super.hashCode();
    }

    public /* synthetic */ C0CI6(ILinkPlayerInfoBridge iLinkPlayerInfoBridge) {
        this(iLinkPlayerInfoBridge, null, null, new HashMap());
    }

    public final boolean LIZIZ(ILinkPlayerInfoBridge other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return this.LIZ.isEqual(other);
    }

    public final boolean LIZLLL(C315640CIt c315640CIt) {
        C315640CIt c315640CIt2;
        C315640CIt c315640CIt3 = this.LIZJ;
        if (c315640CIt3 == c315640CIt) {
            return true;
        }
        if (c315640CIt3 != null) {
            if (c315640CIt != null && Intrinsics.areEqual(c315640CIt3.LIZ, c315640CIt.LIZ) && (c315640CIt2 = this.LIZJ) != null && c315640CIt2.LIZIZ == c315640CIt.LIZIZ && c315640CIt2.LIZJ == c315640CIt.LIZJ && c315640CIt2.LIZLLL == c315640CIt.LIZLLL && c315640CIt2.LJ == c315640CIt.LJ) {
                return true;
            }
            return false;
        }
        if (c315640CIt == null) {
            return true;
        }
        return false;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C0CI6.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.datamerge.entity.LinkUserMergeData");
        C0CI6 c0ci6 = (C0CI6) obj;
        if (LIZIZ(c0ci6.LIZ) && LIZJ(c0ci6.LIZIZ) && LIZLLL(c0ci6.LIZJ)) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ(C0CI3 c0ci3) {
        C0CI3 c0ci32;
        C0CI3 c0ci33;
        C0CI3 c0ci34 = this.LIZIZ;
        if (c0ci34 == c0ci3) {
            return true;
        }
        if (c0ci34 != null) {
            if (c0ci3 != null && Intrinsics.areEqual(c0ci34.LIZ, c0ci3.LIZ) && (c0ci32 = this.LIZIZ) != null && c0ci32.LJ == c0ci3.LJ && c0ci32.LIZLLL == c0ci3.LIZLLL && c0ci32.LIZJ == c0ci3.LIZJ && Intrinsics.areEqual(c0ci32.LIZIZ, c0ci3.LIZIZ) && (c0ci33 = this.LIZIZ) != null && c0ci33.LJI == c0ci3.LJI) {
                return true;
            }
            return false;
        }
        if (c0ci3 == null) {
            return true;
        }
        return false;
    }

    public C0CI6(ILinkPlayerInfoBridge linkPlayerInfo, C0CI3 c0ci3, C315640CIt c315640CIt, Map<String, Object> extInfos) {
        Intrinsics.checkNotNullParameter(linkPlayerInfo, "linkPlayerInfo");
        Intrinsics.checkNotNullParameter(extInfos, "extInfos");
        this.LIZ = linkPlayerInfo;
        this.LIZIZ = c0ci3;
        this.LIZJ = c315640CIt;
        this.LIZLLL = extInfos;
    }

    public static C0CI6 LIZ(C0CI6 c0ci6, ILinkPlayerInfoBridge linkPlayerInfo, C0CI3 c0ci3, C315640CIt c315640CIt, Map extInfos, int i) {
        if ((i & 1) != 0) {
            linkPlayerInfo = c0ci6.LIZ;
        }
        if ((i & 2) != 0) {
            c0ci3 = c0ci6.LIZIZ;
        }
        if ((i & 4) != 0) {
            c315640CIt = c0ci6.LIZJ;
        }
        if ((i & 8) != 0) {
            extInfos = c0ci6.LIZLLL;
        }
        Intrinsics.checkNotNullParameter(linkPlayerInfo, "linkPlayerInfo");
        Intrinsics.checkNotNullParameter(extInfos, "extInfos");
        return new C0CI6(linkPlayerInfo, c0ci3, c315640CIt, extInfos);
    }
}
