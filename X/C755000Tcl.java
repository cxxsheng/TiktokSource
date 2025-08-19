package X;

import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentImageSticker;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.sticker.data.GrootDetailInfoStruct;
import com.ss.android.ugc.aweme.sticker.data.GrootModelResultStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tcl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755000Tcl {
    public final String LIZ;
    public final StickerItemModel LIZIZ;
    public final InteractStickerStruct LIZJ;
    public final GrootModelResultStruct<GrootDetailInfoStruct> LIZLLL;

    public final NLETrack LIZ() {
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
        StickerItemModel stickerItemModel = this.LIZIZ;
        int i = stickerItemModel.type;
        InteractStickerStruct interactStruct = this.LIZJ;
        String stickerId = stickerItemModel.stickerId;
        Intrinsics.checkNotNullExpressionValue(stickerId, "stickerId");
        String tabId = this.LIZIZ.tabId;
        Intrinsics.checkNotNullExpressionValue(tabId, "tabId");
        String json = GsonProtectorUtils.toJson(C765970TuS.LIZIZ(), this.LIZLLL);
        Intrinsics.checkNotNullParameter(interactStruct, "interactStruct");
        String json2 = GsonProtectorUtils.toJson(gsonLIZIZ, new C755060Tcr(C754900Tcb.LJ(i), interactStruct, stickerId, tabId, json));
        Intrinsics.checkNotNullExpressionValue(json2, "toJson(...)");
        C754990Tck.LJ(nLESegmentImageSticker, json2);
        nLETrackSlotLJFF.LJLIIL(nLESegmentImageSticker);
        nLETrackLJII.LJJJJ(nLETrackSlotLJFF);
        return nLETrackLJII;
    }

    public C755000Tcl(String draftDir, StickerItemModel item, InteractStickerStruct struct, GrootModelResultStruct<GrootDetailInfoStruct> grootModelResultStruct) {
        Intrinsics.checkNotNullParameter(draftDir, "draftDir");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(struct, "struct");
        this.LIZ = draftDir;
        this.LIZIZ = item;
        this.LIZJ = struct;
        this.LIZLLL = grootModelResultStruct;
    }
}
