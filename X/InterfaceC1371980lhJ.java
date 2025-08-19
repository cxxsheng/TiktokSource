package X;

import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.InfiniSubtitlesTemplateData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.LanguageData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubmitAudioBody;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.subtitle.MiniDraftModel;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.SlotsType;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* renamed from: X.0lhJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public interface InterfaceC1371980lhJ extends InterfaceC383470Ety {
    ArrayList<UtteranceWithWords> B61();

    ArrayList K90();

    void Sk0();

    ConcurrentHashMap<SlotsType, LanguageData> Ub1();

    Flow<AbstractC1371870lh8<SubmitAudioBody>> Va0(SlotsType slotsType, boolean z);

    void bJ(boolean z);

    void cs(SlotsType slotsType, String str, InterfaceC1374030lkc interfaceC1374030lkc);

    void dc0(InfiniSubtitlesTemplateData infiniSubtitlesTemplateData);

    String eN();

    String getLanguage();

    SlotsType hb1();

    int hf();

    void lE0(UtteranceWithWords utteranceWithWords);

    void lF(SlotsType slotsType);

    Object mv(String str, Continuation<? super MiniDraftModel> continuation);

    ArrayList<UtteranceWithWords> np();

    void os(ArrayList<UtteranceWithWords> arrayList);

    void qN(boolean z, boolean z2);

    Unit stop();

    void uY0(InfiniSubtitlesTemplateData infiniSubtitlesTemplateData);

    void yj0(UtteranceWithWords utteranceWithWords, UtteranceWithWords utteranceWithWords2);
}
