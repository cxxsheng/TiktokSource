package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MKy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571010MKy extends C571020MKz {
    @Override // X.C571020MKz, X.C577040MdP
    public final int LJIIIZ() {
        return 5;
    }

    @Override // X.C571020MKz, X.C577040MdP
    public final /* bridge */ /* synthetic */ List LJIIJ(BaseContent baseContent) {
        return LJIIJ((ShareWebContent) baseContent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C571010MKy(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C571020MKz, com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100049)) {
            return new C570530MJc(injectionAware, this);
        }
        return super.LJI(injectionAware);
    }

    @Override // X.C571020MKz, X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() != 26) {
            return false;
        }
        ShareWebContent shareWebContent = (ShareWebContent) CommonExtKt.LJJJZ(eachMsg, ShareWebContent.class, false);
        if (!C571020MKz.LJIILLIIL(shareWebContent) || C571020MKz.LJIIZILJ(shareWebContent) || C571020MKz.LJIILL(shareWebContent)) {
            return false;
        }
        return true;
    }

    @Override // X.C571020MKz
    /* renamed from: LJIILJJIL */
    public final List<C1746200vQt> LJIIJ(ShareWebContent shareWebContent) {
        String bigPicUrl;
        if (shareWebContent != null && (bigPicUrl = shareWebContent.getBigPicUrl()) != null) {
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(bigPicUrl));
            return CollectionsKt__CollectionsJVMKt.listOf(new C1746200vQt(urlModel, null, null, null, null, false, false, null, null, false, null, null, 8190));
        }
        return null;
    }
}
