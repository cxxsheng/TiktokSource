package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLocationContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vCC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737090vCC extends C1744710vOU {
    public CallbackRunnable _d_p;
    public final Message l;

    /* renamed from: m, reason: collision with root package name */
    public final ShareLocationContent f3710m;
    public final TransmitHandler n;

    @Override // X.C1744710vOU, X.InterfaceC558370LoO
    public final void LIZJ(C558620Lon c558620Lon) {
        super.LIZJ(c558620Lon);
        this.l.setMsgStatus(3);
        this.n.post(new Runnable() { // from class: X.0vCB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Message message = this.a.l;
                UpdateMessageParam.LJIIIIZZ.getClass();
                C1736770vBg.LIZ(message, null, null, UpdateMessageParam.LJIIIZ);
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error: ");
        sb.append(this.l);
        IMLog.e("im_share_location", StringBuilderCache.release(sb));
    }

    public C1737090vCC(Message message, ShareLocationContent locationContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(locationContent, "locationContent");
        this.l = message;
        this.f3710m = locationContent;
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "LocationImageUploadItem_<init>_handler");
        this.n = transmitHandler;
    }

    @Override // X.C1744710vOU, X.InterfaceC558330LoK
    public final void LJIILL(UrlModel urlModel, String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upload complete: ");
        sb.append(urlModel);
        IMLog.i("im_share_location", StringBuilderCache.release(sb));
        ShareLocationContent.CoverInfo coverInfo = new ShareLocationContent.CoverInfo();
        coverInfo.setResourceUrl(urlModel);
        this.f3710m.setCoverInfo(coverInfo);
        this.l.setContent(GsonUtil.LJIIJJI(this.f3710m));
        C1736770vBg.LJIL(this.l);
    }
}
