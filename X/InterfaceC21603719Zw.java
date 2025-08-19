package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import java.util.Map;

/* renamed from: X.19Zw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21603719Zw extends InterfaceC860503Hs, InterfaceC547400LSd {
    void afterAsyncBind(QContext qContext, QModel qModel, Aweme aweme, View view);

    boolean interceptAvatarClick(View view, QContext qContext, QModel qModel, Aweme aweme);

    boolean interceptTurnProfile(QContext qContext, QModel qModel, Aweme aweme, int i);

    void onBindAvatar(QContext qContext, QModel qModel, Aweme aweme);

    void onProcessFollowAction(QContext qContext, QModel qModel, Aweme aweme, String str);

    void onProcessUnFollowAction(QContext qContext, QModel qModel, Aweme aweme);

    /* synthetic */ Map<String, Integer> providePriorityInfo();

    /* synthetic */ Map<String, String> providePrioritySceneInfo();
}
