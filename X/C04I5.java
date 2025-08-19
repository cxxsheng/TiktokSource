package X;

import Y.AConsumerS90S0100000_2;
import android.content.Context;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodel.UserRoomActionContext;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.viewmodel.DrawCleanScreenViewModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.VerticalTypeInfo;
import com.bytedance.android.livesdkapi.service.IFloatWindowDegradeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04I5, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04I5 extends AbstractC1132304Og<LiveContext> {
    public C275840Akl b;
    public DrawCleanScreenViewModel c;
    public C1118404Ix d;
    public C1116204Ib e;

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    @Override // X.AbstractC1132304Og
    public final void LJIIJJI(C1116204Ib context) {
        this.e = context;
        C04IU.LIZJ(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.04Ix, X.04KO] */
    @Override // X.AbstractC1132304Og
    public final void LJI(C1116204Ib c1116204Ib, C04JK c04jk) {
        this.b = (C275840Akl) ViewModelProviders.of((FragmentActivity) c1116204Ib.LJIIIZ).get(C275840Akl.class);
        this.c = (DrawCleanScreenViewModel) ViewModelProviders.of((FragmentActivity) c1116204Ib.LJIIIZ).get(DrawCleanScreenViewModel.class);
        if (C285200Azr.LIZ()) {
            ?? r0 = new C04KO() { // from class: X.04Ix
                @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
                public final void onDrawerClosed(View view) {
                    super.onDrawerClosed(view);
                    this.LIZIZ.e.LJIIZILJ.lambda$put$1("DATA_DRAWER_LAYOUT_IS_OPEN", Boolean.FALSE);
                    ((C04MS) this.LIZIZ.e.LJII).U3().JD(new C1118804Jb(this.LIZ));
                    IFloatWindowDegradeManager iFloatWindowDegradeManager = (IFloatWindowDegradeManager) ServiceManager.getService(IFloatWindowDegradeManager.class);
                    if (iFloatWindowDegradeManager != null) {
                        iFloatWindowDegradeManager.checkRecoverForNative("right_drawer", "");
                    }
                }

                @Override // androidx.drawerlayout.widget.DrawerLayout.SimpleDrawerListener, androidx.drawerlayout.widget.DrawerLayout.DrawerListener
                public final void onDrawerOpened(View view) {
                    super.onDrawerOpened(view);
                    DataCenter dataCenter = this.LIZIZ.e.LJIIZILJ;
                    Boolean bool = Boolean.TRUE;
                    dataCenter.lambda$put$1("DATA_DRAWER_LAYOUT_IS_OPEN", bool);
                    ((C04MS) this.LIZIZ.e.LJII).U3().CD0();
                    Context context = this.LIZIZ.e.LJIIJ;
                    if (context != null) {
                        SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(context);
                        sharedPrefHelperLIZIZ.LJIIIZ(3, "live.pref.SHOW_ENTRANCE_GUIDE");
                        sharedPrefHelperLIZIZ.LIZ();
                    }
                    C274600Ail.LJIIIIZZ();
                    IFloatWindowDegradeManager iFloatWindowDegradeManager = (IFloatWindowDegradeManager) ServiceManager.getService(IFloatWindowDegradeManager.class);
                    if (iFloatWindowDegradeManager != null) {
                        iFloatWindowDegradeManager.checkDegradeForNative("right_drawer");
                    }
                    UserRoomActionContext.f.getClass();
                    UserRoomActionContext userRoomActionContextLIZ = C275970Aky.LIZ();
                    if (userRoomActionContextLIZ != null && userRoomActionContextLIZ.getOnDrawerOpen() != null) {
                        userRoomActionContextLIZ.getOnDrawerOpen().LIZ(bool);
                    }
                }
            };
            this.d = r0;
            C0B3B.LIZ(r0);
        }
    }

    @Override // X.AbstractC1132304Og
    public final void LIZLLL(C1116204Ib context, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        boolean z;
        if (containerLifecycle == ContainerLifecycle.ON_DESTROY) {
            C1118404Ix c1118404Ix = this.d;
            if (c1118404Ix != null) {
                List<DrawerLayout.DrawerListener> list = C0B3B.LIZ;
                if (list != null) {
                    ((ArrayList) list).remove(c1118404Ix);
                }
            } else {
                List<DrawerLayout.DrawerListener> list2 = C0B3B.LIZ;
            }
            this.d = null;
        }
        if (containerLifecycle == ContainerLifecycle.ON_INTERACTION_UPDATE_ROOM) {
            RoomContext roomContextLIZLLL = C04IU.LIZLLL(context);
            Room room = context.LJIJ;
            DrawCleanScreenViewModel drawCleanScreenViewModel = this.c;
            if (drawCleanScreenViewModel != null && drawCleanScreenViewModel.c) {
                ALogger.d("ricardo_", "addClearAssistant RoomMergeDrawerBusiness #setRoom方法 2957");
                roomContextLIZLLL.do1().setValue(this.c);
                C06WE.LIZ.LIZIZ(new C06WP(this.c));
            }
            C275840Akl c275840Akl = this.b;
            boolean z2 = true;
            if (c275840Akl != null && c275840Akl.j.containsKey(Long.valueOf(room.getRoomId()))) {
                room.withAggregateColumn = true;
                room.mVerticalTypeInfo = (VerticalTypeInfo) ((LinkedHashMap) this.b.j).get(Long.valueOf(room.getRoomId()));
                if (this.b.g == room.getRoomId()) {
                    this.b.h = room;
                }
            }
            C275840Akl c275840Akl2 = this.b;
            if (c275840Akl2 != null && c275840Akl2.k.contains(Long.valueOf(room.getRoomId()))) {
                room.isSimilarRoom = true;
            }
            if (this.b != null) {
                roomContextLIZLLL.no1().setValue(this.b);
                C275840Akl c275840Akl3 = this.b;
                if (!room.withAggregateColumn && !c275840Akl3.k.contains(Long.valueOf(room.getId()))) {
                    z = false;
                } else {
                    z = true;
                }
                c275840Akl3.f1361m = z;
            }
            InterfaceC282640Avj interfaceC282640AvjLJII = C04IU.LJII(context);
            StringBuilder sb = StringBuilderCache.get();
            C04LX c04lx = C04LX.LIZ;
            sb.append(c04lx.getValue().toString());
            sb.append(" ");
            sb.append(!this.b.j.containsKey(Long.valueOf(room.getRoomId())));
            sb.append(" ");
            sb.append(!this.b.s.o);
            sb.append(" ");
            if (interfaceC282640AvjLJII.getRealAction().QG() == null) {
                z2 = false;
            }
            sb.append(z2);
            ALogger.d("RelateLiveInsertPresenter_", StringBuilderCache.release(sb));
            if (c04lx.getValue().booleanValue() && !this.b.j.containsKey(Long.valueOf(room.getRoomId())) && !this.b.s.o && interfaceC282640AvjLJII.getRealAction().QG() != null && !interfaceC282640AvjLJII.getRealAction().QG().LIZ(room.getId())) {
                interfaceC282640AvjLJII.getRealAction().QG().LIZIZ(room, ((InterfaceC1162204Zt) roomContextLIZLLL.S7.LIZ(roomContextLIZLLL, MiddlewareRoomContext.z8[270])).onValueChanged().subscribe(new AConsumerS90S0100000_2(interfaceC282640AvjLJII, 101)));
            }
        }
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
