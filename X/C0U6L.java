package X;

import com.bytedance.creationkit.jni.NPError;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.ies.nle.editor_jni.INLEMediaRuntime;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U6L, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U6L implements InterfaceC771450U7w {
    public final InfiniWindowsPreviewApi LIZ;

    @Override // X.InterfaceC771450U7w
    public final AbstractC771170U6u getScene() {
        return new AbstractC771170U6u() { // from class: X.0U6V
        };
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZ(C771410U7s config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZIZ(C771070U6k config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    public C0U6L(InfiniWindowsPreviewApi windowsPreviewApi) {
        Intrinsics.checkNotNullParameter(windowsPreviewApi, "windowsPreviewApi");
        this.LIZ = windowsPreviewApi;
    }

    @Override // X.InterfaceC771450U7w
    public final boolean LJI(C0U6I config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return config.LIZJ instanceof C0U7D;
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZLLL(C771410U7s c771410U7s, TaskStatus taskStatus) {
        C429880Gmd.LIZ(c771410U7s, taskStatus);
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LJ(C771410U7s config, NPError nPError) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LJFF(C771070U6k config, ArrayList<TrackChangeInfo> arrayList) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC771450U7w, X.C0U79
    public final void LIZJ(C771410U7s config, ArrayList<TrackChangeInfo> arrayList) {
        C771160U6t c771160U6t;
        InterfaceC741680SwN interfaceC741680SwN;
        Intrinsics.checkNotNullParameter(config, "config");
        if (LJI(config.LIZLLL) && (c771160U6t = config.LJ) != null && (interfaceC741680SwN = c771160U6t.LIZ) != null) {
            InterfaceC741680SwN interfaceC741680SwN2 = c771160U6t.LJFF;
            if (interfaceC741680SwN2 != null) {
                interfaceC741680SwN = interfaceC741680SwN2;
            }
            C0U6Y c0u6y = config.LIZLLL.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(config.LJ.LJFF);
            sb.append(' ');
            sb.append(config.LJ.LIZ);
            C771150U6s.LIZ(this, "applySuccess", c0u6y, StringBuilderCache.release(sb));
            PackEditorRuntime editor = interfaceC741680SwN.getEditor();
            if (GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(config.LIZJ)) {
                if (config.LJ.LJFF == null) {
                    this.LIZ.mj(C1373170ljE.LIZIZ);
                    INLEMediaRuntime iNLEMediaRuntimeLJI = interfaceC741680SwN.getEditor().LJIJJ.invoke().LJI();
                    if (iNLEMediaRuntimeLJI != null) {
                        iNLEMediaRuntimeLJI.LJJLL(true);
                    }
                }
                INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILJJIL = editor.LJIILJJIL();
                NLEModel nLEModelLJIIIZ = editor.LIZ.LJIIIZ();
                Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
                iNLEStickerEditorRuntimeLJIILJJIL.LJLLILLLL(nLEModelLJIIIZ, arrayList);
                editor.LJIJI();
                Iterator<T> it = editor.LJIILIIL().LJJIFFI().iterator();
                while (it.hasNext()) {
                    editor.LJIILIIL().LJJIZ((String) it.next());
                }
                INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILJJIL2 = editor.LJIILJJIL();
                NLEModel nLEModelLJIIIZ2 = editor.LIZ.LJIIIZ();
                Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ2, "getModel(...)");
                iNLEStickerEditorRuntimeLJIILJJIL2.LJIJJLI(nLEModelLJIIIZ2, arrayList);
            }
        }
    }
}
