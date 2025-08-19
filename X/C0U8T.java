package X;

import android.text.TextUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.sticker.panel.guide.ExtraParams;
import com.ss.android.ugc.gamora.editor.effectsticker.EditPageSlideSlipBottomStickerComponent;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0U8T, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U8T implements C0RHJ {
    public final VideoPublishEditModel LIZ;
    public final InterfaceC716520Rwt LIZIZ;
    public final EditPageSlideSlipBottomStickerComponent LIZJ;
    public List<String> LIZLLL;
    public C0U98 LJ;

    @Override // X.C0RHJ
    public final void update(int i) {
    }

    @Override // X.C0RHJ
    public final void init() {
        if (this.LJ == null) {
            C0U98 c0u98 = new C0U98();
            if (!TextUtils.isEmpty(this.LIZ.getEditDuetModel().getDuetVideoPath()) && !TextUtils.isEmpty(this.LIZ.getEditDuetModel().getDuetAudioPath())) {
                c0u98.c = false;
            }
            if (!StringUtils.isEmpty(this.LIZ.getMainBusinessData())) {
                c0u98.LIZIZ(this.LIZ.getMainBusinessData());
            }
            this.LJ = c0u98;
        }
    }

    @Override // X.C0RHJ
    public final void LIZ(List<String> list) {
        this.LIZLLL = list;
    }

    @Override // X.C0RHJ
    public final void LIZIZ(ShortVideoContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZJ(ExtraParams extraParams) {
        String str;
        if (extraParams.getInteractionIcon() != null) {
            String interactionIcon = extraParams.getInteractionIcon();
            Intrinsics.checkNotNullExpressionValue(interactionIcon, "getInteractionIcon(...)");
            if (StringsKt__StringsJVMKt.startsWith$default(interactionIcon, "http", false, 2, null)) {
                return;
            }
        }
        List<String> list = this.LIZLLL;
        if (list != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(extraParams.getInteractionIcon());
            extraParams.setInteractionIcon(StringBuilderCache.release(sb));
        }
    }

    public C0U8T(VideoPublishEditModel editModel, InterfaceC716520Rwt editPreviewApi, EditPageSlideSlipBottomStickerComponent stickerApiComponent) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(editPreviewApi, "editPreviewApi");
        Intrinsics.checkNotNullParameter(stickerApiComponent, "stickerApiComponent");
        this.LIZ = editModel;
        this.LIZIZ = editPreviewApi;
        this.LIZJ = stickerApiComponent;
    }
}
