package X;

import com.ss.android.ugc.aweme.aicreation.homepage.FetchTaskStatus;
import com.ss.android.ugc.aweme.aigc.model.AigcRefImageResource;
import com.ss.android.ugc.aweme.aigc.model.monitor.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.port.in.common.model.AigcInspirationStruct;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.CreateObjectStatus;
import com.ss.android.ugc.aweme.servicimpl.aicreation.fusion.EditorHelperStatus;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GQf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419500GQf {
    public final InterfaceC419650GQu LIZ;
    public final C419590GQo LIZIZ;
    public final AigcRefImageResource LIZJ;
    public final AigcMediaEnum LIZLLL;
    public final CreateObjectStatus LJ;
    public final EditorHelperStatus LJFF;
    public final List<AiPortraitModelStruct> LJI;
    public final Pair<FetchTaskStatus, List<InterfaceC568000M9j>> LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final Pair<FetchTaskStatus, List<AigcInspirationStruct>> LJIIJ;
    public final Unit LJIIJJI;
    public final List<C419680GQx> LJIIL;
    public final boolean LJIILIIL;

    public C419500GQf() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C419500GQf)) {
            return false;
        }
        C419500GQf c419500GQf = (C419500GQf) obj;
        return Intrinsics.areEqual(this.LIZ, c419500GQf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c419500GQf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c419500GQf.LIZJ) && this.LIZLLL == c419500GQf.LIZLLL && this.LJ == c419500GQf.LJ && this.LJFF == c419500GQf.LJFF && Intrinsics.areEqual(this.LJI, c419500GQf.LJI) && Intrinsics.areEqual(this.LJII, c419500GQf.LJII) && this.LJIIIIZZ == c419500GQf.LJIIIIZZ && this.LJIIIZ == c419500GQf.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c419500GQf.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c419500GQf.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c419500GQf.LJIIL) && this.LJIILIIL == c419500GQf.LJIILIIL;
    }

    public final int hashCode() {
        InterfaceC419650GQu interfaceC419650GQu = this.LIZ;
        int iHashCode = (((interfaceC419650GQu == null ? 0 : interfaceC419650GQu.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        AigcRefImageResource aigcRefImageResource = this.LIZJ;
        int iHashCode2 = (((((((((((((((((iHashCode + (aigcRefImageResource == null ? 0 : aigcRefImageResource.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + this.LJIIJ.hashCode()) * 31;
        Unit unit = this.LJIIJJI;
        return ((((iHashCode2 + (unit != null ? unit.hashCode() : 0)) * 31) + this.LJIIL.hashCode()) * 31) + (this.LJIILIIL ? 1231 : 1237);
    }

    public final String toString() {
        return "AIGCUgcFusionToolsStates(createObject=" + this.LIZ + ", prompt=" + this.LIZIZ + ", selectedRefImage=" + this.LIZJ + ", resourceType=" + this.LIZLLL + ", createObjectStatus=" + this.LJ + ", editorHelperStatus=" + this.LJFF + ", modelList=" + this.LJI + ", albumData=" + this.LJII + ", showQuickSelector=" + this.LJIIIIZZ + ", isLoadingInspirationRecommendData=" + this.LJIIIZ + ", inspirationRecommendData=" + this.LJIIJ + ", eventToShowKeyboard=" + this.LJIIJJI + ", recommendPrompts=" + this.LJIIL + ", resourceTypeBubbleShow=" + this.LJIILIIL + ')';
    }

    public /* synthetic */ C419500GQf(int i) {
        this(null, new C419590GQo(0), null, AigcMediaEnum.Image, CreateObjectStatus.NORMAL, EditorHelperStatus.GENERATE, CollectionsKt__CollectionsKt.emptyList(), TuplesKt.to(FetchTaskStatus.NO_MORE, CollectionsKt__CollectionsKt.emptyList()), false, false, TuplesKt.to(FetchTaskStatus.SUCCESS, CollectionsKt__CollectionsKt.emptyList()), null, CollectionsKt__CollectionsKt.emptyList(), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C419500GQf(InterfaceC419650GQu interfaceC419650GQu, C419590GQo prompt, AigcRefImageResource aigcRefImageResource, AigcMediaEnum resourceType, CreateObjectStatus createObjectStatus, EditorHelperStatus editorHelperStatus, List<AiPortraitModelStruct> modelList, Pair<? extends FetchTaskStatus, ? extends List<? extends InterfaceC568000M9j>> albumData, boolean z, boolean z2, Pair<? extends FetchTaskStatus, ? extends List<AigcInspirationStruct>> inspirationRecommendData, Unit unit, List<C419680GQx> recommendPrompts, boolean z3) {
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        Intrinsics.checkNotNullParameter(createObjectStatus, "createObjectStatus");
        Intrinsics.checkNotNullParameter(editorHelperStatus, "editorHelperStatus");
        Intrinsics.checkNotNullParameter(modelList, "modelList");
        Intrinsics.checkNotNullParameter(albumData, "albumData");
        Intrinsics.checkNotNullParameter(inspirationRecommendData, "inspirationRecommendData");
        Intrinsics.checkNotNullParameter(recommendPrompts, "recommendPrompts");
        this.LIZ = interfaceC419650GQu;
        this.LIZIZ = prompt;
        this.LIZJ = aigcRefImageResource;
        this.LIZLLL = resourceType;
        this.LJ = createObjectStatus;
        this.LJFF = editorHelperStatus;
        this.LJI = modelList;
        this.LJII = albumData;
        this.LJIIIIZZ = z;
        this.LJIIIZ = z2;
        this.LJIIJ = inspirationRecommendData;
        this.LJIIJJI = unit;
        this.LJIIL = recommendPrompts;
        this.LJIILIIL = z3;
    }

    public static C419500GQf LIZ(C419500GQf c419500GQf, InterfaceC419650GQu interfaceC419650GQu, C419590GQo c419590GQo, AigcRefImageResource aigcRefImageResource, AigcMediaEnum aigcMediaEnum, CreateObjectStatus createObjectStatus, EditorHelperStatus editorHelperStatus, List list, Pair pair, boolean z, boolean z2, Pair pair2, Unit unit, List list2, boolean z3, int i) {
        boolean z4 = z3;
        List recommendPrompts = list2;
        Unit unit2 = unit;
        Pair inspirationRecommendData = pair2;
        boolean z5 = z2;
        boolean z6 = z;
        Pair albumData = pair;
        List modelList = list;
        EditorHelperStatus editorHelperStatus2 = editorHelperStatus;
        CreateObjectStatus createObjectStatus2 = createObjectStatus;
        AigcMediaEnum resourceType = aigcMediaEnum;
        AigcRefImageResource aigcRefImageResource2 = aigcRefImageResource;
        C419590GQo prompt = c419590GQo;
        InterfaceC419650GQu interfaceC419650GQu2 = interfaceC419650GQu;
        if ((i & 1) != 0) {
            interfaceC419650GQu2 = c419500GQf.LIZ;
        }
        if ((i & 2) != 0) {
            prompt = c419500GQf.LIZIZ;
        }
        if ((i & 4) != 0) {
            aigcRefImageResource2 = c419500GQf.LIZJ;
        }
        if ((i & 8) != 0) {
            resourceType = c419500GQf.LIZLLL;
        }
        if ((i & 16) != 0) {
            createObjectStatus2 = c419500GQf.LJ;
        }
        if ((i & 32) != 0) {
            editorHelperStatus2 = c419500GQf.LJFF;
        }
        if ((i & 64) != 0) {
            modelList = c419500GQf.LJI;
        }
        if ((i & 128) != 0) {
            albumData = c419500GQf.LJII;
        }
        if ((i & 256) != 0) {
            z6 = c419500GQf.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            z5 = c419500GQf.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            inspirationRecommendData = c419500GQf.LJIIJ;
        }
        if ((i & 2048) != 0) {
            unit2 = c419500GQf.LJIIJJI;
        }
        if ((i & 4096) != 0) {
            recommendPrompts = c419500GQf.LJIIL;
        }
        if ((i & 8192) != 0) {
            z4 = c419500GQf.LJIILIIL;
        }
        c419500GQf.getClass();
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        Intrinsics.checkNotNullParameter(createObjectStatus2, "createObjectStatus");
        Intrinsics.checkNotNullParameter(editorHelperStatus2, "editorHelperStatus");
        Intrinsics.checkNotNullParameter(modelList, "modelList");
        Intrinsics.checkNotNullParameter(albumData, "albumData");
        Intrinsics.checkNotNullParameter(inspirationRecommendData, "inspirationRecommendData");
        Intrinsics.checkNotNullParameter(recommendPrompts, "recommendPrompts");
        return new C419500GQf(interfaceC419650GQu2, prompt, aigcRefImageResource2, resourceType, createObjectStatus2, editorHelperStatus2, modelList, albumData, z6, z5, inspirationRecommendData, unit2, recommendPrompts, z4);
    }
}
