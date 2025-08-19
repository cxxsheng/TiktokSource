package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.internal.ILegacyService;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MjU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC580810MjU extends CellInteract {

    /* renamed from: O, reason: collision with root package name */
    public final C1704980uMP<C0MXR<? extends BaseContent>> f1813O;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC581890MlE
    public final boolean LJII(boolean z) {
        return false;
    }

    public abstract AbstractC1705740uNd LJJLIIIJ();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final C1704980uMP<C0MXR<? extends BaseContent>> LJIJ() {
        return this.f1813O;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
    public final AbstractC1705740uNd LJIIJ() {
        return super.LJIIJ().LIZJ(LJJLIIIJ());
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context contextLJIILLIIL = LJIILLIIL();
        return new DefaultLongClickHandler(contextLJIILLIIL, message, baseContent) { // from class: X.0MjT
            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIJ(View v) {
                ShowType showType;
                Intrinsics.checkNotNullParameter(v, "v");
                C1843210xxM.LIZIZ.LIZ = System.currentTimeMillis();
                if (v.getContext() instanceof Activity) {
                    ILegacyService iLegacyServiceLJFF = C1754270vdu.LJFF();
                    Context context = v.getContext();
                    Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                    iLegacyServiceLJFF.LJJJIL((Activity) context);
                }
                ImTask.callInBackground("DefaultLongClickHandler_onClickShare", new Callable() { // from class: X.0MG6
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        C1754270vdu.LJFF().LJJJ();
                        return Unit.INSTANCE;
                    }
                });
                C575270MaY c575270MaYLIZ = C1731240v2l.LIZ(this.LIZ, this.LIZIZ, this.LIZJ, "chat_forward");
                if (c575270MaYLIZ == null) {
                    return;
                }
                c575270MaYLIZ.LIZJ.getExtras().putBoolean("show_toast", true);
                c575270MaYLIZ.LIZJ.getExtras().putSerializable("share_cur_content", c575270MaYLIZ.LIZIZ);
                ILegacyService iLegacyServiceLJFF2 = C1754270vdu.LJFF();
                Context context2 = this.LIZ;
                long msgId = this.LIZIZ.getMsgId();
                SharePackage sharePackage = c575270MaYLIZ.LIZJ;
                if (C1839400xrD.LIZ()) {
                    showType = ShowType.SHORT_NEW;
                } else {
                    showType = ShowType.SHORT;
                }
                iLegacyServiceLJFF2.LJJIJIIJI(context2, msgId, sharePackage, showType, c575270MaYLIZ.LIZLLL, true, c575270MaYLIZ.LJ, null, "forward");
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC580810MjU(InjectionAware injectionAware, C0MXR<? extends BaseContent> data) {
        super(injectionAware, data);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f1813O = new C1704980uMP<>(injectionAware, data, this);
    }
}
