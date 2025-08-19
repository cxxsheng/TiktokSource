package X;

import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareBaseMixContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePlayletContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MMt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C571480MMt extends C577040MdP<SharePlayletContent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C571480MMt(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 86 && !LJIILJJIL(eachMsg)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100037)) {
            return new C571450MMq(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    public static boolean LJIILJJIL(Message eachMsg) {
        List<UrlModel> awemeCoverList;
        List<UrlModel> awemeCoverList2;
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        ShareBaseMixContent shareBaseMixContent = (ShareBaseMixContent) CommonExtKt.LJJJZ(eachMsg, SharePlayletContent.class, true);
        if (TextUtils.isEmpty(eachMsg.getContent()) || shareBaseMixContent == null || (awemeCoverList = shareBaseMixContent.getAwemeCoverList()) == null || awemeCoverList.isEmpty() || (awemeCoverList2 = shareBaseMixContent.getAwemeCoverList()) == null || awemeCoverList2.size() < 3) {
            return true;
        }
        return false;
    }
}
