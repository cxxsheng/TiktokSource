package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareTemplateContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MUJ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MUJ extends C577040MdP<ShareTemplateContent> {
    @Override // X.C577040MdP
    public final int LJIIIZ() {
        return 3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MUJ(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        return new C0MUK(injectionAware, this);
    }

    @Override // X.C577040MdP
    public final List LJIIJ(BaseContent baseContent) {
        ShareTemplateContent shareTemplateContent = (ShareTemplateContent) baseContent;
        if (shareTemplateContent != null) {
            ArrayList arrayList = new ArrayList();
            UrlModel cover = shareTemplateContent.getCover();
            if (cover != null) {
                arrayList.add(new C1746200vQt(cover, null, null, null, null, false, false, null, null, false, null, null, 8190));
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        try {
            objCreateFailure = (ShareTemplateContent) GsonUtil.LJ(ShareTemplateContent.class, eachMsg.getContent());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.onlymigration.sharetemplate.ShareTemplateData", "res5", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) == null && eachMsg.getMsgType() == 183) {
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            BaseContent baseContent = (BaseContent) objCreateFailure;
            if (baseContent != null && baseContent.getType() == 18300) {
                return true;
            }
        }
        return false;
    }
}
