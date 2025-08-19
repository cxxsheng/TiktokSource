package X;

import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.infoSticker.StickerChallengeManager;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.test.ComponentTestActivity;
import com.ss.android.ugc.gamora.editor.sticker.core.EditStickerViewModel;
import com.ss.android.ugc.gamora.editor.sticker.core.image.ImageEditStickerComponent;
import kotlin.jvm.internal.ALambdaS37S0301000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RyP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717460RyP implements InterfaceC717480RyR {
    public static final C717460RyP LIZ = new C717460RyP();

    @Override // X.InterfaceC717480RyR
    public final void LIZ(AlsComponentBuilder builder, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(ImageEditStickerComponent.class.getName());
        sb.append(" api ");
        sb.append(EditStickerViewModel.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        builder.LIZ.LIZ(null, attachOption, null, EditStickerViewModel.class, ImageEditStickerComponent.class, new ALambdaS37S0301000_17(new C0GW1(), builder, parentScene, R.id.l_s, 5));
    }

    public final void LIZIZ(C716760RxH builder, final ComponentTestActivity context, final VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullExpressionValue(builder.LIZLLL(StickerChallengeManager.class, null, new AbstractC716790RxK<StickerChallengeManager>() { // from class: X.0Rmf
            @Override // X.AbstractC716790RxK
            public final StickerChallengeManager LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return new StickerChallengeManager(context, model);
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
    }
}
