package X;

import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.edit.StickerDsl;
import com.ss.ugc.aweme.EditorComposer;
import com.ss.ugc.aweme.EditorInstance;
import com.ss.ugc.aweme.sticker.StickersConfig;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0L8A, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L8A {
    public static StickerDsl LIZ(Creation creation) {
        EditorComposer infiniEditor;
        List<EditorInstance> instances;
        EditorInstance editorInstance;
        StickersConfig stickerConfig;
        List<EditorInstance> instances2;
        EditorInstance editorInstance2;
        List<EditorInstance> instances3;
        EditorInstance editorInstance3;
        EditorComposer infiniEditor2 = creation.getInfiniEditor();
        if ((infiniEditor2 == null || (instances3 = infiniEditor2.getInstances()) == null || (editorInstance3 = (EditorInstance) CollectionsKt___CollectionsKt.firstOrNull((List) instances3)) == null || editorInstance3.getStickerConfig() == null) && (infiniEditor = creation.getInfiniEditor()) != null && (instances = infiniEditor.getInstances()) != null && (editorInstance = (EditorInstance) CollectionsKt___CollectionsKt.firstOrNull((List) instances)) != null) {
            editorInstance.setStickerConfig(new StickerDsl());
        }
        EditorComposer infiniEditor3 = creation.getInfiniEditor();
        if (infiniEditor3 != null && (instances2 = infiniEditor3.getInstances()) != null && (editorInstance2 = (EditorInstance) CollectionsKt___CollectionsKt.firstOrNull((List) instances2)) != null) {
            stickerConfig = editorInstance2.getStickerConfig();
        } else {
            stickerConfig = null;
        }
        if (!(stickerConfig instanceof StickerDsl)) {
            return null;
        }
        return (StickerDsl) stickerConfig;
    }
}
