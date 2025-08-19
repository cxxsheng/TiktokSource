package X;

import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.composer.editor.PackComposer;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectData;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.tools.infini.core.nle.InfiniMultiNLEHelper;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Tfu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public interface InterfaceC756950Tfu extends InterfaceC1386520m4l<InfiniProjectData, InfiniComposer> {
    @Override // X.InterfaceC1386520m4l
    InfiniProjectData LIZ(boolean z);

    boolean LIZIZ();

    boolean LIZJ();

    boolean LIZLLL();

    boolean LJFF();

    boolean LJI();

    void LJII(List list, Function1 function1, boolean z);

    boolean LJIIIIZZ();

    boolean LJIIJ(AVMusic aVMusic, AbstractC722690SGi abstractC722690SGi);

    void LJIIJJI(Pair<Integer, Integer> pair, RenderChangeFrom renderChangeFrom);

    InterfaceC741680SwN LJIILIIL(PackComposer packComposer, Pair<Integer, Integer> pair);

    void LJIILLIIL(InfiniComposer infiniComposer, Pair<Integer, Integer> pair);

    void LJIIZILJ(int i, InterfaceC741680SwN interfaceC741680SwN);

    void LJIJ();

    boolean LJIJJ();

    boolean LJJI();

    void LJJII(List list, Function1 function1, boolean z);

    boolean LJJIII();

    boolean LJJIIJZLJL(InterfaceC741680SwN interfaceC741680SwN);

    void LJJIIZI();

    boolean LJJIJ();

    boolean LJJIJIIJIL();

    void LJJIJIL(InfiniMultiNLEHelper infiniMultiNLEHelper);

    List<InterfaceC741680SwN> LJJIJLIJ();

    void LJJJ(List list, Function1 function1, boolean z, boolean z2);

    CreationData getCreationData();

    InfiniProjectData getData();

    C723090SHw getMusicInfo();

    long getPlayDuration();

    void restore();
}
