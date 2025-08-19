package X;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.feedback.SubmitFeedBackRequestData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.feedback.SubmitFeedBackResponseData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.search.SearchWordRequestData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.search.SearchWordResponseData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug.InputSuggestSugRequest;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug.InputSuggestSugResponse;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.sug.TipSugResponse;
import io.reactivex.Observable;
import org.json.JSONObject;

/* renamed from: X.1Fu2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public interface InterfaceC2325711Fu2 {
    Call<TypedInput> LIZ(JSONObject jSONObject);

    Call<C965790b8A> getDynamicData(C21324518Qm c21324518Qm);

    Call<TypedInput> getDynamicStreamData(C805502yY c805502yY);

    Observable<SearchWordResponseData> getSearchWord(SearchWordRequestData searchWordRequestData);

    Observable<C965800b8B> getStaticData(C21324518Qm c21324518Qm);

    Call<TipSugResponse> getSugList(int i, String str, String str2);

    Call<InputSuggestSugResponse> getSugList(InputSuggestSugRequest inputSuggestSugRequest);

    Observable<SubmitFeedBackResponseData> postSubmitFeedback(SubmitFeedBackRequestData submitFeedBackRequestData);
}
