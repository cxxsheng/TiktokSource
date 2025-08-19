package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.ImRefMsgUIOptExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharemusicsimple.ShareMusicSimpleCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharemusicsimple.ShareMusicSimpleCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharemusicsimple.ShareMusicSimpleState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MJh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570580MJh extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MKL> f1679O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MKL> LJIJ() {
        return this.f1679O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MJK
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ShareMusicSimpleCellLogic shareMusicSimpleCellLogic = new ShareMusicSimpleCellLogic(this.LIZJ.f1679O);
                shareMusicSimpleCellLogic.setClass(ShareMusicSimpleState.class, ShareMusicSimpleCellUI.class);
                ((ArrayList) this.LIZ).add(shareMusicSimpleCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C570580MJh(InjectionAware injectionAware, C0MKL data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1679O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zIsSelf = message.isSelf();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zIsSelf) { // from class: X.0MJv
            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                if (ImRefMsgUIOptExp.LIZ()) {
                    return true;
                }
                return this instanceof C0MFT;
            }
        };
    }
}
