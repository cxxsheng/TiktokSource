package X;

import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SkC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734130SkC {
    public static final boolean LIZ(TextStickerV2 textStickerV2) {
        Intrinsics.checkNotNullParameter(textStickerV2, "<this>");
        if (textStickerV2.LLIILII().LIZIZ.getTextExtraList() == null || !(!r0.isEmpty())) {
            return false;
        }
        return true;
    }

    public static final TextStickerModel LIZLLL(TextStickerData textStickerData) {
        Intrinsics.checkNotNullParameter(textStickerData, "<this>");
        TextStickerModel textStickerModel = new TextStickerModel(null, textStickerData.getX(), textStickerData.getY(), textStickerData.isLeftAxis(), textStickerData.getMaxTBPadding(), textStickerData.getCanUseUnderLine(), textStickerData.getRotation(), textStickerData.getScale(), textStickerData.getStartTime(), textStickerData.getEndTime(), textStickerData.getUiStartTime(), textStickerData.getUiEndTime(), textStickerData.getBgMode(), textStickerData.getColor(), false, textStickerData.getAlign(), C744300T1l.LJIILLIIL(textStickerData.getTextWrapList()), textStickerData.getFontSize(), textStickerData.getFontType(), 4.0f, textStickerData.getHasReadTextAudio(), textStickerData.getAudioTrackIndex(), textStickerData.getNleUuid(), textStickerData.getAudioTrackDuration(), textStickerData.getAudioTrackFilePath(), null, null, textStickerData.getAudioText(), textStickerData.getAudioPathList(), textStickerData.getSpeakerID(), false, textStickerData.getMaxWidth(), textStickerData.isDisallowEdit(), textStickerData.getDeletable(), textStickerData.isDisallowAllInteraction(), textStickerData.getAlpha(), textStickerData.getVoiceEffectId(), textStickerData.isAIGeneratedText(), textStickerData.getAiGeneratedTextCnt(), true, true, true, textStickerData.getTtsChallenges(), textStickerData.getSelectTabName(), 0L, 0, false, textStickerData.getNormalizedCenterX(), textStickerData.getNormalizedCenterY(), textStickerData.getStickerNleUuid(), textStickerData.isPlaceholder(), textStickerData.getClickAction());
        textStickerModel.setUseDefaultFontBackup(textStickerData.getUseDefaultFontBackup());
        LIZIZ(textStickerModel);
        textStickerModel.setTextExtraList(textStickerData.getTextExtraList());
        textStickerModel.setAutoAdd(textStickerData.isAutoAdd());
        textStickerModel.setUseVERender(textStickerData.getUseVERender());
        textStickerModel.setTextLabelDrawableResId(textStickerData.getTextLabelDrawableResId());
        textStickerModel.setTextLabelHeightInPx(textStickerData.getTextLabelHeightInPx());
        return textStickerModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.tools.sticker.text.TextStickerModel r4) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.0T36 r1 = X.C0T36.LJIIIIZZ()
            java.lang.String r0 = r4.getFontType()
            r1.getClass()
            kotlin.Pair r2 = X.C0T36.LJFF(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[fillTypefaceInfo] scene:"
            r1.append(r0)
            r3 = 0
            r1.append(r3)
            java.lang.String r0 = " fontType:"
            r1.append(r0)
            java.lang.String r0 = r4.getFontType()
            r1.append(r0)
            java.lang.String r0 = " fontInfo:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C737430SpW.LIZJ(r0)
            if (r2 != 0) goto L7c
            boolean r0 = r4.getUseDefaultFontBackup()
            if (r0 != 0) goto Lde
            X.0T36 r1 = X.C0T36.LJIIIIZZ()
            X.0T36 r0 = X.C0T36.LJIIIIZZ()
            java.lang.String r0 = r0.LIZLLL(r3)
            r1.getClass()
            kotlin.Pair r2 = X.C0T36.LJFF(r0)
            if (r2 == 0) goto Lde
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[fillTypefaceInfo] useDefaultFontInfo fontInfo:"
            r1.append(r0)
            java.lang.Object r0 = r2.getSecond()
            X.0lgL r0 = (X.C1371380lgL) r0
            if (r0 == 0) goto L70
            java.lang.String r0 = r0.toString()
            if (r0 != 0) goto L72
        L70:
            java.lang.String r0 = ""
        L72:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C737430SpW.LIZJ(r0)
        L7c:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            java.lang.Object r0 = r2.getSecond()
            X.0lgL r0 = (X.C1371380lgL) r0
            if (r0 == 0) goto Ldc
            boolean r0 = r0.LIZIZ()
        L8b:
            r4.setApplyShadow(r0)
            java.lang.Object r1 = r2.getFirst()
            java.lang.String r0 = "<get-first>(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.graphics.Typeface r1 = (android.graphics.Typeface) r1
            r4.setTypeface(r1)
            java.lang.Object r0 = r2.getSecond()
            X.0lgL r0 = (X.C1371380lgL) r0
            if (r0 == 0) goto Lda
            int r0 = r0.LJII
        La6:
            r4.setExtraLineSpacing(r0)
            java.lang.Object r0 = r2.getSecond()
            X.0lgL r0 = (X.C1371380lgL) r0
            if (r0 == 0) goto Lb3
            int r3 = r0.LJIIIIZZ
        Lb3:
            r4.setYOffset(r3)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[fillTypefaceInfo] typeface:"
            r1.append(r0)
            java.lang.Object r0 = r2.getFirst()
            r1.append(r0)
            java.lang.String r0 = " yOffset:"
            r1.append(r0)
            int r0 = r4.getYOffset()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C737430SpW.LIZJ(r0)
            return
        Lda:
            r0 = 0
            goto La6
        Ldc:
            r0 = 0
            goto L8b
        Lde:
            X.0T36 r0 = X.C0T36.LJIIIIZZ()
            r0.getClass()
            kotlin.Pair r2 = new kotlin.Pair
            android.graphics.Typeface r1 = android.graphics.Typeface.DEFAULT_BOLD
            r0 = 0
            r2.<init>(r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[fillTypefaceInfo] curFontInfo null! useDefaultFontBackup:"
            r1.append(r0)
            boolean r0 = r4.getUseDefaultFontBackup()
            r1.append(r0)
            java.lang.String r0 = " defaultFontInfo"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C737430SpW.LIZJ(r0)
            goto L7c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C734130SkC.LIZIZ(com.ss.android.ugc.tools.sticker.text.TextStickerModel):void");
    }

    public static final TextStickerData LIZJ(TextStickerModel textStickerModel) {
        Intrinsics.checkNotNullParameter(textStickerModel, "<this>");
        List<TextStickerTextWrap> listLJFF = C744300T1l.LJFF(textStickerModel.getTextList());
        int textMode = textStickerModel.getTextMode();
        int textColor = textStickerModel.getTextColor();
        int alignMode = textStickerModel.getAlignMode();
        int startTime = textStickerModel.getStartTime();
        int endTime = textStickerModel.getEndTime();
        int uiStartTime = textStickerModel.getUiStartTime();
        int uiEndTime = textStickerModel.getUiEndTime();
        float centerX = textStickerModel.getCenterX();
        float centerY = textStickerModel.getCenterY();
        float rotation = textStickerModel.getRotation();
        float scale = textStickerModel.getScale();
        boolean hasReadTextAudio = textStickerModel.getHasReadTextAudio();
        int audioTrackIndex = textStickerModel.getAudioTrackIndex();
        String nleAudioTrackUuid = textStickerModel.getNleAudioTrackUuid();
        String audioTrackFilePath = textStickerModel.getAudioTrackFilePath();
        int audioTrackDuration = textStickerModel.getAudioTrackDuration();
        String audioText = textStickerModel.getAudioText();
        List<String> audioPathList = textStickerModel.getAudioPathList();
        String speakerID = textStickerModel.getSpeakerID();
        boolean zIsSelfTone = textStickerModel.isSelfTone();
        int fontSize = (int) textStickerModel.getFontSize();
        String[] strArr = (String[]) textStickerModel.getTextList().toArray(new String[0]);
        int maxWidth = textStickerModel.getMaxWidth();
        List<TextExtraStruct> textExtraList = textStickerModel.getTextExtraList();
        boolean zIsAutoAdd = textStickerModel.isAutoAdd();
        boolean zIsDisallowEdit = textStickerModel.isDisallowEdit();
        boolean deletable = textStickerModel.getDeletable();
        boolean zIsDisallowAllInteraction = textStickerModel.isDisallowAllInteraction();
        float alpha = textStickerModel.getAlpha();
        TextStickerData textStickerData = new TextStickerData("", textMode, textColor, alignMode, null, null, startTime, endTime, uiStartTime, uiEndTime, centerX, centerY, textStickerModel.isLeftAxis(), textStickerModel.getMaxTBPadding(), textStickerModel.getCanUseUnderLine(), rotation, scale, false, hasReadTextAudio, audioTrackIndex, nleAudioTrackUuid, audioTrackFilePath, audioTrackDuration, audioText, audioPathList, speakerID, zIsSelfTone, fontSize, strArr, null, listLJFF, null, null, false, null, null, maxWidth, textExtraList, zIsAutoAdd, false, zIsDisallowEdit, deletable, zIsDisallowAllInteraction, alpha, textStickerModel.getVoiceEffectId(), textStickerModel.isAIGeneratedText(), textStickerModel.getAiGeneratedTextCnt(), textStickerModel.getTtsChallenges(), textStickerModel.getSelectTabName(), textStickerModel.getNormalizedCenterX(), textStickerModel.getNormalizedCenterY(), textStickerModel.getStickerNleUuid(), textStickerModel.isPlaceholder(), textStickerModel.getClickAction(), -1610481616, 141, null);
        textStickerData.setFontTypeWithIdAndPath(textStickerModel.getFontType());
        textStickerData.setUseVERender(textStickerModel.getUseVERender());
        textStickerData.setTextLabelDrawableResId(textStickerModel.getTextLabelDrawableResId());
        textStickerData.setTextLabelHeightInPx(textStickerModel.getTextLabelHeightInPx());
        return textStickerData;
    }
}
