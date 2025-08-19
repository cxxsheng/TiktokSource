package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EncryptedVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;

/* renamed from: X.0vQf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746060vQf {
    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final double LIZ(com.bytedance.im.core.model.Message r4) {
        /*
            r3 = 0
            if (r4 == 0) goto L1b
            java.lang.Object r2 = r4.getContentObj()
            r1 = 1
            if (r2 != 0) goto L14
            com.ss.android.ugc.aweme.im.internal.IChatRoomService r0 = X.C1754270vdu.LIZIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r2 = r0.LJLIL(r4, r1)
            if (r2 == 0) goto L18
        L14:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
            if (r0 == 0) goto L19
        L18:
            r3 = r2
        L19:
            com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r3 = (com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent) r3
        L1b:
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent
            if (r0 == 0) goto L3e
            com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent r3 = (com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent) r3
            com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel r0 = r3.getOriginUrl()
            if (r0 == 0) goto L4d
            long r2 = r0.getSize()
        L2b:
            float r1 = (float) r2
            r0 = 1048576(0x100000, float:1.469368E-39)
            float r0 = (float) r0
            float r1 = r1 / r0
            double r0 = (double) r1
            r2 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r0 = r0 * r2
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            double r0 = (double) r0
            double r0 = r0 / r2
            return r0
        L3e:
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent
            if (r0 == 0) goto L4d
            X.0vaF r0 = X.C1752010vaG.LJII(r4)
            if (r0 == 0) goto L4d
            long r2 = r0.LIZJ()
            goto L2b
        L4d:
            r2 = 0
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1746060vQf.LIZ(com.bytedance.im.core.model.Message):double");
    }

    public static final void LIZIZ(Message message) {
        BaseContent baseContent;
        String sourceMD5;
        String tosKey = null;
        if (message != null) {
            Object contentObj = message.getContentObj();
            if ((contentObj != null || (contentObj = C1754270vdu.LIZIZ().LJLIL(message, true)) != null) && !(contentObj instanceof BaseContent)) {
                contentObj = null;
            }
            baseContent = (BaseContent) contentObj;
        } else {
            baseContent = null;
        }
        if (baseContent instanceof StoryPictureContent) {
            UrlModel url = ((StoryPictureContent) baseContent).getUrl();
            if (url != null) {
                url.getFileHash();
                return;
            }
            return;
        }
        if (!(baseContent instanceof StoryVideoContent)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        StoryVideoContent storyVideoContent = (StoryVideoContent) baseContent;
        EncryptedVideoContent video = storyVideoContent.getVideo();
        if (video != null) {
            sourceMD5 = video.getSourceMD5();
        } else {
            sourceMD5 = null;
        }
        sb.append(sourceMD5);
        sb.append('_');
        EncryptedVideoContent video2 = storyVideoContent.getVideo();
        if (video2 != null) {
            tosKey = video2.getTosKey();
        }
        sb.append(tosKey);
        StringBuilderCache.release(sb);
    }
}
