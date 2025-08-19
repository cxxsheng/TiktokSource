package X;

import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U6w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C771190U6w implements InterfaceC771450U7w {
    public final InterfaceC756950Tfu LIZ;

    @Override // X.InterfaceC771450U7w
    public final AbstractC771170U6u getScene() {
        return new AbstractC771170U6u() { // from class: X.0U76
        };
    }

    public C771190U6w(InterfaceC756950Tfu infProject) {
        Intrinsics.checkNotNullParameter(infProject, "infProject");
        this.LIZ = infProject;
    }

    @Override // X.InterfaceC771450U7w
    public final boolean LJI(C0U6I config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return config.LIZJ instanceof C0U7D;
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZ(C771410U7s config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZLLL)) {
            return;
        }
        C771150U6s.LIZ(this, "beforeApply", config.LIZLLL.LIZJ, "image_commit");
        C771160U6t c771160U6t = config.LJ;
        if (c771160U6t == null || c771160U6t.LJFF == null) {
            PackEditor.LIZ(config.LIZLLL.LIZIZ.getEditor());
        }
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZIZ(C771070U6k config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZJ)) {
            return;
        }
        C771150U6s.LIZ(this, "beforeRemove", config.LIZJ.LIZJ, "image_commit");
        PackEditor.LIZ(config.LIZJ.LIZIZ.getEditor());
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZLLL(C771410U7s c771410U7s, TaskStatus taskStatus) {
        C429880Gmd.LIZ(c771410U7s, taskStatus);
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZJ(C771410U7s config, ArrayList<TrackChangeInfo> arrayList) {
        InterfaceC741680SwN interfaceC741680SwN;
        InterfaceC771180U6v interfaceC771180U6v;
        InterfaceC771180U6v interfaceC771180U6v2;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZLLL)) {
            return;
        }
        C771150U6s.LIZ(this, "applySuccess", config.LIZLLL.LIZJ, "image_commit");
        C771160U6t c771160U6t = config.LJ;
        if (c771160U6t == null || (interfaceC741680SwN = c771160U6t.LJFF) == null) {
            interfaceC741680SwN = config.LIZLLL.LIZIZ;
        }
        PackEditorRuntime editor = interfaceC741680SwN.getEditor();
        C771160U6t c771160U6t2 = config.LJ;
        if (c771160U6t2 != null && (interfaceC771180U6v2 = c771160U6t2.LIZIZ) != null) {
            interfaceC771180U6v2.LIZIZ();
        }
        editor.LIZIZ();
        C771160U6t c771160U6t3 = config.LJ;
        if (c771160U6t3 != null && (interfaceC771180U6v = c771160U6t3.LIZIZ) != null) {
            interfaceC771180U6v.LIZ();
        }
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LJ(C771410U7s config, NPError nPError) {
        PackEditorRuntime editor;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZLLL)) {
            return;
        }
        C771150U6s.LIZ(this, "applyFail", config.LIZLLL.LIZJ, "image_commit");
        C771160U6t c771160U6t = config.LJ;
        if (c771160U6t != null && c771160U6t.LJFF != null && CollectionsKt___CollectionsKt.contains(this.LIZ.LJJIJLIJ(), config.LJ.LJFF)) {
            InterfaceC741680SwN interfaceC741680SwN = config.LJ.LJFF;
            if (interfaceC741680SwN != null && (editor = interfaceC741680SwN.getEditor()) != null) {
                editor.LIZIZ();
                return;
            }
            return;
        }
        config.LIZLLL.LIZIZ.getEditor().LIZIZ();
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LJFF(C771070U6k config, ArrayList<TrackChangeInfo> arrayList) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!LJI(config.LIZJ)) {
            return;
        }
        C771150U6s.LIZ(this, "removeSuccess", config.LIZJ.LIZJ, "image_commit");
        C771160U6t c771160U6t = config.LIZLLL;
        if (c771160U6t == null) {
            return;
        }
        InterfaceC741680SwN interfaceC741680SwN = config.LIZJ.LIZIZ;
        PackEditorRuntime editor = interfaceC741680SwN.getEditor();
        if (config.LIZ != null) {
            if (!C760580Tll.LJII(interfaceC741680SwN) && c771160U6t.LIZLLL && c771160U6t.LJ) {
                editor.LIZIZ();
                return;
            } else {
                if (C760580Tll.LJII(interfaceC741680SwN) || !C0U83.LIZLLL(config.LIZIZ) || C0U83.LIZLLL(config.LIZ)) {
                    return;
                }
                editor.LIZIZ();
                return;
            }
        }
        editor.LIZIZ();
    }
}
