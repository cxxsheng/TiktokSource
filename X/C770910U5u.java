package X;

import com.ss.android.ugc.aweme.services.composer.track.TrackingContext;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$2;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C770910U5u {
    public final Function0<Unit> LIZ;
    public final Function4<String, String, Integer, Integer, Unit> LIZIZ;
    public final Function4<Integer, Integer, Integer, String, Unit> LIZJ;
    public final Function1<Effect, Unit> LIZLLL;
    public final Function1<Boolean, Unit> LJ;
    public final Function2<Integer, String, Unit> LJFF;
    public final Function0<Boolean> LJI;
    public final Function0<Float> LJII;
    public final Function0<String> LJIIIIZZ;
    public final Function0<String> LJIIIZ;
    public final Function1<String, Unit> LJIIJ;
    public final TrackingContext LJIIJJI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C770910U5u) {
            return CheckNpe.checkEqual(((C770910U5u) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CoverTextRootAction:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C770910U5u(Function0 requestTextTemplateList, Function4 refreshTextTemplate, Function4 changeTextStyle, Function1 changeTextTemplate, Function1 showOrHideShadow, Function2 mobSelectRecommendedTitle, Function0 isNote, Function0 getCanvasWidth, Function0 contentType, Function0 shootWay, Function1 refreshCurrentInputString, TrackExtKt$asTrackingContext$2 trackingContext) {
        Intrinsics.checkNotNullParameter(requestTextTemplateList, "requestTextTemplateList");
        Intrinsics.checkNotNullParameter(refreshTextTemplate, "refreshTextTemplate");
        Intrinsics.checkNotNullParameter(changeTextStyle, "changeTextStyle");
        Intrinsics.checkNotNullParameter(changeTextTemplate, "changeTextTemplate");
        Intrinsics.checkNotNullParameter(showOrHideShadow, "showOrHideShadow");
        Intrinsics.checkNotNullParameter(mobSelectRecommendedTitle, "mobSelectRecommendedTitle");
        Intrinsics.checkNotNullParameter(isNote, "isNote");
        Intrinsics.checkNotNullParameter(getCanvasWidth, "getCanvasWidth");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(refreshCurrentInputString, "refreshCurrentInputString");
        Intrinsics.checkNotNullParameter(trackingContext, "trackingContext");
        this.LIZ = requestTextTemplateList;
        this.LIZIZ = refreshTextTemplate;
        this.LIZJ = changeTextStyle;
        this.LIZLLL = changeTextTemplate;
        this.LJ = showOrHideShadow;
        this.LJFF = mobSelectRecommendedTitle;
        this.LJI = isNote;
        this.LJII = getCanvasWidth;
        this.LJIIIIZZ = contentType;
        this.LJIIIZ = shootWay;
        this.LJIIJ = refreshCurrentInputString;
        this.LJIIJJI = trackingContext;
    }
}
