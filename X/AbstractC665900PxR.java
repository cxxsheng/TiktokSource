package X;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.CommonDynamicIslandLayoutManager;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkMicRecyclerView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layoutmanager.MultiLinkAudioStageEnlargeRecyclerLayoutManager;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layoutmanager.MultiLinkRecyclerLayoutManagerV2;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layoutmanager.PCLandscapeLinkSeatRecyclerLayoutManager;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.seatanim.SeatAnimEngineWrapper;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.LinkMicRecyclerViewContainer;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.pre.VerticalNitaInflate;
import com.bytedance.android.live.ui.ClipFrameLayout;
import com.bytedance.android.live.ui.ClipImageView;
import com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PxR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC665900PxR extends ConstraintLayout implements InterfaceC664060PuT {
    public ConstraintLayout.LayoutParams A;
    public final ClipFrameLayout B;
    public final ClipFrameLayout C;
    public InterfaceC665740PxB D;
    public boolean E;
    public InterfaceC666120Pxn a;
    public final String b;
    public LinkMicRecyclerView c;
    public LinkMicRecyclerViewContainer d;
    public ViewGroup e;
    public LinkMicRecyclerView f;
    public ClipImageView g;
    public ClipImageView h;
    public View i;
    public C664400Pv1 j;
    public C664350Puw k;
    public C849740XEz l;

    /* renamed from: m, reason: collision with root package name */
    public C849740XEz f1985m;
    public boolean n;
    public int o;
    public C666630Pyc p;
    public C0CHZ q;
    public DataCenter r;
    public IRoom s;

    /* renamed from: t, reason: collision with root package name */
    public LinkWindowLayoutConfig f1986t;
    public C0CFM u;
    public Function1<? super Rect, Unit> v;
    public Integer w;
    public boolean x;
    public boolean y;
    public AbstractC665920PxT z;

    @Override // X.InterfaceC663720Ptv
    public void LJJIIJZLJL(C663570Ptg itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
    }

    public abstract void X1(C849740XEz c849740XEz, SeatAnimEngineWrapper seatAnimEngineWrapper);

    public abstract void Z1(C849740XEz c849740XEz);

    public abstract int getLayoutId();

    public String getNitaTag() {
        return "";
    }

    @Override // X.InterfaceC663480PtX
    public void s(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
    }

    @Override // X.InterfaceC664360Pux
    public void t0(C664550PvG itemData, boolean z) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
    }

    public C849740XEz getAnimAdapter() {
        return this.f1985m;
    }

    public final LinkMicRecyclerView getAnimRecyclerView() {
        return this.f;
    }

    @Override // X.InterfaceC663710Ptu
    public C666630Pyc getAudioFeedLayerUIConfig() {
        return this.p;
    }

    public C849740XEz getBasicAdapter() {
        return this.l;
    }

    public final C0CFM getCallBack() {
        return this.u;
    }

    public final ConstraintLayout.LayoutParams getCurRvLayoutParams() {
        return this.A;
    }

    public final View getDynamicBgContainer() {
        return this.i;
    }

    public final ClipImageView getDynamicClipBg() {
        return this.h;
    }

    @Override // X.InterfaceC664060PuT
    public int getFeedType() {
        return this.o;
    }

    public final ClipFrameLayout getFirstSeatVHShadowContainer() {
        return this.B;
    }

    public final ClipFrameLayout getFirstSeatVHShadowFloatContainer() {
        return this.C;
    }

    public final boolean getHasUploadGuest() {
        return this.E;
    }

    public final InterfaceC666120Pxn getItemListener() {
        return this.a;
    }

    @Override // X.InterfaceC664370Puy
    public Integer getLastSubUILayout() {
        return this.w;
    }

    public final C664350Puw getLinkSeatAbilityProvider() {
        return this.k;
    }

    public final C0CHZ getLinkUserDataMergeCenter() {
        return this.q;
    }

    public final ViewGroup getLynxViewContainer() {
        return this.e;
    }

    public final DataCenter getMDataCenter() {
        return this.r;
    }

    public final int getMFeedType() {
        return this.o;
    }

    public final InterfaceC665740PxB getMFirstVHShadowViewChange() {
        return this.D;
    }

    public final IRoom getMRoom() {
        return this.s;
    }

    public final Function1<Rect, Unit> getMicSeatPositionListener() {
        return this.v;
    }

    @Override // X.InterfaceC664060PuT
    public RecyclerView getMicSeatRecyclerView() {
        return this.c;
    }

    public C664400Pv1 getMultiAdapterWrapper() {
        return this.j;
    }

    public final LinkMicRecyclerView getRecyclerView() {
        return this.c;
    }

    public final LinkMicRecyclerViewContainer getRecyclerViewContainer() {
        return this.d;
    }

    public IRoom getRoom() {
        return this.s;
    }

    public final String getTAG() {
        return this.b;
    }

    public final ClipImageView getThemeBgView() {
        return this.g;
    }

    public final AbstractC665920PxT getWindowListHelper() {
        return this.z;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
    }

    @Override // X.InterfaceC664330Puu
    public final void LJJLIIIJ() {
        InterfaceC666120Pxn interfaceC666120Pxn = this.a;
        if (interfaceC666120Pxn != null) {
            interfaceC666120Pxn.LJJLIIIJ();
        }
    }

    @Override // X.InterfaceC663710Ptu
    public LinkWindowLayoutConfig getLinkWindowLayoutConfig() {
        return getLayoutConfig();
    }

    public final LinkWindowLayoutConfig getLayoutConfig() {
        LinkWindowLayoutConfig linkWindowLayoutConfig = this.f1986t;
        if (linkWindowLayoutConfig != null) {
            return linkWindowLayoutConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layoutConfig");
        return null;
    }

    public final InterfaceC666280Py3 getRvLayoutManager() {
        RecyclerView.LayoutManager layoutManager;
        LinkMicRecyclerView linkMicRecyclerView = this.c;
        if (linkMicRecyclerView != null) {
            layoutManager = linkMicRecyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (!(layoutManager instanceof InterfaceC666280Py3)) {
            return null;
        }
        return (InterfaceC666280Py3) layoutManager;
    }

    public final boolean T1() {
        CommonDynamicIslandLayoutManager commonDynamicIslandLayoutManager;
        if (getLayoutConfig().LJIJJ() != 24) {
            return false;
        }
        LinkMicRecyclerView linkMicRecyclerView = this.c;
        RecyclerView.LayoutManager layoutManager = null;
        if (linkMicRecyclerView != null) {
            layoutManager = linkMicRecyclerView.getLayoutManager();
        }
        if (!(layoutManager instanceof CommonDynamicIslandLayoutManager) || (commonDynamicIslandLayoutManager = (CommonDynamicIslandLayoutManager) layoutManager) == null || !commonDynamicIslandLayoutManager.f) {
            return false;
        }
        return true;
    }

    public final void e2() {
        LinkMicRecyclerView linkMicRecyclerView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseLinkSeatWindowView [avatar-fresh] call updateRecyclerViewWhenPlayModeStatusChanged, stack = ");
        sb.append(Log.getStackTraceString(new Exception()));
        ALogger.e("ttlive_link", StringBuilderCache.release(sb));
        C849740XEz basicAdapter = getBasicAdapter();
        if (basicAdapter != null && (linkMicRecyclerView = this.c) != null) {
            linkMicRecyclerView.setAdapter(basicAdapter);
        }
    }

    public int getCurrentWindowCount() {
        List<? extends AbstractC664820Pvh> list;
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        boolean z = C668340Q3h.LIZ;
        if (C668340Q3h.LJIIIIZZ(Integer.valueOf(getLayoutConfig().LJIJJ()), this.o, getRoom())) {
            AbstractC665920PxT abstractC665920PxT = this.z;
            if (abstractC665920PxT == null || (behaviorSubject = abstractC665920PxT.LJ) == null || (value = behaviorSubject.getValue()) == null) {
                return 0;
            }
            return value.size();
        }
        C664400Pv1 multiAdapterWrapper = getMultiAdapterWrapper();
        if (multiAdapterWrapper == null || (list = multiAdapterWrapper.LIZ) == null) {
            return 0;
        }
        return list.size();
    }

    public final List<AbstractC664820Pvh> getDataList() {
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        boolean z = C668340Q3h.LIZ;
        if (C668340Q3h.LJIIIIZZ(Integer.valueOf(getLayoutConfig().LJIJJ()), this.o, getRoom())) {
            AbstractC665920PxT abstractC665920PxT = this.z;
            if (abstractC665920PxT == null || (behaviorSubject = abstractC665920PxT.LJ) == null) {
                return null;
            }
            return behaviorSubject.getValue();
        }
        C664400Pv1 multiAdapterWrapper = getMultiAdapterWrapper();
        if (multiAdapterWrapper == null) {
            return null;
        }
        return multiAdapterWrapper.LIZ;
    }

    public void setAnimAdapter(C849740XEz c849740XEz) {
        this.f1985m = c849740XEz;
    }

    public final void setAnimRecyclerView(LinkMicRecyclerView linkMicRecyclerView) {
        this.f = linkMicRecyclerView;
    }

    public void setBasicAdapter(C849740XEz c849740XEz) {
        this.l = c849740XEz;
    }

    public final void setCallBack(C0CFM c0cfm) {
        this.u = c0cfm;
    }

    public final void setCurRvLayoutParams(ConstraintLayout.LayoutParams layoutParams) {
        this.A = layoutParams;
    }

    public final void setDynamicBgContainer(View view) {
        this.i = view;
    }

    public final void setDynamicClipBg(ClipImageView clipImageView) {
        this.h = clipImageView;
    }

    public final void setHasUploadGuest(boolean z) {
        this.E = z;
    }

    public final void setItemListener(InterfaceC666120Pxn interfaceC666120Pxn) {
        this.a = interfaceC666120Pxn;
    }

    public final void setLinkUserDataMergeCenter(C0CHZ c0chz) {
        this.q = c0chz;
    }

    public final void setLynxViewContainer(ViewGroup viewGroup) {
        this.e = viewGroup;
    }

    public final void setMDataCenter(DataCenter dataCenter) {
        this.r = dataCenter;
    }

    public final void setMFeedType(int i) {
        this.o = i;
    }

    public final void setMFirstVHShadowViewChange(InterfaceC665740PxB interfaceC665740PxB) {
        this.D = interfaceC665740PxB;
    }

    public final void setMRoom(IRoom iRoom) {
        this.s = iRoom;
    }

    public final void setMicSeatPositionListener(Function1<? super Rect, Unit> function1) {
        this.v = function1;
    }

    public void setMultiAdapterWrapper(C664400Pv1 c664400Pv1) {
        this.j = c664400Pv1;
    }

    public final void setRecyclerView(LinkMicRecyclerView linkMicRecyclerView) {
        this.c = linkMicRecyclerView;
    }

    public final void setRecyclerViewContainer(LinkMicRecyclerViewContainer linkMicRecyclerViewContainer) {
        this.d = linkMicRecyclerViewContainer;
    }

    public final void setThemeBgView(ClipImageView clipImageView) {
        this.g = clipImageView;
    }

    public final void setViewValid(boolean z) {
        this.n = z;
    }

    public final void setWindowListHelper(AbstractC665920PxT abstractC665920PxT) {
        this.z = abstractC665920PxT;
    }

    @Override // X.InterfaceC662960Psh
    public final void LJJ(boolean z) {
        InterfaceC666120Pxn interfaceC666120Pxn = this.a;
        if (interfaceC666120Pxn != null) {
            interfaceC666120Pxn.LJJ(z);
        }
    }

    public final void setLayoutConfig(LinkWindowLayoutConfig linkWindowLayoutConfig) {
        Intrinsics.checkNotNullParameter(linkWindowLayoutConfig, "<set-?>");
        this.f1986t = linkWindowLayoutConfig;
    }

    public final void setLinkSeatAbilityProvider(C664350Puw c664350Puw) {
        Intrinsics.checkNotNullParameter(c664350Puw, "<set-?>");
        this.k = c664350Puw;
    }

    @Override // X.InterfaceC664380Puz
    public final void LJJIIZI(C663070Pss itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        InterfaceC666120Pxn interfaceC666120Pxn = this.a;
        if (interfaceC666120Pxn != null) {
            interfaceC666120Pxn.LJJIIZI(itemData);
        }
    }

    @Override // X.InterfaceC664320Put
    public final void LJJLI(C663620Ptl itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        InterfaceC666120Pxn interfaceC666120Pxn = this.a;
        if (interfaceC666120Pxn != null) {
            interfaceC666120Pxn.LJJLI(itemData);
        }
    }

    @Override // X.InterfaceC664360Pux
    public final void LJJLIIIJLLLLLLLZ(ILinkMicDynamicEmojiMessage emojiMessage) {
        Intrinsics.checkNotNullParameter(emojiMessage, "emojiMessage");
        InterfaceC666120Pxn interfaceC666120Pxn = this.a;
        if (interfaceC666120Pxn != null) {
            interfaceC666120Pxn.LJJLIIIJLLLLLLLZ(emojiMessage);
        }
    }

    @Override // X.InterfaceC664360Pux
    public final void LJJLIIJ(C664550PvG itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        InterfaceC666120Pxn interfaceC666120Pxn = this.a;
        if (interfaceC666120Pxn != null) {
            interfaceC666120Pxn.LJJLIIJ(itemData);
        }
    }

    @Override // X.InterfaceC664360Pux
    public final void LJJLIL(C664550PvG itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        InterfaceC666120Pxn interfaceC666120Pxn = this.a;
        if (interfaceC666120Pxn != null) {
            interfaceC666120Pxn.LJJLIL(itemData);
        }
    }

    @Override // X.InterfaceC664380Puz
    public final void LJJZ(C662760PsN itemData) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        InterfaceC666120Pxn interfaceC666120Pxn = this.a;
        if (interfaceC666120Pxn != null) {
            interfaceC666120Pxn.LJJZ(itemData);
        }
    }

    @Override // X.InterfaceC664370Puy
    public final C664680PvT LLJILJILJ(int i) {
        Object objFindViewHolderForAdapterPosition;
        LinkMicRecyclerView linkMicRecyclerView = this.c;
        if (linkMicRecyclerView != null) {
            objFindViewHolderForAdapterPosition = linkMicRecyclerView.findViewHolderForAdapterPosition(i);
        } else {
            objFindViewHolderForAdapterPosition = null;
        }
        if (!(objFindViewHolderForAdapterPosition instanceof InterfaceC659280Pml)) {
            return null;
        }
        return ((InterfaceC659280Pml) objFindViewHolderForAdapterPosition).LJJJJJL().LJIIJJI();
    }

    @Override // X.InterfaceC664370Puy
    public final C663160Pt1 d(int i) {
        Object objFindViewHolderForAdapterPosition;
        LinkMicRecyclerView linkMicRecyclerView = this.f;
        if (linkMicRecyclerView != null) {
            objFindViewHolderForAdapterPosition = linkMicRecyclerView.findViewHolderForAdapterPosition(i);
        } else {
            objFindViewHolderForAdapterPosition = null;
        }
        if (!(objFindViewHolderForAdapterPosition instanceof InterfaceC659280Pml)) {
            return null;
        }
        return ((InterfaceC659280Pml) objFindViewHolderForAdapterPosition).LJJJJJL().LJIILIIL();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.com29.BaseLinkSeatWindowView", "com_bytedance_android_live_liveinteract_plantform_commonwindow_BaseLinkSeatWindowView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final int L1(String str) {
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        C664550PvG c664550PvG;
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        boolean z = C668340Q3h.LIZ;
        if (C668340Q3h.LJIIIIZZ(Integer.valueOf(getLayoutConfig().LJIJJ()), this.o, getRoom())) {
            AbstractC665920PxT abstractC665920PxT = this.z;
            if (abstractC665920PxT != null && (behaviorSubject = abstractC665920PxT.LJ) != null && (value = behaviorSubject.getValue()) != null) {
                int i = 0;
                for (AbstractC664820Pvh abstractC664820Pvh : value) {
                    String interactId = null;
                    if ((abstractC664820Pvh instanceof C664550PvG) && (c664550PvG = (C664550PvG) abstractC664820Pvh) != null && (c0ci6 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null) {
                        interactId = iLinkPlayerInfoBridge.getInteractId();
                    }
                    if (Intrinsics.areEqual(interactId, str)) {
                        return i;
                    }
                    i++;
                }
            }
            return -1;
        }
        C664400Pv1 multiAdapterWrapper = getMultiAdapterWrapper();
        if (multiAdapterWrapper == null) {
            return -1;
        }
        return multiAdapterWrapper.LIZ("", str);
    }

    public final int P1(String interactId) {
        BehaviorSubject<List<AbstractC664820Pvh>> behaviorSubject;
        List<AbstractC664820Pvh> value;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        AbstractC665920PxT abstractC665920PxT = this.z;
        int i = -1;
        if (abstractC665920PxT != null && (behaviorSubject = abstractC665920PxT.LJ) != null && (value = behaviorSubject.getValue()) != null) {
            int i2 = 0;
            for (Object obj : value) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                AbstractC664820Pvh abstractC664820Pvh = (AbstractC664820Pvh) obj;
                if ((abstractC664820Pvh instanceof C664550PvG) && Intrinsics.areEqual(((C664550PvG) abstractC664820Pvh).LJIIJ.LIZ.getInteractId(), interactId)) {
                    i = i2;
                }
                i2 = i3;
            }
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V1(java.lang.String r10) {
        /*
            r9 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            X.0Q3Z r0 = X.C668970Q5s.LJJJJ()
            boolean r0 = r0.LJFF()
            if (r0 == 0) goto Lb3
            java.lang.String r0 = "exitRoom"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r0)
            if (r0 == 0) goto L1a
            r0 = 1
            r9.y = r0
        L1a:
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r9.r
            r4 = 0
            if (r2 == 0) goto Lbc
            X.04KC r1 = new X.04KC
            r1.<init>()
            java.lang.String r0 = "live_multi_link_feed_enter_room_ui_property"
            java.lang.Object r3 = r2.get(r0, r1)
            X.04KC r3 = (X.C04KC) r3
            if (r3 == 0) goto Lbd
            android.view.View r2 = r3.LIZ
            android.view.View r6 = r3.LIZIZ
            android.view.ViewGroup r5 = r3.LIZJ
        L34:
            java.lang.String r7 = r9.b
            java.lang.StringBuilder r8 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "recoverFeedRecyclerView source="
            r8.append(r0)
            r8.append(r10)
            java.lang.String r0 = ", feedPreview="
            r8.append(r0)
            r1 = 0
            if (r2 == 0) goto Lba
            int r0 = r2.hashCode()
        L4e:
            r8.append(r0)
            java.lang.String r0 = ", feedLinkSeatRecyclerView="
            r8.append(r0)
            if (r6 == 0) goto Lb8
            int r0 = r6.hashCode()
        L5c:
            r8.append(r0)
            java.lang.String r0 = ", feedLinkSeatRecyclerViewContainer="
            r8.append(r0)
            if (r5 == 0) goto L6a
            int r1 = r5.hashCode()
        L6a:
            r8.append(r1)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r8)
            X.C668270Q3a.LIZ(r7, r0)
            if (r6 == 0) goto L9c
            if (r5 == 0) goto L9c
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.removeFromParent(r6)
            X.0Q3Z r0 = X.C668970Q5s.LJJJJ()
            boolean r0 = r0.LIZJ()
            if (r0 == 0) goto Lb4
            android.view.ViewGroup$LayoutParams r1 = r6.getLayoutParams()
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r0 = new androidx.constraintlayout.widget.ConstraintLayout$LayoutParams
            r0.<init>(r1)
            r5.addView(r6, r0)
        L91:
            r0 = 2131387220(0x7f0a6354, float:1.839492E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkMicRecyclerView r0 = (com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkMicRecyclerView) r0
            r9.c = r0
        L9c:
            boolean r0 = r2 instanceof X.InterfaceC669510Q7u
            if (r0 == 0) goto La7
            X.0Q7u r2 = (X.InterfaceC669510Q7u) r2
            if (r2 == 0) goto La7
            r2.LJLJI()
        La7:
            if (r3 == 0) goto Lb3
            r3.LIZ = r4
            r3.LIZIZ = r4
            r3.LIZJ = r4
            r3.LIZLLL = r4
            r3.LJ = r4
        Lb3:
            return
        Lb4:
            r5.addView(r6)
            goto L91
        Lb8:
            r0 = 0
            goto L5c
        Lba:
            r0 = 0
            goto L4e
        Lbc:
            r3 = r4
        Lbd:
            r2 = r4
            r6 = r4
            r5 = r4
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC665900PxR.V1(java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0055, code lost:
    
        if (r2 == null) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
    
        X.C668270Q3a.LIZ(r14.b, "updateSeatListWithDiff no valid data");
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005e, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g2(final java.util.List<? extends X.AbstractC664820Pvh> r15) {
        /*
            Method dump skipped, instructions count: 925
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC665900PxR.g2(java.util.List):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC665900PxR(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC664380Puz
    public final void LJJL(C663070Pss itemData, boolean z) {
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        InterfaceC666120Pxn interfaceC666120Pxn = this.a;
        if (interfaceC666120Pxn != null) {
            interfaceC666120Pxn.LJJL(itemData, z);
        }
    }

    @Override // X.InterfaceC664370Puy
    public final View LLD(int i, int i2) {
        Object objFindViewHolderForAdapterPosition;
        LinkMicRecyclerView linkMicRecyclerView = this.c;
        if (linkMicRecyclerView != null) {
            objFindViewHolderForAdapterPosition = linkMicRecyclerView.findViewHolderForAdapterPosition(i);
        } else {
            objFindViewHolderForAdapterPosition = null;
        }
        if (!(objFindViewHolderForAdapterPosition instanceof InterfaceC659280Pml)) {
            return null;
        }
        return ((InterfaceC659280Pml) objFindViewHolderForAdapterPosition).LJJJJJL().LJIIL(i2);
    }

    public final RecyclerView.LayoutManager D1(LinkWindowLayoutConfig linkWindowLayoutConfig, boolean z) {
        if (linkWindowLayoutConfig.LJIJJ() == 24) {
            return new CommonDynamicIslandLayoutManager(this.r, z);
        }
        if (C0BP5.LIZ(Integer.valueOf(linkWindowLayoutConfig.LJIILIIL()), Integer.valueOf(linkWindowLayoutConfig.LJIJJ()))) {
            return new PCLandscapeLinkSeatRecyclerLayoutManager(linkWindowLayoutConfig);
        }
        if (linkWindowLayoutConfig.LJIJJ() == 30) {
            C667060PzJ c667060PzJ = linkWindowLayoutConfig.LJIILL;
            Intrinsics.checkNotNull(c667060PzJ);
            return new MultiLinkAudioStageEnlargeRecyclerLayoutManager(linkWindowLayoutConfig, c667060PzJ);
        }
        C667060PzJ c667060PzJ2 = linkWindowLayoutConfig.LJIILL;
        Intrinsics.checkNotNull(c667060PzJ2);
        return new MultiLinkRecyclerLayoutManagerV2(linkWindowLayoutConfig, c667060PzJ2);
    }

    public final Pair<Integer, Integer> E1(int i, C667060PzJ c667060PzJ) {
        C664340Puv c664340Puv;
        int size;
        List<C664340Puv> list;
        Object next;
        if (this.f1986t == null) {
            return new Pair<>(0, 0);
        }
        if (c667060PzJ == null) {
            c667060PzJ = getLayoutConfig().LJIILL;
        }
        Object obj = null;
        if (c667060PzJ != null && (list = c667060PzJ.LIZLLL) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C664340Puv) next).LIZ == i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c664340Puv = (C664340Puv) next;
        } else {
            c664340Puv = null;
        }
        List<C666830Pyw> listLJIIIIZZ = getLayoutConfig().LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            size = listLJIIIIZZ.size();
        } else {
            size = 0;
        }
        ConstraintLayout.LayoutParams layoutParams = this.A;
        if (C0BP5.LIZ(Integer.valueOf(getLayoutConfig().LJIILIIL()), Integer.valueOf(getLayoutConfig().LJIJJ())) && i >= size && layoutParams != null) {
            List<String> list2 = C665940PxV.LIZ;
            C666380PyD c666380PyDLIZIZ = C665940PxV.LIZIZ(getLayoutConfig(), ((ViewGroup.MarginLayoutParams) layoutParams).width, ((ViewGroup.MarginLayoutParams) layoutParams).height);
            List<C668640Q4l> listLJIIJJI = getLayoutConfig().LJIIJJI();
            if (listLJIIJJI != null) {
                Iterator<T> it2 = listLJIIJJI.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (((C668640Q4l) next2).LIZJ() == i - size) {
                        obj = next2;
                        break;
                    }
                }
                C668640Q4l c668640Q4l = (C668640Q4l) obj;
                if (c668640Q4l != null) {
                    return new Pair<>(Integer.valueOf((int) ((c666380PyDLIZIZ.LIZJ * c668640Q4l.LJ()) + c666380PyDLIZIZ.LIZ)), Integer.valueOf((int) ((c666380PyDLIZIZ.LIZLLL * c668640Q4l.LJFF()) + c666380PyDLIZIZ.LIZIZ)));
                }
            }
        }
        if (c664340Puv == null) {
            return new Pair<>(0, 0);
        }
        return new Pair<>(Integer.valueOf(c664340Puv.LIZJ), Integer.valueOf(c664340Puv.LIZLLL));
    }

    public final Pair<Integer, Integer> H1(int i, C667060PzJ c667060PzJ) {
        C664340Puv c664340Puv;
        int size;
        List<C664340Puv> list;
        Object next;
        if (this.f1986t == null) {
            return new Pair<>(0, 0);
        }
        if (c667060PzJ == null) {
            c667060PzJ = getLayoutConfig().LJIILL;
        }
        Object obj = null;
        if (c667060PzJ != null && (list = c667060PzJ.LIZLLL) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C664340Puv) next).LIZ == i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            c664340Puv = (C664340Puv) next;
        } else {
            c664340Puv = null;
        }
        List<C666830Pyw> listLJIIIIZZ = getLayoutConfig().LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            size = listLJIIIIZZ.size();
        } else {
            size = 0;
        }
        ConstraintLayout.LayoutParams layoutParams = this.A;
        if (C0BP5.LIZ(Integer.valueOf(getLayoutConfig().LJIILIIL()), Integer.valueOf(getLayoutConfig().LJIJJ())) && i >= size && layoutParams != null) {
            List<String> list2 = C665940PxV.LIZ;
            C666380PyD c666380PyDLIZIZ = C665940PxV.LIZIZ(getLayoutConfig(), ((ViewGroup.MarginLayoutParams) layoutParams).width, ((ViewGroup.MarginLayoutParams) layoutParams).height);
            List<C668640Q4l> listLJIIJJI = getLayoutConfig().LJIIJJI();
            if (listLJIIJJI != null) {
                Iterator<T> it2 = listLJIIJJI.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (((C668640Q4l) next2).LIZJ() == i - size) {
                        obj = next2;
                        break;
                    }
                }
                C668640Q4l c668640Q4l = (C668640Q4l) obj;
                if (c668640Q4l != null) {
                    return new Pair<>(Integer.valueOf((int) (c666380PyDLIZIZ.LIZJ * c668640Q4l.LIZLLL())), Integer.valueOf((int) (c666380PyDLIZIZ.LIZLLL * c668640Q4l.LIZIZ())));
                }
            }
        }
        if (c664340Puv == null) {
            return new Pair<>(0, 0);
        }
        return new Pair<>(Integer.valueOf(c664340Puv.LJ), Integer.valueOf(c664340Puv.LJFF));
    }

    public final void f2(LinkWindowLayoutConfig layoutConfig, int i, int i2) {
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        LinkMicRecyclerView linkMicRecyclerView = this.c;
        if (linkMicRecyclerView != null) {
            linkMicRecyclerView.setLayoutManager(D1(layoutConfig, false));
        }
        LinkMicRecyclerView linkMicRecyclerView2 = this.f;
        if (linkMicRecyclerView2 != null) {
            linkMicRecyclerView2.setLayoutManager(D1(layoutConfig, true));
        }
    }

    public void d2(LinkWindowLayoutConfig layoutConfig, int i, int i2) {
        Object layoutManager;
        C667060PzJ c667060PzJ;
        InterfaceC666280Py3 interfaceC666280Py3;
        RecyclerView.Adapter adapter;
        InterfaceC666280Py3 interfaceC666280Py32;
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        setLayoutConfig(layoutConfig);
        LinkMicRecyclerView linkMicRecyclerView = this.c;
        Object layoutManager2 = null;
        if (linkMicRecyclerView != null) {
            layoutManager = linkMicRecyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if ((layoutManager instanceof InterfaceC666280Py3) && (interfaceC666280Py32 = (InterfaceC666280Py3) layoutManager) != null) {
            interfaceC666280Py32.LJIILJJIL(layoutConfig, i, i2);
        }
        if (C311630C3i.LJ(layoutConfig.LJIJJ())) {
            LinkMicRecyclerView linkMicRecyclerView2 = this.c;
            if (linkMicRecyclerView2 != null && (adapter = linkMicRecyclerView2.getAdapter()) != null) {
                adapter.notifyDataSetChanged();
            }
        } else {
            LinkMicRecyclerView linkMicRecyclerView3 = this.c;
            if (linkMicRecyclerView3 != null) {
                linkMicRecyclerView3.requestLayout();
            }
        }
        LinkMicRecyclerView linkMicRecyclerView4 = this.f;
        if (linkMicRecyclerView4 != null) {
            layoutManager2 = linkMicRecyclerView4.getLayoutManager();
        }
        if ((layoutManager2 instanceof InterfaceC666280Py3) && (interfaceC666280Py3 = (InterfaceC666280Py3) layoutManager2) != null) {
            interfaceC666280Py3.LJIILJJIL(layoutConfig, i, i2);
        }
        LinkMicRecyclerView linkMicRecyclerView5 = this.f;
        if (linkMicRecyclerView5 != null) {
            linkMicRecyclerView5.requestLayout();
        }
        ConstraintLayout.LayoutParams layoutParams = this.A;
        if (layoutParams != null && (c667060PzJ = layoutConfig.LJIILL) != null) {
            a2(layoutParams, layoutConfig, c667060PzJ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC665900PxR(Context context, AttributeSet attributeSet, int i) throws Throwable {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = "BaseLinkSeatWindowView";
        this.k = new C664350Puw();
        if (((Boolean) C0Q6W.LIZIZ.getValue(null, C0Q6W.LIZ[0])).booleanValue()) {
            VerticalNitaInflate.LIZ(getLayoutId(), context, this, getNitaTag(), true);
        } else {
            ViewGroup.inflate(context, getLayoutId(), this);
        }
        this.c = (LinkMicRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.owl);
        this.d = (LinkMicRecyclerViewContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.owm);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rn8);
        this.f = (LinkMicRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.owk);
        this.g = (ClipImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0fr_res_0x7f0aac4c);
        this.h = (ClipImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gql);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gqj);
        this.B = (ClipFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.izh);
        this.C = (ClipFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.izi);
    }

    public final void a2(ConstraintLayout.LayoutParams layoutParams, LinkWindowLayoutConfig linkWindowLayoutConfig, C667060PzJ c667060PzJ) {
        this.A = layoutParams;
        boolean z = C668340Q3h.LIZ;
        if (C668340Q3h.LJIIIIZZ(Integer.valueOf(linkWindowLayoutConfig.LJIJJ()), this.o, getRoom())) {
            C666190Pxu c666190Pxu = new C666190Pxu(((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, ((ViewGroup.MarginLayoutParams) layoutParams).width, ((ViewGroup.MarginLayoutParams) layoutParams).height);
            ArrayList arrayList = new ArrayList(c667060PzJ.LIZLLL.size());
            int i = 0;
            for (Object obj : c667060PzJ.LIZLLL) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C664340Puv c664340Puv = (C664340Puv) obj;
                arrayList.add(new C666070Pxi(i, c664340Puv.LIZJ, c664340Puv.LIZLLL, c664340Puv.LJ, c664340Puv.LJFF, null));
                i = i2;
            }
            if (C0BP5.LIZ(Integer.valueOf(linkWindowLayoutConfig.LJIILIIL()), Integer.valueOf(linkWindowLayoutConfig.LJIJJ()))) {
                List<String> list = C665940PxV.LIZ;
                C666380PyD c666380PyDLIZIZ = C665940PxV.LIZIZ(linkWindowLayoutConfig, ((ViewGroup.MarginLayoutParams) layoutParams).width, ((ViewGroup.MarginLayoutParams) layoutParams).height);
                int size = arrayList.size();
                List<C668640Q4l> listLJIIJJI = linkWindowLayoutConfig.LJIIJJI();
                if (listLJIIJJI != null) {
                    for (C668640Q4l c668640Q4l : listLJIIJJI) {
                        int i3 = c666380PyDLIZIZ.LIZJ;
                        double d = i3;
                        double d2 = c666380PyDLIZIZ.LIZLLL;
                        arrayList.add(new C666070Pxi(size, (int) ((d * c668640Q4l.LJ()) + c666380PyDLIZIZ.LIZ), (int) ((d2 * c668640Q4l.LJFF()) + c666380PyDLIZIZ.LIZIZ), (int) (c668640Q4l.LIZLLL() * d), (int) (c668640Q4l.LIZIZ() * d2), null));
                        size++;
                    }
                }
            }
            List<Integer> listEmptyList = linkWindowLayoutConfig.LJIILLIIL;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            C666080Pxj c666080Pxj = new C666080Pxj(Integer.valueOf(linkWindowLayoutConfig.LJIJJ()), listEmptyList, c666190Pxu, (C666190Pxu) null, arrayList);
            DataCenter dataCenter = this.r;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_multi_link_dynamic_layout_info_change", new C664430Pv4("layout_info", null, null, c666080Pxj, null, null, 110));
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01ab A[PHI: r3
      0x01ab: PHI (r3v4 X.0Pxu) = (r3v3 X.0Pxu), (r3v6 X.0Pxu), (r3v6 X.0Pxu) binds: [B:105:0x01a7, B:35:0x00f6, B:37:0x00fa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x019a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig r15, int r16, int r17) {
        /*
            Method dump skipped, instructions count: 1029
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC665900PxR.h2(com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x011c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void Q1(X.AbstractC665900PxR r15, com.bytedance.android.livesdkapi.depend.model.live.IRoom r16, com.bytedance.ies.sdk.widgets.DataCenter r17, com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig r18, X.C0BRT r19, X.InterfaceC666120Pxn r20, com.bytedance.android.live.liveinteract.plantform.commonwindow.seatanim.SeatAnimEngineWrapper r21, int r22, int r23, int r24, X.C666630Pyc r25, X.C0CHZ r26, boolean r27, int r28) {
        /*
            Method dump skipped, instructions count: 799
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC665900PxR.Q1(X.0PxR, com.bytedance.android.livesdkapi.depend.model.live.IRoom, com.bytedance.ies.sdk.widgets.DataCenter, com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig, X.0BRT, X.0Pxn, com.bytedance.android.live.liveinteract.plantform.commonwindow.seatanim.SeatAnimEngineWrapper, int, int, int, X.0Pyc, X.0CHZ, boolean, int):void");
    }
}
