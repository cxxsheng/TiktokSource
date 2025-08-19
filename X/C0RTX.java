package X;

import com.ss.android.ugc.aweme.sticker.StickerWrapper;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.ResourceListModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RTX, reason: invalid class name */
/* loaded from: classes9.dex */
public class C0RTX implements InterfaceC700620RTl {
    @Override // X.InterfaceC700620RTl
    public void LIZ(String id, Effect oldEffect, ResourceListModel model) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(oldEffect, "oldEffect");
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // X.InterfaceC700620RTl
    public void LIZIZ(ExceptionResult e) {
        Intrinsics.checkNotNullParameter(e, "e");
    }

    @Override // X.InterfaceC700620RTl
    public void LIZJ(ResourceListModel model, List stickerWrapper) {
        Intrinsics.checkNotNullParameter(stickerWrapper, "stickerWrapper");
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // X.InterfaceC700620RTl
    public void LIZLLL(String id, List<StickerWrapper> list, StickerWrapper stickerWrapper, Exception exc) {
        Intrinsics.checkNotNullParameter(id, "id");
    }
}
