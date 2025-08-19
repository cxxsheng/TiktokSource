package X;

import android.app.Activity;
import android.app.Fragment;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.framework.services.IStickerService;
import com.ss.android.ugc.aweme.tools.ToolsUrlModel;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nKS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1434690nKS {
    public static final IStickerService.FaceSticker LIZIZ(Effect effect) {
        if (effect != null) {
            IStickerService.FaceSticker faceSticker = new IStickerService.FaceSticker();
            faceSticker.id = effect.getId();
            faceSticker.stickerId = Long.parseLong(effect.getEffectId());
            faceSticker.resourceId = effect.getResourceId();
            UrlModel fileUrl = effect.getFileUrl();
            Intrinsics.checkNotNullParameter(fileUrl, "<this>");
            ToolsUrlModel toolsUrlModel = new ToolsUrlModel();
            toolsUrlModel.LIZJ(fileUrl.getUri());
            toolsUrlModel.LIZLLL(fileUrl.getUrlList());
            faceSticker.fileUrl = toolsUrlModel;
            UrlModel iconUrl = effect.getIconUrl();
            Intrinsics.checkNotNullParameter(iconUrl, "<this>");
            ToolsUrlModel toolsUrlModel2 = new ToolsUrlModel();
            toolsUrlModel2.LIZJ(iconUrl.getUri());
            toolsUrlModel2.LIZLLL(iconUrl.getUrlList());
            faceSticker.iconUrl = toolsUrlModel2;
            faceSticker.localPath = effect.getUnzipPath();
            faceSticker.name = effect.getName();
            faceSticker.hint = effect.getHint();
            faceSticker.types = effect.getTypes();
            faceSticker.tags = effect.getTags();
            faceSticker.requirements = effect.getRequirements();
            faceSticker.sdkExtra = effect.getSdkExtra();
            faceSticker.extra = effect.getExtra();
            return faceSticker;
        }
        return null;
    }

    public static final void LIZ(Activity activity, Intent intent, int i, Function3<? super Integer, ? super Integer, ? super Intent, Unit> onActivityResult) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(onActivityResult, "onActivityResult");
        Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("async_task");
        C0L14 c0l14 = new C0L14();
        c0l14.a = intent;
        Bundle bundle = new Bundle();
        bundle.putInt("extra_request_code", i);
        c0l14.setArguments(bundle);
        c0l14.b = onActivityResult;
        if (fragmentFindFragmentByTag != null) {
            activity.getFragmentManager().beginTransaction().remove(fragmentFindFragmentByTag).commitAllowingStateLoss();
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(activity.getFragmentManager().beginTransaction(), c0l14, "async_task").commitAllowingStateLoss();
    }
}
