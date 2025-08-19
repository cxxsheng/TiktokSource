package X;

import android.graphics.Bitmap;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.IDUrlModel;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioEmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.service.sub.emoji.XEmojiBiz;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.io.File;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v28, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1730850v28 extends C577040MdP<EmojiContent> {
    @Override // X.C577040MdP
    public final int LJIIIZ() {
        return 3;
    }

    @Override // X.C577040MdP
    /* renamed from: LJIILLIIL, reason: merged with bridge method [inline-methods] */
    public final EmojiContent LJ() {
        EmojiContent emojiContent = (EmojiContent) super.LJ();
        if (emojiContent != null && emojiContent.getType() == 514 && !(emojiContent instanceof AudioEmojiContent)) {
            return C1731120v2Z.LJFF(emojiContent, this.LIZ);
        }
        return emojiContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1730850v28(Message msg) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        return new C574020MWn(injectionAware, this);
    }

    public static Pair LJIIZILJ(EmojiContent content) {
        Intrinsics.checkNotNullParameter(content, "content");
        return C576710Mcs.LIZ(content.getType(), content.getWidth(), content.getHeight());
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() != 5 || LightCameraInteractiveHelper.LJIIIIZZ(eachMsg)) {
            return false;
        }
        return true;
    }

    public final Pair<UrlModel, String> LJIILL(EmojiContent emojiContent) {
        long id;
        String imageType;
        Intrinsics.checkNotNullParameter(emojiContent, "emojiContent");
        if (emojiContent.getSpecialResourceType() == 5 && Intrinsics.areEqual(this.LIZ.getLocalExt().get("animating_status"), "animating")) {
            String displayName = emojiContent.getDisplayName();
            IDUrlModel animateUrl = emojiContent.getAnimateUrl();
            if (animateUrl != null) {
                id = animateUrl.getId();
            } else {
                id = 0;
            }
            IDUrlModel animateUrl2 = emojiContent.getAnimateUrl();
            if (animateUrl2 == null || (imageType = animateUrl2.getImageType()) == null) {
                imageType = "";
            }
            UrlModel localPathUrlModel = emojiContent.getLocalPathUrlModel(displayName, id, imageType);
            if (localPathUrlModel == null) {
                IDUrlModel animateUrl3 = emojiContent.getAnimateUrl();
                if (animateUrl3 != null) {
                    localPathUrlModel = animateUrl3.getUrlModel();
                } else {
                    localPathUrlModel = null;
                }
            }
            return TuplesKt.to(localPathUrlModel, "random");
        }
        if (Intrinsics.areEqual(this.LIZ.getLocalExt().get("animating_status"), "resolved") && emojiContent.getSpecialResourceType() == 5) {
            return TuplesKt.to(emojiContent.getUrl(), "resolved");
        }
        UrlModel localUrl = emojiContent.getLocalUrl(this.LIZ);
        if (localUrl == null) {
            localUrl = emojiContent.getUrl();
        }
        return TuplesKt.to(localUrl, LiveAudienceAvatarConfig.DEFAULT);
    }

    @Override // X.C577040MdP
    /* renamed from: LJIILJJIL, reason: merged with bridge method [inline-methods] */
    public final List<C1746200vQt> LJIIJ(EmojiContent emojiContent) {
        if (emojiContent == null) {
            return null;
        }
        if (emojiContent.getType() == 506) {
            if (new File(C1746310vR4.LIZ(emojiContent.getLightResUrl())).exists()) {
                return null;
            }
            Pair pairLJIIZILJ = LJIIZILJ(emojiContent);
            Pair<UrlModel, String> pairLJIILL = LJIILL(emojiContent);
            UrlModel first = pairLJIILL.getFirst();
            if (first == null) {
                return null;
            }
            return CollectionsKt__CollectionsJVMKt.listOf(new C1746200vQt(first, emojiContent.getImageType(), (Integer) pairLJIIZILJ.getFirst(), (Integer) pairLJIIZILJ.getSecond(), Bitmap.Config.ARGB_8888, false, false, pairLJIILL.getSecond(), null, true, null, null, 7520));
        }
        if (CommonExtKt.LJJJLL(this.LIZ) || XEmojiBiz.LJ(emojiContent)) {
            return null;
        }
        if (CommonExtKt.LJJI(this.LIZ)) {
            String str = this.LIZ.getLocalExt().get("ext_generate_danmu_emoji_local_path");
            if (str != null && new File(str).exists()) {
                return null;
            }
            Pair pairLJIIZILJ2 = LJIIZILJ(emojiContent);
            Pair<UrlModel, String> pairLJIILL2 = LJIILL(emojiContent);
            UrlModel first2 = pairLJIILL2.getFirst();
            if (first2 == null) {
                return null;
            }
            return CollectionsKt__CollectionsJVMKt.listOf(new C1746200vQt(first2, emojiContent.getImageType(), (Integer) pairLJIIZILJ2.getFirst(), (Integer) pairLJIIZILJ2.getSecond(), Bitmap.Config.ARGB_8888, false, false, pairLJIILL2.getSecond(), null, true, null, null, 7520));
        }
        Pair pairLJIIZILJ3 = LJIIZILJ(emojiContent);
        Pair<UrlModel, String> pairLJIILL3 = LJIILL(emojiContent);
        UrlModel first3 = pairLJIILL3.getFirst();
        if (first3 == null) {
            return null;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(new C1746200vQt(first3, emojiContent.getImageType(), (Integer) pairLJIIZILJ3.getFirst(), (Integer) pairLJIIZILJ3.getSecond(), Bitmap.Config.ARGB_8888, false, false, pairLJIILL3.getSecond(), null, true, null, null, 7520));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1730850v28(EmojiContent emojiContent, Message msg) {
        super(msg, emojiContent);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
