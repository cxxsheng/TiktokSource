package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.util.LruCache;
import bytedance.io.BdFileSystem;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.common.utility.io.FileUtils;
import com.bytedance.im.core.model.Attachment;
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
import com.ss.android.ugc.aweme.im.sdk.utils.LongPictureLoadUtil;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MS4, reason: invalid class name */
/* loaded from: classes6.dex */
public class C0MS4 extends C577040MdP<ExchangePictureContent> {
    @Override // X.C577040MdP
    public final int LJIIIZ() {
        return 3;
    }

    @Override // X.C577040MdP, X.C0MXR
    public final Object LJ() {
        ExchangeMediaContent exchangeMediaContent = (ExchangeMediaContent) super.LJ();
        if (exchangeMediaContent != null) {
            exchangeMediaContent.isChangeView = true;
            return exchangeMediaContent;
        }
        return null;
    }

    @Override // X.C577040MdP
    /* renamed from: LJIILIIL */
    public final BaseContent LJ() {
        ExchangeMediaContent exchangeMediaContent = (ExchangeMediaContent) super.LJ();
        if (exchangeMediaContent != null) {
            exchangeMediaContent.isChangeView = true;
            return exchangeMediaContent;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MS4(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100051)) {
            return new C0MSF(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() != 111) {
            return false;
        }
        ExchangeMediaContent exchangeMediaContent = (ExchangeMediaContent) CommonExtKt.LJJJZ(eachMsg, StoryPictureContent.class, true);
        if (C20456814uR.LIZIZ(eachMsg) && ExchangeMediaContentKt.isGroupPFPType(exchangeMediaContent)) {
            return false;
        }
        return !eachMsg.isRecalled();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String LJIILJJIL(Message message) {
        String picturePath = null;
        if (message != null && LIZIZ()) {
            StoryPictureContent storyPictureContent = (StoryPictureContent) this.LIZIZ;
            if (storyPictureContent != null) {
                picturePath = storyPictureContent.getPicturePath(message);
            }
            List<Attachment> attachments = message.getAttachments();
            if (!CollectionUtils.isEmpty(attachments)) {
                String localPath = attachments.get(0).getLocalPath();
                if (C1900090zR6.LJIILL(localPath)) {
                    if (FileUtils.exists(localPath)) {
                        return localPath;
                    }
                } else if (!TextUtils.isEmpty(localPath) && BdFileSystem.isUriExists(C1740710vI2.LIZJ(), Uri.parse(localPath))) {
                    return localPath;
                }
            }
        }
        return picturePath;
    }

    @Override // X.C577040MdP
    /* renamed from: LJIILL, reason: merged with bridge method [inline-methods] */
    public List<C1746200vQt> LJIIJ(ExchangePictureContent exchangePictureContent) {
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
                C1776510wDm c1776510wDmLIZ = C0MS6.LIZ(this.LIZ, CommonExtKt.LJIILIIL(this.LIZ));
                return CollectionsKt__CollectionsJVMKt.listOf(new C1746200vQt(urlModelLJ, null, null, null, Bitmap.Config.RGB_565, C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache(), C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache(), null, c1776510wDmLIZ, false, null, null, 7822));
            }
        }
        return null;
    }
}
