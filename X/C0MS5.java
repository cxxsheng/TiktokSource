package X;

import android.graphics.Bitmap;
import android.util.LruCache;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContentKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangePictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.story.changepicturre.GroupPFPHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.LongPictureLoadUtil;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MS5, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MS5 extends C0MS4 {
    @Override // X.C0MS4, X.C577040MdP
    public final /* bridge */ /* synthetic */ List LJIIJ(BaseContent baseContent) {
        return LJIIJ((ExchangePictureContent) baseContent);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MS5(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MS4, com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100054)) {
            return new C0MSE(injectionAware, this);
        }
        return super.LJI(injectionAware);
    }

    @Override // X.C0MS4, X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 111) {
            ExchangeMediaContent exchangeMediaContent = (ExchangeMediaContent) CommonExtKt.LJJJZ(eachMsg, StoryPictureContent.class, true);
            if (C20456814uR.LIZIZ(eachMsg) && ExchangeMediaContentKt.isGroupPFPType(exchangeMediaContent) && !eachMsg.isRecalled()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C0MS4
    /* renamed from: LJIILL */
    public final List<C1746200vQt> LJIIJ(ExchangePictureContent exchangePictureContent) {
        boolean z;
        String strLJIILJJIL;
        if (exchangePictureContent == null || CommonExtKt.LJJJLL(this.LIZ)) {
            return null;
        }
        EncryptUrlModel originUrl = exchangePictureContent.getOriginUrl();
        if (originUrl != null && originUrl.hasUrlList(LongPictureLoadUtil.LJ(exchangePictureContent, "medium"))) {
            z = true;
        } else {
            z = false;
        }
        if (C0MGX.LJI(this.LIZ, null, true, 2) || z) {
            UrlModel url = exchangePictureContent.getUrl(LongPictureLoadUtil.LJ(exchangePictureContent, "medium"));
            if (C558560Loh.LIZ()) {
                LruCache<String, String> lruCache = C0MGX.LIZ;
                strLJIILJJIL = C0MGX.LIZLLL(exchangePictureContent, this.LIZ, true);
            } else {
                strLJIILJJIL = LJIILJJIL(this.LIZ);
            }
            UrlModel urlModelLJ = C0MGX.LJ(url, strLJIILJJIL);
            if (urlModelLJ != null) {
                GroupPFPHelper groupPFPHelper = GroupPFPHelper.a;
                C1776510wDm c1776510wDmLIZ = C0MS6.LIZ(this.LIZ, GroupPFPHelper.LJIIIIZZ(this.LIZ));
                return CollectionsKt__CollectionsJVMKt.listOf(new C1746200vQt(urlModelLJ, null, null, null, Bitmap.Config.RGB_565, C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache(), C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache(), null, c1776510wDmLIZ, false, null, null, 7822));
            }
        }
        return null;
    }
}
