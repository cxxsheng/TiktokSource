package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.nle.InfiniMultiNLEHelper;
import com.ss.android.ugc.aweme.tools.infini.core.project.InfiniPack;

/* renamed from: X.0SwN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC741680SwN extends InterfaceC1386520m4l<InfiniPackData, PackComposer> {
    @Override // X.InterfaceC1386520m4l
    InfiniPackData LIZ(boolean z);

    void LJ();

    boolean LJIIIZ(String str, String str2, RenderBuz renderBuz);

    InfiniPack LJIIL();

    boolean LJIILJJIL();

    void LJIILL();

    String LJIJI();

    void LJIJJLI(InfiniPackMode infiniPackMode);

    InfiniMultiNLEHelper LJIL();

    void LJJ();

    NLEModel LJJIFFI();

    NLEEditor LJJIIJ();

    boolean LJJIIZ();

    int LJJIJIIJI(PackEditorRuntime packEditorRuntime, InfiniPackData infiniPackData);

    void LJJIJL(String str);

    void LJJIL(InfiniMultiNLEHelper infiniMultiNLEHelper);

    NLEModel LJJIZ();

    CreationData getCreationData();

    InfiniPackData getData();

    PackEditorRuntime getEditor();

    InfiniPackMode getMode();

    int getPlayDuration();
}
