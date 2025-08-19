package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMusicContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MKL, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MKL extends C0MKK {
    @Override // X.C0MKK, X.C577040MdP
    public final int LJIIIZ() {
        return 2;
    }

    @Override // X.C0MKK, X.C577040MdP
    public final /* bridge */ /* synthetic */ List LJIIJ(BaseContent baseContent) {
        return LJIIJ((ShareMusicContent) baseContent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MKL(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MKK, X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 22) {
            return C0MKK.LJIILL(eachMsg);
        }
        return false;
    }

    @Override // X.C0MKK, com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100012)) {
            return new C570580MJh(injectionAware, this);
        }
        return super.LJI(injectionAware);
    }

    @Override // X.C0MKK
    /* renamed from: LJIILJJIL */
    public final List<C1746200vQt> LJIIJ(ShareMusicContent shareMusicContent) {
        UrlModel coverThumb;
        if (shareMusicContent != null && (coverThumb = shareMusicContent.getCoverThumb()) != null) {
            return CollectionsKt__CollectionsJVMKt.listOf(new C1746200vQt(coverThumb, null, null, null, null, false, false, null, null, false, null, null, 8190));
        }
        return super.LJIIJ(shareMusicContent);
    }
}
