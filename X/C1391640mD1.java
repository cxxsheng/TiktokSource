package X;

import com.ss.android.ugc.aweme.data.ItemBeautyDownloadState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0mD1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1391640mD1 {
    public final Effect LIZ;
    public final C1391650mD2 LIZIZ;
    public final List<C1391640mD1> LIZJ;
    public final C1391670mD4 LIZLLL;
    public final C1391540mCr LJ;

    public final Object[] LJII() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1391640mD1) {
            return CheckNpe.checkEqual(((C1391640mD1) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CXItemBeauty:%s,%s,%s,%s,%s", LJII());
    }

    public final String LJI() {
        return this.LIZ.getEffect_id();
    }

    public final String LJIIIIZZ() {
        return this.LIZ.getResource_id();
    }

    public final boolean LJIIZILJ() {
        return this.LIZIZ.LIZLLL();
    }

    public final boolean LIZ() {
        C1391540mCr c1391540mCr = this.LJ;
        if (c1391540mCr.LIZIZ && c1391540mCr.LIZLLL) {
            return true;
        }
        return false;
    }

    public final boolean LJIIJJI() {
        return !this.LIZJ.isEmpty();
    }

    public final boolean LJIILL() {
        return Intrinsics.areEqual(LJI(), C1390800mBf.LIZIZ.LJI());
    }

    public final boolean LJIIIZ() {
        boolean z;
        String parentId = this.LIZ.getParentId();
        if (parentId != null && !StringsKt__StringsKt.isBlank(parentId)) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final boolean LJIILIIL() {
        if (LJIIZILJ() && Intrinsics.areEqual(LJI(), "fake_style_id")) {
            return true;
        }
        return false;
    }

    public final boolean LJIILJJIL() {
        List<C1392110mDm> listLIZ = this.LIZLLL.LIZ();
        if ((listLIZ != null && !listLIZ.isEmpty()) || !LJIIIZ() || !this.LIZIZ.LIZJ()) {
            return false;
        }
        return true;
    }

    public final boolean LJIILLIIL() {
        if (LJIIZILJ() && Intrinsics.areEqual(LJI(), "none_style_id")) {
            return true;
        }
        return false;
    }

    public final boolean LJIIJ() {
        List<C1392110mDm> listLIZ = this.LIZLLL.LIZ();
        if (((listLIZ == null || listLIZ.isEmpty()) && !this.LIZIZ.LIZJ()) || this.LIZ.getUnzipPath().length() <= 0 || !LIZ()) {
            return false;
        }
        return true;
    }

    public final boolean LJIIL() {
        if (LJIIZILJ()) {
            if (Intrinsics.areEqual(LJI(), "external_style_id_v1") || Intrinsics.areEqual(LJI(), "external_style_id_v2")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LIZIZ() {
        Integer numValueOf;
        C1392110mDm c1392110mDm;
        Iterator<T> it = this.LIZJ.iterator();
        while (it.hasNext()) {
            ((C1391640mD1) it.next()).LIZIZ();
        }
        C1391540mCr c1391540mCr = this.LJ;
        int iIntValue = 0;
        c1391540mCr.LIZ = false;
        c1391540mCr.LJ = false;
        c1391540mCr.LIZIZ = true;
        List<C1392110mDm> listLIZ = this.LIZLLL.LIZ();
        if (listLIZ != null && (c1392110mDm = (C1392110mDm) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null) {
            numValueOf = Integer.valueOf((int) C1392210mDw.LIZ(c1392110mDm, c1392110mDm.LJI()));
        } else {
            numValueOf = null;
        }
        C698400RKx c698400RKx = this.LJ.LJII;
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        }
        c698400RKx.LIZIZ = iIntValue;
    }

    public final C1391640mD1 LJ(C698360RKt beautyData) {
        Intrinsics.checkNotNullParameter(beautyData, "beautyData");
        for (C1391680mD5 c1391680mD5 : beautyData.LIZ) {
            C1391640mD1 c1391640mD1LJFF = LJFF(this, c1391680mD5.LIZJ);
            if (c1391640mD1LJFF != null) {
                return c1391640mD1LJFF;
            }
            Iterator<T> it = c1391680mD5.LIZLLL.iterator();
            while (it.hasNext()) {
                C1391640mD1 c1391640mD1LJFF2 = LJFF(this, ((C1391680mD5) it.next()).LIZJ);
                if (c1391640mD1LJFF2 != null) {
                    return c1391640mD1LJFF2;
                }
            }
        }
        return null;
    }

    public final boolean LJIJ(int i) {
        ItemBeautyDownloadState itemBeautyDownloadState;
        if (i != 4) {
            if (i != 8) {
                itemBeautyDownloadState = ItemBeautyDownloadState.NOT_DOWNLOADED;
            } else {
                itemBeautyDownloadState = ItemBeautyDownloadState.DOWNLOADING;
            }
        } else {
            itemBeautyDownloadState = ItemBeautyDownloadState.DOWNLOADED;
        }
        C1391540mCr c1391540mCr = this.LJ;
        if (c1391540mCr.LJIIIIZZ != itemBeautyDownloadState) {
            c1391540mCr.getClass();
            Intrinsics.checkNotNullParameter(itemBeautyDownloadState, "<set-?>");
            c1391540mCr.LJIIIIZZ = itemBeautyDownloadState;
            return true;
        }
        return false;
    }

    public final C1391680mD5 LIZJ(C698360RKt beautyData) {
        String strLJI;
        Intrinsics.checkNotNullParameter(beautyData, "beautyData");
        if (LJIIIZ()) {
            strLJI = this.LIZ.getParentId();
            Intrinsics.checkNotNull(strLJI);
        } else {
            strLJI = LJI();
        }
        for (C1391680mD5 c1391680mD5 : beautyData.LIZ) {
            C1391680mD5 c1391680mD5LIZLLL = LIZLLL(c1391680mD5, strLJI);
            if (c1391680mD5LIZLLL != null) {
                return c1391680mD5LIZLLL;
            }
            Iterator<T> it = c1391680mD5.LIZLLL.iterator();
            while (it.hasNext()) {
                C1391680mD5 c1391680mD5LIZLLL2 = LIZLLL((C1391680mD5) it.next(), strLJI);
                if (c1391680mD5LIZLLL2 != null) {
                    return c1391680mD5LIZLLL2;
                }
            }
        }
        return null;
    }

    public static final C1391680mD5 LIZLLL(C1391680mD5 c1391680mD5, String str) {
        Iterator<T> it = c1391680mD5.LIZJ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(((C1391640mD1) next).LJI(), str)) {
                if (next != null) {
                    return c1391680mD5;
                }
            }
        }
        return null;
    }

    public static final C1391640mD1 LJFF(C1391640mD1 c1391640mD1, List<C1391640mD1> list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((C1391640mD1) obj).LJIIJJI()) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C1391640mD1 c1391640mD12 = (C1391640mD1) it.next();
            Iterator<T> it2 = c1391640mD12.LIZJ.iterator();
            while (true) {
                if (it2.hasNext()) {
                    Object next = it2.next();
                    if (Intrinsics.areEqual(next, c1391640mD1)) {
                        if (next != null) {
                            return c1391640mD12;
                        }
                    }
                }
            }
        }
        return null;
    }

    public C1391640mD1(Effect effect, C1391650mD2 itemBeautyExtra, List<C1391640mD1> itemChildren, C1391670mD4 composerInfo, C1391540mCr uiState) {
        C1392110mDm c1392110mDm;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(itemBeautyExtra, "itemBeautyExtra");
        Intrinsics.checkNotNullParameter(itemChildren, "itemChildren");
        Intrinsics.checkNotNullParameter(composerInfo, "composerInfo");
        Intrinsics.checkNotNullParameter(uiState, "uiState");
        this.LIZ = effect;
        this.LIZIZ = itemBeautyExtra;
        this.LIZJ = itemChildren;
        this.LIZLLL = composerInfo;
        this.LJ = uiState;
        List<C1392110mDm> listLIZ = composerInfo.LIZ();
        if (listLIZ != null && (c1392110mDm = (C1392110mDm) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZ)) != null) {
            uiState.LJII.LIZ = (int) C1392210mDw.LIZ(c1392110mDm, c1392110mDm.LJI());
        }
    }

    public /* synthetic */ C1391640mD1(Effect effect, C1391650mD2 c1391650mD2, List list, C1391670mD4 c1391670mD4, C1391540mCr c1391540mCr, int i) {
        this(effect, c1391650mD2, (i & 4) != 0 ? new ArrayList() : list, (i & 8) != 0 ? new C1391670mD4(null, null) : c1391670mD4, (i & 16) != 0 ? new C1391540mCr(false, false, false, false, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME) : c1391540mCr);
    }
}
