package X;

import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.dynamic.commerce.core.DynamicRecordContext;
import com.ss.android.ugc.dynamic.network.api.ActivityInfoApi;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FHH, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FHH implements C1FHK {
    public final Uri LIZ;
    public final FragmentActivity LIZIZ;
    public final ActivityInfoApi.ActivityInfo LIZJ;
    public final C706280RgN LIZLLL;
    public final DynamicRecordContext LJ;
    public final View LJFF;
    public final C1FHE LJI;
    public final String LJII;
    public final String LJIIIIZZ;

    @Override // X.C1FHK
    public final C706280RgN LJFF() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1FHH)) {
            return false;
        }
        C1FHH c1fhh = (C1FHH) obj;
        return Intrinsics.areEqual(this.LIZ, c1fhh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1fhh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1fhh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1fhh.LIZLLL) && Intrinsics.areEqual(this.LJ, c1fhh.LJ) && Intrinsics.areEqual(this.LJFF, c1fhh.LJFF) && Intrinsics.areEqual(this.LJI, c1fhh.LJI) && Intrinsics.areEqual(this.LJII, c1fhh.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1fhh.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        ActivityInfoApi.ActivityInfo activityInfo = this.LIZJ;
        int iHashCode2 = (((((((((((iHashCode + (activityInfo == null ? 0 : activityInfo.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31;
        String str = this.LJIIIIZZ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishLynxContext(uri=");
        sb.append(this.LIZ);
        sb.append(", activity=");
        sb.append(this.LIZIZ);
        sb.append(", activityInfo=");
        sb.append(this.LIZJ);
        sb.append(", bulletViewProvider=");
        sb.append(this.LIZLLL);
        sb.append(", dynamicRecordContext=");
        sb.append(this.LJ);
        sb.append(", publishViewFront=");
        sb.append(this.LJFF);
        sb.append(", publishController=");
        sb.append(this.LJI);
        sb.append(", coverImage=");
        sb.append(this.LJII);
        sb.append(", publishVideoPath=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1FHK
    public final DynamicRecordContext LIZIZ() {
        return this.LJ;
    }

    @Override // X.C1FHK
    public final FragmentActivity getActivity() {
        return this.LIZIZ;
    }

    @Override // X.C1FHK
    public final ActivityInfoApi.ActivityInfo getActivityInfo() {
        return this.LIZJ;
    }

    @Override // X.C1FHK
    public final Uri getUri() {
        return this.LIZ;
    }

    public C1FHH(Uri uri, FragmentActivity activity, ActivityInfoApi.ActivityInfo activityInfo, C706280RgN bulletViewProvider, DynamicRecordContext dynamicRecordContext, View publishViewFront, C1FHE publishController, String coverImage, String str) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bulletViewProvider, "bulletViewProvider");
        Intrinsics.checkNotNullParameter(dynamicRecordContext, "dynamicRecordContext");
        Intrinsics.checkNotNullParameter(publishViewFront, "publishViewFront");
        Intrinsics.checkNotNullParameter(publishController, "publishController");
        Intrinsics.checkNotNullParameter(coverImage, "coverImage");
        this.LIZ = uri;
        this.LIZIZ = activity;
        this.LIZJ = activityInfo;
        this.LIZLLL = bulletViewProvider;
        this.LJ = dynamicRecordContext;
        this.LJFF = publishViewFront;
        this.LJI = publishController;
        this.LJII = coverImage;
        this.LJIIIIZZ = str;
    }
}
