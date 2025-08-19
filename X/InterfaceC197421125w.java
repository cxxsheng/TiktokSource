package X;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.view.CloudGameNetworkView;

/* renamed from: X.125w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public interface InterfaceC197421125w {
    C19756012Bf LIZ();

    IXPlayApiForLive LJFF();

    <T extends C129V> void LJII(Class<T> cls);

    void LJIIIIZZ(CloudGameStartParam cloudGameStartParam, String str, C12AB c12ab);

    <T extends C129V> T LJIJ(Class<T> cls);

    CloudGameNetworkView LJIJI();

    CloudGameStartParam LJIJJ();

    void LJJIIZ(CloudGameCloseReason cloudGameCloseReason);

    AnonymousClass1258 LJJIJL();

    <T extends C129V> T LJJJJIZL(Class<T> cls);

    C19758012Bz LJJJJLI();

    boolean LJJLIIIJL();

    Context context();

    void hide();

    boolean isShowing();

    FrameLayout rootView();
}
