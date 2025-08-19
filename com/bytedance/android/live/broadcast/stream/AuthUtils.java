package com.bytedance.android.live.broadcast.stream;

import X.C0HIY;
import android.util.Base64;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Objects;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes39.dex */
public final class AuthUtils {
    public static final /* synthetic */ int LIZ = 0;

    /* loaded from: classes8.dex */
    public static final class AuthFactor {
        public final String aid;
        public final String roomId;
        public final String timestamp;
        public final String uid;

        private Object[] getObjects() {
            return new Object[]{this.uid, this.roomId, this.aid, this.timestamp};
        }

        public final AuthFactor copy(String uid, String roomId, String aid, String timestamp) {
            Intrinsics.checkNotNullParameter(uid, "uid");
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Intrinsics.checkNotNullParameter(aid, "aid");
            Intrinsics.checkNotNullParameter(timestamp, "timestamp");
            return new AuthFactor(uid, roomId, aid, timestamp);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AuthFactor) {
                return CheckNpe.checkEqual(((AuthFactor) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("AuthUtils$AuthFactor:%s,%s,%s,%s", getObjects());
        }

        public final String getAid() {
            return this.aid;
        }

        public final String getRoomId() {
            return this.roomId;
        }

        public final String getTimestamp() {
            return this.timestamp;
        }

        public final String getUid() {
            return this.uid;
        }

        public AuthFactor(String uid, String roomId, String aid, String timestamp) {
            Intrinsics.checkNotNullParameter(uid, "uid");
            Intrinsics.checkNotNullParameter(roomId, "roomId");
            Intrinsics.checkNotNullParameter(aid, "aid");
            Intrinsics.checkNotNullParameter(timestamp, "timestamp");
            this.uid = uid;
            this.roomId = roomId;
            this.aid = aid;
            this.timestamp = timestamp;
        }
    }

    public static String LIZ(String roomId) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String strEncodeToString;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNull(currentUserIdStr);
        String jSONString = JsonUtil.toJSONString(new AuthFactor(currentUserIdStr, roomId, String.valueOf(((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).appId()), String.valueOf(LiveNtpUtil.currentTimeMillis() / 1000)));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bytedmediasdkandroid:");
        Intrinsics.checkNotNull(jSONString);
        byte[] bArr = {8, 9, 7, 5, 7, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
        try {
            String strMd5Hex = DigestUtils.md5Hex(roomId);
            Intrinsics.checkNotNullExpressionValue(strMd5Hex, "md5Hex(...)");
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            Intrinsics.checkNotNullExpressionValue(cipher, "getInstance(...)");
            cipher.init(1, new SecretKeySpec(C0HIY.LIZ(strMd5Hex), "AES"), new IvParameterSpec(bArr));
            byte[] bytes = jSONString.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDoFinal = cipher.doFinal(bytes);
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            strEncodeToString = Base64.encodeToString(bArrDoFinal, 2);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.str7.aut27", "enc1waes", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("AuthString", e);
            strEncodeToString = "";
        }
        sb.append(strEncodeToString);
        return StringBuilderCache.release(sb);
    }
}
