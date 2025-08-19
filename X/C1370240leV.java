package X;

import android.util.Log;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.teen.creation.base.TeenCreationUtil;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0leV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1370240leV implements InterfaceC1358270lLC<InfoStickerEffect, C318960CVn> {
    @Override // X.InterfaceC1358270lLC
    public final void LIZIZ(int i, int i2, InfoStickerEffect key) {
        Intrinsics.checkNotNullParameter(key, "key");
    }

    @Override // X.InterfaceC1358270lLC
    public final void LIZ(Long l, Object obj, Object obj2) {
        InfoStickerEffect key = (InfoStickerEffect) obj;
        Intrinsics.checkNotNullParameter(key, "key");
        Object value = TeenCreationUtil.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        C821360W3v.LIZJ("teen_creation_sticker_download_event", MapsKt__MapsKt.mapOf(TuplesKt.to("isSuccess", Boolean.TRUE), TuplesKt.to("url", GsonProtectorUtils.toJson((Gson) value, key.getFileUrl())), TuplesKt.to("duration", l), TuplesKt.to("effectId", key.getEffectId()), TuplesKt.to("effectName", key.getName()), TuplesKt.to("effectType", key.getEffectType())));
    }

    @Override // X.InterfaceC1358270lLC
    public final void LIZJ(InfoStickerEffect infoStickerEffect, Long l, Exception exc, C318960CVn c318960CVn) {
        Integer num;
        InfoStickerEffect key = infoStickerEffect;
        C318960CVn c318960CVn2 = c318960CVn;
        Intrinsics.checkNotNullParameter(key, "key");
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("isSuccess", Boolean.FALSE);
        String str = null;
        if (c318960CVn2 != null) {
            num = c318960CVn2.LIZ;
        } else {
            num = null;
        }
        pairArr[1] = TuplesKt.to("errorCode", num);
        if (c318960CVn2 != null) {
            str = c318960CVn2.LIZIZ;
        }
        pairArr[2] = TuplesKt.to("effectName", str);
        pairArr[3] = TuplesKt.to(BgAudioManagerClient.API_CALLBACK_EXCEPTION, Log.getStackTraceString(exc));
        Object value = TeenCreationUtil.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        pairArr[4] = TuplesKt.to("url", GsonProtectorUtils.toJson((Gson) value, key.getFileUrl()));
        pairArr[5] = TuplesKt.to("duration", l);
        pairArr[6] = TuplesKt.to("effectId", key.getEffectId());
        pairArr[7] = TuplesKt.to("effectName", key.getName());
        pairArr[8] = TuplesKt.to("effectType", key.getEffectType());
        C821360W3v.LIZJ("teen_creation_sticker_download_event", MapsKt__MapsKt.mapOf(pairArr));
    }
}
