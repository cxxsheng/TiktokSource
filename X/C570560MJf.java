package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.ImRefMsgUIOptExp;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharemusic.ShareMusicCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharemusic.ShareMusicCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharemusic.ShareMusicState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MJf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570560MJf extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MKK> f1677O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MKK> LJIJ() {
        return this.f1677O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MJJ
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ShareMusicCellLogic shareMusicCellLogic = new ShareMusicCellLogic(this.LIZJ.f1677O);
                shareMusicCellLogic.setClass(ShareMusicState.class, ShareMusicCellUI.class);
                ((ArrayList) this.LIZ).add(shareMusicCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C570560MJf(InjectionAware injectionAware, C0MKK data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1677O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zIsSelf = message.isSelf();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zIsSelf) { // from class: X.0MJu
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
