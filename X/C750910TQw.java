package X;

import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentImageSticker;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.common.LocationInfoEntry;
import com.ss.ugc.aweme.common.StyleInfoEntry;
import com.ss.ugc.aweme.creative.TextModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TQw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750910TQw {
    public final String LIZ;
    public final StickerItemModel LIZIZ;
    public final C750940TQz LIZJ;
    public final InteractStickerStruct LIZLLL;
    public final TextStickerData LJ;

    public final NLETrack LIZ() {
        List<TextExtraStruct> arrayList;
        NLETrack nLETrackLJII = C754900Tcb.LJII(this.LIZIZ);
        NLETrackSlot nLETrackSlotLJFF = C754900Tcb.LJFF(this.LIZIZ);
        NLESegmentImageSticker nLESegmentImageSticker = new NLESegmentImageSticker();
        NLEResourceNode nLEResourceNode = new NLEResourceNode();
        nLEResourceNode.LJIJ(NLEResType.IMAGE_STICKER);
        String str = this.LIZ;
        String path = this.LIZIZ.path;
        Intrinsics.checkNotNullExpressionValue(path, "path");
        nLEResourceNode.LJIILJJIL(C0TXE.LIZLLL(str, path));
        nLESegmentImageSticker.LJIIJJI(nLEResourceNode);
        Gson gsonLIZIZ = C765970TuS.LIZIZ();
        TextStickerData textData = this.LJ;
        Intrinsics.checkNotNullExpressionValue(textData, "textData");
        String draftDir = this.LIZ;
        InteractStickerStruct interactStickerStruct = this.LIZLLL;
        String stickerId = this.LIZIZ.stickerId;
        Intrinsics.checkNotNullExpressionValue(stickerId, "stickerId");
        C750940TQz canvasInfo = this.LIZJ;
        int i = this.LIZIZ.layerWeight;
        Intrinsics.checkNotNullParameter(draftDir, "draftDir");
        Intrinsics.checkNotNullParameter(canvasInfo, "canvasInfo");
        String strLIZLLL = null;
        StyleInfoEntry styleInfoEntry = new StyleInfoEntry(0L, 0L, null, 28, 0, 1);
        styleInfoEntry.setFontId(textData.getFontId());
        styleInfoEntry.setFontSize(textData.getFontSize());
        styleInfoEntry.setTextColor(textData.getColor());
        styleInfoEntry.setTextBorderColor(C734370Ska.LIZ(textData.getColor()));
        styleInfoEntry.setBgStyle(C754900Tcb.LIZJ(textData.getBgMode()));
        styleInfoEntry.setAlignType(C754900Tcb.LIZ(textData.getAlign()));
        LocationInfoEntry locationInfoEntry = new LocationInfoEntry(0.0d, 1.0d, 0.0d, 0.0d, false, 0.0d, false, -1.0f);
        locationInfoEntry.setTransformx(C751110TRq.LIZJ(textData.getX() / C765970TuS.LIZLLL, false));
        locationInfoEntry.setTransformy(C751110TRq.LIZJ(textData.getY() / C765970TuS.LIZ(canvasInfo.LIZJ), true));
        locationInfoEntry.setRotation(-textData.getRotation());
        locationInfoEntry.setScale(textData.getScale());
        locationInfoEntry.setCanvasRatio(canvasInfo.LIZJ);
        TextModel textModel = new TextModel("", 0, 0, 0, new ArrayList());
        textModel.setStartTime(textData.getStartTime());
        textModel.setEndTime(textData.getEndTime());
        textModel.setText(textData.getTextWrapList().get(0).getText());
        textModel.setLayer(i);
        List<TextExtraStruct> textExtraList = textData.getTextExtraList();
        if (textExtraList == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) textExtraList)) == null) {
            arrayList = new ArrayList<>();
        }
        textModel.setTextExtra(arrayList);
        boolean hasReadTextAudio = textData.getHasReadTextAudio();
        String audioTrackFilePath = textData.getAudioTrackFilePath();
        if (audioTrackFilePath != null && audioTrackFilePath.length() != 0) {
            strLIZLLL = C0TXE.LIZLLL(draftDir, audioTrackFilePath);
        }
        String audioText = textData.getAudioText();
        if (audioText == null) {
            audioText = "";
        }
        String json = GsonProtectorUtils.toJson(gsonLIZIZ, new C754910Tcc(interactStickerStruct, styleInfoEntry, locationInfoEntry, textModel, new C755090Tcu(hasReadTextAudio, strLIZLLL, audioText, textData.getSpeakerID(), textData.getVoiceEffectId()), stickerId, !textData.isDisallowEdit(), textData.getDeletable(), true));
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        C754990Tck.LJ(nLESegmentImageSticker, json);
        InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[NLETextStickerTransfer:createNLESegment] , textData : ");
        sb.append(this.LIZIZ.extra);
        interfaceC1382700lybLIZJ.w(StringBuilderCache.release(sb));
        nLETrackSlotLJFF.LJLIIL(nLESegmentImageSticker);
        nLETrackLJII.LJJJJ(nLETrackSlotLJFF);
        return nLETrackLJII;
    }

    public C750910TQw(String draftDir, StickerItemModel item, C750940TQz canvasInfo, InteractStickerStruct interactStickerStruct) {
        Intrinsics.checkNotNullParameter(draftDir, "draftDir");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(canvasInfo, "canvasInfo");
        this.LIZ = draftDir;
        this.LIZIZ = item;
        this.LIZJ = canvasInfo;
        this.LIZLLL = interactStickerStruct;
        TextStickerData textStickerData = (TextStickerData) GsonProtectorUtils.fromJson(C765970TuS.LIZIZ(), item.extra, TextStickerData.class);
        this.LJ = textStickerData;
        if ((!textStickerData.getTextWrapList().isEmpty()) && textStickerData.getTextWrapList().get(0).getStrPair().getFirst().length() > 0) {
            return;
        }
        "Failed requirement.".toString();
        throw new IllegalArgumentException("Failed requirement.");
    }
}
