package X;

import android.content.Context;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.FacialState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialResultCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.facial.FacialResultCellUI;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FacialGuessContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MT3, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MT3 extends C577040MdP<FacialGuessContent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MT3(Message msg) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(final InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        return new AbstractC580810MjU(injectionAware, this) { // from class: X.0MjW
            @Override // X.AbstractC580810MjU
            public final AbstractC1705740uNd LJJLIIIJ() {
                return new AbstractC1705740uNd() { // from class: X.0Mja
                    @Override // X.AbstractC1705740uNd
                    public final void LIZ() {
                        FacialResultCellLogic facialResultCellLogic = new FacialResultCellLogic(this.LIZJ.f1813O);
                        facialResultCellLogic.setClass(FacialState.class, FacialResultCellUI.class);
                        ((ArrayList) this.LIZ).add(facialResultCellLogic);
                    }
                };
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(injectionAware, this);
                Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
                Intrinsics.checkNotNullParameter(this, "data");
            }

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract
            public final InterfaceC1709500uTh LJJJJZI(final Message message, final BaseContent baseContent) {
                Intrinsics.checkNotNullParameter(message, "message");
                final Context contextLJIILLIIL = LJIILLIIL();
                final boolean zLJJJJJL = LJJJJJL();
                return new C575070MaE(contextLJIILLIIL, message, baseContent, zLJJJJJL) { // from class: X.0MjX
                    public final /* synthetic */ BaseContent LJIIIZ;

                    @Override // X.C575070MaE, X.InterfaceC1709500uTh
                    public final boolean LJIILIIL() {
                        return true;
                    }

                    @Override // X.C575070MaE, X.InterfaceC1709500uTh
                    public final boolean LJIIL() {
                        String uid;
                        if (this.LIZLLL) {
                            return true;
                        }
                        if (this.LJIIIZ instanceof FacialGuessContent) {
                            C0FF8 c0ff8 = new C0FF8();
                            c0ff8.LIZ.LIZIZ = ((FacialGuessContent) this.LJIIIZ).getSecExerciseUid();
                            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
                            UserRequestParam userRequestParam = c0ff8.LIZ;
                            userRequestParam.LJ = "cell-facial-result";
                            IMUser iMUserLJJ = IMUserRepository.LJJ(userRequestParam);
                            IMUser.Companion companion = IMUser.Companion;
                            if (iMUserLJJ != null) {
                                uid = iMUserLJJ.getUid();
                            } else {
                                uid = null;
                            }
                            companion.getClass();
                            return IMUser.Companion.LIZJ(uid);
                        }
                        return false;
                    }

                    {
                        this.LJIIIZ = baseContent;
                    }
                };
            }
        };
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        BaseContent baseContent;
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() != 166 || (baseContent = (BaseContent) CommonExtKt.LJJJZ(eachMsg, FacialGuessContent.class, true)) == null || baseContent.getType() != 16602) {
            return false;
        }
        return true;
    }
}
