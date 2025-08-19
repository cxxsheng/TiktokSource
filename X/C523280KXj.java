package X;

import android.app.Activity;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.property.ToolAddScTextRootScene;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.ugc.aweme.DownloadInfo;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.CommonData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.InitialScene;
import com.ss.ugc.aweme.creation.JumpType;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.Mode;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S0800000_9;
import kotlin.jvm.internal.ALambdaS1S0900000_9;
import kotlin.jvm.internal.ALambdaS22S0600000_12;
import kotlin.jvm.internal.ALambdaS24S0500000_9;
import kotlin.jvm.internal.ALambdaS2S0800000_12;
import kotlin.jvm.internal.ALambdaS2S0900000_12;
import kotlin.jvm.internal.ALambdaS89S0400000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KXj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C523280KXj {
    public final InitialScene LIZ;

    public C523280KXj(InitialScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
    }

    public final void LIZ(final Activity activity, final CameraComposer cameraComposer, EditComposerCompat editComposerCompat, final EditorComposer editorComposer, final PublishComposer publishComposer, final AlbumComposer albumComposer, final BizData bizData, final DataConfig dataConfig, CommonData commonData, final FeatureConfig featureConfig, final FlowConfig flowConfig, final Callback callback) {
        String url;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cameraComposer, "cameraComposer");
        Intrinsics.checkNotNullParameter(editComposerCompat, "editComposerCompat");
        Intrinsics.checkNotNullParameter(publishComposer, "publishComposer");
        Intrinsics.checkNotNullParameter(albumComposer, "albumComposer");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        InitialScene initialScene = this.LIZ;
        if (initialScene == InitialScene.INITIALSCENE_CAMERA) {
            C0LBT.LIZ(activity, cameraComposer, editComposerCompat, editorComposer, publishComposer, albumComposer, bizData, dataConfig, commonData, featureConfig, flowConfig, callback);
            return;
        }
        if (initialScene == InitialScene.INITIALSCENE_ALBUM) {
            IExternalService.Companion.asyncSpi(activity).execute(new ALambdaS1S0900000_9(editorComposer, dataConfig, activity, albumComposer, publishComposer, bizData, featureConfig, callback, editComposerCompat, 1));
            return;
        }
        String url2 = null;
        if (initialScene == InitialScene.INITIALSCENE_EDITOR) {
            if (commonData.getType() != JumpType.JUMPTYPE_DOWNLOAD_VIDEO.getValue()) {
                DownloadInfo downloadVideoInfo = editComposerCompat.getDownloadVideoInfo();
                if (downloadVideoInfo != null) {
                    url = downloadVideoInfo.getUrl();
                } else {
                    url = null;
                }
                if (TextUtils.isEmpty(url)) {
                    IExternalService.Companion.asyncSpi(activity).execute(new ALambdaS1S0800000_9(editorComposer, activity, publishComposer, bizData, dataConfig, featureConfig, callback, editComposerCompat, 4));
                    return;
                }
            }
            DownloadInfo downloadVideoInfo2 = editComposerCompat.getDownloadVideoInfo();
            if (downloadVideoInfo2 != null) {
                url2 = downloadVideoInfo2.getUrl();
            }
            if (TextUtils.isEmpty(url2)) {
                return;
            }
            IExternalService.Companion.asyncSpi(activity).execute(new ALambdaS2S0800000_12(activity, editComposerCompat, editorComposer, publishComposer, bizData, dataConfig, featureConfig, callback, 4));
            return;
        }
        if (initialScene == InitialScene.INITIALSCENE_PUBLISH) {
            if (editorComposer == null) {
                return;
            }
            IExternalService.Companion.asyncSpi(activity).execute(new ALambdaS22S0600000_12(activity, editorComposer, publishComposer, bizData, dataConfig, callback, 10));
            return;
        }
        if (initialScene == InitialScene.INITIALSCENE_SILENTLY) {
            IExternalService.Companion.asyncSpi(activity).execute(new ALambdaS24S0500000_9(activity, editComposerCompat, publishComposer, bizData, callback, 3));
            return;
        }
        if (initialScene == InitialScene.INITIALSCENE_AIGC) {
            IExternalService.Companion.asyncSpi(activity).execute(new ALambdaS2S0900000_12(editorComposer, activity, cameraComposer, albumComposer, publishComposer, bizData, featureConfig, flowConfig, callback, 4));
            return;
        }
        if (initialScene != InitialScene.INITIALSCENE_CUSTOM) {
            return;
        }
        if (ToolAddScTextRootScene.LIZ()) {
            IExternalService.Companion.asyncSpi(activity).execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.social.composer.CustomRouter$startComposer$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                    IExternalService execute = iExternalService;
                    Intrinsics.checkNotNullParameter(execute, "$this$execute");
                    execute.composerService().start(activity, CreationDslKt.creation(new ALambdaS1S0900000_9(cameraComposer, editorComposer, publishComposer, albumComposer, dataConfig, bizData, featureConfig, flowConfig, callback, 2)));
                    return Unit.INSTANCE;
                }
            });
        } else {
            if (dataConfig == null) {
                return;
            }
            if (dataConfig.getTextConfig() != null) {
                Mode mode = cameraComposer.getMode();
                if (mode == null) {
                    mode = new Mode(null, new LinkedHashMap(), null, new LinkedHashMap(), new ArrayList(), new ArrayList());
                }
                mode.setCurrentMode("text");
                cameraComposer.setMode(mode);
                C0LBT.LIZ(activity, cameraComposer, editComposerCompat, editorComposer, publishComposer, albumComposer, bizData, dataConfig, commonData, featureConfig, flowConfig, callback);
            }
        }
        if (dataConfig == null || dataConfig.getAigcConfig() == null) {
            return;
        }
        IExternalService.Companion.asyncSpi(activity).execute(new ALambdaS89S0400000_9(activity, cameraComposer, bizData, dataConfig, 12));
    }
}
