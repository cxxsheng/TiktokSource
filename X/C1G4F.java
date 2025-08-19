package X;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.infini.tag.InfiniTagPanelScene;
import com.ss.android.ugc.tools.view.style.StyleEditText;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import java.util.HashMap;

/* renamed from: X.1G4F, reason: invalid class name */
/* loaded from: classes47.dex */
public interface C1G4F {
    String LIZIZ();

    HashMap<String, C2318551FiU> LIZJ();

    void LIZLLL();

    InfiniPackData LJ();

    boolean LJFF();

    void LJI();

    void LJII(String str);

    void LJIIIIZZ(String str, boolean z);

    void LJIIIZ(String str);

    void LJIIJ();

    void LJIIJJI(StyleEditText styleEditText, String str);

    void LJIIL(TagInteractionStickerStruct tagInteractionStickerStruct);

    void LJIILIIL(String str);

    int LJJJJLI();

    CreationData getCreationData();

    InfiniTagPanelScene getLifecycleOwner();

    void onTextChange(String str);
}
