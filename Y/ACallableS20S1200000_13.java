package Y;

import X.C0M6N;
import X.C1746200vQt;
import X.C566920M5f;
import android.graphics.Bitmap;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import java.util.HashMap;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public class ACallableS20S1200000_13 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS20S1200000_13 aCallableS20S1200000_13) {
        String str;
        MediaModel mediaModel = (MediaModel) aCallableS20S1200000_13.l1;
        Intrinsics.checkNotNullParameter(mediaModel, "<this>");
        if (mediaModel.isVideo()) {
            str = "video/";
        } else {
            str = "image/";
        }
        Pair<Integer, Integer> pairLIZ = C0M6N.LIZ((MediaModel) aCallableS20S1200000_13.l1);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadMediaModel ");
        sb.append(((MediaModel) aCallableS20S1200000_13.l1).getMimeType());
        sb.append(" itemWidth ");
        sb.append(pairLIZ.getFirst().intValue());
        sb.append(" itemHeight ");
        sb.append(pairLIZ.getSecond().intValue());
        sb.append(" callerId ");
        sb.append(aCallableS20S1200000_13.s0);
        C566920M5f.LIZ(StringBuilderCache.release(sb));
        ImFrescoHelper.LJJIJLIJ(ImFrescoHelper.LIZ, new C1746200vQt((UrlModel) aCallableS20S1200000_13.l2, null, pairLIZ.getFirst(), pairLIZ.getSecond(), Bitmap.Config.RGB_565, false, false, null, null, false, null, str, 4066), false, false, aCallableS20S1200000_13.s0, 14);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$1(Y.ACallableS20S1200000_13 r7) {
        /*
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.Object r0 = r7.l1
            com.bytedance.im.core.model.Message r0 = (com.bytedance.im.core.model.Message) r0
            java.lang.String r0 = r0.getConversationId()
            com.bytedance.im.core.model.Conversation r6 = r1.LJII(r0)
            if (r6 == 0) goto Ld2
            X.0FF8 r2 = new X.0FF8
            r2.<init>()
            java.lang.Object r0 = r7.l1
            com.bytedance.im.core.model.Message r0 = (com.bytedance.im.core.model.Message) r0
            long r0 = r0.getSender()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LIZ = r1
            java.lang.Object r0 = r7.l1
            com.bytedance.im.core.model.Message r0 = (com.bytedance.im.core.model.Message) r0
            java.lang.String r1 = r0.getSecSender()
            r1.toString()
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LIZIZ = r1
            java.lang.String r1 = "IMEnterpriseMobHelper-mobMsgEnterprise-1"
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LJ = r1
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam$Scene r3 = com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam.Scene.CACHE_DB
            r2.LIZIZ(r3)
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            com.ss.android.ugc.aweme.im.service.model.IMUser r4 = com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJJIFFI(r0)
            if (r4 == 0) goto Ld2
            X.0FF8 r2 = new X.0FF8
            r2.<init>()
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r6.getCoreInfo()
            long r0 = r0.getOwner()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LIZ = r1
            com.bytedance.im.core.model.ConversationCoreInfo r0 = r6.getCoreInfo()
            java.lang.String r1 = r0.getSecOwner()
            r1.toString()
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LIZIZ = r1
            java.lang.String r1 = "IMEnterpriseMobHelper-mobMsgEnterprise-2"
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            r0.LJ = r1
            r2.LIZIZ(r3)
            com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam r0 = r2.LIZ
            com.ss.android.ugc.aweme.im.service.model.IMUser r5 = com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository.LJJIFFI(r0)
            if (r5 == 0) goto Ld2
            java.lang.String r1 = r4.getUid()
            java.lang.String r0 = r5.getUid()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L9e
            boolean r0 = r6.isGroupChat()
            if (r0 != 0) goto L9e
            java.util.Set<java.lang.Integer> r0 = X.C571090MLg.LIZ
            java.lang.Object r0 = r7.l1
            com.bytedance.im.core.model.Message r0 = (com.bytedance.im.core.model.Message) r0
            boolean r0 = X.C571090MLg.LIZLLL(r0)
            if (r0 == 0) goto Lae
        L9e:
            com.ss.android.ugc.aweme.im.service.model.IMUser$Companion r1 = com.ss.android.ugc.aweme.im.service.model.IMUser.Companion
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0vPb r0 = r0.getAccount()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            com.ss.android.ugc.aweme.im.service.model.IMUser r5 = r1.fromUser(r0)
        Lae:
            java.util.Set<java.lang.Integer> r0 = X.C571090MLg.LIZ
            java.lang.Object r0 = r7.l1
            com.bytedance.im.core.model.Message r0 = (com.bytedance.im.core.model.Message) r0
            java.lang.String r1 = r0.getContent()
            java.lang.String r0 = "getContent(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            org.json.JSONObject r3 = X.C571090MLg.LJIIIIZZ(r1)
            java.lang.String r2 = r7.s0
            java.lang.Object r1 = r7.l1
            com.bytedance.im.core.model.Message r1 = (com.bytedance.im.core.model.Message) r1
            java.lang.Object r0 = r7.l2
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.util.Map r0 = X.C571090MLg.LIZ(r1, r4, r5, r3, r0)
            X.C1866710yZG.LJFF(r2, r0)
        Ld2:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS20S1200000_13.call$1(Y.ACallableS20S1200000_13):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS20S1200000_13(Object obj, Message message, String str, HashMap<String, String> map) {
        this.$t = map;
        this.l1 = obj;
        this.s0 = message;
        this.l2 = str;
    }
}
