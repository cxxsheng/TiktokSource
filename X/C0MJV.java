package X;

import android.content.Context;
import android.util.LruCache;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharecollects.ShareCollectsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharecollects.ShareCollectsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharecollects.ShareCollectsState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MJV, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MJV extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MKG> f1667O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MKG> LJIJ() {
        return this.f1667O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MJH
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ShareCollectsCellLogic shareCollectsCellLogic = new ShareCollectsCellLogic(this.LIZJ.f1667O);
                shareCollectsCellLogic.setClass(ShareCollectsState.class, ShareCollectsCellUI.class);
                ((ArrayList) this.LIZ).add(shareCollectsCellLogic);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MJV(InjectionAware injectionAware, C0MKG data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1667O = new C1704980uMP<>(injectionAware, data, this);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
    public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        final boolean zLJJJJJL = LJJJJJL();
        return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MFP
            public final /* synthetic */ Message LJIIIZ;
            public final /* synthetic */ BaseContent LJIIJ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJFF() {
                LruCache<Long, C2423811Jns> lruCache = C0MC5.LIZ;
                if (C0MC4.LIZ(this.LJIIIZ, this.LJIIJ) && super.LJFF()) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                LruCache<Long, C2423811Jns> lruCache = C0MC5.LIZ;
                if (C0MC4.LIZ(this.LJIIIZ, this.LJIIJ) && (!(this instanceof C570260MIb))) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                LruCache<Long, C2423811Jns> lruCache = C0MC5.LIZ;
                if (C0MC4.LIZ(this.LJIIIZ, this.LJIIJ) && (this instanceof C0MFT)) {
                    return true;
                }
                return false;
            }

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIL() {
                LruCache<Long, C2423811Jns> lruCache = C0MC5.LIZ;
                if (C0MC4.LIZ(this.LJIIIZ, this.LJIIJ) && super.LJIL()) {
                    return true;
                }
                return false;
            }

            {
                this.LJIIIZ = message;
                this.LJIIJ = baseContent;
            }
        };
    }
}
