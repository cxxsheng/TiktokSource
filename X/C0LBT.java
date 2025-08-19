package X;

import android.app.Activity;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Callback;
import com.ss.android.ugc.aweme.services.composer.edit.EditComposerCompat;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.shortvideo.model.DuetRecordShortcutConfig;
import com.ss.android.ugc.aweme.shortvideo.model.SwitchMain;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creation.CommonData;
import com.ss.ugc.aweme.creation.DataConfig;
import com.ss.ugc.aweme.creation.JumpType;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.DuetMovie;
import com.ss.ugc.aweme.creation.camera.DuetSwitchMain;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import kotlin.jvm.internal.ALambdaS0S01100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LBT, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LBT {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Activity activity, CameraComposer cameraComposer, EditComposerCompat editComposerCompat, EditorComposer editorComposer, PublishComposer publishComposer, AlbumComposer albumComposer, BizData bizData, DataConfig dataConfig, CommonData commonData, FeatureConfig featureConfig, FlowConfig flowConfig, Callback callback) {
        String awemeId;
        DuetMovie duetMovie;
        String awemeId2;
        String awemeId3;
        String duetOrigin;
        String originDuetResourceUri;
        Boolean support;
        DuetSwitchMain switchMain;
        DuetSwitchMain switchMain2;
        String awemeId4;
        Activity activity2 = activity;
        Intrinsics.checkNotNullParameter(activity2, "activity");
        Intrinsics.checkNotNullParameter(cameraComposer, "cameraComposer");
        Intrinsics.checkNotNullParameter(editComposerCompat, "editComposerCompat");
        Intrinsics.checkNotNullParameter(publishComposer, "publishComposer");
        Intrinsics.checkNotNullParameter(albumComposer, "albumComposer");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        Intrinsics.checkNotNullParameter(commonData, "commonData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Integer defaultMode = null;
        if (commonData.getType() != JumpType.JUMPTYPE_DUET_VIDEO.getValue()) {
            DuetMovie duetMovie2 = cameraComposer.getDuetMovie();
            if (duetMovie2 != null) {
                awemeId4 = duetMovie2.getAwemeId();
            } else {
                awemeId4 = null;
            }
            if (TextUtils.isEmpty(awemeId4)) {
                IExternalService.Companion.asyncSpi(activity2).execute(new ALambdaS0S01100000_12(editorComposer, dataConfig, activity2, cameraComposer, publishComposer, bizData, featureConfig, flowConfig, albumComposer, callback, editComposerCompat, 1));
                return;
            }
        }
        DuetMovie duetMovie3 = cameraComposer.getDuetMovie();
        if (duetMovie3 != null) {
            awemeId = duetMovie3.getAwemeId();
        } else {
            awemeId = null;
        }
        if (TextUtils.isEmpty(awemeId) || (duetMovie = cameraComposer.getDuetMovie()) == null) {
            return;
        }
        if (activity2.isFinishing() || activity2.isDestroyed()) {
            activity2 = ActivityStack.getValidTopActivity();
        }
        DuetRecordShortcutConfig.Builder builder = new DuetRecordShortcutConfig.Builder();
        DuetMovie duetMovie4 = cameraComposer.getDuetMovie();
        if (duetMovie4 != null) {
            awemeId2 = duetMovie4.getAwemeId();
        } else {
            awemeId2 = null;
        }
        builder.duetFromAwemeId(awemeId2);
        DuetMovie duetMovie5 = cameraComposer.getDuetMovie();
        if (duetMovie5 == null || (awemeId3 = duetMovie5.getDuetGroupId()) == null) {
            DuetMovie duetMovie6 = cameraComposer.getDuetMovie();
            if (duetMovie6 != null) {
                awemeId3 = duetMovie6.getAwemeId();
            } else {
                awemeId3 = null;
            }
        }
        builder.duetGroupId(awemeId3);
        DuetMovie duetMovie7 = cameraComposer.getDuetMovie();
        if (duetMovie7 == null || (duetOrigin = duetMovie7.getDuetOriginalGroupId()) == null) {
            DuetMovie duetMovie8 = cameraComposer.getDuetMovie();
            if (duetMovie8 != null) {
                duetOrigin = duetMovie8.getDuetOrigin();
            } else {
                duetOrigin = null;
            }
        }
        builder.duetOriginalGroupId(duetOrigin);
        builder.context(activity2);
        builder.enterFrom(bizData.getEnterFrom());
        builder.shootWay(bizData.getShootWay());
        builder.enterMethod(bizData.getEnterMethod());
        builder.isDuetSing(duetMovie.isDuetSing());
        DuetMovie duetMovie9 = cameraComposer.getDuetMovie();
        if (duetMovie9 != null) {
            originDuetResourceUri = duetMovie9.getOriginDuetResourceUri();
        } else {
            originDuetResourceUri = null;
        }
        builder.originDuetResourceUri(originDuetResourceUri);
        DuetMovie duetMovie10 = cameraComposer.getDuetMovie();
        if (duetMovie10 != null && (switchMain2 = duetMovie10.getSwitchMain()) != null) {
            support = switchMain2.getSupport();
        } else {
            support = null;
        }
        DuetMovie duetMovie11 = cameraComposer.getDuetMovie();
        if (duetMovie11 != null && (switchMain = duetMovie11.getSwitchMain()) != null) {
            defaultMode = switchMain.getDefaultMode();
        }
        builder.switchMain(new SwitchMain(support, defaultMode));
        DuetRecordShortcutConfig duetRecordShortcutConfigBuild = builder.build();
        cameraComposer.getDuetMovie();
        C2317371Fga.LJJIFFI.goComposerDuetWithMovie(duetRecordShortcutConfigBuild, cameraComposer, editComposerCompat, publishComposer, bizData, null, callback);
    }
}
