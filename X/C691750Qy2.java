package X;

import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.model.RecordPresetResource;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qy2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C691750Qy2 {
    public final Creation LIZ;
    public final CameraShootMode LIZIZ;
    public final String LIZJ;
    public final RecordPresetResource LIZLLL;
    public final InteractStickerStruct LJ;
    public final FlashMobExtraData LJFF;
    public final ChallengeCenter LJI;
    public final AVChallenge LJII;
    public final ArrayList<String> LJIIIIZZ;
    public final String LJIIIZ;
    public final List<TextExtraStruct> LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C691750Qy2)) {
            return false;
        }
        C691750Qy2 c691750Qy2 = (C691750Qy2) obj;
        return Intrinsics.areEqual(this.LIZ, c691750Qy2.LIZ) && this.LIZIZ == c691750Qy2.LIZIZ && Intrinsics.areEqual(this.LIZJ, c691750Qy2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c691750Qy2.LIZLLL) && Intrinsics.areEqual(this.LJ, c691750Qy2.LJ) && Intrinsics.areEqual(this.LJFF, c691750Qy2.LJFF) && Intrinsics.areEqual(this.LJI, c691750Qy2.LJI) && Intrinsics.areEqual(this.LJII, c691750Qy2.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c691750Qy2.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c691750Qy2.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c691750Qy2.LJIIJ);
    }

    public final int hashCode() {
        Creation creation = this.LIZ;
        int iHashCode = (creation == null ? 0 : creation.hashCode()) * 31;
        CameraShootMode cameraShootMode = this.LIZIZ;
        int iHashCode2 = (iHashCode + (cameraShootMode == null ? 0 : cameraShootMode.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        RecordPresetResource recordPresetResource = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (recordPresetResource == null ? 0 : recordPresetResource.hashCode())) * 31;
        InteractStickerStruct interactStickerStruct = this.LJ;
        int iHashCode5 = (iHashCode4 + (interactStickerStruct == null ? 0 : interactStickerStruct.hashCode())) * 31;
        FlashMobExtraData flashMobExtraData = this.LJFF;
        int iHashCode6 = (iHashCode5 + (flashMobExtraData == null ? 0 : flashMobExtraData.hashCode())) * 31;
        ChallengeCenter challengeCenter = this.LJI;
        int iHashCode7 = (iHashCode6 + (challengeCenter == null ? 0 : challengeCenter.hashCode())) * 31;
        AVChallenge aVChallenge = this.LJII;
        int iHashCode8 = (iHashCode7 + (aVChallenge == null ? 0 : aVChallenge.hashCode())) * 31;
        ArrayList<String> arrayList = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str2 = this.LJIIIZ;
        return ((iHashCode9 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJIIJ.hashCode();
    }

    public final String toString() {
        return "ShortVideoContextInfo(creation=" + this.LIZ + ", defaultShootMode=" + this.LIZIZ + ", presetEffectId=" + this.LIZJ + ", recordPresetResource=" + this.LIZLLL + ", flashMobStruct=" + this.LJ + ", flashMobExtra=" + this.LJFF + ", challengeCenter=" + this.LJI + ", recordChallenge=" + this.LJII + ", shareChallenge=" + this.LJIIIIZZ + ", publishModelText=" + this.LJIIIZ + ", publishModelTextExtra=" + this.LJIIJ + ')';
    }

    public C691750Qy2(Creation creation, CameraShootMode cameraShootMode, String str, RecordPresetResource recordPresetResource, InteractStickerStruct interactStickerStruct, FlashMobExtraData flashMobExtraData, ChallengeCenter challengeCenter, AVChallenge aVChallenge, ArrayList<String> arrayList, String str2, List<TextExtraStruct> publishModelTextExtra) {
        Intrinsics.checkNotNullParameter(publishModelTextExtra, "publishModelTextExtra");
        this.LIZ = creation;
        this.LIZIZ = cameraShootMode;
        this.LIZJ = str;
        this.LIZLLL = recordPresetResource;
        this.LJ = interactStickerStruct;
        this.LJFF = flashMobExtraData;
        this.LJI = challengeCenter;
        this.LJII = aVChallenge;
        this.LJIIIIZZ = arrayList;
        this.LJIIIZ = str2;
        this.LJIIJ = publishModelTextExtra;
    }
}
