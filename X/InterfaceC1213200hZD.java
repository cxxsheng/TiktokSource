package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.search.smart.rerank.CheckStatus;
import org.json.JSONObject;

/* renamed from: X.0hZD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1213200hZD {
    void LIZ();

    C1213000hYt LIZIZ(String str);

    void LIZJ();

    C1213020hYv LIZLLL();

    void LJ(JSONObject jSONObject, C1213000hYt c1213000hYt, C1213180hZB c1213180hZB);

    CheckStatus LJFF(C1213000hYt c1213000hYt);

    JSONObject LJI(C1213000hYt c1213000hYt);

    LifecycleOwner getLifeCycleOwner();

    void onError(int i, String str);

    void onSuccess();
}
