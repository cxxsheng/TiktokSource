package com.bytedance.android.live.liveinteract.interact.audience.fragment.v2;

import X.C0BUS;
import X.C0BV2;
import X.C0BYG;
import X.C0BYH;
import X.C0BYJ;
import X.C0BYK;
import X.C0BYL;
import X.C0BYM;
import X.C0BYO;
import X.C0BZ6;
import X.C0BZK;
import X.C0BZN;
import X.C0C85;
import X.C1621630sBy;
import X.C1752906my;
import X.C274780Aj3;
import X.C293300BUv;
import X.C294130BYa;
import X.C294150BYc;
import X.C294390BZa;
import X.C294890BaO;
import X.C295730Bbk;
import X.C297010Bdo;
import X.C297730Bey;
import X.C306470Bt4;
import X.C306480Bt5;
import X.C309360Bxj;
import X.C309550By2;
import X.C849740XEz;
import X.InterfaceC1162204Zt;
import X.InterfaceC295540BbR;
import X.InterfaceC303700Bob;
import X.InterfaceC317170COq;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS94S0100000_6;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.common.ui.CustomOnlineFriendsCircleContainer;
import com.bytedance.android.live.liveinteract.interact.audience.fragment.v2.BaseTalkApplyListFragmentV2;
import com.bytedance.android.live.liveinteract.linkpanel.list.BaseTalkApplyListPresenter;
import com.bytedance.android.live.liveinteract.linkpanel.model.ActiveUser;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.AdminLinkManager;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListType;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.utils.PaidQueueUtilKt;
import com.bytedance.android.live.pk.audience.IMultiPkAudienceLinkOutService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public class BaseTalkApplyListFragmentV2 extends C0BYG {
    public boolean A;
    public boolean B;
    public boolean F;
    public boolean G;
    public boolean H;
    public RecyclerView e;
    public RelativeLayout f;
    public TextView g;
    public LinearLayout h;
    public C0BV2 j;
    public LinearLayout k;
    public LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f5879m;
    public CustomOnlineFriendsCircleContainer n;
    public TextView o;
    public ImageView p;
    public ViewGroup q;
    public TextView r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public IRoom f5880t;
    public C849740XEz u;
    public int x;
    public final long v = 10;
    public final int w = 2;
    public final LinkedList<ILinkPlayerInfoBridge> y = new LinkedList<>();
    public final LinkedList<Object> z = new LinkedList<>();
    public boolean C = true;
    public boolean D = true;
    public String E = "";
    public int I = WaitingListType.UNKNOWN.ordinal();

    /* renamed from: J, reason: collision with root package name */
    public final CompositeDisposable f5878J = new CompositeDisposable();
    public final C0BYO K = new C0BZK() { // from class: X.0BYO
        @Override // X.C0BZK, X.C0C9I
        public final void onPermitSuccess(final String str) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "BaseTalkApplyListFragmentV2$mAnchorListener$1_onPermitSuccess");
            final BaseTalkApplyListFragmentV2 baseTalkApplyListFragmentV2 = this.a;
            transmitHandler.post(new Runnable() { // from class: X.0BYN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    baseTalkApplyListFragmentV2.EV(String.valueOf(str));
                }
            });
        }

        @Override // X.C0BZK, X.C0C9I
        public final void LJIILIIL(String str, Throwable th) {
            if (th instanceof ApiServerException) {
                ToastUtil.centerToast(((ApiServerException) th).getPrompt());
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f11b08d);
            }
        }
    };
    public final C0BYH L = new InterfaceC317170COq() { // from class: X.0BYH
        @Override // X.InterfaceC317170COq
        public final void LIZ(Throwable th) {
            if (th instanceof ApiServerException) {
                ToastUtil.centerToast(((ApiServerException) th).getPrompt());
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f11b08d);
            }
        }

        @Override // X.InterfaceC317170COq
        public final void onPermitSuccess(final String str) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "BaseTalkApplyListFragmentV2$mPkAnchorListener$1_onPermitSuccess");
            final BaseTalkApplyListFragmentV2 baseTalkApplyListFragmentV2 = this.LIZ;
            transmitHandler.post(new Runnable() { // from class: X.0BYI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BaseTalkApplyListFragmentV2 baseTalkApplyListFragmentV22 = baseTalkApplyListFragmentV2;
                    String str2 = str;
                    if (str2 == null) {
                        str2 = "";
                    }
                    baseTalkApplyListFragmentV22.EV(str2);
                }
            });
        }
    };

    @Override // X.AbstractC293320BUx, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/interact/audience/fragment/v2/BaseTalkApplyListFragmentV2";
    }

    @Override // X.AbstractC293320BUx, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseTalkApplyListFragmentV2";
    }

    @Override // X.C0BYG
    public final void uV(boolean z) {
    }

    public void CV() {
        C0BUS c0bus = this.c;
        if (c0bus != null) {
            c0bus.dismiss();
        }
    }

    public final void BV() {
        this.x = 0;
        this.y.clear();
        this.D = true;
        this.E = "";
        this.F = true;
        LJ("loadNewApplyList", this.I, true, false, "", this.v);
    }

    public final boolean isPkMode() {
        if (((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getPkServiceExternal().LJFF() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public void onDestroy() {
        AdminLinkManager adminLinkManagerR1;
        C0C85 c0c85LLLLIIIILLL;
        super.onDestroy();
        if (this.A) {
            if (!isPkMode()) {
                InterfaceC295540BbR.S3.getClass();
                InterfaceC295540BbR interfaceC295540BbRLIZ = C297010Bdo.LIZ();
                if (interfaceC295540BbRLIZ != null && (c0c85LLLLIIIILLL = interfaceC295540BbRLIZ.LLLLIIIILLL()) != null) {
                    c0c85LLLLIIIILLL.LJII(this.K);
                }
            }
        } else if (this.B && !isPkMode()) {
            C0BZN.R3.getClass();
            C0BZN c0bznLIZ = C294390BZa.LIZ();
            if (c0bznLIZ != null && (adminLinkManagerR1 = c0bznLIZ.r1()) != null) {
                adminLinkManagerR1.LJII(this.K);
            }
        }
        if (!this.f5878J.isDisposed()) {
            this.f5878J.dispose();
        }
        this.H = false;
    }

    @Override // X.C0BYG
    public final void zV() {
        String str;
        boolean z;
        String strValueOf;
        String str2;
        if (getView() == null) {
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11b090, 1);
        HashMap map = new HashMap();
        if (this.C) {
            str = "video_live";
        } else {
            str = "voice_live";
        }
        map.put("live_type", str);
        map.put("function_type", "audience");
        if (((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getPkServiceExternal().LJFF() == 1) {
            z = true;
            strValueOf = String.valueOf(((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().LJJJJLL());
        } else {
            z = false;
            strValueOf = "";
        }
        map.put("pk_id", strValueOf);
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_in_pk", str2);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_call_up", map, IRoom.class, C274780Aj3.class);
    }

    public final void AV() {
        int size;
        String str;
        HashMap map = new HashMap();
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkUserInfoCenter();
        if (linkUserInfoCenter == null) {
            size = 0;
        } else {
            size = linkUserInfoCenter.LIZ().size();
        }
        map.put("apply_list_num", String.valueOf(size));
        map.put("refresh_type", "click_icon");
        if (PaidQueueUtilKt.LIZ()) {
            C306480Bt5.h.getClass();
            InterfaceC303700Bob interfaceC303700BobLIZLLL = C306470Bt4.LIZLLL();
            if (interfaceC303700BobLIZLLL != null && !interfaceC303700BobLIZLLL.Cf()) {
                if (this.I == WaitingListType.PAID.ordinal()) {
                    str = "priority";
                } else {
                    str = LiveAudienceAvatarConfig.DEFAULT;
                }
                map.put("show_tab", str);
            }
        }
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, map);
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), map);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_apply_panel_show", map, C274780Aj3.class, IRoom.class);
    }

    public final void HV() {
        LinearLayout linearLayout;
        if (!this.D && this.x >= this.y.size()) {
            if (this.x <= this.w) {
                LinearLayout linearLayout2 = this.l;
                if (linearLayout2 != null) {
                    linearLayout2.setVisibility(8);
                    return;
                }
                return;
            }
            CustomOnlineFriendsCircleContainer customOnlineFriendsCircleContainer = this.n;
            if (customOnlineFriendsCircleContainer != null) {
                customOnlineFriendsCircleContainer.setVisibility(8);
            }
            TextView textView = this.o;
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b091));
            }
            ImageView imageView = this.p;
            if (imageView != null) {
                imageView.setImageResource(R.drawable.__res_0x7f086ae5);
                return;
            }
            return;
        }
        TextView textView2 = this.o;
        if (textView2 != null) {
            textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b095));
        }
        ImageView imageView2 = this.p;
        if (imageView2 != null) {
            imageView2.setImageResource(R.drawable.__res_0x7f086ae6);
        }
        int i = 3;
        int size = this.x + 3;
        if (size > this.y.size()) {
            size = this.y.size();
        }
        List<ILinkPlayerInfoBridge> listSubList = this.y.subList(this.x, size);
        Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
        ArrayList arrayList = new ArrayList();
        for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge : listSubList) {
            ActiveUser activeUser = new ActiveUser();
            activeUser.user = iLinkPlayerInfoBridge.getUser();
            arrayList.add(activeUser);
        }
        if (listSubList.size() > 0) {
            CustomOnlineFriendsCircleContainer customOnlineFriendsCircleContainer2 = this.n;
            if (customOnlineFriendsCircleContainer2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(customOnlineFriendsCircleContainer2);
                int size2 = arrayList.size();
                if (size2 < 3) {
                    i = size2;
                }
                for (int i2 = 0; i2 < i; i2++) {
                    ActiveUser activeUser2 = (ActiveUser) arrayList.get(i2);
                    RelativeLayout relativeLayout = new RelativeLayout(customOnlineFriendsCircleContainer2.getContext());
                    int i3 = customOnlineFriendsCircleContainer2.b;
                    RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i3, i3);
                    layoutParams.leftMargin = customOnlineFriendsCircleContainer2.c * i2;
                    customOnlineFriendsCircleContainer2.addView(relativeLayout, layoutParams);
                    HSImageView hSImageView = new HSImageView(customOnlineFriendsCircleContainer2.getContext());
                    int i4 = customOnlineFriendsCircleContainer2.b;
                    relativeLayout.addView(hSImageView, new RelativeLayout.LayoutParams(i4, i4));
                    LiveImageUtils.LJJIFFI(hSImageView, activeUser2.user.getAvatarThumb(), R.drawable.__res_0x7f086c48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(customOnlineFriendsCircleContainer2.getContext(), R.color.white), C1752906my.LIZ(customOnlineFriendsCircleContainer2.getContext(), 1.0f));
                    if (activeUser2.isActive) {
                        HSImageView hSImageView2 = new HSImageView(customOnlineFriendsCircleContainer2.getContext());
                        int i5 = customOnlineFriendsCircleContainer2.a;
                        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i5, i5);
                        layoutParams2.addRule(12);
                        layoutParams2.addRule(11);
                        layoutParams2.rightMargin = customOnlineFriendsCircleContainer2.d;
                        hSImageView2.setImageResource(R.drawable.__res_0x7f0863ff);
                        relativeLayout.addView(hSImageView2, layoutParams2);
                    }
                }
                for (int childCount = customOnlineFriendsCircleContainer2.getChildCount() - 1; childCount >= 0; childCount--) {
                    customOnlineFriendsCircleContainer2.getChildAt(childCount).bringToFront();
                }
            }
            CustomOnlineFriendsCircleContainer customOnlineFriendsCircleContainer3 = this.n;
            if (customOnlineFriendsCircleContainer3 != null) {
                customOnlineFriendsCircleContainer3.setVisibility(0);
            }
        }
        C306480Bt5.h.getClass();
        InterfaceC303700Bob interfaceC303700BobLIZLLL = C306470Bt4.LIZLLL();
        if (interfaceC303700BobLIZLLL != null && !interfaceC303700BobLIZLLL.He() && (linearLayout = this.l) != null) {
            linearLayout.setVisibility(0);
        }
    }

    @Override // X.C0BYG
    public final void vV(boolean z) {
        this.D = z;
        this.F = false;
    }

    /* renamed from: com.bytedance.android.live.liveinteract.interact.audience.fragment.v2.BaseTalkApplyListFragmentV2$onViewCreated$4, reason: invalid class name */
    public /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public AnonymousClass4(Object obj) {
            super(1, obj, BaseTalkApplyListFragmentV2.class, "paidQueueTabChanged", "paidQueueTabChanged(I)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            BaseTalkApplyListFragmentV2 baseTalkApplyListFragmentV2 = (BaseTalkApplyListFragmentV2) this.receiver;
            int i2 = baseTalkApplyListFragmentV2.I;
            baseTalkApplyListFragmentV2.y.clear();
            baseTalkApplyListFragmentV2.I = i;
            C293300BUv c293300BUv = baseTalkApplyListFragmentV2.d;
            if (c293300BUv != null) {
                c293300BUv.LJ("audienceIncreasePriceApplySuccess", i, true, false, "", 50L);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("paidQueueTabChanged, tabIndex: ");
            sb.append(i);
            ALogger.d("BaseTalkApplyListFragmentV2", StringBuilderCache.release(sb));
            if (i2 != baseTalkApplyListFragmentV2.I) {
                baseTalkApplyListFragmentV2.AV();
            }
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String ownerUserIdString;
        super.onCreate(bundle);
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        this.f5880t = currentRoom;
        if (currentRoom != null) {
            ownerUserIdString = currentRoom.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        this.A = Intrinsics.areEqual(ownerUserIdString, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
        this.B = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin();
    }

    @Override // X.C0BYG
    public final void onFailed(Throwable throwable) {
        C0BV2 c0bv2;
        List<?> list;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.F = false;
        C849740XEz c849740XEz = this.u;
        if ((c849740XEz == null || (list = c849740XEz.a) == null || list.isEmpty()) && (c0bv2 = this.j) != null) {
            c0bv2.xa();
        }
        if (getView() == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        RelativeLayout relativeLayout = this.f;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        LinearLayout linearLayout = this.h;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
    }

    public final void FV(List<? extends ILinkPlayerInfoBridge> list) {
        this.y.addAll(list);
        int i = this.x;
        if (i == 0) {
            int size = this.y.size();
            int size2 = this.w;
            if (size <= size2) {
                size2 = this.y.size();
            }
            List<ILinkPlayerInfoBridge> listSubList = this.y.subList(0, size2);
            Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
            GV(listSubList);
            return;
        }
        int size3 = i + ((int) this.v);
        if (size3 > this.y.size()) {
            size3 = this.y.size();
        }
        List<ILinkPlayerInfoBridge> listSubList2 = this.y.subList(0, size3);
        Intrinsics.checkNotNullExpressionValue(listSubList2, "subList(...)");
        GV(listSubList2);
    }

    @Override // X.C0BYG
    public final void xV(Throwable throwable) throws Resources.NotFoundException {
        String str;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (getView() == null) {
            return;
        }
        if (throwable instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) throwable;
            if (apiServerException.getErrorCode() == 4004108) {
                if (StringUtils.isEmpty(apiServerException.getPrompt())) {
                    ToastUtil.centerToast(R.string.__res_0x7f11b08e, 1);
                } else {
                    ToastUtil.centerToast(apiServerException.getPrompt());
                }
                HashMap map = new HashMap();
                if (this.C) {
                    str = "video_live";
                } else {
                    str = "voice_live";
                }
                map.put("live_type", str);
                map.put("function_type", "audience");
                MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_call_up_failure", map, IRoom.class);
                return;
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        ExceptionUtils.handleException(getContext(), throwable, R.string.__res_0x7f11b08d);
    }

    public final void EV(String uid) {
        String idString;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        String idString2;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2;
        IBaseUser user;
        Intrinsics.checkNotNullParameter(uid, "uid");
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = -1;
        int i = 0;
        if (C294890BaO.LJI(this.f5880t) && C294890BaO.LJFF()) {
            int size = this.z.size();
            while (true) {
                if (i >= size) {
                    break;
                }
                if (this.z.get(i) instanceof ILinkPlayerInfoBridge) {
                    Object obj = this.z.get(i);
                    if ((obj instanceof ILinkPlayerInfoBridge) && (iLinkPlayerInfoBridge2 = (ILinkPlayerInfoBridge) obj) != null && (user = iLinkPlayerInfoBridge2.getUser()) != null) {
                        idString2 = user.getIdString();
                    } else {
                        idString2 = null;
                    }
                    if (Intrinsics.areEqual(idString2, uid)) {
                        intRef.element = i;
                        break;
                    }
                }
                i++;
            }
            int i2 = intRef.element;
            if (i2 >= 0 && i2 < this.z.size()) {
                Object obj2 = this.z.get(intRef.element);
                if ((obj2 instanceof ILinkPlayerInfoBridge) && (iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) obj2) != null) {
                    iLinkPlayerInfoBridge.setHasApplied(true);
                }
            } else {
                return;
            }
        } else {
            int size2 = this.y.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                IBaseUser user2 = this.y.get(i).getUser();
                if (user2 != null) {
                    idString = user2.getIdString();
                } else {
                    idString = null;
                }
                if (Intrinsics.areEqual(idString, uid)) {
                    intRef.element = i;
                    break;
                }
                i++;
            }
            int i3 = intRef.element;
            if (i3 < 0 || i3 >= this.y.size()) {
                return;
            } else {
                this.y.get(intRef.element).setHasApplied(true);
            }
        }
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0B5Y
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (((Boolean) C0Q6W.LLZLL.getValue(null, C0Q6W.LIZ[224])).booleanValue()) {
                        C849740XEz c849740XEz = this.a.u;
                        if (c849740XEz != null) {
                            c849740XEz.notifyDataSetChanged();
                            return;
                        }
                        return;
                    }
                    C849740XEz c849740XEz2 = this.a.u;
                    if (c849740XEz2 == null) {
                        return;
                    }
                    c849740XEz2.notifyItemChanged(intRef.element);
                }
            });
        }
    }

    public final void GV(List<? extends ILinkPlayerInfoBridge> list) {
        this.x = list.size();
        boolean z = true;
        if (C294890BaO.LJI(this.f5880t) && C294890BaO.LJFF()) {
            C849740XEz c849740XEz = this.u;
            if (c849740XEz != null) {
                c849740XEz.a = this.z;
            }
        } else {
            C849740XEz c849740XEz2 = this.u;
            if (c849740XEz2 != null) {
                if (this.G) {
                    C306480Bt5.h.getClass();
                    InterfaceC303700Bob interfaceC303700BobLIZLLL = C306470Bt4.LIZLLL();
                    if (interfaceC303700BobLIZLLL != null && !interfaceC303700BobLIZLLL.Cf()) {
                        LinkedList linkedList = new LinkedList();
                        if (list.isEmpty()) {
                            linkedList.add(new C0BYL(this.I, LJI()));
                            if (this.I == WaitingListType.PAID.ordinal()) {
                                linkedList.add(new C294150BYc(4));
                            } else if (this.I == WaitingListType.NORMAL.ordinal()) {
                                linkedList.add(new C294150BYc(6));
                            }
                        } else {
                            linkedList.addAll(list);
                            linkedList.add(0, new C0BYL(this.I, LJI()));
                        }
                        list = linkedList;
                    }
                }
                c849740XEz2.a = list;
            }
        }
        if (this.x > 0) {
            z = false;
        }
        if (z && !this.G) {
            RelativeLayout relativeLayout = this.f;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(0);
            }
            LinearLayout linearLayout = this.k;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        C849740XEz c849740XEz3 = this.u;
        if (c849740XEz3 != null) {
            c849740XEz3.notifyDataSetChanged();
        }
        RelativeLayout relativeLayout2 = this.f;
        if (relativeLayout2 != null) {
            relativeLayout2.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.k;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        AdminLinkManager adminLinkManagerR1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDR;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        C0C85 c0c85LLLLIIIILLL;
        BaseTalkApplyListPresenter baseTalkApplyListPresenter;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.h = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.error);
        this.f = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ovo);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vt6);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ovn);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS43S0100000_6(this, 116));
        }
        TextView textView = this.g;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 384));
        }
        this.e = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.weg);
        C849740XEz c849740XEz = new C849740XEz();
        this.u = c849740XEz;
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            recyclerView.setAdapter(c849740XEz);
        }
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        C849740XEz c849740XEz2 = this.u;
        if (c849740XEz2 != null) {
            c849740XEz2.a = new ArrayList();
        }
        C849740XEz c849740XEz3 = this.u;
        if (c849740XEz3 != null) {
            c849740XEz3.LLLLJI(ILinkPlayerInfoBridge.class, new C295730Bbk(this.A, new ALambdaS890S0100000_6(this, 139)));
        }
        C849740XEz c849740XEz4 = this.u;
        if (c849740XEz4 != null) {
            C309550By2 c309550By2 = this.d;
            if (c309550By2 instanceof BaseTalkApplyListPresenter) {
                baseTalkApplyListPresenter = (BaseTalkApplyListPresenter) c309550By2;
            } else {
                baseTalkApplyListPresenter = null;
            }
            c849740XEz4.LLLLJI(C0BYJ.class, new C0BYK(baseTalkApplyListPresenter, this.z));
        }
        C849740XEz c849740XEz5 = this.u;
        if (c849740XEz5 != null) {
            c849740XEz5.LLLLJI(C0BYL.class, new C0BYM(new AnonymousClass4(this), null, 6));
        }
        C849740XEz c849740XEz6 = this.u;
        if (c849740XEz6 != null) {
            c849740XEz6.LLLLJI(C294150BYc.class, new C294130BYa());
        }
        this.k = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ou5);
        this.l = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ou2);
        this.n = (CustomOnlineFriendsCircleContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rk__res_0x7f0a745c);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ou3);
        this.p = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ou4);
        this.f5879m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ou1);
        this.q = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sz0);
        this.r = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.szz);
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.szy);
        TextView textView2 = this.r;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 385));
        }
        View view2 = this.s;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS43S0100000_6(this, 117));
        }
        LinearLayout linearLayout = this.l;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS43S0100000_6(this, 118));
        }
        if (C294890BaO.LJI(this.f5880t) && C294890BaO.LJFF()) {
            LinearLayout linearLayout2 = this.k;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            LinearLayout linearLayout3 = this.l;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
            LinearLayout linearLayout4 = this.l;
            if (linearLayout4 != null) {
                linearLayout4.setClickable(false);
            }
        } else {
            LinearLayout linearLayout5 = this.k;
            if (linearLayout5 != null) {
                linearLayout5.setVisibility(8);
            }
            LinearLayout linearLayout6 = this.l;
            if (linearLayout6 != null) {
                linearLayout6.setVisibility(0);
            }
            LinearLayout linearLayout7 = this.l;
            if (linearLayout7 != null) {
                linearLayout7.setClickable(true);
            }
        }
        if (this.A) {
            if (isPkMode()) {
                ((IMultiPkAudienceLinkOutService) ServiceManager.LJIIJ(IMultiPkAudienceLinkOutService.class)).addPkGuestListener(this.L);
            } else {
                InterfaceC295540BbR.S3.getClass();
                InterfaceC295540BbR interfaceC295540BbRLIZ = C297010Bdo.LIZ();
                if (interfaceC295540BbRLIZ != null && (c0c85LLLLIIIILLL = interfaceC295540BbRLIZ.LLLLIIIILLL()) != null) {
                    c0c85LLLLIIIILLL.LIZ(this.K);
                }
            }
        } else if (this.B) {
            if (isPkMode()) {
                ((IMultiPkAudienceLinkOutService) ServiceManager.LJIIJ(IMultiPkAudienceLinkOutService.class)).addPkGuestListener(this.L);
            } else {
                C0BZN.R3.getClass();
                C0BZN c0bznLIZ = C294390BZa.LIZ();
                if (c0bznLIZ != null && (adminLinkManagerR1 = c0bznLIZ.r1()) != null) {
                    adminLinkManagerR1.LIZ(this.K);
                }
            }
        }
        C297730Bey.h.getClass();
        C297730Bey c297730BeyLIZ = C0BZ6.LIZ();
        if (c297730BeyLIZ != null && (interfaceC1162204ZtDR = c297730BeyLIZ.dR()) != null && (observableOnValueChanged = interfaceC1162204ZtDR.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 140), 75))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.f5878J);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39ab, viewGroup, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0128  */
    @Override // X.C0BYG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void wV(java.util.List<? extends com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge> r8, long r9, boolean r11, java.lang.String r12, java.lang.String r13, boolean r14, int r15, boolean r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.interact.audience.fragment.v2.BaseTalkApplyListFragmentV2.wV(java.util.List, long, boolean, java.lang.String, java.lang.String, boolean, int, boolean, boolean):void");
    }
}
