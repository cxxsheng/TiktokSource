package X;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.base.model.message.ILinkMicSelfDisciplineLikeContent;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.plantform.model.LinkerHeadRenderInfo;
import com.bytedance.android.livesdk.chatroom.interact.IVideoTalkLayoutConfig;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0CAV, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0CAV {
    void A(View view);

    int C();

    void D();

    void E();

    ViewGroup F();

    void G(int i, int i2);

    void H();

    void I(ILinkMicSelfDisciplineLikeContent iLinkMicSelfDisciplineLikeContent);

    IVideoTalkLayoutConfig J();

    void K(InterfaceC665780PxF interfaceC665780PxF, Boolean bool, String str);

    void L();

    void LIZIZ(String str);

    int LJIJ(String str);

    int LJJJJLI(List<C641740OzZ> list, Map<String, Integer> map);

    int LJLLILLLL();

    void LJLLJ(String str, boolean z);

    void LLZZZIL(Map<String, Long> map);

    void LLZZZZ(LiveCore liveCore);

    void M();

    List<C666790Pys> N(boolean z);

    boolean O();

    void P();

    void Q();

    void a();

    void b();

    int c(String str);

    void d(int i);

    ViewGroup e();

    void end();

    void exitRoom();

    void f();

    boolean g(String str);

    void getAnchorView();

    List<LinkerHeadRenderInfo> getHeadPointList();

    InterfaceC665780PxF getLinkWindowLayoutConfig();

    C666080Pxj getLinkmicAreaFrameInfo();

    RecyclerView getMicSeatRecyclerView();

    C666190Pxu getTopLeftSeatFrameInfo();

    int getUserCount();

    void h(Boolean bool);

    void i();

    boolean isDynamicAnimating();

    FrameLayout j();

    void k(int i, LinkApplyType linkApplyType);

    void l();

    FrameLayout m();

    InterfaceC665780PxF n();

    void o(boolean z, String str, int i);

    void onFirstRemoteVideoFrame(String str);

    void onResume();

    void onRoomRootViewTouchEvent(View view, MotionEvent motionEvent);

    void onSeiUpdated(SeiAppData seiAppData);

    void onTalkStateUpdated(String[] strArr, boolean[] zArr);

    void p();

    void q();

    void s();

    void setDynamicAnimatorListener(Function0<Unit> function0);

    void t();

    void v(Pair pair, Pair pair2, boolean z);

    List<AbstractC664820Pvh> w();

    void x();

    boolean y(String str);

    void z(int i, int i2);
}
