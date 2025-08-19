package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y3g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847130y3g implements InterfaceC1842810xwi {
    public final C1724620us5 LIZ;
    public final String LIZIZ;
    public SharePackage LIZJ;
    public final WeakReference<Context> LIZLLL;
    public final List<IMContact> LJ;
    public final List<IImShareCallback> LJFF;
    public final InterfaceC1847200y3n LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1847130y3g)) {
            return false;
        }
        C1847130y3g c1847130y3g = (C1847130y3g) obj;
        return Intrinsics.areEqual(this.LIZ, c1847130y3g.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1847130y3g.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1847130y3g.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1847130y3g.LIZLLL) && Intrinsics.areEqual(this.LJ, c1847130y3g.LJ) && Intrinsics.areEqual(this.LJFF, c1847130y3g.LJFF) && Intrinsics.areEqual(this.LJI, c1847130y3g.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        InterfaceC1847200y3n interfaceC1847200y3n = this.LJI;
        return iHashCode + (interfaceC1847200y3n == null ? 0 : interfaceC1847200y3n.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareContext(bizMessageMobParams=");
        sb.append(this.LIZ);
        sb.append(", processId=");
        sb.append(this.LIZIZ);
        sb.append(", sharePackage=");
        sb.append(this.LIZJ);
        sb.append(", contextRef=");
        sb.append(this.LIZLLL);
        sb.append(", contactList=");
        sb.append(this.LJ);
        sb.append(", shareCallback=");
        sb.append(this.LJFF);
        sb.append(", pipelineCallback=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1847130y3g(C1724620us5 bizMessageMobParams, String processId, SharePackage sharePackage, WeakReference<Context> contextRef, List<IMContact> contactList, List<IImShareCallback> shareCallback, InterfaceC1847200y3n interfaceC1847200y3n) {
        Intrinsics.checkNotNullParameter(bizMessageMobParams, "bizMessageMobParams");
        Intrinsics.checkNotNullParameter(processId, "processId");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(contextRef, "contextRef");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        Intrinsics.checkNotNullParameter(shareCallback, "shareCallback");
        this.LIZ = bizMessageMobParams;
        this.LIZIZ = processId;
        this.LIZJ = sharePackage;
        this.LIZLLL = contextRef;
        this.LJ = contactList;
        this.LJFF = shareCallback;
        this.LJI = interfaceC1847200y3n;
    }
}
