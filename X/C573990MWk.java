package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.baninfo.ImBanInfoManager;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.lightCamerainteractive.LightCameraReplyCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.lightCamerainteractive.LightCameraReplyCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.lightCamerainteractive.LightCameraReplyState;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMDisableActionExp;
import com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MWk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C573990MWk extends C1730850v28 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C573990MWk(Message msg) {
        super(null, msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C1730850v28, X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 5 && LightCameraInteractiveHelper.LJIIIIZZ(eachMsg)) {
            return true;
        }
        return false;
    }

    @Override // X.C1730850v28, com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(final InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100001)) {
            return new C574020MWn(injectionAware, this) { // from class: X.0MWl
                @Override // X.C574020MWn, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.BasicCellInteract
                public final AbstractC1705740uNd LJIIJ() {
                    return super.LJIIJ().LIZJ(new AbstractC1705740uNd() { // from class: X.0uMT
                        @Override // X.AbstractC1705740uNd
                        public final void LIZ() {
                            if (!ABIMDisableActionExp.LIZ() || !ImBanInfoManager.LIZIZ()) {
                                LightCameraReplyCellLogic lightCameraReplyCellLogic = new LightCameraReplyCellLogic(this.LIZJ.f1783O);
                                lightCameraReplyCellLogic.setClass(LightCameraReplyState.class, LightCameraReplyCellUI.class);
                                ((ArrayList) this.LIZ).add(lightCameraReplyCellLogic);
                            }
                        }
                    });
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(injectionAware, this);
                    Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
                    Intrinsics.checkNotNullParameter(this, "data");
                }

                @Override // X.C574020MWn, com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
                public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    final Context contextLJIILLIIL = LJIILLIIL();
                    final boolean zLJJJJJL = LJJJJJL();
                    return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MWm
                        @Override // X.C575070MaE, X.InterfaceC1709500uTh
                        public final boolean LJIIJJI() {
                            return false;
                        }

                        @Override // X.C575070MaE, X.InterfaceC1709500uTh
                        public final boolean LJIIL() {
                            return false;
                        }

                        @Override // X.C575070MaE, X.InterfaceC1709500uTh
                        public final boolean LJIILIIL() {
                            return true;
                        }
                    };
                }
            };
        }
        return LJFF(injectionAware);
    }
}
