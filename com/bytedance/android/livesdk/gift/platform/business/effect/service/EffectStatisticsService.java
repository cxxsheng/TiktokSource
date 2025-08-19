package com.bytedance.android.livesdk.gift.platform.business.effect.service;

import X.C07VH;
import X.C0HIY;
import X.C1486800ogV;
import X.C1643170ski;
import X.C1644810snM;
import X.C17HY;
import X.InterfaceC21244317yA;
import Y.AConsumerS130S0100000_43;
import android.util.Base64;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;
import kotlin.text.Charsets;

/* loaded from: classes39.dex */
public final class EffectStatisticsService implements InterfaceC21244317yA, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21244317yA
    public final void LJLJLLL(String apiPath, String message, String encryptedKey) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String strEncodeToString;
        Intrinsics.checkNotNullParameter(apiPath, "apiPath");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(encryptedKey, "encryptedKey");
        try {
            String strMd5Hex = DigestUtils.md5Hex(encryptedKey);
            Intrinsics.checkNotNullExpressionValue(strMd5Hex, "md5Hex(...)");
            Cipher cipher = Cipher.getInstance("AES_128/CBC/PKCS5Padding");
            Intrinsics.checkNotNullExpressionValue(cipher, "getInstance(...)");
            cipher.init(1, new SecretKeySpec(C0HIY.LIZ(strMd5Hex), "AES"), new IvParameterSpec(new byte[]{8, 9, 7, 5, 7, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15}));
            byte[] bytes = message.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] bArrDoFinal = cipher.doFinal(bytes);
            Intrinsics.checkNotNullExpressionValue(bArrDoFinal, "doFinal(...)");
            strEncodeToString = Base64.encodeToString(bArrDoFinal, 2);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.se.enc8", "enc1waes", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("EncryptionUtils", e);
            strEncodeToString = "";
        }
        C17HY c17hy = C17HY.LIZ;
        C1643170ski c1643170ski = new C1643170ski();
        c17hy.getClass();
        C1644810snM c1644810snM = new C1644810snM(c1643170ski.LJ);
        c1644810snM.LIZ("extra_info", strEncodeToString);
        c1644810snM.LIZ("room_id", encryptedKey);
        ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(INetworkService.Biz.Revenue, apiPath, TypesJVMKt.getJavaType(Reflection.typeOf(Unit.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI).subscribe(new AConsumerS130S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(161), 196), new AConsumerS130S0100000_43((Function1) AFLambdaS377S0000000_19.get$arr$(83), 196));
    }
}
