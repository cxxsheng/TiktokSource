package X;

import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareChallengeContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MK7, reason: invalid class name */
/* loaded from: classes6.dex */
public class C0MK7 extends C577040MdP<ShareChallengeContent> {
    @Override // X.C577040MdP
    public final int LJIIIZ() {
        return 3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MK7(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 19 && !LJIILJJIL(eachMsg)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100008)) {
            return new C570650MJo(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    public static boolean LJIILJJIL(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ShareChallengeContent shareChallengeContent = (ShareChallengeContent) CommonExtKt.LJJJZ(msg, ShareChallengeContent.class, true);
        if (msg.isContentEmpty() || shareChallengeContent == null || CollectionUtils.isEmpty(shareChallengeContent.getCoverUrl()) || C0G0D.LIZ(shareChallengeContent.getCoverUrl()).size() < 3) {
            return true;
        }
        return false;
    }

    @Override // X.C577040MdP
    public final List LJIIJ(BaseContent baseContent) {
        List<UrlModel> listSubList;
        ShareChallengeContent shareChallengeContent = (ShareChallengeContent) baseContent;
        if (shareChallengeContent != null) {
            ArrayList arrayList = new ArrayList();
            List<UrlModel> coverUrl = shareChallengeContent.getCoverUrl();
            if (coverUrl != null && (listSubList = coverUrl.subList(0, 3)) != null) {
                for (UrlModel urlModel : listSubList) {
                    Intrinsics.checkNotNull(urlModel);
                    arrayList.add(new C1746200vQt(urlModel, null, null, null, null, false, false, null, null, false, null, null, 8190));
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }
}
