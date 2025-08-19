package X;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sv6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C740890Sv6 {
    public final Function1<AbstractC740640Suh, Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Integer> LIZJ;
    public final Function0<Integer> LIZLLL;
    public final Function0<String> LJ;
    public final Function0<String> LJFF;
    public final Function0<Unit> LJI;
    public final Function0<Unit> LJII;
    public final Function0<Unit> LJIIIIZZ;
    public final Function0<Boolean> LJIIIZ;
    public final Function0<Pair<Float, Float>> LJIIJ;
    public final Function1<Integer, Unit> LJIIJJI;
    public final Function1<String, Boolean> LJIIL;
    public final Function0<Boolean> LJIILIIL;
    public final Function3<String, Integer, Integer, Unit> LJIILJJIL;
    public final Function3<String, Integer, Integer, Unit> LJIILL;
    public final Function1<List<String>, Unit> LJIILLIIL;
    public final Function2<List<String>, Float, Unit> LJIIZILJ;
    public final Function0<String> LJIJ;
    public final Function0<Unit> LJIJI;
    public final Function1<List<String>, Unit> LJIJJ;
    public final Function0<CreationData> LJIJJLI;
    public final Function0<Unit> LJIL;
    public final Function0<Unit> LJJ;
    public final Function0<Boolean> LJJI;
    public final Function0<Unit> LJJIFFI;
    public final Function0<Unit> LJJII;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL, this.LJIIZILJ, this.LJIJ, this.LJIJI, this.LJIJJ, this.LJIJJLI, this.LJIL, this.LJJ, this.LJJI, this.LJJIFFI, this.LJJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C740890Sv6) {
            return CheckNpe.checkEqual(((C740890Sv6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EditTextPanelTopAreaAction:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C740890Sv6(Function1<? super AbstractC740640Suh, Unit> hide, Function0<Unit> clickPanelBg, Function0<Integer> getMentionStickerCount, Function0<Integer> getHashTagStickerCount, Function0<String> getContentType, Function0<String> getCreationId, Function0<Unit> switchToKeyboardTab, Function0<Unit> onMentionClick, Function0<Unit> switchToTextTemplateTab, Function0<Boolean> canShowMentionOrHash, Function0<Pair<Float, Float>> getCanvasSize, Function1<? super Integer, Unit> setCurrentTextTemplateIndex, Function1<? super String, Boolean> readText, Function0<Boolean> isApplyTextTemplate, Function3<? super String, ? super Integer, ? super Integer, Unit> onScalePreviewInputTextChange, Function3<? super String, ? super Integer, ? super Integer, Unit> onTextTemplateInputTextChange, Function1<? super List<String>, Unit> updateTextStickerContent, Function2<? super List<String>, ? super Float, Unit> updateTextStickerScale, Function0<String> getReadText, Function0<Unit> addEmptyTextStickerIfNeed, Function1<? super List<String>, Unit> touchScalePreviewInputView, Function0<? extends CreationData> getCreationData, Function0<Unit> mobTextTemplateEditFinish, Function0<Unit> dismissReadTextPanel, Function0<Boolean> getADVShowingState, Function0<Unit> onMentionTabShow, Function0<Unit> onHashTagTabShow) {
        Intrinsics.checkNotNullParameter(hide, "hide");
        Intrinsics.checkNotNullParameter(clickPanelBg, "clickPanelBg");
        Intrinsics.checkNotNullParameter(getMentionStickerCount, "getMentionStickerCount");
        Intrinsics.checkNotNullParameter(getHashTagStickerCount, "getHashTagStickerCount");
        Intrinsics.checkNotNullParameter(getContentType, "getContentType");
        Intrinsics.checkNotNullParameter(getCreationId, "getCreationId");
        Intrinsics.checkNotNullParameter(switchToKeyboardTab, "switchToKeyboardTab");
        Intrinsics.checkNotNullParameter(onMentionClick, "onMentionClick");
        Intrinsics.checkNotNullParameter(switchToTextTemplateTab, "switchToTextTemplateTab");
        Intrinsics.checkNotNullParameter(canShowMentionOrHash, "canShowMentionOrHash");
        Intrinsics.checkNotNullParameter(getCanvasSize, "getCanvasSize");
        Intrinsics.checkNotNullParameter(setCurrentTextTemplateIndex, "setCurrentTextTemplateIndex");
        Intrinsics.checkNotNullParameter(readText, "readText");
        Intrinsics.checkNotNullParameter(isApplyTextTemplate, "isApplyTextTemplate");
        Intrinsics.checkNotNullParameter(onScalePreviewInputTextChange, "onScalePreviewInputTextChange");
        Intrinsics.checkNotNullParameter(onTextTemplateInputTextChange, "onTextTemplateInputTextChange");
        Intrinsics.checkNotNullParameter(updateTextStickerContent, "updateTextStickerContent");
        Intrinsics.checkNotNullParameter(updateTextStickerScale, "updateTextStickerScale");
        Intrinsics.checkNotNullParameter(getReadText, "getReadText");
        Intrinsics.checkNotNullParameter(addEmptyTextStickerIfNeed, "addEmptyTextStickerIfNeed");
        Intrinsics.checkNotNullParameter(touchScalePreviewInputView, "touchScalePreviewInputView");
        Intrinsics.checkNotNullParameter(getCreationData, "getCreationData");
        Intrinsics.checkNotNullParameter(mobTextTemplateEditFinish, "mobTextTemplateEditFinish");
        Intrinsics.checkNotNullParameter(dismissReadTextPanel, "dismissReadTextPanel");
        Intrinsics.checkNotNullParameter(getADVShowingState, "getADVShowingState");
        Intrinsics.checkNotNullParameter(onMentionTabShow, "onMentionTabShow");
        Intrinsics.checkNotNullParameter(onHashTagTabShow, "onHashTagTabShow");
        this.LIZ = hide;
        this.LIZIZ = clickPanelBg;
        this.LIZJ = getMentionStickerCount;
        this.LIZLLL = getHashTagStickerCount;
        this.LJ = getContentType;
        this.LJFF = getCreationId;
        this.LJI = switchToKeyboardTab;
        this.LJII = onMentionClick;
        this.LJIIIIZZ = switchToTextTemplateTab;
        this.LJIIIZ = canShowMentionOrHash;
        this.LJIIJ = getCanvasSize;
        this.LJIIJJI = setCurrentTextTemplateIndex;
        this.LJIIL = readText;
        this.LJIILIIL = isApplyTextTemplate;
        this.LJIILJJIL = onScalePreviewInputTextChange;
        this.LJIILL = onTextTemplateInputTextChange;
        this.LJIILLIIL = updateTextStickerContent;
        this.LJIIZILJ = updateTextStickerScale;
        this.LJIJ = getReadText;
        this.LJIJI = addEmptyTextStickerIfNeed;
        this.LJIJJ = touchScalePreviewInputView;
        this.LJIJJLI = getCreationData;
        this.LJIL = mobTextTemplateEditFinish;
        this.LJJ = dismissReadTextPanel;
        this.LJJI = getADVShowingState;
        this.LJJIFFI = onMentionTabShow;
        this.LJJII = onHashTagTabShow;
    }
}
