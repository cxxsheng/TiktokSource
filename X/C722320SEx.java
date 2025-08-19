package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SEx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C722320SEx {
    public static final String LIZIZ(PackEditorRuntime packEditor) {
        Intrinsics.checkNotNullParameter(packEditor, "packEditor");
        String strRelease = "";
        for (InterfaceC732090Sgu interfaceC732090Sgu : packEditor.LJIIJ().LLJ()) {
            if (FileUtils.LIZJ(interfaceC732090Sgu.getResourceInfo().getFirst())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(C0HJ8.LIZIZ(interfaceC732090Sgu.getResourceInfo().getFirst()));
                sb.append(interfaceC732090Sgu.LJJIJ().getStartTimeInTrack());
                sb.append(interfaceC732090Sgu.LJJIJ().getEndTimeInTrack());
                strRelease = StringBuilderCache.release(sb);
            }
        }
        return strRelease;
    }

    public static final String LIZ(PackEditorRuntime packEditor, Effect effect) {
        String effectId;
        Intrinsics.checkNotNullParameter(packEditor, "packEditor");
        String strLIZIZ = LIZIZ(packEditor);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZIZ);
        if (effect != null) {
            effectId = effect.getEffectId();
        } else {
            effectId = null;
        }
        sb.append(effectId);
        return StringBuilderCache.release(sb);
    }
}
