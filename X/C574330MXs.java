package X;

import android.graphics.Bitmap;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareStickerContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MXs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C574330MXs extends C577040MdP<ShareStickerContent> {
    @Override // X.C577040MdP
    public int LJIIIZ() {
        return 3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C574330MXs(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 72) {
            return !LJIILL(eachMsg);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100045)) {
            return new C574320MXr(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    public final boolean LJIILL(Message msg) {
        List<UrlModel> awemeCoverList;
        List<UrlModel> awemeCoverList2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        ShareStickerContent shareStickerContent = (ShareStickerContent) CommonExtKt.LJJJZ(msg, ShareStickerContent.class, true);
        if (msg.isContentEmpty() || shareStickerContent == null || (awemeCoverList = shareStickerContent.getAwemeCoverList()) == null || awemeCoverList.isEmpty() || (awemeCoverList2 = shareStickerContent.getAwemeCoverList()) == null || awemeCoverList2.size() < 3) {
            return true;
        }
        return false;
    }

    @Override // X.C577040MdP
    /* renamed from: LJIILJJIL, reason: merged with bridge method [inline-methods] */
    public List<C1746200vQt> LJIIJ(ShareStickerContent shareStickerContent) {
        List<UrlModel> listSubList;
        if (shareStickerContent == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        List<UrlModel> awemeCoverList = shareStickerContent.getAwemeCoverList();
        if (awemeCoverList != null && (listSubList = awemeCoverList.subList(0, 3)) != null) {
            Iterator<T> it = listSubList.iterator();
            while (it.hasNext()) {
                arrayList.add(new C1746200vQt((UrlModel) it.next(), null, null, null, null, false, false, "tag_cover", null, false, null, null, 8062));
            }
        }
        UrlModel cover = shareStickerContent.getCover();
        if (cover != null) {
            arrayList.add(new C1746200vQt(cover, null, null, null, Bitmap.Config.ARGB_8888, false, false, "tag_avatar", null, false, null, null, 8046));
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }
}
