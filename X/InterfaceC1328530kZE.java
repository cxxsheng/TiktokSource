package X;

import androidx.core.util.Pair;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0kZE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public interface InterfaceC1328530kZE extends InterfaceC860503Hs, InterfaceC547400LSd {
    boolean disableSendDiggUpdateFailedEvent();

    boolean disableSendDiggViewClickEvent();

    boolean interceptDiggClick(QContext qContext, QModel qModel, Aweme aweme, boolean z, String str);

    void onDiggClick(Aweme aweme, String str);

    void onDiggFailed(QContext qContext, QModel qModel, Aweme aweme, String str);

    void onDiggRequest(int i, QContext qContext, QModel qModel, Aweme aweme, String str);

    void onDiggSuccess(QContext qContext, QModel qModel, Aweme aweme, String str, Pair<String, Integer> pair);

    void onUnDiggClick(Aweme aweme, String str);

    /* synthetic */ Map<String, Integer> providePriorityInfo();

    /* synthetic */ Map<String, String> providePrioritySceneInfo();

    boolean sendCustomDiggRequest(QContext qContext, QModel qModel, Aweme aweme, boolean z, Function1<? super Throwable, Unit> function1);
}
