package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import dmt.av.video.editorfactory.VEVideoEditor;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S1Z, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S1Z {
    public static final Keva LIZ = Keva.getRepo("keva_multi_segment_info");

    public static void LIZ(final VEVideoEditor veVideoEditor, final String stickerId, C0GU1 effectPlatform) {
        Intrinsics.checkNotNullParameter(veVideoEditor, "veVideoEditor");
        Intrinsics.checkNotNullParameter(stickerId, "stickerId");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        if (stickerId.length() == 0) {
            return;
        }
        String string = LIZ.getString(stickerId, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (FileUtils.LIZJ(string)) {
            veVideoEditor.LJJIJL(string);
        } else {
            effectPlatform.LIZJ(CollectionsKt__CollectionsJVMKt.listOf(stickerId), true, null, new IFetchEffectListListener() { // from class: X.0S1a
                @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListListener
                public final void onFail(ExceptionResult exceptionResult) {
                }

                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                public final void onSuccess(List<Effect> list) {
                    List<Effect> list2 = list;
                    if (list2 != null && !list2.isEmpty()) {
                        veVideoEditor.LJJIJL(list2.get(0).getUnzipPath());
                        Keva keva = C0S1Z.LIZ;
                        String stickerId2 = stickerId;
                        String path = list2.get(0).getUnzipPath();
                        Intrinsics.checkNotNullParameter(stickerId2, "stickerId");
                        Intrinsics.checkNotNullParameter(path, "path");
                        C0S1Z.LIZ.storeString(stickerId2, path);
                    }
                }
            });
        }
    }
}
