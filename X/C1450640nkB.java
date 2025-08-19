package X;

import android.R;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LIVE_PUSH_STREAM_SIZE_MAP;
import com.bytedance.android.livesdk.config.LIVE_PUSH_STREAM_SIZE_OPT;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.avframework.livestreamv2.core.LiveCore;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nkB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1450640nkB {
    public int LIZ;
    public final DataCenter LIZIZ;
    public ViewOnLayoutChangeListenerC1450650nkC LIZJ;
    public ViewOnLayoutChangeListenerC1450630nkA LIZLLL;
    public final InterfaceC304790BqM LJ;
    public final StreamUrlExtra LJFF;
    public final RoomContext LJI;
    public InterfaceC1450260njZ LJII;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0nkA] */
    public final void LJ() {
        final ViewGroup viewGroup = ((C1450070njG) this.LJ).o;
        if (viewGroup != null) {
            ViewOnLayoutChangeListenerC1450630nkA viewOnLayoutChangeListenerC1450630nkA = this.LIZLLL;
            if (viewOnLayoutChangeListenerC1450630nkA == null) {
                this.LIZLLL = new View.OnLayoutChangeListener() { // from class: X.0nkA
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        C1450640nkB c1450640nkB = this.a;
                        View view2 = viewGroup;
                        if (view2 != null) {
                            view2.removeOnLayoutChangeListener(c1450640nkB.LIZLLL);
                            c1450640nkB.LIZIZ.lambda$put$1("data_broadcast_full_render_view_size", new Pair(Integer.valueOf(view2.getWidth()), Integer.valueOf(view2.getHeight())));
                            ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).notifyRenderSizeChanged(view2.getWidth(), view2.getHeight());
                            return;
                        }
                        c1450640nkB.getClass();
                    }
                };
            } else {
                viewGroup.removeOnLayoutChangeListener(viewOnLayoutChangeListenerC1450630nkA);
            }
            viewGroup.addOnLayoutChangeListener(this.LIZLLL);
        }
    }

    public final void LJFF() {
        if (this.LIZJ != null) {
            Fragment fragment = (Fragment) this.LJ;
            fragment.getClass();
            View viewFindViewById = fragment.getActivity().findViewById(R.id.content);
            if (viewFindViewById != null) {
                viewFindViewById.removeOnLayoutChangeListener(this.LIZJ);
            }
            this.LIZJ = null;
        }
    }

    public final int LIZJ() {
        if (((C1450070njG) this.LJ).vG() != null && ((C1450070njG) this.LJ).vG().getLiveCore() != null && ((C1450070njG) this.LJ).vG().getLiveCore().getBuilder() != null) {
            return ((C1450070njG) this.LJ).vG().getLiveCore().getBuilder().getVideoHeight();
        }
        return this.LJFF.getPreviewHeight();
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [X.0nkC] */
    public final void LIZ() {
        final int iLIZJ;
        Fragment fragment = (Fragment) this.LJ;
        fragment.getClass();
        this.LIZ = C0WTW.LIZJ(fragment.getActivity());
        final ViewGroup viewGroup = ((C1450070njG) this.LJ).o;
        if (C1694206dV.LIZ()) {
            iLIZJ = C1621630sBy.LIZJ(((C955200ar5) ((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).getLiveLargeFontService()).LIZ(52));
        } else {
            iLIZJ = C1621630sBy.LIZJ(52.0f);
        }
        Fragment fragment2 = (Fragment) this.LJ;
        fragment2.getClass();
        android.util.Pair<C0WTX, C0WTX> pairLIZLLL = C0WTW.LIZLLL(viewGroup, fragment2.getActivity(), LIZLLL(), LIZJ(), iLIZJ);
        LIZIZ(((C0WTX) pairLIZLLL.first).LIZ, ((C0WTX) pairLIZLLL.second).LIZ);
        this.LIZIZ.lambda$put$1("data_broadcast_stream_size_adjusted", new android.util.Pair(Boolean.valueOf(((C0WTX) pairLIZLLL.first).LIZIZ), Boolean.valueOf(((C0WTX) pairLIZLLL.second).LIZIZ)));
        if (this.LIZJ == null) {
            this.LIZJ = new View.OnLayoutChangeListener() { // from class: X.0nkC
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) throws Resources.NotFoundException {
                    boolean z;
                    C1450640nkB c1450640nkB = this.a;
                    View view2 = viewGroup;
                    int i9 = iLIZJ;
                    boolean z2 = false;
                    int iIntValue = ((Integer) c1450640nkB.LIZIZ.get("data_link_state", (String) 0)).intValue();
                    Fragment fragment3 = (Fragment) c1450640nkB.LJ;
                    fragment3.getClass();
                    int iLIZJ2 = C0WTW.LIZJ(fragment3.getActivity());
                    if (iLIZJ2 != c1450640nkB.LIZ) {
                        z = true;
                    } else {
                        z = false;
                    }
                    InterfaceC1450260njZ interfaceC1450260njZ = c1450640nkB.LJII;
                    if (interfaceC1450260njZ != null) {
                        z2 = ((C1450660nkD) interfaceC1450260njZ).r;
                    }
                    if (z) {
                        if (iIntValue == 0 || (C270180Abd.LIZ(iIntValue, 4) && z2)) {
                            c1450640nkB.LIZ = iLIZJ2;
                            Fragment fragment4 = (Fragment) c1450640nkB.LJ;
                            fragment4.getClass();
                            android.util.Pair<C0WTX, C0WTX> pairLIZLLL2 = C0WTW.LIZLLL(view2, fragment4.getActivity(), c1450640nkB.LIZLLL(), c1450640nkB.LIZJ(), i9);
                            c1450640nkB.LIZIZ(((C0WTX) pairLIZLLL2.first).LIZ, ((C0WTX) pairLIZLLL2.second).LIZ);
                            c1450640nkB.LIZIZ.lambda$put$1("data_broadcast_stream_size_adjusted", new android.util.Pair(Boolean.valueOf(((C0WTX) pairLIZLLL2.first).LIZIZ), Boolean.valueOf(((C0WTX) pairLIZLLL2.second).LIZIZ)));
                        }
                    }
                }
            };
            Fragment fragment3 = (Fragment) this.LJ;
            fragment3.getClass();
            View viewFindViewById = fragment3.getActivity().findViewById(R.id.content);
            if (viewFindViewById != null) {
                viewFindViewById.addOnLayoutChangeListener(this.LIZJ);
            }
        }
        LJI(0);
    }

    public final int LIZLLL() {
        LiveMode value;
        int iLIZLLL;
        InterfaceC1162204Zt<Room> room;
        Room value2;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        if (((C1450070njG) this.LJ).vG() != null && ((C1450070njG) this.LJ).vG().getLiveCore() != null && ((C1450070njG) this.LJ).vG().getLiveCore().getBuilder() != null) {
            RoomContext roomContext = this.LJI;
            LiveCore liveCore = ((C1450070njG) this.LJ).vG().getLiveCore();
            Intrinsics.checkNotNullParameter(liveCore, "liveCore");
            if (LIVE_PUSH_STREAM_SIZE_OPT.INSTANCE.getValue().booleanValue()) {
                if (roomContext != null && (interfaceC1702306eoYl1 = roomContext.Yl1()) != null) {
                    value = interfaceC1702306eoYl1.getValue();
                } else {
                    value = null;
                }
                if (value == LiveMode.VIDEO && (roomContext == null || (room = roomContext.getRoom()) == null || (value2 = room.getValue()) == null || (roomSpecificSceneTypeInfo = value2.sceneTypeInfo) == null || roomSpecificSceneTypeInfo.isLandscapeVerticalRoom() != 1)) {
                    String str = LIVE_PUSH_STREAM_SIZE_MAP.INSTANCE.getValue().get(String.valueOf(liveCore.getBuilder().getVideoHeight()));
                    if (str != null && (iLIZLLL = C918490Zts.LIZLLL(str)) > 0) {
                        return iLIZLLL;
                    }
                }
            }
            return liveCore.getBuilder().getVideoWidth();
        }
        return this.LJFF.getPreviewWidth();
    }

    public final void LJI(int i) {
        if (((C1450070njG) this.LJ).rL() != null) {
            ((C1450070njG) this.LJ).rL().sp(i);
        }
    }

    public final void LIZIZ(int i, int i2) {
        this.LIZIZ.lambda$put$1("data_broadcast_full_render_view_size", new Pair(Integer.valueOf(i), Integer.valueOf(i2)));
        ((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).notifyRenderSizeChanged(i, i2);
        LJ();
    }

    public C1450640nkB(InterfaceC304790BqM interfaceC304790BqM, DataCenter dataCenter, StreamUrlExtra streamUrlExtra, RoomContext roomContext) {
        this.LJ = interfaceC304790BqM;
        this.LIZIZ = dataCenter;
        this.LJFF = streamUrlExtra;
        this.LJI = roomContext;
    }
}
