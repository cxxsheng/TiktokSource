package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.query.v2.model.SearchAiQueryData;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0hK1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1203780hK1 {
    SearchAiQueryData D();

    boolean LJIILJJIL(AiCardClientDataHolder aiCardClientDataHolder, boolean z);

    AiCardClientDataHolder LJLIL(int i);

    AiCardClientDataHolder LJLJLJ();

    void LLFF();

    List<AiCardClientDataHolder> LLIILII();

    void LLILII(LinkedHashMap<Integer, AiCardClientDataHolder> linkedHashMap);

    MutableLiveData LLJJL();

    void LLJLILLLLZIIL(AiCardClientDataHolder aiCardClientDataHolder);

    AiCardClientDataHolder LLLFFI(Integer num, boolean z);

    void LLLLIL(Function1<? super AiCardClientDataHolder, Boolean> function1);

    AiCardClientDataHolder LLLLLJIL(String str, boolean z);

    void clear();

    int getToken(String str);

    List<AiCardClientDataHolder> i();

    AiCardClientDataHolder q0(C1197360h9f c1197360h9f, boolean z, int i);

    void remove(int i);

    void remove(String str);

    boolean s0(Integer num);

    void v0(SearchAiQueryData searchAiQueryData);
}
