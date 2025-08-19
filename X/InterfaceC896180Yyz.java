package X;

import android.view.View;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* renamed from: X.0Yyz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC896180Yyz {
    void LIZ(Throwable th);

    void LIZIZ(DynamicPatch dynamicPatch, View view, SearchCardUiInfo searchCardUiInfo);

    void LIZJ(Function2<? super String, ? super JSONObject, Unit> function2);

    void loadSuccess();

    void onDestroy();
}
