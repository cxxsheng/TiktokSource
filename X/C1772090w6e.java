package X;

import android.graphics.Bitmap;
import com.bytedance.alligator.tools.now.camera.enums.NowCameraFacing;
import com.bytedance.alligator.tools.now.camera.shoot.NowSourceType;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.aweme.closefriends.api.model.IMomentUser;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.services.camera.ExchangeLocationModel;
import com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w6e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1772090w6e {
    public final String LIZ;
    public final Integer LIZIZ;
    public final NowSourceType LIZJ;
    public final Bitmap LIZLLL;
    public final Bitmap LJ;
    public final String LJFF;
    public final int LJI;
    public final int LJII;
    public final float LJIIIIZZ;
    public final NowCameraFacing LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public boolean LJIIL;
    public final ArrayList<String> LJIILIIL;
    public final List<Effect> LJIILJJIL;
    public final FilterBean LJIILL;
    public final int LJIILLIIL;
    public final List<IMomentUser> LJIIZILJ;
    public final List<String> LJIJ;
    public final NowCameraRatio LJIJI;
    public final ExchangeLocationModel LJIJJ;
    public final String LJIJJLI;
    public final String LJIL;
    public final String LJJ;
    public final String LJJI;
    public final Integer LJJIFFI;

    public C1772090w6e() {
        this(null, null, null, null, null, null, 0, 0, 0.0f, null, false, false, null, null, null, 0, null, null, null, null, null, null, 67108863);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1772090w6e)) {
            return false;
        }
        C1772090w6e c1772090w6e = (C1772090w6e) obj;
        return Intrinsics.areEqual(this.LIZ, c1772090w6e.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1772090w6e.LIZIZ) && this.LIZJ == c1772090w6e.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1772090w6e.LIZLLL) && Intrinsics.areEqual(this.LJ, c1772090w6e.LJ) && Intrinsics.areEqual(this.LJFF, c1772090w6e.LJFF) && this.LJI == c1772090w6e.LJI && this.LJII == c1772090w6e.LJII && Float.compare(this.LJIIIIZZ, c1772090w6e.LJIIIIZZ) == 0 && this.LJIIIZ == c1772090w6e.LJIIIZ && this.LJIIJ == c1772090w6e.LJIIJ && this.LJIIJJI == c1772090w6e.LJIIJJI && this.LJIIL == c1772090w6e.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c1772090w6e.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1772090w6e.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1772090w6e.LJIILL) && this.LJIILLIIL == c1772090w6e.LJIILLIIL && Intrinsics.areEqual(this.LJIIZILJ, c1772090w6e.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1772090w6e.LJIJ) && this.LJIJI == c1772090w6e.LJIJI && Intrinsics.areEqual(this.LJIJJ, c1772090w6e.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c1772090w6e.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c1772090w6e.LJIL) && Intrinsics.areEqual(this.LJJ, c1772090w6e.LJJ) && Intrinsics.areEqual(this.LJJI, c1772090w6e.LJJI) && Intrinsics.areEqual(this.LJJIFFI, c1772090w6e.LJJIFFI);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        NowSourceType nowSourceType = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (nowSourceType == null ? 0 : nowSourceType.hashCode())) * 31;
        Bitmap bitmap = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bitmap == null ? 0 : bitmap.hashCode())) * 31;
        Bitmap bitmap2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (bitmap2 == null ? 0 : bitmap2.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode6 = (((((((((((((((((((iHashCode5 + (str == null ? 0 : str.hashCode())) * 31) + this.LJI) * 31) + this.LJII) * 31) + Float.floatToIntBits(this.LJIIIIZZ)) * 31) + this.LJIIIZ.hashCode()) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + this.LJIILIIL.hashCode()) * 31) + this.LJIILJJIL.hashCode()) * 31;
        FilterBean filterBean = this.LJIILL;
        int iHashCode7 = (((((iHashCode6 + (filterBean == null ? 0 : filterBean.hashCode())) * 31) + this.LJIILLIIL) * 31) + this.LJIIZILJ.hashCode()) * 31;
        List<String> list = this.LJIJ;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        NowCameraRatio nowCameraRatio = this.LJIJI;
        int iHashCode9 = (iHashCode8 + (nowCameraRatio == null ? 0 : nowCameraRatio.hashCode())) * 31;
        ExchangeLocationModel exchangeLocationModel = this.LJIJJ;
        int iHashCode10 = (iHashCode9 + (exchangeLocationModel == null ? 0 : exchangeLocationModel.hashCode())) * 31;
        String str2 = this.LJIJJLI;
        int iHashCode11 = (iHashCode10 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIL;
        int iHashCode12 = (iHashCode11 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJJ;
        int iHashCode13 = (iHashCode12 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJJI;
        int iHashCode14 = (iHashCode13 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num2 = this.LJJIFFI;
        return iHashCode14 + (num2 != null ? num2.hashCode() : 0);
    }

    public final boolean LIZIZ() {
        return !this.LJIILJJIL.isEmpty();
    }

    public final String toString() {
        String name;
        StringBuilder sb = new StringBuilder("NowCameraShootResult(videoType=");
        sb.append(this.LIZIZ);
        sb.append(", sourceType=");
        sb.append(this.LIZJ);
        sb.append(", photoBitmap=");
        sb.append(this.LIZLLL);
        sb.append("originPhotoBitmap=");
        sb.append(this.LJ);
        sb.append(", albumPhotoPath=");
        sb.append(this.LJ);
        sb.append(", canvasWidth=");
        sb.append(this.LJI);
        sb.append(", canvasHeight=");
        sb.append(this.LJII);
        sb.append(", zoom=");
        sb.append(this.LJIIIIZZ);
        sb.append(", facing=");
        sb.append(this.LJIIIZ);
        sb.append(", enableFlash=");
        sb.append(this.LJIIJJI);
        sb.append(", enableBeauty=");
        sb.append(LIZIZ());
        sb.append(" selectedFilter=");
        FilterBean filterBean = this.LJIILL;
        if (filterBean != null) {
            name = filterBean.getName();
        } else {
            name = null;
        }
        sb.append(name);
        return sb.toString();
    }

    public static C1772090w6e LIZ(C1772090w6e c1772090w6e, Bitmap bitmap, Bitmap bitmap2, int i, int i2, int i3, NowCameraRatio nowCameraRatio, String str, int i4) {
        String creationId;
        Integer num;
        NowSourceType nowSourceType;
        String str2;
        float f;
        NowCameraFacing cameraFacing;
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList<String> textStickersContent;
        List<Effect> beautyEffects;
        FilterBean filterBean;
        List<IMomentUser> partSeeUserList;
        List<String> list;
        ExchangeLocationModel exchangeLocationModel;
        String str3;
        String str4;
        String str5;
        Integer num2;
        String str6 = str;
        NowCameraRatio nowCameraRatio2 = nowCameraRatio;
        int i5 = i2;
        int i6 = i3;
        int i7 = i;
        Bitmap bitmap3 = bitmap2;
        Bitmap bitmap4 = bitmap;
        if ((i4 & 1) != 0) {
            creationId = c1772090w6e.LIZ;
        } else {
            creationId = null;
        }
        if ((i4 & 2) != 0) {
            num = c1772090w6e.LIZIZ;
        } else {
            num = null;
        }
        if ((i4 & 4) != 0) {
            nowSourceType = c1772090w6e.LIZJ;
        } else {
            nowSourceType = null;
        }
        if ((i4 & 8) != 0) {
            bitmap4 = c1772090w6e.LIZLLL;
        }
        if ((i4 & 16) != 0) {
            bitmap3 = c1772090w6e.LJ;
        }
        if ((i4 & 32) != 0) {
            str2 = c1772090w6e.LJFF;
        } else {
            str2 = null;
        }
        if ((i4 & 64) != 0) {
            i7 = c1772090w6e.LJI;
        }
        if ((i4 & 128) != 0) {
            i5 = c1772090w6e.LJII;
        }
        if ((i4 & 256) != 0) {
            f = c1772090w6e.LJIIIIZZ;
        } else {
            f = 0.0f;
        }
        if ((i4 & 512) != 0) {
            cameraFacing = c1772090w6e.LJIIIZ;
        } else {
            cameraFacing = null;
        }
        if ((i4 & 1024) != 0) {
            z = c1772090w6e.LJIIJ;
        } else {
            z = false;
        }
        if ((i4 & 2048) != 0) {
            z2 = c1772090w6e.LJIIJJI;
        } else {
            z2 = false;
        }
        if ((i4 & 4096) != 0) {
            z3 = c1772090w6e.LJIIL;
        } else {
            z3 = false;
        }
        if ((i4 & 8192) != 0) {
            textStickersContent = c1772090w6e.LJIILIIL;
        } else {
            textStickersContent = null;
        }
        if ((i4 & 16384) != 0) {
            beautyEffects = c1772090w6e.LJIILJJIL;
        } else {
            beautyEffects = null;
        }
        if ((32768 & i4) != 0) {
            filterBean = c1772090w6e.LJIILL;
        } else {
            filterBean = null;
        }
        if ((65536 & i4) != 0) {
            i6 = c1772090w6e.LJIILLIIL;
        }
        if ((131072 & i4) != 0) {
            partSeeUserList = c1772090w6e.LJIIZILJ;
        } else {
            partSeeUserList = null;
        }
        if ((262144 & i4) != 0) {
            list = c1772090w6e.LJIJ;
        } else {
            list = null;
        }
        if ((524288 & i4) != 0) {
            nowCameraRatio2 = c1772090w6e.LJIJI;
        }
        if ((1048576 & i4) != 0) {
            exchangeLocationModel = c1772090w6e.LJIJJ;
        } else {
            exchangeLocationModel = null;
        }
        if ((2097152 & i4) != 0) {
            str6 = c1772090w6e.LJIJJLI;
        }
        if ((4194304 & i4) != 0) {
            str3 = c1772090w6e.LJIL;
        } else {
            str3 = null;
        }
        if ((8388608 & i4) != 0) {
            str4 = c1772090w6e.LJJ;
        } else {
            str4 = null;
        }
        if ((16777216 & i4) != 0) {
            str5 = c1772090w6e.LJJI;
        } else {
            str5 = null;
        }
        if ((i4 & a.PARSE_IS_REMOVABLE_PREINSTALLED_APK) != 0) {
            num2 = c1772090w6e.LJJIFFI;
        } else {
            num2 = null;
        }
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(cameraFacing, "cameraFacing");
        Intrinsics.checkNotNullParameter(textStickersContent, "textStickersContent");
        Intrinsics.checkNotNullParameter(beautyEffects, "beautyEffects");
        Intrinsics.checkNotNullParameter(partSeeUserList, "partSeeUserList");
        return new C1772090w6e(creationId, num, nowSourceType, bitmap4, bitmap3, str2, i7, i5, f, cameraFacing, z, z2, z3, textStickersContent, beautyEffects, filterBean, i6, partSeeUserList, list, nowCameraRatio2, exchangeLocationModel, str6, str3, str4, str5, num2);
    }

    public C1772090w6e(String str, Integer num, NowSourceType nowSourceType, Bitmap bitmap, Bitmap bitmap2, String str2, int i, int i2, float f, NowCameraFacing nowCameraFacing, boolean z, boolean z2, ArrayList arrayList, List list, FilterBean filterBean, int i3, NowCameraRatio nowCameraRatio, String str3, String str4, String str5, String str6, Integer num2, int i4) {
        ArrayList arrayList2;
        String str7 = str6;
        String str8 = str5;
        Integer num3 = num2;
        String str9 = str4;
        NowCameraRatio nowCameraRatio2 = nowCameraRatio;
        String str10 = str3;
        int i5 = i3;
        FilterBean filterBean2 = filterBean;
        List listEmptyList = list;
        boolean z3 = z;
        NowCameraFacing nowCameraFacing2 = nowCameraFacing;
        float f2 = f;
        Integer num4 = num;
        int i6 = i;
        String str11 = str2;
        NowSourceType nowSourceType2 = nowSourceType;
        Bitmap bitmap3 = bitmap;
        Bitmap bitmap4 = bitmap2;
        ArrayList arrayList3 = arrayList;
        int i7 = i2;
        String string = (i4 & 1) != 0 ? UUID.randomUUID().toString() : str;
        num4 = (i4 & 2) != 0 ? -1 : num4;
        nowSourceType2 = (i4 & 4) != 0 ? null : nowSourceType2;
        bitmap3 = (i4 & 8) != 0 ? null : bitmap3;
        bitmap4 = (i4 & 16) != 0 ? null : bitmap4;
        str11 = (i4 & 32) != 0 ? null : str11;
        i6 = (i4 & 64) != 0 ? -1 : i6;
        i7 = (i4 & 128) != 0 ? -1 : i7;
        f2 = (i4 & 256) != 0 ? 1.0f : f2;
        nowCameraFacing2 = (i4 & 512) != 0 ? NowCameraFacing.Rear : nowCameraFacing2;
        z3 = (i4 & 1024) != 0 ? false : z3;
        boolean z4 = (i4 & 2048) == 0 ? z2 : false;
        arrayList3 = (i4 & 8192) != 0 ? new ArrayList() : arrayList3;
        listEmptyList = (i4 & 16384) != 0 ? CollectionsKt__CollectionsKt.emptyList() : listEmptyList;
        filterBean2 = (32768 & i4) != 0 ? null : filterBean2;
        i5 = (65536 & i4) != 0 ? C1772470w7G.LJ : i5;
        if ((131072 & i4) != 0) {
            arrayList2 = new ArrayList();
        } else {
            arrayList2 = null;
        }
        this(string, num4, nowSourceType2, bitmap3, bitmap4, str11, i6, i7, f2, nowCameraFacing2, z3, z4, false, arrayList3, listEmptyList, filterBean2, i5, arrayList2, null, (524288 & i4) != 0 ? null : nowCameraRatio2, null, (2097152 & i4) != 0 ? null : str10, (4194304 & i4) != 0 ? null : str9, (8388608 & i4) != 0 ? null : str8, (16777216 & i4) != 0 ? null : str7, (i4 & a.PARSE_IS_REMOVABLE_PREINSTALLED_APK) != 0 ? -1 : num3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1772090w6e(String creationId, Integer num, NowSourceType nowSourceType, Bitmap bitmap, Bitmap bitmap2, String str, int i, int i2, float f, NowCameraFacing cameraFacing, boolean z, boolean z2, boolean z3, ArrayList<String> textStickersContent, List<? extends Effect> beautyEffects, FilterBean filterBean, int i3, List<IMomentUser> partSeeUserList, List<String> list, NowCameraRatio nowCameraRatio, ExchangeLocationModel exchangeLocationModel, String str2, String str3, String str4, String str5, Integer num2) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(cameraFacing, "cameraFacing");
        Intrinsics.checkNotNullParameter(textStickersContent, "textStickersContent");
        Intrinsics.checkNotNullParameter(beautyEffects, "beautyEffects");
        Intrinsics.checkNotNullParameter(partSeeUserList, "partSeeUserList");
        this.LIZ = creationId;
        this.LIZIZ = num;
        this.LIZJ = nowSourceType;
        this.LIZLLL = bitmap;
        this.LJ = bitmap2;
        this.LJFF = str;
        this.LJI = i;
        this.LJII = i2;
        this.LJIIIIZZ = f;
        this.LJIIIZ = cameraFacing;
        this.LJIIJ = z;
        this.LJIIJJI = z2;
        this.LJIIL = z3;
        this.LJIILIIL = textStickersContent;
        this.LJIILJJIL = beautyEffects;
        this.LJIILL = filterBean;
        this.LJIILLIIL = i3;
        this.LJIIZILJ = partSeeUserList;
        this.LJIJ = list;
        this.LJIJI = nowCameraRatio;
        this.LJIJJ = exchangeLocationModel;
        this.LJIJJLI = str2;
        this.LJIL = str3;
        this.LJJ = str4;
        this.LJJI = str5;
        this.LJJIFFI = num2;
    }
}
