package X;

import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.inline.IInlineManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.OnlyPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.ref.model.MsgRefInfoWrapper;
import com.ss.android.ugc.aweme.im.sdk.utils.LongPictureLoadUtil;
import com.ss.android.ugc.aweme.im.service.model.ImageUploadLogParams;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vNw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1744370vNw extends C1744380vNx {
    public static final C1744400vNz LJI = new AbstractC1744410vO0<C1744370vNw>() { // from class: X.0vNz
        @Override // X.AbstractC1744410vO0
        public final C1744370vNw LIZ() {
            return new C1744370vNw();
        }
    };
    public final HashMap<String, Integer> LJFF;

    public static C1744370vNw LJII() {
        return LJI.LIZIZ();
    }

    public C1744370vNw() {
        int i = C1744430vO2.LIZ;
        IInlineManager.LIZ.getClass();
        IInlineManager.Companion.LIZIZ.getValue();
        this.LJFF = new HashMap<>();
    }

    @Override // X.C1744380vNx
    public final void LIZIZ() {
        super.LIZIZ();
        C1744750vOY c1744750vOYLJFF = C1744750vOY.LJFF();
        LinkedBlockingQueue<RunnableC1744890vOm> linkedBlockingQueue = c1744750vOYLJFF.LIZIZ;
        if (linkedBlockingQueue != null) {
            linkedBlockingQueue.clear();
        }
        HashMap<String, RunnableC1744890vOm> map = c1744750vOYLJFF.LIZJ;
        if (map != null) {
            Iterator<RunnableC1744890vOm> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().LJIIIIZZ();
            }
            c1744750vOYLJFF.LIZJ.clear();
        }
    }

    public final void LJIIIZ(Message message) {
        if (message == null) {
            return;
        }
        String strLJIJJ = C1744820vOf.LJIJJ(message);
        if (message.getMsgType() == 2) {
            C1744710vOU c1744710vOU = (C1744710vOU) this.LIZJ.get(strLJIJJ);
            if (c1744710vOU != null) {
                c1744710vOU.LJIL(null);
                return;
            }
            return;
        }
        if (!C1729600v07.LJJJIL(message)) {
            return;
        }
        C1744450vO4.LJFF.LJIIIZ(message);
        C1744820vOf c1744820vOf = (C1744820vOf) this.LIZJ.get(strLJIJJ);
        if (c1744820vOf == null) {
            return;
        }
        c1744820vOf.f = null;
    }

    public final void LJIIJ(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (this.LJFF.containsKey(str)) {
                Integer num = this.LJFF.get(str);
                if (num != null) {
                    this.LJFF.put(str, Integer.valueOf(num.intValue() + 1));
                    return;
                }
                return;
            }
            this.LJFF.put(str, 1);
        }
    }

    public static String LJI(BaseContent baseContent) {
        if (baseContent == null) {
            return null;
        }
        if (baseContent instanceof SharePoiContent) {
            UrlModel mapUrl = ((SharePoiContent) baseContent).getMapUrl();
            if (mapUrl == null || TextUtils.isEmpty(mapUrl.getUri()) || !mapUrl.getUri().startsWith("file://")) {
                return null;
            }
            return mapUrl.getUri().substring(7);
        }
        if (baseContent instanceof OnlyPictureContent) {
            OnlyPictureContent onlyPictureContent = (OnlyPictureContent) baseContent;
            UrlModel url = onlyPictureContent.getUrl();
            if (url != null && (url.getUri() == null || !url.getUri().startsWith("file://"))) {
                return null;
            }
            return onlyPictureContent.getPicturePath();
        }
        if (baseContent instanceof StoryPictureContent) {
            StoryPictureContent storyPictureContent = (StoryPictureContent) baseContent;
            if (storyPictureContent.getUrl() != null) {
                return null;
            }
            return storyPictureContent.getPicturePath(null);
        }
        if (!(baseContent instanceof ShareWebContent) || IMInternalProxy.get().getExperimentService() == null || !IMInternalProxy.get().getExperimentService().LJJIJLIJ()) {
            return null;
        }
        return ((ShareWebContent) baseContent).getImLocalImage();
    }

    @Override // X.C1744380vNx
    public final C1744820vOf LIZJ(Message message, BaseContent baseContent) {
        if (baseContent instanceof OnlyPictureContent) {
            return new C1737380vCf(this.LIZ, (OnlyPictureContent) baseContent, message);
        }
        if (baseContent instanceof StoryPictureContent) {
            return new C1744690vOS(this.LIZ, (StoryPictureContent) baseContent, message);
        }
        return null;
    }

    public final void LJ(Message message, InterfaceC558330LoK uploadCallback) {
        String strLJIJJ = C1744820vOf.LJIJJ(message);
        if (message.getMsgType() == 2) {
            C1744710vOU c1744710vOU = (C1744710vOU) this.LIZJ.get(strLJIJJ);
            if (c1744710vOU != null) {
                c1744710vOU.LJIL(uploadCallback);
                return;
            }
            return;
        }
        if (!C1729600v07.LJJJIL(message)) {
            return;
        }
        C1744450vO4 c1744450vO4 = C1744450vO4.LJFF;
        c1744450vO4.getClass();
        Intrinsics.checkNotNullParameter(uploadCallback, "uploadCallback");
        c1744450vO4.LJ(message, uploadCallback);
        C1744820vOf c1744820vOf = (C1744820vOf) this.LIZJ.get(strLJIJJ);
        if (c1744820vOf == null) {
            return;
        }
        c1744820vOf.f = uploadCallback;
    }

    public final void LJIIIIZZ(StoryPictureContent storyPictureContent, InterfaceC558330LoK interfaceC558330LoK) {
        String str;
        C1744690vOS c1744690vOS = new C1744690vOS(this.LIZ, storyPictureContent, null);
        c1744690vOS.f = interfaceC558330LoK;
        HashMap<String, String> map = storyPictureContent.logParams;
        if (map != null && (str = map.get("upload_method")) != null) {
            c1744690vOS.g = new ImageUploadLogParams(str, "", null, null, null, null);
        }
        c1744690vOS.e = System.currentTimeMillis();
        LIZ(c1744690vOS);
    }

    public static void LJFF(String str, List list, boolean z, long j, MsgRefInfoWrapper msgRefInfoWrapper, InterfaceC1709990uUU interfaceC1709990uUU, Map map) {
        long sendStartTime = j;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PhotoParam photoParam = (PhotoParam) it.next();
            C1744750vOY.LJFF().getClass();
            StoryPictureContent storyPictureContentLIZIZ = C1744750vOY.LIZIZ(photoParam, z);
            if (storyPictureContentLIZIZ != null) {
                if (C558560Loh.LIZ() && C1745420vPd.LJIJI(photoParam.getWidth(), photoParam.getHeight())) {
                    String str2 = LongPictureLoadUtil.LIZ;
                    LongPictureLoadUtil.LJIIJ(photoParam, "doSendEncryptMessage");
                }
                if (photoParam.getSendStartTime() > 0) {
                    sendStartTime = photoParam.getSendStartTime();
                }
                LJIIJJI(str, storyPictureContentLIZIZ, photoParam, z, sendStartTime, msgRefInfoWrapper, interfaceC1709990uUU, map);
            }
        }
    }

    public static void LJIIJJI(String str, StoryPictureContent storyPictureContent, PhotoParam photoParam, boolean z, long j, MsgRefInfoWrapper msgRefInfoWrapper, InterfaceC1709990uUU interfaceC1709990uUU, Map map) {
        C1744450vO4.LJFF.getClass();
        String strLJI = C1744450vO4.LJI(photoParam, storyPictureContent, null);
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendPictureFindLocalCached start uploadMethod ");
        sb.append(strLJI);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        IMLog2.LJIIJ(iMModuleTag, "sendPictureFindLocalCached start new send ", null);
        C1744450vO4.LJIIJ(str, storyPictureContent, photoParam, z, j, msgRefInfoWrapper, interfaceC1709990uUU, null, null, map, null);
    }
}
