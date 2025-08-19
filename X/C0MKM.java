package X;

import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.abtest.IMFormatBrandAdEnableSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImAbChatRoomScrollOptimizeV1;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImGifLimitSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.LongPictureLoadUtil;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MKM, reason: invalid class name */
/* loaded from: classes6.dex */
public class C0MKM extends C577040MdP<StoryPictureContent> {
    @Override // X.C577040MdP
    public final int LJIIIZ() {
        return 3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MKM(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
            return new C0MKR(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (IMFormatBrandAdEnableSetting.LIZ(C1723450uqC.LIZ().LJII(eachMsg.getConversationId())) || eachMsg.getMsgType() != 27) {
            return false;
        }
        return true;
    }

    @Override // X.C577040MdP
    public final List LJIIJ(BaseContent baseContent) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        UrlModel url;
        StoryPictureContent storyPictureContent = (StoryPictureContent) baseContent;
        if (!C574620MYv.LIZJ(this.LIZ, false) || CommonExtKt.LJJJLL(this.LIZ) || storyPictureContent == null) {
            return null;
        }
        EncryptUrlModel originUrl = storyPictureContent.getOriginUrl();
        if (originUrl != null && originUrl.hasUrlList(LongPictureLoadUtil.LJ(storyPictureContent, "medium"))) {
            z = true;
        } else {
            z = false;
        }
        if (originUrl != null && originUrl.hasUrlList("")) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (originUrl != null && originUrl.hasUrlList("still")) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean zUserFrescoImPrivateCache = C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache();
        boolean zUserFrescoImEncryptCache = C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache();
        if (storyPictureContent.getType() == 2703) {
            z4 = true;
        } else {
            z4 = false;
        }
        LruCache<String, String> lruCache = C0MGX.LIZ;
        boolean zLJII = C0MGX.LJII(this.LIZ, null, true);
        if (z4) {
            if (ImAbChatRoomScrollOptimizeV1.LIZJ()) {
                url = LJIILJJIL(this.LIZ, "medium");
            } else {
                url = storyPictureContent.getUrl();
            }
            if (url != null && url.getSize() > ImGifLimitSetting.LIZ().LIZLLL() && !(!TextUtils.isEmpty(ImFrescoHelper.LJJII(url, zUserFrescoImPrivateCache, zUserFrescoImEncryptCache))) && !zLJII) {
                if (!z3 || !z2) {
                    return null;
                }
                return CollectionsKt__CollectionsJVMKt.listOf(new C1746200vQt(LJIILJJIL(this.LIZ, "still"), null, null, null, null, zUserFrescoImPrivateCache, zUserFrescoImEncryptCache, null, null, false, null, null, 8094));
            }
            if (ImAbChatRoomScrollOptimizeV1.LIZJ() && originUrl != null && originUrl.hasUrlList("medium")) {
                return CollectionsKt__CollectionsJVMKt.listOf(new C1746200vQt(LJIILJJIL(this.LIZ, "medium"), "gif", null, null, null, zUserFrescoImPrivateCache, zUserFrescoImEncryptCache, null, null, false, null, null, 8092));
            }
            if (!zLJII && !z2) {
                return null;
            }
            return CollectionsKt__CollectionsJVMKt.listOf(new C1746200vQt(LJIILJJIL(this.LIZ, ""), "gif", null, null, null, zUserFrescoImPrivateCache, zUserFrescoImEncryptCache, null, null, false, null, null, 8092));
        }
        if (!zLJII && !z) {
            return null;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new C1746200vQt(LJIILJJIL(this.LIZ, LongPictureLoadUtil.LJ(storyPictureContent, "medium")), null, null, null, null, zUserFrescoImPrivateCache, zUserFrescoImEncryptCache, null, null, false, null, null, 8094));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final UrlModel LJIILJJIL(Message message, String str) {
        UrlModel url;
        StoryPictureContent storyPictureContent = (StoryPictureContent) this.LIZIZ;
        UrlModel url2 = null;
        if (storyPictureContent != null) {
            url = storyPictureContent.getUrl(str);
        } else {
            url = null;
        }
        LruCache<String, String> lruCache = C0MGX.LIZ;
        UrlModel urlModelLJ = C0MGX.LJ(url, C0MGX.LIZLLL((BaseContent) this.LIZIZ, message, true));
        List<String> urlList = urlModelLJ.getUrlList();
        if (urlList != null && !urlList.contains("error_picture_path")) {
            return urlModelLJ;
        }
        if (ImAbChatRoomScrollOptimizeV1.LIZJ()) {
            StoryPictureContent storyPictureContent2 = (StoryPictureContent) this.LIZIZ;
            if (storyPictureContent2 != null) {
                url2 = storyPictureContent2.getUrl(str, true);
            }
        } else {
            StoryPictureContent storyPictureContent3 = (StoryPictureContent) this.LIZIZ;
            if (storyPictureContent3 != null) {
                url2 = storyPictureContent3.getUrl(str);
            }
        }
        return C0MGX.LJ(url2, C0MGX.LIZLLL((BaseContent) this.LIZIZ, message, true));
    }
}
