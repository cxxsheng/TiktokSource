package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryPictureContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StoryVideoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.service.model.ImageUploadLogParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: X.0vNx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1744380vNx extends C1745190vPG {
    public C1744820vOf LIZJ(Message message, BaseContent baseContent) {
        return null;
    }

    public C1744380vNx() {
        this.LJ = "upload_thread";
    }

    public void LIZIZ() {
        LinkedBlockingQueue<RunnableC1744890vOm> linkedBlockingQueue = this.LIZIZ;
        if (linkedBlockingQueue != null) {
            linkedBlockingQueue.clear();
        }
        HashMap<String, RunnableC1744890vOm> map = this.LIZJ;
        if (map != null) {
            Iterator<RunnableC1744890vOm> it = map.values().iterator();
            while (it.hasNext()) {
                it.next().LJIIIIZZ();
            }
            this.LIZJ.clear();
        }
    }

    public final void LIZLLL(Message message, BaseContent baseContent, long j, ImageUploadLogParams imageUploadLogParams) {
        if (message != null && baseContent != null) {
            if (C539450Kyy.LIZLLL(message)) {
                if (baseContent instanceof StoryPictureContent) {
                    ((StoryPictureContent) baseContent).setOnceView(true);
                } else if (baseContent instanceof StoryVideoContent) {
                    ((StoryVideoContent) baseContent).setOnceView(true);
                } else if (baseContent instanceof TextContent) {
                    ((TextContent) baseContent).setIsOnceView(true);
                }
            } else if ((CommonExtKt.LJIJI(message) || CommonExtKt.LJIJJ(message)) && (baseContent instanceof ExchangeMediaContent)) {
                ((ExchangeMediaContent) baseContent).isChangeView = true;
            }
            C1744820vOf c1744820vOfLIZJ = LIZJ(message, baseContent);
            if (c1744820vOfLIZJ != null) {
                c1744820vOfLIZJ.e = j;
                c1744820vOfLIZJ.g = imageUploadLogParams;
                LIZ(c1744820vOfLIZJ);
                return;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("realSend with uploadItem is null msg = ");
                sb.append(message);
                IMLog.LIZJ(StringBuilderCache.release(sb));
                return;
            }
        }
        IMLog.LIZJ("realSend chatMessage or baseContent is null ");
    }
}
