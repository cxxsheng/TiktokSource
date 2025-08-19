package X;

import Y.ARunnableS370S0100000_34;
import android.content.ContentResolver;
import android.net.Uri;
import android.os.Handler;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.RetryUploadItemCenter;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioContent;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;

/* renamed from: X.0vOx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745000vOx extends C1744990vOw {
    public static int p;
    public CallbackRunnable _d_p;
    public final AudioContent k;
    public final Message l;

    /* renamed from: m, reason: collision with root package name */
    public final Handler f3720m;
    public final String n;
    public long o;

    public static void LJJ(ContentResolver contentResolver, Uri uri) {
        if (HeliosOptimize.shouldSkip(240019, contentResolver)) {
            contentResolver.delete(uri, null, null);
            return;
        }
        Object[] objArr = {uri, null, null};
        if (HeliosOptimize.shouldSkip(240019, contentResolver, objArr)) {
            contentResolver.delete(uri, null, null);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;Ljava/lang/String;[Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(2124196963);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(240019, "android/content/ContentResolver", "delete", contentResolver, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            ((Integer) resultPreInvoke.getReturnValue()).intValue();
        } else {
            contentResolver.delete(uri, null, null);
        }
    }

    @Override // X.C1744990vOw
    public final void LJIL(long j) {
        this.o = j;
    }

    @Override // X.C1744990vOw, X.InterfaceC558370LoO
    public final void LIZJ(C558620Lon c558620Lon) {
        super.LIZJ(c558620Lon);
        p++;
        if (RetryUploadItemCenter.LJIIJJI(this, c558620Lon)) {
            return;
        }
        this.l.setMsgStatus(3);
        this.f3720m.post(new ARunnableS370S0100000_34(this, 9));
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        Message message = this.l;
        if (message != null) {
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI(UserBox.TYPE, message.getUuid());
            c1849320y7D.LJJIFFI("conversation_id", this.l.getConversationId());
        }
        C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D2.LJJIFFI("upload_method", LJIILJJIL());
        c1849320y7D2.LJIJJLI(this.o, "upload_duration");
        c1849320y7D2.LJI(Boolean.valueOf(this.d), "is_auto_retry");
        c1849320y7D2.LJJIFFI("upload_type", "rx_uploader");
        c1849320y7D2.LJI(Double.valueOf(C1900090zR6.LJIIJJI(this.h)), "origin_size");
        c1849320y7D2.LJJIFFI("log_extra", this.h);
        if (c558620Lon != null) {
            c1849320y7D2.LJI(c558620Lon.LIZ, "error_stage");
            c1849320y7D2.LJI(c558620Lon.LIZIZ, "error_code");
            c1849320y7D2.LJJIFFI("error_msg", c558620Lon.LIZJ);
            c1849320y7D2.LJJIFFI("error_source", c558620Lon.LIZLLL);
        }
        C1724830usQ.LIZIZ("audio", false, c1849320y7D2);
    }

    @Override // X.C1744990vOw, X.InterfaceC1745070vP4
    public final void LJ(final UrlModel urlModel, final String str) {
        String strRelease;
        super.LJ(urlModel, str);
        RetryUploadItemCenter.LJIIIZ(this);
        if (urlModel.getUrlList() != null && !urlModel.getUrlList().isEmpty()) {
            this.f3720m.post(new Runnable() { // from class: X.0vOv
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:20:0x00bd  */
                /* JADX WARN: Removed duplicated region for block: B:23:0x00f0  */
                /* JADX WARN: Type inference failed for: r1v12 */
                /* JADX WARN: Type inference failed for: r1v13 */
                /* JADX WARN: Type inference failed for: r1v14 */
                /* JADX WARN: Type inference failed for: r1v15, types: [java.io.FileOutputStream] */
                /* JADX WARN: Type inference failed for: r1v17, types: [java.io.File] */
                /* JADX WARN: Type inference failed for: r1v18 */
                /* JADX WARN: Type inference failed for: r1v19 */
                /* JADX WARN: Type inference failed for: r1v20 */
                /* JADX WARN: Type inference failed for: r1v21 */
                /* JADX WARN: Type inference failed for: r1v22 */
                /* JADX WARN: Type inference failed for: r1v23 */
                /* JADX WARN: Type inference failed for: r1v24, types: [java.io.FileOutputStream] */
                /* JADX WARN: Type inference failed for: r1v25 */
                /* JADX WARN: Type inference failed for: r1v27 */
                /* JADX WARN: Type inference failed for: r1v28 */
                /* JADX WARN: Type inference failed for: r1v29 */
                /* JADX WARN: Type inference failed for: r1v30 */
                /* JADX WARN: Type inference failed for: r1v31, types: [X.0iyY, java.io.FileOutputStream, java.io.OutputStream] */
                /* JADX WARN: Type inference failed for: r1v32, types: [java.io.File] */
                /* JADX WARN: Type inference failed for: r1v33 */
                /* JADX WARN: Type inference failed for: r1v34 */
                /* JADX WARN: Type inference failed for: r4v27, types: [android.content.Context] */
                /* JADX WARN: Type inference failed for: r4v28, types: [android.content.ContentResolver] */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws java.lang.Throwable {
                    /*
                        Method dump skipped, instructions count: 528
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1744980vOv.run():void");
                }
            });
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" audio upload success, url is null ");
        if (this.l != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.l.getMsgId());
            sb2.append(", ");
            sb2.append(this.l.getConversationId());
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        String strRelease2 = StringBuilderCache.release(sb);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("log_message_audio_error");
        sb3.append(strRelease2);
        CrashlyticsWrapper.log(StringBuilderCache.release(sb3));
        C558610Lom c558610Lom = new C558610Lom(3);
        c558610Lom.LIZ(-13L);
        C558620Lon c558620Lon = c558610Lom.LIZ;
        c558620Lon.LIZLLL = "MessageAudioUploadItem onComplete";
        LIZJ(c558620Lon);
    }

    public C1745000vOx(TransmitHandler transmitHandler, AudioContent audioContent, Message message) {
        String strLJIIJ;
        this.f3720m = transmitHandler;
        this.k = audioContent;
        this.l = message;
        this.a = C1744820vOf.LJIJJ(message);
        List<Attachment> attachments = message.getAttachments();
        if (attachments != null && attachments.size() > 0) {
            Attachment attachment = attachments.get(0);
            if (C1900090zR6.LJIILL(attachment.getLocalPath())) {
                strLJIIJ = attachment.getLocalPath();
            } else {
                strLJIIJ = C1900090zR6.LJIIJ(C1740710vI2.LIZJ(), attachment.getLocalPath());
            }
        } else {
            strLJIIJ = null;
        }
        this.h = strLJIIJ;
        this.n = C1745010vOy.LJ(message);
    }
}
