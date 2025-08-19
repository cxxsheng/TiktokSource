package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService;
import com.ss.android.ugc.aweme.im.share.impl.IMShareSLOServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y4Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847680y4Z implements IIMShareSLOService {
    public static final C1847680y4Z LIZIZ = new C1847680y4Z();
    public final /* synthetic */ IIMShareSLOService LIZ;

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    public final void LIZ(boolean z, Integer num, SharePackage sharePackage, String str, Integer num2, List<? extends IMContact> list) {
        this.LIZ.LIZ(z, num, sharePackage, str, num2, list);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    public final void LIZIZ(Aweme aweme, String str, String str2) {
        this.LIZ.LIZIZ(aweme, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    public final void LIZJ(int i, String enterFrom, boolean z, String str, List<String> list, Boolean bool) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ.LIZJ(i, enterFrom, z, str, list, bool);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    public final void LIZLLL(int i, String enterFrom, String buttonType, int i2, Boolean bool) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        this.LIZ.LIZLLL(i, enterFrom, buttonType, i2, bool);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    public final boolean LJ(String str) {
        return this.LIZ.LJ(str);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    public final boolean LJFF(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        return this.LIZ.LJFF(token);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    public final InterfaceC1847200y3n LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    public final boolean LJII(Integer num, BaseContent baseContent) {
        return this.LIZ.LJII(num, baseContent);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    public final boolean LJIIIIZZ(Exception exc, String str, FeedParam feedParam) {
        return this.LIZ.LJIIIIZZ(exc, str, feedParam);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    public final void LJIIIZ(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        this.LIZ.LJIIIZ(token);
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    public final IImShareCallback LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.im.share.api.IIMShareSLOService
    public final void LJIIJJI(String str, String str2, String str3, Message message, Boolean bool, String str4, String msgType) {
        Intrinsics.checkNotNullParameter(msgType, "msgType");
        this.LIZ.LJIIJJI(str, str2, str3, message, bool, str4, msgType);
    }

    public C1847680y4Z() {
        IIMShareSLOService iIMShareSLOServiceLJIIL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IIMShareSLOService.class, false);
        if (serviceFromMap != null) {
            iIMShareSLOServiceLJIIL = (IIMShareSLOService) serviceFromMap;
        } else {
            iIMShareSLOServiceLJIIL = IMShareSLOServiceImpl.LJIIL();
        }
        this.LIZ = iIMShareSLOServiceLJIIL;
    }
}
