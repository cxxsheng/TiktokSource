package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.WallpaperMaskState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.videoupdatetips.VideoUpdateTipsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.videoupdatetips.VideoUpdateTipsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.videoupdatetips.VideoUpdateTipsState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MKk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570870MKk extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C570860MKj> f1698O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C570860MKj> LJIJ() {
        return this.f1698O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return new AbstractC1705740uNd() { // from class: X.0MKl
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                VideoUpdateTipsCellLogic videoUpdateTipsCellLogic = new VideoUpdateTipsCellLogic(this.LIZJ.f1698O);
                videoUpdateTipsCellLogic.setClass(VideoUpdateTipsState.class, VideoUpdateTipsCellUI.class);
                ((ArrayList) this.LIZ).add(videoUpdateTipsCellLogic);
                WallpaperMaskCellLogic wallpaperMaskCellLogic = new WallpaperMaskCellLogic(this.LIZJ.f1698O);
                wallpaperMaskCellLogic.setClass(WallpaperMaskState.class, WallpaperMaskCellUI.class);
                ((ArrayList) this.LIZ).add(wallpaperMaskCellLogic);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705730uNc LJIIJJI() {
        return new C1704110uL0();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C570870MKk(InjectionAware injectionAware, C570860MKj data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1698O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MKp
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                return false;
            }
        };
    }
}
