package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MKz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C571020MKz extends C577040MdP<ShareWebContent> {
    @Override // X.C577040MdP
    public int LJIIIZ() {
        return 3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C571020MKz(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public static boolean LJIILL(ShareWebContent shareWebContent) {
        if (shareWebContent != null && shareWebContent.getAweType() == 2606) {
            return true;
        }
        return false;
    }

    public static boolean LJIILLIIL(ShareWebContent shareWebContent) {
        if (shareWebContent != null && shareWebContent.getAweType() == 2605) {
            return true;
        }
        return false;
    }

    public static boolean LJIIZILJ(ShareWebContent shareWebContent) {
        if (shareWebContent != null && shareWebContent.getAweType() == 2604 && shareWebContent.getImExtra() != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100042)) {
            return new C0ML0(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() != 26) {
            return false;
        }
        ShareWebContent shareWebContent = (ShareWebContent) CommonExtKt.LJJJZ(eachMsg, ShareWebContent.class, false);
        if (LJIIZILJ(shareWebContent) || LJIILLIIL(shareWebContent) || LJIILL(shareWebContent)) {
            return false;
        }
        return true;
    }

    @Override // X.C577040MdP
    /* renamed from: LJIILJJIL, reason: merged with bridge method [inline-methods] */
    public List<C1746200vQt> LJIIJ(ShareWebContent shareWebContent) {
        String image;
        String bgUrl;
        if (shareWebContent == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (shareWebContent.getAweType() != 0 && (bgUrl = shareWebContent.getBgUrl()) != null) {
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(bgUrl));
            arrayList.add(new C1746200vQt(urlModel, null, null, null, null, false, false, "bgUrl", null, false, null, null, 8062));
        }
        boolean zAreEqual = Intrinsics.areEqual(this.LIZ.getLocalExtValue("web_icon_404"), ProfileManager.VERSION);
        if (!TextUtils.isEmpty(shareWebContent.getImage()) && !zAreEqual && (image = shareWebContent.getImage()) != null) {
            UrlModel urlModel2 = new UrlModel();
            urlModel2.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(image));
            arrayList.add(new C1746200vQt(urlModel2, null, null, null, null, false, false, "image", null, false, null, null, 8062));
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }
}
