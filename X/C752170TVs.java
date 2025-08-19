package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.draft.repository.SimpleDraftSaveHandler;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.ugc.aweme.creative.PublishModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;

/* renamed from: X.0TVs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752170TVs extends SimpleDraftSaveHandler {
    @Override // com.ss.android.ugc.aweme.draft.repository.SimpleDraftSaveHandler
    public final List<C0TW1> LJI(C426320Ggt<VideoPublishEditModel> params) {
        PublishModel publishModelLJLJLJ;
        CoverPublishModel coverPublishModel;
        EffectTextModel effectTextModel;
        StickerItemModel textSticker;
        InfoStickerModel infoStickerModelLJJLIIIJ;
        List<StickerItemModel> list;
        Intrinsics.checkNotNullParameter(params, "params");
        ArrayList arrayList = new ArrayList();
        AwemeDraft awemeDraft = params.LIZIZ;
        if (awemeDraft != null && (infoStickerModelLJJLIIIJ = awemeDraft.LJJLIIIJ()) != null && (list = infoStickerModelLJJLIIIJ.stickers) != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                StickerItemModel stickerItemModel = (StickerItemModel) obj;
                Intrinsics.checkNotNull(stickerItemModel);
                LJII(arrayList, i, stickerItemModel);
                i = i2;
            }
        }
        AwemeDraft awemeDraft2 = params.LIZIZ;
        if (awemeDraft2 != null && (publishModelLJLJLJ = awemeDraft2.LJLJLJ()) != null && (coverPublishModel = publishModelLJLJLJ.getCoverPublishModel()) != null && (effectTextModel = coverPublishModel.getEffectTextModel()) != null && (textSticker = effectTextModel.getTextSticker()) != null) {
            LJII(arrayList, -1, textSticker);
        }
        return arrayList;
    }

    public static void LJII(List list, int i, final StickerItemModel stickerItemModel) {
        if (stickerItemModel.path != null) {
            if (C744490T2e.LIZIZ(stickerItemModel)) {
                ((ArrayList) list).add(C0TWK.LJ(new MutablePropertyReference0Impl(stickerItemModel) { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.StickerSaveHandler$processSticker$1
                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((StickerItemModel) this.receiver).path;
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                    public void set(Object obj) {
                        ((StickerItemModel) this.receiver).path = (String) obj;
                    }
                }, null, DraftResourceType.STICKER, false));
            } else if (stickerItemModel.isImageSticker()) {
                MutablePropertyReference0Impl mutablePropertyReference0Impl = new MutablePropertyReference0Impl(stickerItemModel) { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.StickerSaveHandler$processSticker$2
                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((StickerItemModel) this.receiver).path;
                    }

                    @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                    public void set(Object obj) {
                        ((StickerItemModel) this.receiver).path = (String) obj;
                    }
                };
                StringBuilder sb = StringBuilderCache.get();
                sb.append("image_");
                sb.append(i);
                sb.append('.');
                sb.append(FileAdapterUtils.LJIILIIL(stickerItemModel.path, false));
                ((ArrayList) list).add(C0TWK.LJ(mutablePropertyReference0Impl, StringBuilderCache.release(sb), DraftResourceType.STICKER, false));
            }
        }
        MutablePropertyReference0Impl mutablePropertyReference0Impl2 = new MutablePropertyReference0Impl(stickerItemModel) { // from class: com.ss.android.ugc.aweme.tools.draft.repository.handlers.save.StickerSaveHandler$processSticker$3
            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return ((StickerItemModel) this.receiver).pinAlgorithmFile;
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
            public void set(Object obj) {
                ((StickerItemModel) this.receiver).pinAlgorithmFile = (String) obj;
            }
        };
        DraftResourceType draftResourceType = DraftResourceType.STICKER;
        ArrayList arrayList = (ArrayList) list;
        arrayList.add(C0TWK.LJ(mutablePropertyReference0Impl2, null, draftResourceType, false));
        if (stickerItemModel.isTextSticker()) {
            Gson gson = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson();
            TextStickerData textStickerData = (TextStickerData) GsonProtectorUtils.fromJson(gson, stickerItemModel.extra, TextStickerData.class);
            if (textStickerData != null && (!textStickerData.getAudioPathList().isEmpty())) {
                arrayList.add(C0TWK.LIZLLL(textStickerData.getAudioPathList(), null, draftResourceType, true, new ALambdaS240S0300000_17(textStickerData, stickerItemModel, gson, 42)));
            }
        }
    }
}
