package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y1j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1845920y1j {
    public final Context LIZ;
    public final List<IMContact> LIZIZ;
    public final SharePackage LIZJ;
    public final ITipParams LIZLLL;
    public final Bundle LJ;
    public final Map<String, String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1845920y1j)) {
            return false;
        }
        C1845920y1j c1845920y1j = (C1845920y1j) obj;
        return Intrinsics.areEqual(this.LIZ, c1845920y1j.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1845920y1j.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1845920y1j.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1845920y1j.LIZLLL) && Intrinsics.areEqual(this.LJ, c1845920y1j.LJ) && Intrinsics.areEqual(this.LJFF, c1845920y1j.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        SharePackage sharePackage = this.LIZJ;
        int iHashCode2 = (iHashCode + (sharePackage == null ? 0 : sharePackage.hashCode())) * 31;
        ITipParams iTipParams = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (iTipParams == null ? 0 : iTipParams.hashCode())) * 31;
        Bundle bundle = this.LJ;
        int iHashCode4 = (iHashCode3 + (bundle == null ? 0 : bundle.hashCode())) * 31;
        Map<String, String> map = this.LJFF;
        return iHashCode4 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareTipContext(context=");
        sb.append(this.LIZ);
        sb.append(", contactList=");
        sb.append(this.LIZIZ);
        sb.append(", sharePackage=");
        sb.append(this.LIZJ);
        sb.append(", params=");
        sb.append(this.LIZLLL);
        sb.append(", logExtra=");
        sb.append(this.LJ);
        sb.append(", bizExt=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1845920y1j(Context context, Bundle bundle, ITipParams iTipParams, SharePackage sharePackage, List contactList, Map map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        this.LIZ = context;
        this.LIZIZ = contactList;
        this.LIZJ = sharePackage;
        this.LIZLLL = iTipParams;
        this.LJ = bundle;
        this.LJFF = map;
    }
}
