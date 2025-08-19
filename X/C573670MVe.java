package X;

import android.content.Context;
import android.view.View;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharegoods.ShareGoodsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharegoods.ShareGoodsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharegoods.ShareGoodsState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GetShopGuideInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MVe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C573670MVe extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MVV> f1774O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJIIIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MVV> LJIJ() {
        return this.f1774O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0MVf
            @Override // X.AbstractC1705740uNd
            public final void LIZ() {
                ShareGoodsCellLogic shareGoodsCellLogic = new ShareGoodsCellLogic(this.LIZJ.f1774O);
                shareGoodsCellLogic.setClass(ShareGoodsState.class, ShareGoodsCellUI.class);
                ((ArrayList) this.LIZ).add(shareGoodsCellLogic);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        return new DefaultLongClickHandler(message, baseContent, contextLJIILLIIL) { // from class: X.0MVg
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIJ(View v) {
                ShareGoodContent shareGoodContent;
                Intrinsics.checkNotNullParameter(v, "v");
                BaseContent baseContentLJJIJL = this.LJJIJL();
                if ((baseContentLJJIJL instanceof ShareGoodContent) && (shareGoodContent = (ShareGoodContent) baseContentLJJIJL) != null) {
                    shareGoodContent.requestShopGuideId(new InterfaceC1745800vQF() { // from class: X.0MWz
                        @Override // X.InterfaceC1745800vQF
                        public final void LIZ(GetShopGuideInfoResponse getShopGuideInfoResponse, Integer num, Throwable th) {
                            String message2;
                            if (getShopGuideInfoResponse == null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("shopGuideInfoResponse is null!statusCode:");
                                sb.append(num);
                                sb.append(", throwable: ");
                                if (th != null) {
                                    message2 = th.getMessage();
                                } else {
                                    message2 = null;
                                }
                                sb.append(message2);
                                IMLog.LIZJ(StringBuilderCache.release(sb));
                                return;
                            }
                            if (!Intrinsics.areEqual(getShopGuideInfoResponse.isShopGuide(), Boolean.TRUE)) {
                                return;
                            }
                            C1745020vOz.LJIIIIZZ(ApplicationUtil.INSTANCE.getApplication(), "你是导购员，分享将被记录", 0, 12);
                        }
                    });
                }
                super.LJIIJ(v);
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C573670MVe(InjectionAware injectionAware, C0MVV data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1774O = new C1704980uMP<>(injectionAware, data, this);
    }
}
