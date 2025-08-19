package X;

import Y.ARunnableS370S0100000_34;
import android.os.Handler;
import android.util.LruCache;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.RetryUploadItemCenter;
import com.ss.android.ugc.aweme.im.sdk.chat.model.OnlyPictureContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0vCf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1737380vCf extends C1744710vOU {
    public static int p;
    public CallbackRunnable _d_p;
    public final Handler l;

    /* renamed from: m, reason: collision with root package name */
    public final OnlyPictureContent f3712m;
    public final Message n;
    public long o;

    @Override // X.C1744710vOU
    public final void LJIJJLI(long j) {
        this.o = j;
    }

    @Override // X.C1744710vOU, X.InterfaceC558370LoO
    public final void LIZJ(C558620Lon c558620Lon) {
        super.LIZJ(c558620Lon);
        p++;
        if (RetryUploadItemCenter.LJIIJJI(this, c558620Lon)) {
            return;
        }
        this.n.setMsgStatus(3);
        this.l.post(new ARunnableS370S0100000_34(this, 12));
        C1724700usD.LJIJJ(this.n);
    }

    @Override // X.C1744710vOU
    public final void LJJ(UrlModel urlModel, String str) {
        if (urlModel.getUrlList() != null && !urlModel.getUrlList().isEmpty()) {
            this.f3712m.setUrl(urlModel);
            this.n.setContent(GsonUtil.LJIIJJI(this.f3712m));
            LruCache<String, C1744800vOd> lruCache = C1727060uw1.LIZ;
            C1744800vOd c1744800vOdLIZ = C1727060uw1.LIZ(this.n.getUuid());
            c1744800vOdLIZ.LIZ = Long.valueOf(this.e);
            c1744800vOdLIZ.LJ = Long.valueOf(this.o);
            c1744800vOdLIZ.LJIILJJIL = this.d;
            if (c1744800vOdLIZ.LIZ != null) {
                c1744800vOdLIZ.LJFF = Long.valueOf(System.currentTimeMillis() - c1744800vOdLIZ.LIZ.longValue());
                Long l = c1744800vOdLIZ.LIZIZ;
                if (l != null && l.longValue() > c1744800vOdLIZ.LIZ.longValue()) {
                    c1744800vOdLIZ.LIZJ = Long.valueOf(c1744800vOdLIZ.LIZIZ.longValue() - c1744800vOdLIZ.LIZ.longValue());
                }
            }
            c1744800vOdLIZ.LJI = Double.valueOf(C1900090zR6.LJIIJJI(str));
            c1744800vOdLIZ.LJII = Double.valueOf(C1900090zR6.LJIIJJI(this.f3712m.getPicturePath()));
            C1727060uw1.LIZJ(this.n.getUuid(), c1744800vOdLIZ);
            this.l.post(new ARunnableS370S0100000_34(this, 13));
            LJIILL(urlModel, str, true);
        }
    }

    @Override // X.C1744710vOU, X.InterfaceC558330LoK
    public final void LJIILL(UrlModel urlModel, String str, boolean z) {
        super.LJIILL(urlModel, str, z);
        RetryUploadItemCenter.LJIIIZ(this);
    }

    public C1737380vCf(TransmitHandler transmitHandler, OnlyPictureContent onlyPictureContent, Message message) {
        this.l = transmitHandler;
        this.f3712m = onlyPictureContent;
        if (C1900090zR6.LJIILL(onlyPictureContent.getPicturePath())) {
            this.h = onlyPictureContent.getPicturePath();
        } else {
            this.h = C1900090zR6.LJIIJ(C1740710vI2.LIZJ(), onlyPictureContent.getPicturePath());
        }
        if (!onlyPictureContent.isSendRaw() && C1900090zR6.LIZIZ(onlyPictureContent.getCompressPath())) {
            this.h = onlyPictureContent.getCompressPath();
        }
        this.n = message;
        this.a = C1744820vOf.LJIJJ(message);
    }
}
