package X;

import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.shopping.anchorv4.dto.business.ComponentDTO;
import com.bytedance.android.shopping.anchorv4.dto.business.VO;
import com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentDisplay;
import com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentMeta;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320560Cah {
    public static C319100CWb LIZIZ(ComponentDTO componentDTO) {
        Object obj;
        JsonObject display;
        JsonObject meta;
        Intrinsics.checkNotNullParameter(componentDTO, "componentDTO");
        Object obj2 = null;
        try {
            C319100CWb c319100CWb = new C319100CWb(0);
            VO vo = componentDTO.getVo();
            if (vo != null) {
                display = vo.getDisplay();
            } else {
                display = null;
            }
            c319100CWb.b = (AnchorV4CommentDisplay) GsonUtil.fromJson(display, AnchorV4CommentDisplay.class);
            VO vo2 = componentDTO.getVo();
            if (vo2 != null) {
                meta = vo2.getMeta();
            } else {
                meta = null;
            }
            c319100CWb.c = (AnchorV4CommentMeta) GsonUtil.fromJson(meta, AnchorV4CommentMeta.class);
            c319100CWb.d = componentDTO;
            C320560Cah c320560Cah = C319100CWb.e;
            AnchorV4CommentDisplay anchorV4CommentDisplay = c319100CWb.b;
            c320560Cah.getClass();
            LIZ(anchorV4CommentDisplay);
            Result.m1866constructorimpl(c319100CWb);
            obj = c319100CWb;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.vo.com4.anc92", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        return (C319100CWb) obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentDisplay r8) {
        /*
            if (r8 == 0) goto Lc3
            com.bytedance.android.shopping.anchorv4.dto.components.MediaScrollBoxComponent r0 = r8.getCommentMedias()
            java.lang.String r7 = "ec_comments_content_thumbnail"
            java.lang.String r6 = "ec_comments_content_image"
            java.lang.String r4 = "ec_detail"
            if (r0 == 0) goto L4e
            java.util.List r0 = r0.getMedias()
            if (r0 == 0) goto L4e
            java.util.Iterator r5 = r0.iterator()
        L18:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L4e
            java.lang.Object r3 = r5.next()
            com.bytedance.android.shopping.anchorv4.dto.elements.MediaBoxElement r3 = (com.bytedance.android.shopping.anchorv4.dto.elements.MediaBoxElement) r3
            if (r3 == 0) goto L18
            com.bytedance.android.shopping.anchorv4.dto.base.ImageModel r2 = r3.getImageModel()
            if (r2 == 0) goto L18
            com.bytedance.android.shopping.anchorv4.monitor.ImageMonitorMeta r1 = new com.bytedance.android.shopping.anchorv4.monitor.ImageMonitorMeta
            X.0Cah r0 = X.C319100CWb.e
            r0.getClass()
            com.bytedance.android.shopping.anchorv4.dto.base.ImageModel r0 = r3.getThumbnail()
            if (r0 == 0) goto L4c
            X.02YI r0 = X.C02YI.LIZ
            r0.getClass()
            boolean r0 = X.C02YI.LIZ()
            if (r0 == 0) goto L4c
            r0 = r7
        L45:
            r1.<init>(r4, r0)
            r2.setImageMonitorMeta(r1)
            goto L18
        L4c:
            r0 = r6
            goto L45
        L4e:
            com.bytedance.android.shopping.anchorv4.dto.components.MediaScrollBoxComponent r0 = r8.getBuyersShowMedias()
            if (r0 == 0) goto L94
            java.util.List r0 = r0.getMedias()
            if (r0 == 0) goto L94
            java.util.Iterator r5 = r0.iterator()
        L5e:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L94
            java.lang.Object r3 = r5.next()
            com.bytedance.android.shopping.anchorv4.dto.elements.MediaBoxElement r3 = (com.bytedance.android.shopping.anchorv4.dto.elements.MediaBoxElement) r3
            if (r3 == 0) goto L5e
            com.bytedance.android.shopping.anchorv4.dto.base.ImageModel r2 = r3.getImageModel()
            if (r2 == 0) goto L5e
            com.bytedance.android.shopping.anchorv4.monitor.ImageMonitorMeta r1 = new com.bytedance.android.shopping.anchorv4.monitor.ImageMonitorMeta
            X.0Cah r0 = X.C319100CWb.e
            r0.getClass()
            com.bytedance.android.shopping.anchorv4.dto.base.ImageModel r0 = r3.getThumbnail()
            if (r0 == 0) goto L92
            X.02YI r0 = X.C02YI.LIZ
            r0.getClass()
            boolean r0 = X.C02YI.LIZ()
            if (r0 == 0) goto L92
            r0 = r7
        L8b:
            r1.<init>(r4, r0)
            r2.setImageMonitorMeta(r1)
            goto L5e
        L92:
            r0 = r6
            goto L8b
        L94:
            com.bytedance.android.shopping.anchorv4.dto.components.TagsScrollBoxComponent r0 = r8.getCommentUser()
            if (r0 == 0) goto Lc3
            java.util.List r0 = r0.getButtonList()
            if (r0 == 0) goto Lc3
            java.util.Iterator r3 = r0.iterator()
        La4:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lc3
            java.lang.Object r0 = r3.next()
            com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement r0 = (com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement) r0
            if (r0 == 0) goto La4
            com.bytedance.android.shopping.anchorv4.dto.base.ImageModel r2 = r0.getIcon()
            if (r2 == 0) goto La4
            com.bytedance.android.shopping.anchorv4.monitor.ImageMonitorMeta r1 = new com.bytedance.android.shopping.anchorv4.monitor.ImageMonitorMeta
            java.lang.String r0 = "ec_comments_avatar_image"
            r1.<init>(r4, r0)
            r2.setImageMonitorMeta(r1)
            goto La4
        Lc3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C320560Cah.LIZ(com.bytedance.android.shopping.anchorv4.voavhs.comment.AnchorV4CommentDisplay):void");
    }
}
