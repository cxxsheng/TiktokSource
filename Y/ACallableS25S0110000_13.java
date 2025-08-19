package Y;

import X.C1754270vdu;
import X.C576790Md0;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaLegalityCheckHelper;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivityV2;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class ACallableS25S0110000_13 implements Callable {
    public final int $t;
    public Object l0;
    public boolean z1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            default:
                return null;
        }
    }

    public static final Object call$5(ACallableS25S0110000_13 aCallableS25S0110000_13) {
        return Boolean.valueOf(MediaLegalityCheckHelper.LIZLLL((MediaModel) aCallableS25S0110000_13.l0, aCallableS25S0110000_13.z1));
    }

    public static final Object call$6(ACallableS25S0110000_13 aCallableS25S0110000_13) {
        return Boolean.valueOf(((IMDBRepairActivityV2) aCallableS25S0110000_13.l0).getRepairModel().LJII(!aCallableS25S0110000_13.z1));
    }

    public static final Object call$0(ACallableS25S0110000_13 aCallableS25S0110000_13) {
        Message message = (Message) aCallableS25S0110000_13.l0;
        Object contentObj = message.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        if (!(contentObj instanceof BaseContent)) {
            contentObj = null;
        }
        Intrinsics.checkNotNull(contentObj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent");
        C576790Md0.LIZIZ((Message) aCallableS25S0110000_13.l0, (BaseContent) contentObj, aCallableS25S0110000_13.z1);
        return null;
    }

    public static final Object call$1(ACallableS25S0110000_13 aCallableS25S0110000_13) {
        Message message = (Message) aCallableS25S0110000_13.l0;
        Object contentObj = message.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        if (!(contentObj instanceof BaseContent)) {
            contentObj = null;
        }
        Intrinsics.checkNotNull(contentObj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent");
        C576790Md0.LIZ((Message) aCallableS25S0110000_13.l0, (BaseContent) contentObj, aCallableS25S0110000_13.z1);
        return null;
    }

    public static final Object call$2(ACallableS25S0110000_13 aCallableS25S0110000_13) {
        Message message = (Message) aCallableS25S0110000_13.l0;
        Object contentObj = message.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        if (!(contentObj instanceof BaseContent)) {
            contentObj = null;
        }
        Intrinsics.checkNotNull(contentObj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent");
        C576790Md0.LIZIZ((Message) aCallableS25S0110000_13.l0, (BaseContent) contentObj, aCallableS25S0110000_13.z1);
        return null;
    }

    public static final Object call$3(ACallableS25S0110000_13 aCallableS25S0110000_13) {
        Message message = (Message) aCallableS25S0110000_13.l0;
        Object contentObj = message.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(message, true);
        }
        if (!(contentObj instanceof BaseContent)) {
            contentObj = null;
        }
        Intrinsics.checkNotNull(contentObj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent");
        C576790Md0.LIZ((Message) aCallableS25S0110000_13.l0, (BaseContent) contentObj, aCallableS25S0110000_13.z1);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$4(Y.ACallableS25S0110000_13 r6) {
        /*
            java.lang.Object r4 = r6.l0
            boolean r3 = r4 instanceof com.ss.android.ugc.aweme.im.service.model.MediaModel
            r0 = 2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
            r0 = 3
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r5 = 0
            if (r3 == 0) goto L6f
            com.ss.android.ugc.aweme.im.service.model.MediaModel r4 = (com.ss.android.ugc.aweme.im.service.model.MediaModel) r4
            boolean r0 = r4.isImage()
            if (r0 != 0) goto L7a
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.im.service.model.MediaModel r0 = (com.ss.android.ugc.aweme.im.service.model.MediaModel) r0
            boolean r0 = r0.isVideo()
            if (r0 == 0) goto L78
        L23:
            com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper r3 = com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper.INSTANCE
            java.lang.Object r1 = r6.l0
            r0 = 8
            java.lang.String r4 = r3.getAvailableUploadPath(r1, r0)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r3 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.IM_MEDIA
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "remoteResCachePreHandle availablePath "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r3, r0, r5)
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r4)
            if (r0 == 0) goto L6c
            if (r2 == 0) goto L6c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "remoteResCachePreHandle start cacheType "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r3, r0, r5)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ss.android.ugc.aweme.im.sdk.chat.model.ImResCacheModel> r0 = X.C525130Kbs.LIZ
            boolean r0 = r6.z1
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            int r0 = r2.intValue()
            X.C525130Kbs.LIZJ(r0, r1, r4)
        L6c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L6f:
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.im.service.model.PhotoParam
            if (r0 != 0) goto L7a
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam
            if (r0 == 0) goto L78
            goto L23
        L78:
            r2 = r5
            goto L23
        L7a:
            r2 = r1
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS25S0110000_13.call$4(Y.ACallableS25S0110000_13):java.lang.Object");
    }

    public ACallableS25S0110000_13(Object obj, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.z1 = z;
    }
}
