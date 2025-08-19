package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.browser.H5Service$provideCalendarMethod$1;
import com.bytedance.android.live.browser.webview.IWebViewRecord;
import com.bytedance.android.live.browser.webview.fragment.LiveAnnieFragment;
import com.bytedance.android.live.browser.webview.fragment.LiveAnnieXFragment;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.subjects.PublishSubject;
import kotlin.Deprecated;

/* renamed from: X.0oYD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1481660oYD {
    void LIZ();

    void LIZIZ();

    LiveAnnieXFragment LIZJ();

    boolean LIZLLL(String str);

    C1481630oYA LJ(Context context, String str);

    @Deprecated(message = "废弃，主线直播更不要调用仅为saas，saas也不推荐")
    IWebViewRecord LJFF(Activity activity);

    LiveAnnieFragment LJI();

    void LJII();

    H5Service$provideCalendarMethod$1 LJIIIIZZ(Context context, PublishSubject publishSubject, Fragment fragment);

    String appendCommonParams(String str);

    String appendFeedCommonParams(String str, IRoom iRoom);

    @Deprecated(message = "废弃，主线直播更不要调用仅为saas，saas也不推荐")
    C1407970mdM createBrowserFragment(Bundle bundle);

    @Deprecated(message = "废弃，主线直播更不要调用仅为saas，saas也不推荐")
    C1407970mdM createSimpleBrowserFragment(Bundle bundle);
}
