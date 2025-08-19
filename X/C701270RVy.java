package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.mediachoose.MediaQueryBusinessManager;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.data.UploadPicData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0RVy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701270RVy {
    public static List<String> LIZ = new ArrayList();
    public static boolean LIZIZ = true;
    public static boolean LIZJ = true;

    @JvmStatic
    public static final boolean LIZJ(Effect effect) {
        String sdkExtra;
        if (effect != null && (sdkExtra = effect.getSdkExtra()) != null && StringsKt__StringsKt.contains$default((CharSequence) sdkExtra, (CharSequence) "pl", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) sdkExtra, (CharSequence) "alg", false, 2, (Object) null)) {
            try {
                return new JSONObject(effect.getSdkExtra()).has("pl");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.ar.upl9.upl17", "isuppicsti", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.EffectSdkInfo LIZIZ(com.ss.android.ugc.effectmanager.effect.model.Effect r9, boolean r10) {
        /*
            java.lang.String r4 = "max_count"
            java.lang.String r5 = "min_count"
            r6 = 0
            if (r9 == 0) goto L72
            java.lang.String r3 = r9.getSdkExtra()
            if (r3 == 0) goto L72
            java.lang.String r2 = "pl"
            r8 = 0
            r1 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r3, r2, r8, r1, r6)
            if (r0 == 0) goto L72
            java.lang.String r0 = "alg"
            boolean r0 = kotlin.text.StringsKt.contains$default(r3, r0, r8, r1, r6)
            if (r0 == 0) goto L72
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L53
            r0.<init>(r3)     // Catch: java.lang.Exception -> L53
            org.json.JSONObject r1 = r0.optJSONObject(r2)     // Catch: java.lang.Exception -> L53
            if (r1 == 0) goto L4f
            r6 = 1
            boolean r0 = r1.has(r5)     // Catch: java.lang.Exception -> L4a
            if (r0 == 0) goto L46
            boolean r0 = r1.has(r4)     // Catch: java.lang.Exception -> L4a
            if (r0 == 0) goto L46
            if (r10 == 0) goto L46
            int r7 = r1.optInt(r5)     // Catch: java.lang.Exception -> L58
            int r8 = r1.optInt(r4)     // Catch: java.lang.Exception -> L43
            r6 = 1
            goto L48
        L43:
            r4 = move-exception
            r5 = 1
            goto L5b
        L46:
            r6 = 0
            r7 = 0
        L48:
            r5 = 1
            goto L69
        L4a:
            r4 = move-exception
            r5 = 1
            r7 = 0
            r6 = 0
            goto L5b
        L4f:
            r5 = 0
            r6 = 0
            r7 = 0
            goto L69
        L53:
            r4 = move-exception
            r7 = 0
            r5 = 0
            r6 = 0
            goto L5b
        L58:
            r4 = move-exception
            r5 = 1
            r7 = 0
        L5b:
            java.lang.String r3 = "c.s.a.u.aw.st.ty.ar.upl9.upl17"
            java.lang.String r2 = "isuppicmulsti"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
        L69:
            com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.EffectSdkInfo r4 = new com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.EffectSdkInfo
            r9 = 0
            r10 = 48
            r4.<init>(r5, r6, r7, r8, r9, r10)
            return r4
        L72:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C701270RVy.LIZIZ(com.ss.android.ugc.effectmanager.effect.model.Effect, boolean):com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.EffectSdkInfo");
    }

    public static List LIZ(Context context, int i, UploadPicData uploadPicData, boolean z, boolean z2) {
        int minFilterHeight;
        int minFilterWidth;
        boolean z3;
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList();
        MediaQueryBusinessManager.LIZIZ.getClass();
        List<MediaModel> listLIZ = C677870Qbe.LIZ().LIZ(context, i, 0, null, 2);
        if (C676810QZw.LIZ(listLIZ)) {
            return null;
        }
        if (uploadPicData != null && z) {
            minFilterWidth = uploadPicData.getEffectSdkExtra().getPl().getMinFilterWidth();
            minFilterHeight = uploadPicData.getEffectSdkExtra().getPl().getMinFilterHeight();
        } else {
            minFilterHeight = -1;
            minFilterWidth = -1;
        }
        for (MediaModel mediaModel : listLIZ) {
            if (FileUtils.LIZJ(mediaModel.getFileLocalUriPath()) && FileAdapterUtils.LJIJI(mediaModel)) {
                int width = mediaModel.getWidth();
                int height = mediaModel.getHeight();
                if (width <= 0 || height <= 0) {
                    int[] iArrLIZLLL = C540660L2f.LIZLLL(mediaModel.getFileLocalUriPath());
                    if (iArrLIZLLL != null) {
                        width = iArrLIZLLL[0];
                        height = iArrLIZLLL[1];
                    }
                }
                if (!z2) {
                    float f = width;
                    float f2 = height;
                    if (f <= f2 * 2.5f && f2 <= f * 2.5f) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (minFilterWidth != -1) {
                        if (minFilterHeight != -1) {
                            if (width < minFilterWidth || height < minFilterHeight || z3) {
                            }
                        } else if (minFilterWidth != -1) {
                            if (width < minFilterWidth || z3) {
                            }
                        }
                    }
                    if (minFilterHeight != -1) {
                        if (height < minFilterHeight || z3) {
                        }
                    } else if (width < 360 || height < 480 || z3) {
                    }
                }
                arrayList.add(mediaModel);
            }
        }
        return arrayList;
    }
}
