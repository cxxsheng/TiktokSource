package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.chatbar.IMSkyEyeMinTimeForSequentialChatBarShowSettings;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.global.IImSkyEyeGlobalApi;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15KU, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15KU {
    public static final C15KU LIZ = new C15KU();
    public static final C15KZ LIZIZ = new C15KZ(((Number) IMSkyEyeMinTimeForSequentialChatBarShowSettings.LIZ.getValue()).longValue());
    public static final MutableLiveData<String> LIZJ = new MutableLiveData<>();

    public static void LIZ(long j, String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene(");
        sb.append(str);
        sb.append(") toastCode(");
        sb.append(str2);
        sb.append(") bizId(");
        sb.append(j);
        sb.append(')');
        IMLog.i("SkyEyeFloater", StringBuilderCache.release(sb));
        IImSkyEyeGlobalApi.LIZ.getClass();
        C1831510xeU.LIZJ(IImSkyEyeGlobalApi.Companion.LIZ().uploadFloaterResult(str, str2, j, str3, 4, ""), new ApiObserver<BaseResponse>() { // from class: X.15Ki
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final /* bridge */ /* synthetic */ void LIZJ(BaseResponse baseResponse) {
            }
        }, null);
    }

    @JvmStatic
    public static final void LIZIZ(final long j, String scene, final String toastCode, String extra, String content) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(toastCode, "toastCode");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene(");
        sb.append(scene);
        sb.append(") toastCode(");
        sb.append(toastCode);
        sb.append(") bizId(");
        sb.append(j);
        sb.append(") content(");
        sb.append(content);
        sb.append(')');
        IMLog.i("SkyEyeFloater", StringBuilderCache.release(sb));
        C15KZ c15kz = LIZIZ;
        c15kz.getClass();
        Keva kevaLIZIZ = c15kz.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(c15kz.LJ);
        sb2.append('-');
        sb2.append(toastCode);
        sb2.append('-');
        sb2.append(j);
        kevaLIZIZ.storeString(StringBuilderCache.release(sb2), content);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(c15kz.LIZLLL);
        sb3.append('-');
        sb3.append(toastCode);
        sb3.append('-');
        sb3.append(j);
        kevaLIZIZ.storeInt(StringBuilderCache.release(sb3), 1);
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(c15kz.LJFF);
        sb4.append('-');
        sb4.append(toastCode);
        sb4.append('-');
        sb4.append(j);
        kevaLIZIZ.storeLong(StringBuilderCache.release(sb4), jCurrentTimeMillis);
        kevaLIZIZ.storeLong(c15kz.LIZJ, System.currentTimeMillis());
        IImSkyEyeGlobalApi.LIZ.getClass();
        C1831510xeU.LIZJ(IImSkyEyeGlobalApi.Companion.LIZ().uploadFloaterResult(scene, toastCode, j, extra, 1, content), new ApiObserver<BaseResponse>() { // from class: X.15KT
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(BaseResponse baseResponse) {
                BaseResponse baseResponse2 = baseResponse;
                if (baseResponse2 != null && baseResponse2.status_code == 0) {
                    IMLog.i("SkyEyeFloater", "report result done");
                    C15KZ c15kz2 = C15KU.LIZIZ;
                    String toastCode2 = toastCode;
                    long j2 = j;
                    c15kz2.getClass();
                    Intrinsics.checkNotNullParameter(toastCode2, "toastCode");
                    Keva kevaLIZIZ2 = c15kz2.LIZIZ();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(c15kz2.LIZLLL);
                    sb5.append('-');
                    sb5.append(toastCode2);
                    sb5.append('-');
                    sb5.append(j2);
                    kevaLIZIZ2.storeInt(StringBuilderCache.release(sb5), 2);
                    c15kz2.LIZLLL(j, toastCode);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super((LifecycleOwner) null);
            }
        }, null);
    }
}
