package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareStickerContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MXt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C574340MXt extends C574330MXs {
    @Override // X.C574330MXs, X.C577040MdP
    public final int LJIIIZ() {
        return 3;
    }

    @Override // X.C574330MXs, X.C577040MdP
    public final /* bridge */ /* synthetic */ List LJIIJ(BaseContent baseContent) {
        return LJIIJ((ShareStickerContent) baseContent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C574340MXt(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C574330MXs, X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 72) {
            return LJIILL(eachMsg);
        }
        return false;
    }

    @Override // X.C574330MXs, com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100044)) {
            return new C574350MXu(injectionAware, this);
        }
        return super.LJI(injectionAware);
    }

    @Override // X.C574330MXs
    /* renamed from: LJIILJJIL */
    public final List<C1746200vQt> LJIIJ(ShareStickerContent shareStickerContent) {
        UrlModel cover;
        if (shareStickerContent != null && (cover = shareStickerContent.getCover()) != null) {
            return CollectionsKt__CollectionsJVMKt.listOf(new C1746200vQt(cover, null, null, null, null, false, false, null, null, false, null, null, 8190));
        }
        return null;
    }
}
