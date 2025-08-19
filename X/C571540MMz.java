package X;

import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareBaseMixContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareCompilationContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MMz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C571540MMz extends C577040MdP<ShareCompilationContent> {
    @Override // X.C577040MdP
    public int LJIIIZ() {
        return 3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C571540MMz(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 71) {
            return !LJIILL(eachMsg);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100010)) {
            return new C571530MMy(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    public final boolean LJIILL(Message eachMsg) {
        List<UrlModel> awemeCoverList;
        List<UrlModel> awemeCoverList2;
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        ShareBaseMixContent shareBaseMixContent = (ShareBaseMixContent) CommonExtKt.LJJJZ(eachMsg, ShareCompilationContent.class, true);
        if (TextUtils.isEmpty(eachMsg.getContent()) || shareBaseMixContent == null || (awemeCoverList = shareBaseMixContent.getAwemeCoverList()) == null || awemeCoverList.isEmpty() || (awemeCoverList2 = shareBaseMixContent.getAwemeCoverList()) == null || awemeCoverList2.size() < 3) {
            return true;
        }
        return false;
    }

    @Override // X.C577040MdP
    /* renamed from: LJIILJJIL, reason: merged with bridge method [inline-methods] */
    public List<C1746200vQt> LJIIJ(ShareCompilationContent shareCompilationContent) {
        List<UrlModel> listSubList;
        if (shareCompilationContent == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List<UrlModel> awemeCoverList = shareCompilationContent.getAwemeCoverList();
        if (awemeCoverList != null && (listSubList = awemeCoverList.subList(0, 3)) != null) {
            Iterator<T> it = listSubList.iterator();
            while (it.hasNext()) {
                arrayList.add(new C1746200vQt((UrlModel) it.next(), null, null, null, null, false, false, "tag_cover", null, false, null, null, 8062));
            }
        }
        UrlModel cover = shareCompilationContent.getCover();
        if (cover != null) {
            arrayList.add(new C1746200vQt(cover, null, null, null, null, false, false, "tag_avatar", null, false, null, null, 8062));
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }
}
