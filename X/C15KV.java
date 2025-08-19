package X;

import android.util.Log;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.IMSkyEyeMinTimeForSequentialDialogShowSettings;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.IImSkyEyeGlobalApi;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.SkyEyeInterventionModel;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeContentConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeSettingsConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15KV, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15KV {
    public static boolean LIZJ;
    public static long LJ;
    public static final C15KV LIZ = new C15KV();
    public static final C20543315Ka LIZIZ = new C20543315Ka(IMSkyEyeMinTimeForSequentialDialogShowSettings.LIZ());
    public static String LIZLLL = "";

    public static void LIZIZ() {
        if (LIZLLL.length() > 0) {
            IMLog.i("finishDialog");
            LIZLLL = "";
            LJ = 0L;
        }
    }

    public static void LIZ() {
        C20544415Kl next;
        int iIntValue;
        int iIntValue2;
        Long lLIZ;
        boolean z;
        C20543315Ka c20543315Ka = LIZIZ;
        Iterator<C20544415Kl> it = c20543315Ka.LIZ(c20543315Ka.LIZIZ()).iterator();
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                Integer numLIZIZ = next.LIZ.LIZIZ();
                if (numLIZIZ != null) {
                    iIntValue = numLIZIZ.intValue();
                } else {
                    iIntValue = 0;
                }
                do {
                    C20544415Kl next2 = it.next();
                    Integer numLIZIZ2 = next2.LIZ.LIZIZ();
                    if (numLIZIZ2 != null) {
                        iIntValue2 = numLIZIZ2.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    if (iIntValue < iIntValue2) {
                        next = next2;
                        iIntValue = iIntValue2;
                    }
                } while (it.hasNext());
            }
        }
        C20544415Kl c20544415Kl = next;
        if (c20544415Kl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("consume next, priority(");
            sb.append(c20544415Kl.LIZ.LIZIZ());
            sb.append(')');
            IMLog.i(StringBuilderCache.release(sb));
            C15KV c15kv = LIZ;
            SkyEyeSettingsConfig skyEyeSettingsConfig = c20544415Kl.LIZ;
            c15kv.getClass();
            final String strLIZLLL = skyEyeSettingsConfig.LIZLLL();
            if (strLIZLLL != null && (lLIZ = skyEyeSettingsConfig.LIZ()) != null) {
                final long jLongValue = lLIZ.longValue();
                String strLIZJ = skyEyeSettingsConfig.LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                String extra = skyEyeSettingsConfig.getExtra();
                if (extra == null) {
                    extra = "";
                }
                if (C20541815Jl.LIZIZ.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("already doing intervention, toastCode(");
                    sb2.append(LIZLLL);
                    sb2.append(") bizId(");
                    sb2.append(LJ);
                    sb2.append(')');
                    IMLog.i(StringBuilderCache.release(sb2));
                    LIZLLL(jLongValue, strLIZJ, strLIZLLL, extra);
                    return;
                }
                LIZLLL = strLIZLLL;
                LJ = jLongValue;
                final C20543315Ka c20543315Ka2 = LIZIZ;
                c20543315Ka2.getClass();
                Keva kevaLIZIZ = c20543315Ka2.LIZIZ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(c20543315Ka2.LIZLLL);
                sb3.append('-');
                sb3.append(strLIZLLL);
                sb3.append('-');
                sb3.append(jLongValue);
                int i = kevaLIZIZ.getInt(StringBuilderCache.release(sb3), 0);
                if (i != 1 && i != 2) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("saved result is not success，");
                    sb4.append(strLIZLLL);
                    sb4.append('-');
                    sb4.append(jLongValue);
                    IMLog.i(StringBuilderCache.release(sb4));
                } else {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(c20543315Ka2.LJ);
                    sb5.append('-');
                    sb5.append(strLIZLLL);
                    sb5.append('-');
                    sb5.append(jLongValue);
                    String string = kevaLIZIZ.getString(StringBuilderCache.release(sb5), "");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    if (string.length() == 0) {
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("saved content on found，");
                        sb6.append(strLIZLLL);
                        sb6.append('-');
                        sb6.append(jLongValue);
                        IMLog.i(StringBuilderCache.release(sb6));
                    } else {
                        if (i == 1) {
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("do re-upload content(");
                            sb7.append(string);
                            sb7.append(')');
                            IMLog.i(StringBuilderCache.release(sb7));
                            IImSkyEyeGlobalApi.LIZ.getClass();
                            C1831510xeU.LIZJ(IImSkyEyeGlobalApi.Companion.LIZ().uploadDialogResult(strLIZJ, strLIZLLL, jLongValue, extra, 1, string), new ApiObserver<BaseResponse>() { // from class: X.15KW
                                @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                                public final void LIZJ(BaseResponse baseResponse) {
                                    BaseResponse baseResponse2 = baseResponse;
                                    if (baseResponse2 != null && baseResponse2.status_code == 0) {
                                        IMLog.i("re-upload done");
                                        C20543315Ka c20543315Ka3 = c20543315Ka2;
                                        String toastCode = strLIZLLL;
                                        long j = jLongValue;
                                        c20543315Ka3.getClass();
                                        Intrinsics.checkNotNullParameter(toastCode, "toastCode");
                                        Keva kevaLIZIZ2 = c20543315Ka3.LIZIZ();
                                        StringBuilder sb8 = StringBuilderCache.get();
                                        sb8.append(c20543315Ka3.LIZLLL);
                                        sb8.append('-');
                                        sb8.append(toastCode);
                                        sb8.append('-');
                                        sb8.append(j);
                                        kevaLIZIZ2.storeInt(StringBuilderCache.release(sb8), 2);
                                        c20543315Ka2.LIZJ(jLongValue, strLIZLLL);
                                    }
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super((LifecycleOwner) null);
                                }
                            }, null);
                        }
                        IMLog.i("no need to handle, has processed");
                        LIZIZ();
                        Keva kevaLIZIZ2 = c20543315Ka2.LIZIZ();
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append(c20543315Ka2.LIZLLL);
                        sb8.append('-');
                        sb8.append(strLIZLLL);
                        sb8.append('-');
                        sb8.append(jLongValue);
                        if (kevaLIZIZ2.getInt(StringBuilderCache.release(sb8), 0) != 2) {
                            return;
                        }
                        c20543315Ka2.LIZJ(jLongValue, strLIZLLL);
                        LIZ();
                        return;
                    }
                }
                long j = c20543315Ka2.LIZIZ().getLong(c20543315Ka2.LIZJ, 0L);
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                if (j != 0 && jCurrentTimeMillis < c20543315Ka2.LJI && jCurrentTimeMillis > 0) {
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append("but interval is small than ");
                    sb9.append(c20543315Ka2.LJI);
                    sb9.append((char) 65292);
                    sb9.append(strLIZLLL);
                    sb9.append('-');
                    sb9.append(jLongValue);
                    IMLog.i(StringBuilderCache.release(sb9));
                    IMLog.i("no need to handle, time limit");
                    LIZLLL(jLongValue, strLIZJ, strLIZLLL, extra);
                    LIZIZ();
                    return;
                }
                if (PlatformAbility.LIZIZ.getXrtcAwemeService().LJII()) {
                    LIZLLL(jLongValue, strLIZJ, strLIZLLL, extra);
                    LIZIZ();
                    return;
                }
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append("query config，scene(");
                sb10.append(strLIZJ);
                sb10.append(") toastCode(");
                sb10.append(strLIZLLL);
                sb10.append(") bizId(");
                sb10.append(jLongValue);
                sb10.append(')');
                IMLog.i(StringBuilderCache.release(sb10));
                final String str = strLIZJ;
                final String str2 = extra;
                ApiObserver<SkyEyeInterventionModel> apiObserver = new ApiObserver<SkyEyeInterventionModel>() { // from class: X.15KR
                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        super.onError(e);
                        StringBuilder sb11 = StringBuilderCache.get();
                        sb11.append("onError ");
                        sb11.append(Log.getStackTraceString(e));
                        IMLog.LIZJ(StringBuilderCache.release(sb11));
                        C15KV c15kv2 = C15KV.LIZ;
                        String str3 = str;
                        String str4 = strLIZLLL;
                        long j2 = jLongValue;
                        String str5 = str2;
                        c15kv2.getClass();
                        C15KV.LIZJ(j2, str3, str4, str5);
                        C15KV.LIZIZ();
                    }

                    @Override // com.ss.android.ugc.rxretrofit.ApiObserver
                    public final void LIZJ(SkyEyeInterventionModel skyEyeInterventionModel) {
                        SkyEyeInterventionModel skyEyeInterventionModel2 = skyEyeInterventionModel;
                        C15KV.LIZ.getClass();
                        StringBuilder sb11 = StringBuilderCache.get();
                        sb11.append("process: config=");
                        SkyEyeContentConfig skyEyeContentConfigLJJLIIIJLJLI = null;
                        if (skyEyeInterventionModel2 != null) {
                            skyEyeContentConfigLJJLIIIJLJLI = skyEyeInterventionModel2.LJJLIIIJLJLI();
                        }
                        sb11.append(skyEyeContentConfigLJJLIIIJLJLI);
                        IMLog.i(StringBuilderCache.release(sb11));
                        if (skyEyeInterventionModel2 != null) {
                            SkyEyeContentConfig skyEyeContentConfigLJJLIIIJLJLI2 = skyEyeInterventionModel2.LJJLIIIJLJLI();
                            if (skyEyeInterventionModel2 != null) {
                                Integer numLJJLIIIJLLLLLLLZ = skyEyeInterventionModel2.LJJLIIIJLLLLLLLZ();
                                if (numLJJLIIIJLLLLLLLZ != null && numLJJLIIIJLLLLLLLZ.intValue() == 2) {
                                    IMLog.i("process, drop current");
                                    C15KV.LIZIZ.LIZJ(jLongValue, strLIZLLL);
                                    C15KV.LIZIZ();
                                    C15KV.LIZ();
                                    return;
                                }
                                Integer numLJJLIIIJLLLLLLLZ2 = skyEyeInterventionModel2.LJJLIIIJLLLLLLLZ();
                                if (numLJJLIIIJLLLLLLLZ2 != null && numLJJLIIIJLLLLLLLZ2.intValue() == 3) {
                                    IMLog.i("process, ignore current");
                                    C15KV.LIZIZ();
                                    return;
                                }
                                Integer numLJJLIIIJLLLLLLLZ3 = skyEyeInterventionModel2.LJJLIIIJLLLLLLLZ();
                                if (numLJJLIIIJLLLLLLLZ3 != null && numLJJLIIIJLLLLLLLZ3.intValue() == 1 && skyEyeContentConfigLJJLIIIJLJLI2 != null) {
                                    IMLog.i("process, query config success");
                                    String str3 = str;
                                    String str4 = strLIZLLL;
                                    long j2 = jLongValue;
                                    String str5 = str2;
                                    if (PlatformAbility.LIZIZ.getXrtcAwemeService().LJII()) {
                                        C15KV.LIZLLL(j2, str3, str4, str5);
                                        C15KV.LIZIZ();
                                        return;
                                    }
                                    StringBuilder sb12 = StringBuilderCache.get();
                                    sb12.append("process, show dialog, toastCode(");
                                    sb12.append(strLIZLLL);
                                    sb12.append(") bizId(");
                                    sb12.append(jLongValue);
                                    sb12.append(')');
                                    IMLog.i(StringBuilderCache.release(sb12));
                                    C1754270vdu.LJFF().LJJIJL(ActivityStack.getTopActivity(), str, strLIZLLL, jLongValue, str2, skyEyeContentConfigLJJLIIIJLJLI2, "");
                                    return;
                                }
                            }
                        }
                        IMLog.i("process, query config failed");
                        C15KV.LIZJ(jLongValue, str, strLIZLLL, str2);
                        C15KV.LIZIZ();
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super((LifecycleOwner) null);
                    }
                };
                IImSkyEyeGlobalApi.LIZ.getClass();
                C1831510xeU.LIZJ(IImSkyEyeGlobalApi.Companion.LIZ().fetchDialogConfig(strLIZJ, strLIZLLL, jLongValue, extra), apiObserver, null);
            }
        }
    }

    public static void LIZJ(long j, String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene(");
        sb.append(str);
        sb.append(") toastCode(");
        sb.append(str2);
        sb.append(") bizId(");
        sb.append(j);
        sb.append(')');
        IMLog.i(StringBuilderCache.release(sb));
        IImSkyEyeGlobalApi.LIZ.getClass();
        C1831510xeU.LIZJ(IImSkyEyeGlobalApi.Companion.LIZ().uploadDialogResult(str, str2, j, str3, 4, ""), new ApiObserver<BaseResponse>() { // from class: X.15Kd
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final /* bridge */ /* synthetic */ void LIZJ(BaseResponse baseResponse) {
            }
        }, null);
    }

    public static void LIZLLL(long j, String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene(");
        sb.append(str);
        sb.append(") toastCode(");
        sb.append(str2);
        sb.append(") bizId(");
        sb.append(j);
        sb.append(')');
        IMLog.i(StringBuilderCache.release(sb));
        IImSkyEyeGlobalApi.LIZ.getClass();
        C1831510xeU.LIZJ(IImSkyEyeGlobalApi.Companion.LIZ().uploadDialogResult(str, str2, j, str3, 5, ""), new ApiObserver<BaseResponse>() { // from class: X.15Ke
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final /* bridge */ /* synthetic */ void LIZJ(BaseResponse baseResponse) {
            }
        }, null);
    }
}
