package X;

import O.O;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.business.crossplatform.IMHunterContainerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.helios.statichook.window.WindowViewHook;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImStreakPetWidgetClickOpt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.pet.settings.IMStreakFloatWindowClickOpt;
import com.ss.android.ugc.aweme.im.streak.pet.util.track.PetElfReportManager;
import com.ss.android.ugc.aweme.im.streak.pet.widget.ChildNoTouchFrameLayout;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import t.TimonTransmit;

/* renamed from: X.0vTl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1747980vTl implements InterfaceC1748080vTv {
    public final Context LIZ;
    public final boolean LIZIZ;
    public WindowManager LIZJ;
    public int LIZLLL;
    public View LJ;
    public final WindowManager.LayoutParams LJFF;
    public InterfaceC1748040vTr LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public float LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public final HandlerC1748000vTn LJIILL;
    public boolean LJIILLIIL;
    public long LJIIZILJ;
    public long LJIJ;
    public long LJIJI;
    public final int LJIJJ;
    public final long LJIJJLI;
    public final int LJIL;
    public int LJJ;
    public int LJJI;
    public int LJJIFFI;
    public int LJJII;
    public int LJJIII;
    public int LJJIIJ;
    public boolean LJJIIJZLJL;
    public boolean LJJIIZ;
    public int LJJIIZI;
    public final ValueAnimator LJJIJ;
    public Long LJJIJIIJI;
    public List<Integer> LJJIJIIJIL;
    public Conversation LJJIJIL;
    public Function0<Unit> LJJIJL;
    public IMHunterContainerView LJJIJLIJ;
    public ChildNoTouchFrameLayout LJJIL;

    public DuxPopover LIZIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return null;
    }

    public boolean LJI() {
        return false;
    }

    public void LJIILIIL() {
    }

    public final int LIZJ() {
        if (LIZ()) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            return DuxWindowAdaptManager.LJI(null).LIZLLL;
        }
        return ScreenUtils.getScreenHeight(this.LIZ);
    }

    public final int LIZLLL() {
        if (LIZ()) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            return DuxWindowAdaptManager.LJI(null).LIZJ;
        }
        return ScreenUtils.getScreenWidth(this.LIZ);
    }

    public final int LJ() {
        if (this.LJJIJIIJIL.size() != 2) {
            return 0;
        }
        return this.LJJIJIIJIL.get(0).intValue();
    }

    public final int LJFF() {
        if (this.LJJIJIIJIL.size() == 2) {
            return this.LJJIJIIJIL.get(1).intValue();
        }
        return 0;
    }

    public final boolean LJIIIZ() {
        String conversationId;
        SessionInfo.Companion companion = SessionInfo.Companion;
        Conversation conversation = this.LJJIJIL;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        companion.getClass();
        if (SessionInfo.Companion.LIZIZ(conversationId) == 1) {
            return true;
        }
        return false;
    }

    public void LJIIJJI(View view) {
        IMLog2.LIZ(IMModuleTag.STREAK_PET, "zyh ttt pet2 onDoubleClick", null);
    }

    public final void LJIIJ(View view) {
        Function0<Unit> function0 = this.LJJIJL;
        if (function0 != null) {
            function0.invoke();
        }
        this.LJJIJL = null;
        IMLog2.LIZ(IMModuleTag.STREAK_PET, "zyh ttt pet2 onClick", null);
        if (view == null || NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        LJIILIIL();
    }

    public void LJIIZILJ(final Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        IMHunterContainerView iMHunterContainerView = this.LJJIJLIJ;
        if (iMHunterContainerView != null) {
            TimonTransmit.android_view_View_post(iMHunterContainerView, new Runnable() { // from class: X.0vTo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IMHunterContainerView iMHunterContainerView2 = this.a.LJJIJLIJ;
                    if (iMHunterContainerView2 != null) {
                        IMHunterContainerView.LJJ(iMHunterContainerView2, conversation, null, null, null, 30);
                    }
                }
            });
        }
    }

    public final void LJIILJJIL(View view) {
        try {
            WindowManager windowManager = this.LIZJ;
            if (windowManager != null) {
                windowManager.removeViewImmediate(view);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.str4.pet.w.BaseConversationFloatWindow", "remwiv", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            IMLog2.LIZJ(IMModuleTag.STREAK_PET, O.C("removeWindowView: ", e.getMessage()));
        }
    }

    public void LJIIIIZZ(Conversation conversation) {
        String conversationId;
        int i;
        Object systemService;
        WindowManager windowManager;
        int iHashCode;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        long conversationShortId = conversation.getConversationShortId();
        this.LJJIJIIJI = Long.valueOf(conversationShortId);
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) C1750190vXK.LIZ().getConversationWidgetPosition(String.valueOf(conversationShortId)), new String[]{Constants.COLON_SEPARATOR}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(C0G0H.LIZ((String) it.next())));
        }
        this.LJJIJIIJIL = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(conversationShortId));
        this.LJJIJIL = conversationLJI;
        if (conversationLJI == null || (conversationId = conversationLJI.getConversationId()) == null) {
            conversationId = "";
        }
        PetElfReportManager.LJIIIIZZ(-1, "widget", conversationId, "containerCreate");
        if (this.LJ == null) {
            View viewInflate = LayoutInflater.from(this.LIZ).inflate(R.layout.__res_0x7f0d27b1, (ViewGroup) null);
            this.LJJIJLIJ = (IMHunterContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cr__res_0x7f0a166e);
            this.LJJIL = (ChildNoTouchFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.b_p_res_0x7f0a12b7);
            int[] iArr = new int[2];
            IMHunterContainerView iMHunterContainerView = this.LJJIJLIJ;
            if (iMHunterContainerView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(iMHunterContainerView, iArr);
            }
            this.LJ = viewInflate;
        }
        WindowManager.LayoutParams layoutParams = this.LJFF;
        if (this.LIZIZ) {
            i = 2;
        } else {
            i = 1000;
        }
        layoutParams.type = i;
        layoutParams.flags = 552;
        layoutParams.format = 1;
        layoutParams.gravity = 51;
        layoutParams.width = -2;
        layoutParams.height = -2;
        Activity topActivity = ActivityStack.getTopActivity();
        if (topActivity != null && C1109470eru.LIZ(topActivity)) {
            Activity topActivity2 = ActivityStack.getTopActivity();
            if (topActivity2 != null) {
                systemService = topActivity2.getSystemService("window");
            } else {
                systemService = null;
            }
            if (systemService instanceof WindowManager) {
                windowManager = (WindowManager) systemService;
            } else {
                windowManager = null;
            }
            this.LIZJ = windowManager;
            if (windowManager != null && (iHashCode = windowManager.hashCode()) != this.LIZLLL) {
                View view = this.LJ;
                if (view != null && view.getParent() != null) {
                    LJIILJJIL(this.LJ);
                }
                View view2 = this.LJ;
                WindowManager.LayoutParams layoutParams2 = this.LJFF;
                try {
                    WindowManager windowManager2 = this.LIZJ;
                    if (windowManager2 != null) {
                        WindowViewHook.onWindowViewAdded(new Object[]{view2, layoutParams2});
                        windowManager2.addView(view2, layoutParams2);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.str4.pet.w.BaseConversationFloatWindow", "awiv", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    IMLog2.LIZJ(IMModuleTag.STREAK_PET, O.C("addWindowView: ", e.getMessage()));
                }
                this.LIZLLL = iHashCode;
                return;
            }
            return;
        }
        IMLog2.LIZJ(IMModuleTag.STREAK_PET, "zyh ttt 火花宠物挂件 当前非会话页上层");
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0173  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIIL(android.view.View r23) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1747980vTl.LJIIL(android.view.View):void");
    }

    public final void LJIJ(View view, ViewGroup.LayoutParams layoutParams) {
        try {
            WindowManager windowManager = this.LIZJ;
            if (windowManager != null) {
                windowManager.updateViewLayout(view, layoutParams);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.str4.pet.w.BaseConversationFloatWindow", "updateWindowView", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            IMLog2.LIZJ(IMModuleTag.STREAK_PET, O.C("updateWindowView: ", e.getMessage()));
        }
    }

    @Override // X.InterfaceC1748080vTv
    public void onFloatingUIEvent(int i, Object obj) {
        int iIntValue;
        Integer num;
        if (i != 1 || !(obj instanceof Pair)) {
            return;
        }
        Pair pair = (Pair) obj;
        if ((pair.getFirst() instanceof Boolean) && Intrinsics.areEqual(pair.getFirst(), Boolean.TRUE)) {
            IMLog2.LIZ(IMModuleTag.STREAK_PET, "zyh ttt 火花宠物挂件 键盘打开了", null);
            if (pair.getSecond() instanceof Integer) {
                Object second = pair.getSecond();
                if ((second instanceof Integer) && (num = (Integer) second) != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                this.LJJIIZI = iIntValue;
            }
            this.LJJIIZ = true;
            LJIILL(false, false, false);
            return;
        }
        IMLog2.LIZ(IMModuleTag.STREAK_PET, "zyh ttt 火花宠物挂件 键盘关闭了", null);
        this.LJJIIZ = false;
        LJIILL(false, true, false);
    }

    public AbstractC1747980vTl(Context context, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = z;
        this.LJFF = new WindowManager.LayoutParams();
        this.LJII = DuxUnitExtensionKt.dp2px(180);
        if (z) {
            i = 74;
        } else {
            i = 44;
        }
        this.LJIIIIZZ = DuxUnitExtensionKt.dp2px(i);
        this.LJIIIZ = -1.0f;
        this.LJIIJ = -1.0f;
        this.LJIIJJI = -1.0f;
        this.LJIIL = -1.0f;
        this.LJIILJJIL = true;
        final Looper looperLIZ = C558860LpB.LIZ();
        TransmitHandler transmitHandler = new TransmitHandler(this, looperLIZ) { // from class: X.0vTn
            public final /* synthetic */ AbstractC1747980vTl r;

            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    QmiHandler.removeCallbacksAndMessages2(this, null);
                    int i2 = msg.what;
                    if (i2 != 1) {
                        if (i2 == 2) {
                            AbstractC1747980vTl abstractC1747980vTl = this.r;
                            abstractC1747980vTl.LJIIJJI(abstractC1747980vTl.LJ);
                        }
                    } else {
                        AbstractC1747980vTl abstractC1747980vTl2 = this.r;
                        abstractC1747980vTl2.LJIIJ(abstractC1747980vTl2.LJ);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(looperLIZ);
                Intrinsics.checkNotNullParameter(looperLIZ, "looper");
                this.r = this;
            }
        };
        QmiHandler.setName2(transmitHandler, "BaseConversationFloatWindow_<init>_mHandler");
        this.LJIILL = (HandlerC1748000vTn) transmitHandler;
        this.LJIILLIIL = true;
        this.LJIJJ = ViewConfiguration.get(context).getScaledTouchSlop();
        this.LJIJJLI = ViewConfiguration.getDoubleTapTimeout();
        Lazy lazy = IMStreakFloatWindowClickOpt.LIZ;
        this.LJIL = ((Boolean) IMStreakFloatWindowClickOpt.LIZ.getValue()).booleanValue() ? RangesKt___RangesKt.coerceAtLeast(ViewConfiguration.getLongPressTimeout(), CameraPositionSearchWaitTime.DEFAULT) : CameraPositionSearchWaitTime.DEFAULT;
        this.LJJIFFI = 101;
        this.LJJII = 80;
        this.LJJIIJZLJL = true;
        this.LJJIJ = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.LJJIJIIJI = 0L;
        this.LJJIJIIJIL = new ArrayList();
    }

    public int LJII(int i, int i2, boolean z) {
        int iDp2px;
        int measuredHeight = 0;
        if (z) {
            if (LJIIIZ()) {
                iDp2px = UnitUtils.dp2px(30.0d);
            } else {
                iDp2px = 0;
            }
            ChildNoTouchFrameLayout childNoTouchFrameLayout = this.LJJIL;
            if (childNoTouchFrameLayout != null) {
                measuredHeight = childNoTouchFrameLayout.getMeasuredHeight();
            }
            return ((i + (measuredHeight / 2)) - (i2 / 2)) - iDp2px;
        }
        ChildNoTouchFrameLayout childNoTouchFrameLayout2 = this.LJJIL;
        if (childNoTouchFrameLayout2 != null) {
            measuredHeight = childNoTouchFrameLayout2.getMeasuredHeight();
        }
        return (i + measuredHeight) - ScreenUtils.getScreenHeight(this.LIZ);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI(float r8, float r9, java.lang.String r10) throws org.json.JSONException {
        /*
            r7 = this;
            java.lang.String r6 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r6)
            java.lang.String r1 = "action_move"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r1)
            if (r0 == 0) goto L14
            kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r7.LJJIJL
            if (r0 == 0) goto L14
            r0.invoke()
        L14:
            int r0 = r10.hashCode()
            switch(r0) {
                case -1403735585: goto L65;
                case 198295876: goto L70;
                case 1583272203: goto L79;
                case 1583540282: goto L82;
                default: goto L1b;
            }
        L1b:
            java.lang.String r1 = ""
        L1d:
            int r3 = r7.LIZLLL()
            int r2 = r7.LIZJ()
            java.lang.String r5 = "im_spark_pet_animation_state_event"
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            r4.put(r6, r1)
            java.lang.String r1 = "coordinate_x"
            java.lang.String r0 = java.lang.String.valueOf(r8)
            r4.put(r1, r0)
            java.lang.String r1 = "coordinate_y"
            java.lang.String r0 = java.lang.String.valueOf(r9)
            r4.put(r1, r0)
            java.lang.String r1 = "screen_width"
            java.lang.String r0 = java.lang.String.valueOf(r3)
            r4.put(r1, r0)
            java.lang.String r1 = "screen_height"
            java.lang.String r0 = java.lang.String.valueOf(r2)
            r4.put(r1, r0)
            com.bytedance.ies.xbridge.event.Event r3 = new com.bytedance.ies.xbridge.event.Event
            long r1 = java.lang.System.currentTimeMillis()
            com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl r0 = new com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl
            r0.<init>(r4)
            r3.<init>(r5, r1, r0)
            com.bytedance.ies.xbridge.event.EventCenter.enqueueEvent(r3)
            return
        L65:
            java.lang.String r0 = "action_anmiation_end"
            boolean r0 = r10.equals(r0)
            if (r0 == 0) goto L1b
            java.lang.String r1 = "on_side"
            goto L1d
        L70:
            java.lang.String r1 = "action_up"
            boolean r0 = r10.equals(r1)
            if (r0 != 0) goto L1d
            goto L1b
        L79:
            java.lang.String r1 = "action_down"
            boolean r0 = r10.equals(r1)
            if (r0 != 0) goto L1d
            goto L1b
        L82:
            boolean r0 = r10.equals(r1)
            if (r0 != 0) goto L1d
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1747980vTl.LJIJI(float, float, java.lang.String):void");
    }

    public final void LJIILL(boolean z, boolean z2, final boolean z3) {
        int i;
        int i2;
        String string;
        final int i3 = this.LJFF.x;
        final int i4 = -((int) UIUtils.dip2Px(this.LIZ, this.LJJ));
        final int iLIZLLL = (LIZLLL() - ((int) UIUtils.dip2Px(this.LIZ, this.LJJIFFI))) + ((int) UIUtils.dip2Px(this.LIZ, this.LJJ));
        if (this.LJFF.x > (LIZLLL() - ((int) UIUtils.dip2Px(this.LIZ, this.LJJIFFI))) / 2) {
            i = iLIZLLL;
        } else {
            i = i4;
        }
        final int i5 = this.LJFF.y;
        final int i6 = this.LJIIIIZZ;
        if (this.LJJIIZ) {
            i2 = this.LJJIIZI;
        } else {
            i2 = 0;
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = ((LIZJ() - this.LJII) - DuxUnitExtensionKt.dp2px((this.LJJII + this.LJJIIJ) / 2)) - i2;
        ImStreakPetWidgetClickOpt.LIZ.getClass();
        if (((Boolean) ImStreakPetWidgetClickOpt.LIZIZ.getValue()).booleanValue() && this.LIZIZ) {
            intRef.element -= this.LJJIIJ;
        }
        int i7 = this.LJFF.y;
        int i8 = intRef.element;
        if (i7 <= i8) {
            if (i7 < i6) {
                i8 = i6;
            } else {
                if (z2) {
                    i7 = this.LJJI;
                }
                i8 = i7;
            }
        }
        this.LJJIJ.removeAllListeners();
        this.LJJIJ.removeAllUpdateListeners();
        this.LJJIJ.setDuration((Math.abs(i3 - i) * 600) / LIZLLL());
        if (z) {
            this.LJJI = i8;
            Long l = this.LJJIJIIJI;
            if (l != null && (string = l.toString()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i);
                sb.append(':');
                sb.append(i8);
                String strRelease = StringBuilderCache.release(sb);
                IMModuleTag iMModuleTag = IMModuleTag.STREAK_PET;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("zyh ttt 火花宠物挂件 手动移动位置");
                sb2.append(strRelease);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb2));
                IMKevaConfig.Companion.getClass();
                C1750190vXK.LIZ().setConversationWidgetPosition(string, strRelease);
                if (this.LJJIJIIJIL.size() == 2) {
                    this.LJJIJIIJIL.set(0, Integer.valueOf(i));
                    this.LJJIJIIJIL.set(1, Integer.valueOf(i8));
                } else {
                    this.LJJIJIIJIL.clear();
                    this.LJJIJIIJIL.add(Integer.valueOf(i));
                    this.LJJIJIIJIL.add(Integer.valueOf(i8));
                }
            }
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.STREAK_PET;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("zyh ttt startHor");
        sb3.append(i3);
        sb3.append(" endHor");
        sb3.append(i);
        sb3.append(" screen");
        sb3.append(LIZLLL());
        sb3.append(' ');
        sb3.append(this.LJJIJ.getDuration());
        sb3.append(" keyBoardVaildHeight");
        sb3.append(i2);
        sb3.append(" keyBoardHeight ");
        sb3.append(this.LJJIIZI);
        IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb3), null);
        final int i9 = i;
        final int i10 = i;
        final int i11 = i8;
        this.LJJIJ.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0vTk
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Object animatedValue = it.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                WindowManager.LayoutParams layoutParams = this.a.LJFF;
                layoutParams.x = (int) (i3 + ((i10 - r2) * fFloatValue));
                layoutParams.y = (int) (i5 + ((i11 - r2) * fFloatValue));
                IMModuleTag iMModuleTag3 = IMModuleTag.STREAK_PET;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("zyh ttt endAnmi ");
                sb4.append(fFloatValue);
                sb4.append(" floatingLayoutParams.x ");
                sb4.append(this.a.LJFF.x);
                IMLog2.LIZ(iMModuleTag3, StringBuilderCache.release(sb4), null);
                AbstractC1747980vTl abstractC1747980vTl = this.a;
                abstractC1747980vTl.LJIJ(abstractC1747980vTl.LJ, abstractC1747980vTl.LJFF);
            }
        });
        final int i12 = i8;
        TimonTransmit.android_animation_Animator_addListener(this.LJJIJ, new Animator.AnimatorListener() { // from class: X.0vTm
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) throws JSONException {
                Intrinsics.checkNotNullParameter(animation, "animation");
                IMModuleTag iMModuleTag3 = IMModuleTag.STREAK_PET;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("zyh ttt float animation end ");
                sb4.append(i9);
                sb4.append(' ');
                sb4.append(i12);
                IMLog2.LIZ(iMModuleTag3, StringBuilderCache.release(sb4), null);
                AbstractC1747980vTl abstractC1747980vTl = this;
                abstractC1747980vTl.LJIILJJIL = true;
                if (z3) {
                    abstractC1747980vTl.LJIJI(i9, abstractC1747980vTl.LJIIL, "action_anmiation_end");
                }
                AbstractC1747980vTl abstractC1747980vTl2 = this;
                abstractC1747980vTl2.LJIIJJI = -1.0f;
                abstractC1747980vTl2.LJIIL = -1.0f;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                IMModuleTag iMModuleTag3 = IMModuleTag.STREAK_PET;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("zyh ttt float animation start ");
                sb4.append(i3);
                sb4.append(' ');
                sb4.append(i5);
                sb4.append(' ');
                sb4.append(i4);
                sb4.append(' ');
                sb4.append(iLIZLLL);
                sb4.append(' ');
                sb4.append(i6);
                sb4.append(' ');
                sb4.append(intRef.element);
                IMLog2.LIZ(iMModuleTag3, StringBuilderCache.release(sb4), null);
            }
        });
        this.LJJIJ.setInterpolator(new AccelerateDecelerateInterpolator());
        this.LJJIJ.start();
    }
}
