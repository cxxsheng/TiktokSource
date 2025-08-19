package X;

import Y.AObjectS41S0000000_35;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.face.FaceService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.io.File;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0vw2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1765510vw2 {
    public static volatile String LIZIZ;
    public static volatile String LIZJ;
    public static volatile String LIZLLL;
    public static final C1765510vw2 LIZ = new C1765510vw2();
    public static volatile String LJ = "M";
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new AObjectS41S0000000_35(8));

    public static String LIZ() {
        String str = LJ;
        if (Intrinsics.areEqual(str, "F")) {
            return LIZIZ;
        }
        if (Intrinsics.areEqual(str, "M")) {
            return LIZJ;
        }
        CJHelper.LIZJ().e("CJEffectDownloader", "getEffectPath() is null");
        JSONObject jSONObject = new JSONObject();
        KtSafeMethodExtensionKt.safePut(jSONObject, "host_update_version_code", Integer.valueOf(CJHelper.LIZIZ().getHostUpdateVersionCode()));
        KtSafeMethodExtensionKt.safePut(jSONObject, "aid", CJHelper.LIZIZ().getHostAid());
        KtSafeMethodExtensionKt.safePut(jSONObject, "params_for_special", "tppp");
        CJHelper.LIZ().onEventV3("wallet_rd_face_half_null_effect_path", jSONObject);
        return "";
    }

    public static void LIZIZ(final String str, String str2, final FaceService.IFaceServiceCallback iFaceServiceCallback) {
        boolean zExists;
        if (str2 != null && (!StringsKt__StringsKt.isBlank(str2))) {
            if (FileAdapterUtils.LJIJJLI(str2)) {
                zExists = FileAdapterUtils.LJIJJ(str2, null);
            } else {
                zExists = new File(str2).exists();
            }
            if (zExists) {
                if (str2 != null && (true ^ StringsKt__StringsKt.isBlank(str2))) {
                    C1765460vvx.LIZ.getClass();
                    boolean zLIZLLL = C1765460vvx.LIZLLL(str2);
                    if (iFaceServiceCallback != null) {
                        iFaceServiceCallback.callback(Boolean.TRUE);
                    }
                    if (zLIZLLL) {
                        ALogService aLogServiceLIZJ = CJHelper.LIZJ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("loadEffect invoke successful recorder.switchEffect path:");
                        sb.append(str2);
                        aLogServiceLIZJ.i("CJEffectDownloader", StringBuilderCache.release(sb));
                        return;
                    }
                    return;
                }
                if (iFaceServiceCallback != null) {
                    iFaceServiceCallback.callback(Boolean.FALSE);
                }
                CJHelper.LIZJ().e("CJEffectDownloader", "path exist but path is null");
                return;
            }
        }
        ((C0GDR) LJFF.getValue()).LIZJ(CollectionsKt__CollectionsJVMKt.listOf("86593674"), true, null, new IFetchEffectListListener() { // from class: X.0vw1
            public final /* synthetic */ String LIZIZ = "86593674";

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
            public final void onFail(ExceptionResult exceptionResult) {
                String msg;
                FaceService.IFaceServiceCallback<Boolean> iFaceServiceCallback2 = iFaceServiceCallback;
                if (iFaceServiceCallback2 != null) {
                    iFaceServiceCallback2.callback(Boolean.FALSE);
                }
                ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadEffect failed id: ");
                sb2.append(this.LIZIZ);
                sb2.append(", reason: ");
                if (exceptionResult == null || (msg = exceptionResult.getMsg()) == null) {
                    msg = "unknown";
                }
                sb2.append(msg);
                aLogServiceLIZJ2.e("CJEffectDownloader", StringBuilderCache.release(sb2));
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(List<Effect> list) {
                List<Effect> list2 = list;
                if (list2 != null) {
                    String str3 = str;
                    FaceService.IFaceServiceCallback<Boolean> iFaceServiceCallback2 = iFaceServiceCallback;
                    for (Effect effect : list2) {
                        int iHashCode = str3.hashCode();
                        if (iHashCode != 70) {
                            if (iHashCode != 72) {
                                if (iHashCode == 77 && str3.equals("M")) {
                                    C1765510vw2 c1765510vw2 = C1765510vw2.LIZ;
                                    C1765510vw2.LIZJ = effect.getUnzipPath();
                                    String str4 = C1765510vw2.LIZJ;
                                    if (str4 != null && (!StringsKt__StringsKt.isBlank(str4))) {
                                        C1765460vvx.LIZ.getClass();
                                        boolean zLIZLLL2 = C1765460vvx.LIZLLL(str4);
                                        if (iFaceServiceCallback2 != null) {
                                            iFaceServiceCallback2.callback(Boolean.TRUE);
                                        }
                                        if (zLIZLLL2) {
                                            ALogService aLogServiceLIZJ2 = CJHelper.LIZJ();
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("loadEffect invoke successful recorder.switchEffect path:");
                                            sb2.append(str4);
                                            aLogServiceLIZJ2.i("CJEffectDownloader", StringBuilderCache.release(sb2));
                                            return;
                                        }
                                        return;
                                    }
                                    if (iFaceServiceCallback2 != null) {
                                        iFaceServiceCallback2.callback(Boolean.FALSE);
                                    }
                                    CJHelper.LIZJ().e("CJEffectDownloader", "get boy unzipPath is null");
                                    return;
                                }
                            } else if (str3.equals("H")) {
                                String unzipPath = effect.getUnzipPath();
                                if (unzipPath != null && (!StringsKt__StringsKt.isBlank(unzipPath))) {
                                    C1765510vw2 c1765510vw22 = C1765510vw2.LIZ;
                                    C1765510vw2.LIZLLL = unzipPath;
                                    C1765510vw2.LIZJ = unzipPath;
                                    C1765510vw2.LIZIZ = unzipPath;
                                    C1765460vvx.LIZ.getClass();
                                    boolean zLIZLLL3 = C1765460vvx.LIZLLL(unzipPath);
                                    if (iFaceServiceCallback2 != null) {
                                        iFaceServiceCallback2.callback(Boolean.TRUE);
                                    }
                                    if (!zLIZLLL3) {
                                        return;
                                    }
                                    ALogService aLogServiceLIZJ3 = CJHelper.LIZJ();
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("loadEffect invoke successful recorder.switchEffect path:");
                                    sb3.append(unzipPath);
                                    aLogServiceLIZJ3.i("CJEffectDownloader", StringBuilderCache.release(sb3));
                                    return;
                                }
                                if (iFaceServiceCallback2 != null) {
                                    iFaceServiceCallback2.callback(Boolean.FALSE);
                                }
                                CJHelper.LIZJ().e("CJEffectDownloader", "get neutral unzipPath is null");
                                return;
                            }
                        } else if (str3.equals("F")) {
                            C1765510vw2 c1765510vw23 = C1765510vw2.LIZ;
                            C1765510vw2.LIZIZ = effect.getUnzipPath();
                            String str5 = C1765510vw2.LIZIZ;
                            if (str5 != null && (!StringsKt__StringsKt.isBlank(str5))) {
                                C1765460vvx.LIZ.getClass();
                                boolean zLIZLLL4 = C1765460vvx.LIZLLL(str5);
                                if (iFaceServiceCallback2 != null) {
                                    iFaceServiceCallback2.callback(Boolean.TRUE);
                                }
                                if (!zLIZLLL4) {
                                    return;
                                }
                                ALogService aLogServiceLIZJ4 = CJHelper.LIZJ();
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("loadEffect invoke successful recorder.switchEffect path:");
                                sb4.append(str5);
                                aLogServiceLIZJ4.i("CJEffectDownloader", StringBuilderCache.release(sb4));
                                return;
                            }
                            if (iFaceServiceCallback2 != null) {
                                iFaceServiceCallback2.callback(Boolean.FALSE);
                            }
                            CJHelper.LIZJ().e("CJEffectDownloader", "get girl unzipPath is null");
                            return;
                        }
                    }
                }
                FaceService.IFaceServiceCallback<Boolean> iFaceServiceCallback3 = iFaceServiceCallback;
                if (iFaceServiceCallback3 != null) {
                    iFaceServiceCallback3.callback(Boolean.FALSE);
                }
                ALogService aLogServiceLIZJ5 = CJHelper.LIZJ();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("loadEffect failed id: ");
                sb5.append(this.LIZIZ);
                sb5.append(", reason: response not match id");
                aLogServiceLIZJ5.e("CJEffectDownloader", StringBuilderCache.release(sb5));
            }
        });
    }
}
