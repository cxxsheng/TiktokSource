package X;

import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U6y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C771210U6y implements InterfaceC771450U7w {
    @Override // X.InterfaceC771450U7w
    public final AbstractC771170U6u getScene() {
        return new AbstractC771170U6u() { // from class: X.0U73
        };
    }

    @Override // X.InterfaceC771450U7w
    public final boolean LJI(C0U6I config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return config.LIZJ instanceof AbstractC770990U6c;
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZ(C771410U7s config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZLLL)) {
            return;
        }
        C771150U6s.LIZ(this, "beforeApply", config.LIZLLL.LIZJ, "video_after_commit");
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZIZ(C771070U6k config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZJ)) {
            return;
        }
        C771150U6s.LIZ(this, "beforeRemove", config.LIZJ.LIZJ, "video_after_commit");
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZLLL(C771410U7s c771410U7s, TaskStatus taskStatus) {
        C429880Gmd.LIZ(c771410U7s, taskStatus);
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LJ(C771410U7s config, NPError nPError) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZLLL)) {
            return;
        }
        C771150U6s.LIZ(this, "applyFail", config.LIZLLL.LIZJ, "video_after_commit");
        config.LIZLLL.LIZIZ.getEditor().LIZIZ();
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LJFF(C771070U6k config, ArrayList<TrackChangeInfo> arrayList) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZJ)) {
            return;
        }
        C771150U6s.LIZ(this, "removeSuccess", config.LIZJ.LIZJ, "video_after_commit");
        PackEditorRuntime editor = config.LIZJ.LIZIZ.getEditor();
        if (config.LIZ == null) {
            editor.LIZIZ();
        }
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZJ(C771410U7s config, ArrayList<TrackChangeInfo> arrayList) {
        InterfaceC771180U6v interfaceC771180U6v;
        InterfaceC771180U6v interfaceC771180U6v2;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZLLL)) {
            return;
        }
        C771150U6s.LIZ(this, "applySuccess", config.LIZLLL.LIZJ, "video_after_commit");
        PackEditorRuntime editor = config.LIZLLL.LIZIZ.getEditor();
        C771160U6t c771160U6t = config.LJ;
        if (c771160U6t != null && (interfaceC771180U6v2 = c771160U6t.LIZIZ) != null) {
            interfaceC771180U6v2.LIZIZ();
        }
        editor.LIZIZ();
        C771160U6t c771160U6t2 = config.LJ;
        if (c771160U6t2 != null && (interfaceC771180U6v = c771160U6t2.LIZIZ) != null) {
            interfaceC771180U6v.LIZ();
        }
        C0U6Y c0u6y = config.LIZLLL.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video_after_commit");
        sb.append(" commit end");
        C771150U6s.LIZ(this, "applySuccess", c0u6y, StringBuilderCache.release(sb));
    }
}
