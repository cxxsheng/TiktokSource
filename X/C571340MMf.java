package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareUserContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MMf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C571340MMf extends C577040MdP<ShareUserContent> {
    @Override // X.C577040MdP
    public final int LJIIIZ() {
        return 3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C571340MMf(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 25 && !LJIILJJIL(eachMsg)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100047)) {
            return new C571330MMe(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    public static boolean LJIILJJIL(Message msg) {
        ShareUserContent shareUserContent;
        List<UrlModel> awemeCoverList;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.isContentEmpty() || (shareUserContent = (ShareUserContent) CommonExtKt.LJJJZ(msg, ShareUserContent.class, true)) == null || shareUserContent.getType() == 2502 || (awemeCoverList = shareUserContent.getAwemeCoverList()) == null || awemeCoverList.isEmpty() || C0G0D.LIZ(shareUserContent.getAwemeCoverList()).size() < 3) {
            return true;
        }
        return false;
    }

    @Override // X.C577040MdP
    public final List LJIIJ(BaseContent baseContent) {
        List<UrlModel> listSubList;
        ShareUserContent shareUserContent = (ShareUserContent) baseContent;
        if (shareUserContent != null) {
            ArrayList arrayList = new ArrayList();
            List<UrlModel> awemeCoverList = shareUserContent.getAwemeCoverList();
            if (awemeCoverList != null && (listSubList = awemeCoverList.subList(0, 3)) != null) {
                for (UrlModel urlModel : listSubList) {
                    Intrinsics.checkNotNull(urlModel);
                    arrayList.add(new C1746200vQt(urlModel, null, null, null, null, false, false, "tag_cover", null, false, null, null, 8062));
                }
            }
            UrlModel avatar = shareUserContent.getAvatar();
            if (avatar != null) {
                arrayList.add(new C1746200vQt(avatar, null, null, null, null, false, false, "tag_avatar", null, false, null, null, 8062));
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return null;
    }
}
