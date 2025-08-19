package X;

import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMusicContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MKK, reason: invalid class name */
/* loaded from: classes6.dex */
public class C0MKK extends C577040MdP<ShareMusicContent> {
    @Override // X.C577040MdP
    public int LJIIIZ() {
        return 3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MKK(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 22) {
            return !LJIILL(eachMsg);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100013)) {
            return new C570560MJf(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    public static boolean LJIILL(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ShareMusicContent shareMusicContent = (ShareMusicContent) CommonExtKt.LJJJZ(msg, ShareMusicContent.class, true);
        if (shareMusicContent == null || CollectionUtils.isEmpty(shareMusicContent.getAwemeCoverList()) || C0G0D.LIZ(shareMusicContent.getAwemeCoverList()).size() < 3) {
            return true;
        }
        return false;
    }

    @Override // X.C577040MdP
    /* renamed from: LJIILJJIL, reason: merged with bridge method [inline-methods] */
    public List<C1746200vQt> LJIIJ(ShareMusicContent shareMusicContent) {
        List<UrlModel> listSubList;
        if (shareMusicContent == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List<UrlModel> awemeCoverList = shareMusicContent.getAwemeCoverList();
        if (awemeCoverList != null && (listSubList = awemeCoverList.subList(0, 3)) != null) {
            for (UrlModel urlModel : listSubList) {
                Intrinsics.checkNotNull(urlModel);
                arrayList.add(new C1746200vQt(urlModel, null, null, null, null, false, false, null, null, false, null, null, 8190));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }
}
