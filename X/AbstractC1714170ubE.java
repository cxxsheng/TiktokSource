package X;

import X.C1713660uaP;
import android.content.Context;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.business.handler.ChatListHandlerContext;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellAdapterController;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ubE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1714170ubE<S extends C1713660uaP> extends AbstractC1714550ubq<S, ChatListHandlerContext, C1714780ucD> {
    public Context LJFF;
    public SessionInfo LJI;
    public IMUser LJII;
    public CellAdapterController LJIIIIZZ;
    public AbstractC1714740uc9 LJIIIZ;
    public C1716000ueB LJIIJ;
    public InjectionAware LJIIJJI;

    public final CellAdapterController LJIIL() {
        CellAdapterController cellAdapterController = this.LJIIIIZZ;
        if (cellAdapterController != null) {
            return cellAdapterController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adapterController");
        return null;
    }

    public final Context LJIILIIL() {
        Context context = this.LJFF;
        if (context != null) {
            return context;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public final AbstractC1714740uc9 LJIILJJIL() {
        AbstractC1714740uc9 abstractC1714740uc9 = this.LJIIIZ;
        if (abstractC1714740uc9 != null) {
            return abstractC1714740uc9;
        }
        Intrinsics.throwUninitializedPropertyAccessException("messageModel");
        return null;
    }

    public final SessionInfo LJIILL() {
        SessionInfo sessionInfo = this.LJI;
        if (sessionInfo != null) {
            return sessionInfo;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sessionInfo");
        return null;
    }

    public final IMUser LJIILLIIL() {
        IMUser iMUser = this.LJII;
        if (iMUser != null) {
            return iMUser;
        }
        Intrinsics.throwUninitializedPropertyAccessException("user");
        return null;
    }

    @Override // X.AbstractC1714550ubq
    public final void LJFF(C1714720uc7 pipelineContext) {
        Intrinsics.checkNotNullParameter(pipelineContext, "pipelineContext");
        super.LJFF(pipelineContext);
        Context context = LJI().g;
        Intrinsics.checkNotNullParameter(context, "<set-?>");
        this.LJFF = context;
        SessionInfo sessionInfo = LJI().k;
        Intrinsics.checkNotNullParameter(sessionInfo, "<set-?>");
        this.LJI = sessionInfo;
        IMUser iMUser = LJI().f;
        Intrinsics.checkNotNullParameter(iMUser, "<set-?>");
        this.LJII = iMUser;
        CellAdapterController cellAdapterController = LJI().j;
        Intrinsics.checkNotNullParameter(cellAdapterController, "<set-?>");
        this.LJIIIIZZ = cellAdapterController;
        AbstractC1714740uc9 abstractC1714740uc9LIZJ = LJI().LIZJ();
        Intrinsics.checkNotNullParameter(abstractC1714740uc9LIZJ, "<set-?>");
        this.LJIIIZ = abstractC1714740uc9LIZJ;
        C1716000ueB c1716000ueB = LJI().e;
        if (c1716000ueB == null) {
            Intrinsics.throwUninitializedPropertyAccessException("messageLoadPresenter");
            c1716000ueB = null;
        }
        Intrinsics.checkNotNullParameter(c1716000ueB, "<set-?>");
        this.LJIIJ = c1716000ueB;
        InjectionAware injectionAware = LJI().a;
        Intrinsics.checkNotNullParameter(injectionAware, "<set-?>");
        this.LJIIJJI = injectionAware;
    }
}
