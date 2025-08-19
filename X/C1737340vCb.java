package X;

import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.RetryUploadItemCenter;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vCb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737340vCb extends C1744710vOU {
    public static int o;
    public CallbackRunnable _d_p;
    public final Handler l;

    /* renamed from: m, reason: collision with root package name */
    public final EmojiContent f3711m;
    public final Message n;

    @Override // X.C1744710vOU, X.InterfaceC558370LoO
    public final void LIZJ(C558620Lon c558620Lon) {
        super.LIZJ(c558620Lon);
        o++;
        if (RetryUploadItemCenter.LJIIJJI(this, c558620Lon)) {
            return;
        }
        final Message message = this.n;
        if (message != null) {
            message.setMsgStatus(3);
            this.l.post(new Runnable() { // from class: X.0vCc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1736770vBg.LIZ(message, null, null, null);
                }
            });
        }
        C1724700usD.LJIJJ(this.n);
    }

    @Override // X.C1744710vOU
    public final void LJJ(UrlModel urlModel, String str) {
        List<String> urlList = urlModel.getUrlList();
        if (urlList != null && !urlList.isEmpty()) {
            urlModel.setWidth(300);
            urlModel.setHeight(300);
            ConcurrentHashMap<String, ImResCacheModel> concurrentHashMap = C525130Kbs.LIZ;
            C525130Kbs.LJ(1, urlModel, Boolean.TRUE, str);
            this.f3711m.setUrl(urlModel);
            try {
                final Message message = this.n;
                if (message != null) {
                    message.setContent(GsonUtil.LJIIJJI(this.f3711m));
                    this.l.post(new Runnable() { // from class: X.0vCd
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1736770vBg.LJIL(message);
                        }
                    });
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.em.mes40", "usu", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
            LJIILL(urlModel, str, true);
        }
    }

    @Override // X.C1744710vOU, X.InterfaceC558330LoK
    public final void LJIILL(UrlModel urlModel, String str, boolean z) {
        super.LJIILL(urlModel, str, z);
        RetryUploadItemCenter.LJIIIZ(this);
    }

    public C1737340vCb(TransmitHandler handler, EmojiContent gifContent, Message message, String uploadPath) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(gifContent, "gifContent");
        Intrinsics.checkNotNullParameter(uploadPath, "uploadPath");
        this.l = handler;
        this.f3711m = gifContent;
        this.n = message;
        this.h = uploadPath;
        this.a = C1744820vOf.LJIJJ(message);
    }
}
