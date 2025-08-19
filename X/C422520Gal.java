package X;

import X.C0GHI;
import X.C0GU1;
import X.C1G59;
import X.C2268221DjV;
import X.C2316521FfD;
import X.C2316901Ffp;
import X.C422520Gal;
import android.app.Application;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.shortvideo.STSAuthConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadCustomizedPropConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.AddCustomizedEffectResponse;
import com.ss.ugc.effectplatform.uploader.IEffectPlatformUploadListener;
import java.io.File;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S3102000_9;
import kotlin.jvm.internal.ALambdaS21S2000000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gal, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C422520Gal {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2) {
        String parent;
        String parent2;
        String str3 = null;
        if (str != null) {
            parent = new File(str).getParent();
        } else {
            parent = null;
        }
        if (str2 != null) {
            parent2 = new File(str2).getParent();
        } else {
            parent2 = null;
        }
        if (!Intrinsics.areEqual(parent, parent2) && parent == null) {
            if (parent2 != null) {
                str3 = parent2;
            }
        } else {
            str3 = parent;
        }
        FileUtils.LJIJ(str3);
        FileUtils.LJIJI(str3);
    }

    public static void LIZIZ(final VideoPublishEditModel editModel, final String customizedPropId, final String templatePropId, final String effectZipPath, final String str) {
        final Map map = null;
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(customizedPropId, "customizedPropId");
        Intrinsics.checkNotNullParameter(templatePropId, "templatePropId");
        Intrinsics.checkNotNullParameter(effectZipPath, "effectZipPath");
        C1382910lyw.LJI(new Function1<UploadAuthKeyConfig, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.upload.UploadCustomizedProp$upload$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(UploadAuthKeyConfig uploadAuthKeyConfig) throws NumberFormatException {
                STSAuthConfig sTSAuthConfigLJJLIIIJLJLI;
                UploadCustomizedPropConfig uploadCustomizedPropConfig;
                UploadAuthKeyConfig config = uploadAuthKeyConfig;
                Intrinsics.checkNotNullParameter(config, "config");
                UploadCustomizedPropConfig uploadCustomizedPropConfig2 = config.k;
                if (uploadCustomizedPropConfig2 != null && (sTSAuthConfigLJJLIIIJLJLI = uploadCustomizedPropConfig2.LJJLIIIJLJLI()) != null && sTSAuthConfigLJJLIIIJLJLI.getAccessKeyId() != null && sTSAuthConfigLJJLIIIJLJLI.getSecretAccessKey() != null && sTSAuthConfigLJJLIIIJLJLI.getSessionToken() != null && sTSAuthConfigLJJLIIIJLJLI.getSpaceName() != null && (uploadCustomizedPropConfig = config.k) != null && uploadCustomizedPropConfig.LJJLIIIJLLLLLLLZ() != null) {
                    String accessKeyId = sTSAuthConfigLJJLIIIJLJLI.getAccessKeyId();
                    Intrinsics.checkNotNull(accessKeyId);
                    String secretAccessKey = sTSAuthConfigLJJLIIIJLJLI.getSecretAccessKey();
                    Intrinsics.checkNotNull(secretAccessKey);
                    String sessionToken = sTSAuthConfigLJJLIIIJLJLI.getSessionToken();
                    Intrinsics.checkNotNull(sessionToken);
                    String spaceName = sTSAuthConfigLJJLIIIJLJLI.getSpaceName();
                    Intrinsics.checkNotNull(spaceName);
                    UploadCustomizedPropConfig uploadCustomizedPropConfig3 = config.k;
                    Intrinsics.checkNotNull(uploadCustomizedPropConfig3);
                    String strLJJLIIIJLLLLLLLZ = uploadCustomizedPropConfig3.LJJLIIIJLLLLLLLZ();
                    Intrinsics.checkNotNull(strLJJLIIIJLLLLLLLZ);
                    C2316901Ffp c2316901Ffp = new C2316901Ffp(accessKeyId, secretAccessKey, sessionToken, spaceName, strLJJLIIIJLLLLLLLZ);
                    C0GHI c0ghi = C0GHI.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("UploadCustomizedProp.upload customizedPropId:");
                    sb.append(customizedPropId);
                    sb.append(";templatePropId:");
                    sb.append(templatePropId);
                    sb.append(";effectZipPath:");
                    sb.append(effectZipPath);
                    C1G59.LJI(c0ghi, StringBuilderCache.release(sb));
                    C422520Gal.LIZJ(-1, 0, "upload", customizedPropId, templatePropId, editModel);
                    Application applicationLIZIZ = C2268221DjV.LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(applicationLIZIZ, "getApplication(...)");
                    C0GU1 c0gu1LIZIZ = EffectPlatformExtension.LIZIZ(applicationLIZIZ, true, null);
                    String strLJJLIIIJJIZ = C2316521FfD.LJJLIIIJJIZ();
                    Intrinsics.checkNotNullExpressionValue(strLJJLIIIJJIZ, "getAppId(...)");
                    long j = Long.parseLong(strLJJLIIIJJIZ);
                    final String str2 = customizedPropId;
                    final String str3 = templatePropId;
                    final String str4 = effectZipPath;
                    String str5 = str;
                    Map<String, String> map2 = map;
                    final VideoPublishEditModel videoPublishEditModel = editModel;
                    c0gu1LIZIZ.LJJJJLL(j, str2, str3, str4, str5, c2316901Ffp, map2, new IEffectPlatformUploadListener<AddCustomizedEffectResponse>() { // from class: X.0Gam
                        @Override // com.ss.ugc.effectplatform.uploader.IEffectPlatformUploadListener
                        public final void LIZ() {
                        }

                        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                        public final void onSuccess(Object obj) {
                            AddCustomizedEffectResponse response = (AddCustomizedEffectResponse) obj;
                            Intrinsics.checkNotNullParameter(response, "response");
                            C422520Gal.LIZ(response.getEffectZipPath(), response.getIconPath());
                            C0GHI c0ghi2 = C0GHI.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("UploadCustomizedProp.upload onSuccess:customizedPropId:");
                            sb2.append(str2);
                            sb2.append(";templatePropId:");
                            sb2.append(str3);
                            sb2.append(";effectZipPath:");
                            sb2.append(str4);
                            C1G59.LJI(c0ghi2, StringBuilderCache.release(sb2));
                            C422520Gal.LIZJ(1, 0, "success", str2, str3, videoPublishEditModel);
                        }

                        @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
                        public final void onFail(Object obj, ExceptionResult exception) {
                            String effectZipPath2;
                            AddCustomizedEffectResponse addCustomizedEffectResponse = (AddCustomizedEffectResponse) obj;
                            Intrinsics.checkNotNullParameter(exception, "exception");
                            String iconPath = null;
                            if (addCustomizedEffectResponse != null) {
                                effectZipPath2 = addCustomizedEffectResponse.getEffectZipPath();
                                iconPath = addCustomizedEffectResponse.getIconPath();
                            } else {
                                effectZipPath2 = null;
                            }
                            C422520Gal.LIZ(effectZipPath2, iconPath);
                            C0GHI c0ghi2 = C0GHI.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("UploadCustomizedProp.upload onFail:errorCode:");
                            sb2.append(exception.LIZ);
                            sb2.append(";errorMsg:");
                            sb2.append(exception.LIZIZ);
                            sb2.append(";customizedPropId:");
                            sb2.append(str2);
                            sb2.append(";templatePropId:");
                            sb2.append(str3);
                            sb2.append(";effectZipPath:");
                            sb2.append(str4);
                            C1G59.LJI(c0ghi2, StringBuilderCache.release(sb2));
                            C422520Gal.LIZJ(0, exception.LIZ, exception.LIZIZ, str2, str3, videoPublishEditModel);
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        }, new ALambdaS21S2000000_9(effectZipPath, str, 7), false);
    }

    public static void LIZJ(int i, int i2, String str, String str2, String str3, VideoPublishEditModel videoPublishEditModel) {
        CreativeMonitorExperiment.LJII("custom_prop_upload_state", new ALambdaS0S3102000_9(i, i2, str, str3, str2, videoPublishEditModel, 1));
    }
}
