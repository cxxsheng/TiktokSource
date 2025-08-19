package X;

import android.view.View;
import com.bytedance.android.ec.host.api.hybrid.IECJsEventSubscriber;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0DnM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public interface InterfaceC353890DnM {
    View findSliceView(Map<String, ?> map);

    Map<String, Integer> getBoundingRect(View view);

    Object getPageStatusValueForKey(String str);

    Pair<Integer, String> getSliceMetaInfo(Map<String, ?> map);

    View getViewByCode(String str);

    void quitPage();

    void registerHybridEvent(String str, IECJsEventSubscriber iECJsEventSubscriber, C354450DoG c354450DoG);

    void registerPageVisibilityChangeListener(C08FY c08fy);

    void scrollItemToPosition(View view, String str);

    void scrollToComponent(View view, View view2, Integer num, Map<String, ?> map, String str, Function0<Unit> function0);

    void scrollToPosition(View view, String str);

    void setDialog(boolean z);

    void setLoading(boolean z);

    void setStatusBar(String str);

    void unregisterPageVisibilityChangeListener(C08FY c08fy);
}
