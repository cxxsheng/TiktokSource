package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.feed.tabviewmodel.LiveMultiTabOptConfig;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.multitab.preload.MultiTabPreloadView;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0a7C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C926750a7C extends AbstractC926830a7K implements C0ZTI {
    public static final /* synthetic */ int p = 0;
    public final /* synthetic */ C913420Zlh d;
    public final MultiTabPreloadView e;
    public final FrameLayout f;
    public C2284211EMe g;
    public InterfaceC926790a7G h;
    public InterfaceC282640Avj i;
    public Fragment j;
    public FragmentManager k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2722m;
    public final boolean n;
    public InterfaceC926770a7E o;

    @Override // X.C0ZTI
    public Map<String, Object> getLogInfo() {
        return this.d.getLogInfo();
    }

    @Override // X.AbstractC926830a7K
    public InterfaceC282640Avj getCurrentFragment() {
        return this.i;
    }

    public final boolean LIZ() throws JSONException {
        C2284211EMe c2284211EMe = this.g;
        if (c2284211EMe == null || !c2284211EMe.LJIILLIIL() || AccountProxyService.userService().isLogin()) {
            return true;
        }
        C913410Zlg.LIZ(this, "LiveRoomWrapperView", "checkFollow", "not login");
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0a7D] */
    public final void LIZJ() throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hasStartRoom(");
        sb.append(this.l);
        sb.append(')');
        C913410Zlg.LIZ(this, "LiveRoomWrapperView", "onStartRoom", StringBuilderCache.release(sb));
        if (this.l || !LIZ()) {
            return;
        }
        this.l = true;
        InterfaceC926770a7E interfaceC926770a7E = this.o;
        if (interfaceC926770a7E != 0) {
            interfaceC926770a7E.LIZJ(new InterfaceC922480a0J() { // from class: X.0a7D
                @Override // X.InterfaceC922480a0J
                public final void LIZ(AbstractC922880a0x t2) throws JSONException {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("startRoom onFailed, reason(");
                    sb2.append(t2);
                    sb2.append(')');
                    C913410Zlg.LIZ(this, "LiveRoomWrapperView", "onStartRoom", StringBuilderCache.release(sb2));
                    InterfaceC926790a7G interfaceC926790a7G = this.LIZ.h;
                    if (interfaceC926790a7G != null) {
                        interfaceC926790a7G.LIZ(t2);
                    }
                    this.LIZ.l = false;
                }

                @Override // X.InterfaceC922480a0J
                public final void LIZIZ(InterfaceC282640Avj roomFragment) throws JSONException {
                    Fragment fragmentSelf;
                    InterfaceC282640Avj realAction;
                    Intrinsics.checkNotNullParameter(roomFragment, "roomFragment");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("startRoom onSuccess, isPageSelected:");
                    sb2.append(this.LIZ.a);
                    C913410Zlg.LIZ(this, "LiveRoomWrapperView", "onStartRoom", StringBuilderCache.release(sb2));
                    this.LIZ.i = roomFragment;
                    InterfaceC282640Avj realAction2 = roomFragment.getRealAction();
                    FragmentTransaction fragmentTransactionBeginTransaction = null;
                    if (realAction2 != null) {
                        realAction2.nc(null);
                    }
                    C926750a7C c926750a7C = this.LIZ;
                    InterfaceC282640Avj interfaceC282640Avj = c926750a7C.i;
                    if (interfaceC282640Avj != null && (realAction = interfaceC282640Avj.getRealAction()) != null) {
                        fragmentSelf = realAction.self();
                    } else {
                        fragmentSelf = null;
                    }
                    c926750a7C.j = fragmentSelf;
                    FragmentManager fragmentManager = this.LIZ.k;
                    if (fragmentManager != null) {
                        fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                    }
                    C926750a7C c926750a7C2 = this.LIZ;
                    Fragment fragment = c926750a7C2.j;
                    if (fragment != null) {
                        if (fragmentTransactionBeginTransaction != null) {
                            fragmentTransactionBeginTransaction.add(c926750a7C2.f.getId(), fragment);
                            fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                        }
                    } else if (fragmentTransactionBeginTransaction != null) {
                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                    }
                    InterfaceC926790a7G interfaceC926790a7G = this.LIZ.h;
                    if (interfaceC926790a7G != null) {
                        interfaceC926790a7G.onSucceed();
                    }
                    this.LIZ.e.e.setVisibility(8);
                }
            });
        }
    }

    public final void LIZLLL() throws JSONException {
        FragmentTransaction fragmentTransactionBeginTransaction;
        InterfaceC282640Avj realAction;
        C913410Zlg.LIZ(this, "LiveRoomWrapperView", "stopRoom", "");
        this.l = false;
        InterfaceC282640Avj interfaceC282640Avj = this.i;
        if (interfaceC282640Avj != null && (realAction = interfaceC282640Avj.getRealAction()) != null) {
            realAction.stopRoom("slideOut");
        }
        FragmentManager fragmentManager = this.k;
        if (fragmentManager != null) {
            fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        } else {
            fragmentTransactionBeginTransaction = null;
        }
        Fragment fragment = this.j;
        if (fragment != null) {
            if (fragmentTransactionBeginTransaction != null) {
                fragmentTransactionBeginTransaction.remove(fragment);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        } else if (fragmentTransactionBeginTransaction != null) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        InterfaceC926770a7E interfaceC926770a7E = this.o;
        if (interfaceC926770a7E != null) {
            interfaceC926770a7E.LIZIZ();
        }
        this.j = null;
        this.i = null;
    }

    @Override // X.AbstractC926830a7K, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.mul.LiveRoomWrapperView", "com_ss_android_ugc_aweme_live_multitab_LiveRoomWrapperView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C926750a7C(Context context, int i) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = C913410Zlg.LIZJ(i);
        this.n = LiveMultiTabOptConfig.LJI.getValue().LIZIZ();
        MultiTabPreloadView multiTabPreloadView = new MultiTabPreloadView(context, i);
        this.e = multiTabPreloadView;
        multiTabPreloadView.getView();
        addView(multiTabPreloadView, new ViewGroup.LayoutParams(-1, -1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.f = frameLayout;
        frameLayout.setId(R.id.o_d_res_0x7f0a65cf);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.ugc.aweme.live.multitab.LiveRoomWrapperView.<init>()");
        addView(frameLayout, new ViewGroup.LayoutParams(-1, -1));
    }

    public final void LIZIZ(int i, int i2, String str) {
        IRoom iRoomLIZ;
        C2284211EMe c2284211EMe;
        Room room;
        String requestId;
        String idStr;
        String anchorId;
        List<? extends C2284211EMe> list;
        InterfaceC282640Avj realAction;
        InterfaceC275220Ajl currentFragment;
        InterfaceC275220Ajl realAction2;
        InterfaceC282640Avj interfaceC282640Avj = this.i;
        String strLJ = null;
        if (interfaceC282640Avj == null || (realAction = interfaceC282640Avj.getRealAction()) == null || (currentFragment = realAction.getCurrentFragment()) == null || (realAction2 = currentFragment.getRealAction()) == null || (iRoomLIZ = realAction2.getCurRoom()) == null) {
            InterfaceC926770a7E interfaceC926770a7E = this.o;
            if (interfaceC926770a7E != null) {
                iRoomLIZ = interfaceC926770a7E.LIZ();
            } else {
                iRoomLIZ = null;
            }
        }
        C926850a7M c926850a7MLIZ = C302960BnP.LIZ();
        if (c926850a7MLIZ != null && (list = c926850a7MLIZ.d) != null) {
            c2284211EMe = list.get(i2);
        } else {
            c2284211EMe = null;
        }
        ILiveService service = Live.getService();
        if (service != null && service.getLiveMultiTabService() != null) {
            if (iRoomLIZ instanceof Room) {
                room = (Room) iRoomLIZ;
            } else {
                room = null;
            }
            if (c2284211EMe != null) {
                strLJ = c2284211EMe.LJ();
            }
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
            String str2 = filter.getMap().get("enter_from_merge");
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            String str4 = filter.getMap().get("enter_method");
            if (str4 == null) {
                str4 = "";
            }
            String str5 = filter.getMap().get("action_type");
            if (str5 == null) {
                str5 = "";
            }
            Pair[] pairArr = new Pair[9];
            pairArr[0] = TuplesKt.to("enter_from_merge", str2);
            pairArr[1] = TuplesKt.to("enter_method", str4);
            pairArr[2] = TuplesKt.to("action_type", str5);
            pairArr[3] = TuplesKt.to("show_type", str);
            pairArr[4] = TuplesKt.to("is_auto", String.valueOf(i));
            if (room == null || (requestId = room.getRequestId()) == null) {
                requestId = "";
            }
            pairArr[5] = TuplesKt.to("request_id", requestId);
            if (room == null || (idStr = room.getIdStr()) == null) {
                idStr = "";
            }
            pairArr[6] = TuplesKt.to("room_id", idStr);
            if (room != null && (anchorId = room.getAnchorId()) != null) {
                str3 = anchorId;
            }
            pairArr[7] = TuplesKt.to("anchor_id", str3);
            pairArr[8] = TuplesKt.to("drawtab_page", strLJ);
            C2359291HGy.LIZLLL().sendLog("livesdk_drawtab_show", MapsKt__MapsKt.mutableMapOf(pairArr), new Object[0]);
        }
    }
}
