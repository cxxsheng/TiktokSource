package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ttm.player.MediaPlayer;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EvZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301181EvZ {
    public final Function0<Boolean> LIZ;
    public final Function0<Boolean> LIZIZ;
    public final Function0<Boolean> LIZJ;
    public final Function0<Pair<String, String>> LIZLLL;
    public final Function0<Boolean> LJ;
    public final Function0<Boolean> LJFF;
    public final Function0<String> LJI;
    public final Function0<Boolean> LJII;
    public final Function0<Integer> LJIIIIZZ;

    public C2301181EvZ() {
        this(null, null, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2301181EvZ) {
            return CheckNpe.checkEqual(((C2301181EvZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecordConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C2301181EvZ(Function0 showStickerName, Function0 showMoreText, Function0 showLeftCancelView, Function0 isFavoriteDisable, Function0 alwaysShowRecordPanel, Function0 currentChooseEffectId, Function0 notShowCancelView, Function0 cameraButtonHeightMargin, int i) {
        AFLambdaS305S0000000_9 recommendForPhotoDataTabConfig;
        showStickerName = (i & 1) != 0 ? AFLambdaS348S0000000_50.get$arr$(538) : showStickerName;
        showMoreText = (i & 2) != 0 ? AFLambdaS348S0000000_50.get$arr$(539) : showMoreText;
        showLeftCancelView = (i & 4) != 0 ? AFLambdaS348S0000000_50.get$arr$(540) : showLeftCancelView;
        if ((i & 8) != 0) {
            recommendForPhotoDataTabConfig = AFLambdaS305S0000000_9.get$arr$(631);
        } else {
            recommendForPhotoDataTabConfig = null;
        }
        isFavoriteDisable = (i & 16) != 0 ? AFLambdaS348S0000000_50.get$arr$(541) : isFavoriteDisable;
        alwaysShowRecordPanel = (i & 32) != 0 ? AFLambdaS348S0000000_50.get$arr$(542) : alwaysShowRecordPanel;
        currentChooseEffectId = (i & 64) != 0 ? AFLambdaS348S0000000_50.get$arr$(543) : currentChooseEffectId;
        notShowCancelView = (i & 128) != 0 ? AFLambdaS348S0000000_50.get$arr$(544) : notShowCancelView;
        cameraButtonHeightMargin = (i & 256) != 0 ? AFLambdaS323S0000000_25.get$arr$(497) : cameraButtonHeightMargin;
        Intrinsics.checkNotNullParameter(showStickerName, "showStickerName");
        Intrinsics.checkNotNullParameter(showMoreText, "showMoreText");
        Intrinsics.checkNotNullParameter(showLeftCancelView, "showLeftCancelView");
        Intrinsics.checkNotNullParameter(recommendForPhotoDataTabConfig, "recommendForPhotoDataTabConfig");
        Intrinsics.checkNotNullParameter(isFavoriteDisable, "isFavoriteDisable");
        Intrinsics.checkNotNullParameter(alwaysShowRecordPanel, "alwaysShowRecordPanel");
        Intrinsics.checkNotNullParameter(currentChooseEffectId, "currentChooseEffectId");
        Intrinsics.checkNotNullParameter(notShowCancelView, "notShowCancelView");
        Intrinsics.checkNotNullParameter(cameraButtonHeightMargin, "cameraButtonHeightMargin");
        this.LIZ = showStickerName;
        this.LIZIZ = showMoreText;
        this.LIZJ = showLeftCancelView;
        this.LIZLLL = recommendForPhotoDataTabConfig;
        this.LJ = isFavoriteDisable;
        this.LJFF = alwaysShowRecordPanel;
        this.LJI = currentChooseEffectId;
        this.LJII = notShowCancelView;
        this.LJIIIIZZ = cameraButtonHeightMargin;
    }
}
