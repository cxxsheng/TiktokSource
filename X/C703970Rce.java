package X;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.creativex.camerakit.camera.bytebench.impl.DefaultBTCSessionServiceImpl;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.constant.AS_ENCODE_PROFILE;
import com.ss.android.ugc.aweme.property.RecordVideoSizeManager;
import com.ss.android.ugc.aweme.property.ToolRecordOptFirstFrame;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.record.RecorderContext;
import com.ss.android.ugc.aweme.shortvideo.util.CameraInitEntrance;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS129S0110000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0Rce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703970Rce {
    public static final RecorderContext LIZIZ(Activity activity, Intent intent, Function1 isDefault3_4, Function1 function1) {
        Integer numLJIIIIZZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(isDefault3_4, "isDefault3_4");
        System.currentTimeMillis();
        ShortVideoContext shortVideoContextLIZIZ = C0RXU.LIZIZ(intent);
        Intrinsics.checkNotNullExpressionValue(shortVideoContextLIZIZ, "createFromIntent(...)");
        CameraComponentModel cameraComponentModel = shortVideoContextLIZIZ.b;
        Intrinsics.checkNotNullExpressionValue(cameraComponentModel, "getCameraComponentModel(...)");
        RecorderContext recorderContext = new RecorderContext(activity, cameraComponentModel, new ALambdaS847S0100000_16(shortVideoContextLIZIZ, 740));
        CameraComponentModel cameraComponentModel2 = shortVideoContextLIZIZ.b;
        Intrinsics.checkNotNullExpressionValue(cameraComponentModel2, "getCameraComponentModel(...)");
        Float fLJIIIZ = C701330RWe.LJIIIZ(shortVideoContextLIZIZ);
        Creation creation = shortVideoContextLIZIZ.U6;
        if (creation != null) {
            numLJIIIIZZ = C701330RWe.LJIIIIZZ(creation);
        } else {
            numLJIIIIZZ = null;
        }
        LIZ(cameraComponentModel2, recorderContext, isDefault3_4, function1, fLJIIIZ, numLJIIIIZZ);
        return recorderContext;
    }

    public static final void LIZ(CameraComponentModel cameraComponentModel, RecorderContext recorderContext, Function1 isDefault3_4, Function1 function1, Float f, Integer num) {
        long j;
        boolean z;
        int iLIZIZ;
        float fFloatValue;
        boolean z2;
        Intrinsics.checkNotNullParameter(cameraComponentModel, "cameraComponentModel");
        Intrinsics.checkNotNullParameter(recorderContext, "recorderContext");
        Intrinsics.checkNotNullParameter(isDefault3_4, "isDefault3_4");
        String str = "";
        C1393020mFF c1393020mFF = new C1393020mFF("");
        Keva keva = C1393020mFF.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1393020mFF.LIZ);
        sb.append("key_need_face_detect");
        boolean z3 = false;
        boolean z4 = keva.getBoolean(StringBuilderCache.release(sb), false);
        if (z4) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c1393020mFF.LIZ);
            sb2.append("key_need_face_detect");
            keva.storeBoolean(StringBuilderCache.release(sb2), false);
        }
        recorderContext.LIZLLL = true;
        if (z4) {
            j = 1;
        } else {
            j = 0;
        }
        recorderContext.LJ = j;
        C698090RJs c698090RJsLIZ = CameraInitEntrance.LIZ(isDefault3_4, function1, num);
        Intrinsics.checkNotNullExpressionValue(c698090RJsLIZ, "getCameraContext(...)");
        recorderContext.LJFF = c698090RJsLIZ;
        C701470RWs c701470RWs = recorderContext.LJIILIIL;
        String str2 = c701470RWs.LIZJ;
        String str3 = c701470RWs.LIZIZ;
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            z = true;
            C701470RWs c701470RWs2 = recorderContext.LJIILIIL;
            C700490RSy c700490RSy = C700480RSx.LJ;
            if (c700490RSy.LIZJ() == null && !C1390150mAc.LIZJ(c700490RSy)) {
                z2 = false;
            } else {
                z2 = true;
            }
            c701470RWs2.LJFF = z2;
        } else {
            z = false;
        }
        recorderContext.LJIILJJIL.LIZIZ = ABManager.getInstance().getBooleanValue(true, "use_enhance_volume", 31744, false);
        boolean z5 = C162800d5.LIZ;
        Boolean bool = null;
        if (z5) {
            Boolean boolValueOf = Boolean.valueOf(RecordVideoSizeManager.LIZLLL);
            iLIZIZ = RecordVideoSizeManager.LIZIZ();
            DefaultBTCSessionServiceImpl defaultBTCSessionServiceImpl = C704480RdT.LIZIZ.LIZ;
            if (!defaultBTCSessionServiceImpl.LIZ.LJFF()) {
                CukaieManifest.LJFF().e("CameraKit_DefaultBTCSessionServiceImpl. #getStaticRenderSize, btc info has not initialized");
                str = "720x1280";
            } else {
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("CameraKit_DefaultBTCSessionServiceImpl. #getStaticRenderSize, render size is ");
                sb3.append((String) defaultBTCSessionServiceImpl.LJFF.getValue());
                interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb3));
                str = (String) defaultBTCSessionServiceImpl.LJI.getValue();
            }
            C704070Rco c704070Rco = recorderContext.LJIILJJIL;
            if (iLIZIZ == 1 && StringsKt__StringsJVMKt.startsWith$default(str, "1080", false, 2, null) && !boolValueOf.booleanValue()) {
                z3 = true;
            }
            c704070Rco.LJI = z3;
            RecordVideoSizeManager.LJFF = recorderContext.LJIILJJIL.LJI;
            bool = boolValueOf;
        } else {
            iLIZIZ = -1;
        }
        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("ResolutionUni step configRecordContext enableEffectSuperResolution:");
        sb4.append(z5);
        sb4.append(" recordOutputSizeDowngradeType:");
        sb4.append(iLIZIZ);
        sb4.append(" effectDowngrade:");
        sb4.append(bool);
        sb4.append(" staticRenderSize:");
        sb4.append(str);
        interfaceC699930RQuLJFF2.i(StringBuilderCache.release(sb4));
        float fFloatValue2 = new C1I8S().LIZ().floatValue();
        int iIntValue = new C1I8U().LIZ().intValue();
        AS_ENCODE_PROFILE as_encode_profileLIZ = new C1IAO().LIZ();
        C704070Rco c704070Rco2 = recorderContext.LJIILJJIL;
        if (f != null) {
            fFloatValue = f.floatValue();
        } else {
            fFloatValue = 4 * fFloatValue2;
        }
        c704070Rco2.LIZJ = fFloatValue;
        C704070Rco c704070Rco3 = recorderContext.LJIILJJIL;
        c704070Rco3.LJ = iIntValue;
        Intrinsics.checkNotNullParameter(as_encode_profileLIZ, "<set-?>");
        c704070Rco3.LIZLLL = as_encode_profileLIZ;
        recorderContext.LJIILLIIL = true;
        recorderContext.LJIJJ = ToolRecordOptFirstFrame.LIZ();
        recorderContext.LJIJI = new ALambdaS129S0110000_16(cameraComponentModel, z, 4);
        recorderContext.LJIIZILJ = true;
        recorderContext.LJIJ = true;
    }
}
