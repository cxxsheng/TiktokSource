package X;

import Y.ATListenerS640S0100000_34;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMDynamicMessageTrackSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellComposeAdapter;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.NoticeState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.StateHelper;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.ContentViewContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.factory.CellFactory;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.factory.CellLayoutKt;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatListStillServiceLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.DI;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.im.fps.ActionType;
import com.ss.android.ugc.im.fps.ImDropMonitor;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS123S0201000_34;
import kotlin.jvm.internal.ALambdaS178S0101000_34;
import kotlin.jvm.internal.ALambdaS25S0401000_34;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0uVQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1710570uVQ extends AbstractViewOnClickListenerC1702500uIP<C0MXR<?>> implements DI {
    public static final /* synthetic */ KProperty<Object>[] w;
    public final C1710590uVS b;
    public final AbstractViewOnClickListenerC1702500uIP<C0MXR<?>> c;
    public final boolean d;
    public final int e;
    public final InjectionAware f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final ReadOnlyProperty k;
    public final List<InterfaceC1710670uVa<? extends C05I4>> l;

    /* renamed from: m, reason: collision with root package name */
    public final List<InterfaceC1710680uVb> f3698m;
    public View.OnLongClickListener n;
    public final ViewOnLongClickListenerC1447905es o;
    public C0MFH p;
    public View.OnTouchListener q;
    public InterfaceC581920MlH r;
    public final ATListenerS640S0100000_34 s;

    /* renamed from: t, reason: collision with root package name */
    public CellInteract f3699t;
    public Message u;
    public final Lazy v;

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.f;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1710570uVQ.class, "chatStillServiceLogic", "getChatStillServiceLogic()Lcom/ss/android/ugc/aweme/im/business/chat/root/servicelogic/ChatListStillServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        w = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        AbstractViewOnClickListenerC1702500uIP<C0MXR<?>> abstractViewOnClickListenerC1702500uIP = this.c;
        if (abstractViewOnClickListenerC1702500uIP != null) {
            abstractViewOnClickListenerC1702500uIP.onDetachedFromWindow();
        }
        Iterator<InterfaceC1710670uVa<? extends C05I4>> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().onDetachedFromWindow();
        }
        Iterator<InterfaceC1710680uVb> it2 = this.f3698m.iterator();
        while (it2.hasNext()) {
            it2.next().onDetachedFromWindow();
        }
    }

    @Override // X.AbstractViewOnClickListenerC1702500uIP
    public final void unbind() {
        AbstractViewOnClickListenerC1702500uIP<C0MXR<?>> abstractViewOnClickListenerC1702500uIP = this.c;
        if (abstractViewOnClickListenerC1702500uIP != null) {
            abstractViewOnClickListenerC1702500uIP.unbind();
        }
        Iterator<InterfaceC1710670uVa<? extends C05I4>> it = this.l.iterator();
        while (it.hasNext()) {
            it.next().onRecycled();
        }
        Iterator<InterfaceC1710680uVb> it2 = this.f3698m.iterator();
        while (it2.hasNext()) {
            it2.next().onRecycled();
        }
    }

    @Override // X.AbstractViewOnClickListenerC1702500uIP
    public void onAttachedToWindow() {
        Message message;
        AbstractViewOnClickListenerC1702500uIP<C0MXR<?>> abstractViewOnClickListenerC1702500uIP = this.c;
        if (abstractViewOnClickListenerC1702500uIP != null) {
            abstractViewOnClickListenerC1702500uIP.onAttachedToWindow();
        }
        Iterator it = ((ArrayList) this.l).iterator();
        while (it.hasNext()) {
            ((InterfaceC1710620uVV) it.next()).onAttachedToWindow();
        }
        Iterator it2 = ((ArrayList) this.f3698m).iterator();
        while (it2.hasNext()) {
            ((InterfaceC1710620uVV) it2.next()).onAttachedToWindow();
        }
        if (IMDynamicMessageTrackSettings.LIZ() && (message = this.u) != null) {
            C1705250uMq.LIZIZ(message);
        }
    }

    public final void k2(int i) {
        int iLJJJIL;
        int iLJJJI;
        int iLJJJJ;
        Message message;
        C581680Mkt stateReference;
        NoticeState noticeState;
        C581130Mk0 info;
        C581230MkA c581230MkA;
        C0MXR<?> c0mxr;
        CellInteract cellInteract = this.f3699t;
        int iLJJJ = 0;
        if (cellInteract != null) {
            iLJJJIL = cellInteract.LJJJIL();
        } else {
            iLJJJIL = 0;
        }
        CellInteract cellInteract2 = this.f3699t;
        if (cellInteract2 != null) {
            CellInteract cellInteractVisit = cellInteract2.LJIIZILJ().visit(i - 1);
            CharSequence charSequence = null;
            if (cellInteractVisit != null && (c0mxr = cellInteractVisit.b) != null) {
                message = c0mxr.LIZ;
            } else {
                message = null;
            }
            StateHelper stateHelper = StateHelper.LIZ;
            Message messageLJJIL = cellInteract2.LJJIL();
            boolean zLJJJJJL = cellInteract2.LJJJJJL();
            AbsCellLogic absCellLogic = (AbsCellLogic) cellInteract2.r.LJIJI(NoticeCellLogic.class);
            if (absCellLogic != null && (stateReference = absCellLogic.getStateReference()) != null && (noticeState = (NoticeState) stateReference.LIZ) != null && (info = noticeState.getInfo()) != null && (c581230MkA = info.LIZ) != null) {
                charSequence = c581230MkA.LIZ;
            }
            stateHelper.getClass();
            iLJJJI = cellInteract2.LJJJI(message, StateHelper.LJIILLIIL(messageLJJIL, message, zLJJJJJL, charSequence));
        } else {
            iLJJJI = 0;
        }
        CellInteract cellInteract3 = this.f3699t;
        if (cellInteract3 != null) {
            iLJJJJ = cellInteract3.LJJJJ();
        } else {
            iLJJJJ = 0;
        }
        CellInteract cellInteract4 = this.f3699t;
        if (cellInteract4 != null) {
            iLJJJ = cellInteract4.LJJJ(cellInteract4.LJIIZILJ().visit(i + 1));
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.v.getValue();
        if (marginLayoutParams != null) {
            marginLayoutParams.setMargins(iLJJJIL, iLJJJI, iLJJJJ, iLJJJ);
        }
    }

    @Override // X.AbstractViewOnClickListenerC1702500uIP
    /* renamed from: j2, reason: merged with bridge method [inline-methods] */
    public final void bind(C0MXR<?> item, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CellComposeViewHolder bind ");
        sb.append(this);
        sb.append(" ---> ");
        sb.append(i);
        IMLog.LIZ(StringBuilderCache.release(sb));
        AbstractViewOnClickListenerC1702500uIP<C0MXR<?>> abstractViewOnClickListenerC1702500uIP = this.c;
        Intrinsics.checkNotNull(abstractViewOnClickListenerC1702500uIP);
        abstractViewOnClickListenerC1702500uIP.bind(item, i, payloads);
    }

    public void i2(InterfaceC1706810uPM adapterData, int i, List<Object> list) {
        List<Object> payloads = list;
        Intrinsics.checkNotNullParameter(adapterData, "adapterData");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (this.d) {
            CellInteract cellInteractLIZ = adapterData.LIZ();
            this.f3699t = cellInteractLIZ;
            if (cellInteractLIZ != null) {
                cellInteractLIZ.E = this.o;
            }
            C0MFH c0mfh = this.p;
            Integer numValueOf = null;
            if (c0mfh != null) {
                if (cellInteractLIZ != null) {
                    cellInteractLIZ.H = c0mfh;
                    cellInteractLIZ.F = this.s;
                    cellInteractLIZ.G = this.r;
                }
            } else if (cellInteractLIZ != null) {
                cellInteractLIZ.H = null;
                cellInteractLIZ.F = this.s;
                cellInteractLIZ.G = this.r;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pos = ");
            sb.append(i);
            List list2 = (List) C0MPV.LIZ("CellPerf/SyncGetState", StringBuilderCache.release(sb), new ALambdaS178S0101000_34(cellInteractLIZ, i, 13));
            if (list2.size() == ((ArrayList) this.l).size()) {
                if (C1748690vUu.LIZIZ(payloads)) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : payloads) {
                        if (obj instanceof List) {
                            arrayList.addAll((List) obj);
                        } else {
                            arrayList.add(obj);
                        }
                    }
                    payloads = arrayList;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("position = ");
                sb2.append(i);
                C0MPV.LIZ("CellPerf/total/beforeBind", StringBuilderCache.release(sb2), new ALambdaS123S0201000_34(cellInteractLIZ, (CellInteract) i, (int) payloads, (List<Object>) 15));
                if (C1748690vUu.LIZIZ(payloads)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("position = ");
                    sb3.append(i);
                    C0MPV.LIZ("CellPerf/total/bindState/payload", StringBuilderCache.release(sb3), new ALambdaS25S0401000_34(i, (int) list2, (List<C581680Mkt<C05I4>>) this, (C1710570uVQ) payloads, (List<Object>) cellInteractLIZ, (CellInteract) 3));
                } else {
                    List<Long> list3 = ImDropMonitor.LIZ;
                    ImDropMonitor.LJFF(ActionType.BIND_STATE, new ALambdaS25S0401000_34(i, (int) this, (C1710570uVQ) cellInteractLIZ, (CellInteract) list2, (List<C581680Mkt<C05I4>>) payloads, (List<Object>) 4), new ALambdaS844S0100000_13(cellInteractLIZ, 299));
                }
                List<Long> list4 = ImDropMonitor.LIZ;
                ImDropMonitor.LJFF(ActionType.CONFIG_BG, new ALambdaS178S0101000_34(i, this, 11), new ALambdaS844S0100000_13(cellInteractLIZ, 300));
                k2(i);
                this.itemView.setTag(R.id.k5t, Integer.valueOf(cellInteractLIZ.LJJIL().getMsgType()));
                View view = this.itemView;
                BaseContent baseContentLJJIJL = cellInteractLIZ.LJJIJL();
                if (baseContentLJJIJL != null) {
                    numValueOf = Integer.valueOf(baseContentLJJIJL.getType());
                }
                view.setTag(R.id.k5s, numValueOf);
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("states and holder not match, states.size = ");
            sb4.append(list2.size());
            sb4.append(", holder size = ");
            sb4.append(((ArrayList) this.l).size());
            sb4.append(", interact is ");
            sb4.append(cellInteractLIZ);
            sb4.append(", position = ");
            sb4.append(i);
            sb4.append("search this exception for more information - No.0208");
            throw new RuntimeException(StringBuilderCache.release(sb4));
        }
        bind(adapterData.LJIIIIZZ(), i, payloads);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.05es] */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0MlK, X.0uVR] */
    public C1710570uVQ(View shellView, CellComposeAdapter adapter, C1710590uVS delegateCellHolder, AbstractViewOnClickListenerC1702500uIP abstractViewOnClickListenerC1702500uIP, boolean z, int i, InjectionAware injectionAware) {
        BasicViewHolder basicViewHolder;
        super(shellView);
        Intrinsics.checkNotNullParameter(shellView, "shellView");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(delegateCellHolder, "delegateCellHolder");
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.b = delegateCellHolder;
        this.c = abstractViewOnClickListenerC1702500uIP;
        this.d = z;
        this.e = i;
        this.f = injectionAware;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 418));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 416));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 421));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 419));
        this.k = injectionAware.LJI(this, ChatListStillServiceLogic.class, null);
        ArrayList arrayList = new ArrayList();
        this.l = arrayList;
        ArrayList arrayList2 = new ArrayList();
        this.f3698m = arrayList2;
        final C1702830uIw c1702830uIw = (C1702830uIw) this;
        this.o = new View.OnLongClickListener() { // from class: X.05es
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC1447905es.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(ViewOnLongClickListenerC1447905es viewOnLongClickListenerC1447905es, View view) {
                boolean zOnLongClick;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC1447905es.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.CellComposeViewHolder$longClickListener$1", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_CellComposeViewHolder$longClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                View.OnLongClickListener onLongClickListener = c1702830uIw.n;
                if (onLongClickListener != null) {
                    zOnLongClick = onLongClickListener.onLongClick(view);
                } else {
                    zOnLongClick = false;
                }
                C1710570uVQ c1710570uVQ = c1702830uIw;
                IMModuleTag iMModuleTag = IMModuleTag.CELL_LONG_CLICK;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("CellComposeViewHolder long click invoked, delegateLongClickListener=");
                sb2.append(c1710570uVQ.n);
                sb2.append(' ');
                sb2.append(zOnLongClick);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
                Boolean boolValueOf = Boolean.valueOf(zOnLongClick);
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        this.s = new ATListenerS640S0100000_34(c1702830uIw, 16);
        ?? r6 = new InterfaceC581950MlK() { // from class: X.0uVR
            @Override // X.InterfaceC581950MlK
            public final CellInteract LIZ() {
                return c1702830uIw.f3699t;
            }

            @Override // X.InterfaceC581950MlK
            public final List<InterfaceC1710670uVa<? extends C05I4>> LJ() {
                return c1702830uIw.l;
            }

            @Override // X.InterfaceC581950MlK
            public final int LJII() {
                return c1702830uIw.e;
            }

            @Override // X.InterfaceC581950MlK
            public final FragmentActivity getActivity() {
                return (FragmentActivity) c1702830uIw.h.getValue();
            }

            @Override // X.InterfaceC581950MlK
            public final Context getContext() {
                return (Context) c1702830uIw.g.getValue();
            }

            @Override // X.InterfaceC581950MlK
            public final LifecycleOwner getLifecycleOwner() {
                return (LifecycleOwner) c1702830uIw.j.getValue();
            }

            @Override // X.InterfaceC581950MlK
            public final RecyclerView getRecyclerView() {
                return (RecyclerView) c1702830uIw.i.getValue();
            }

            @Override // X.InterfaceC581950MlK
            public final View getContentView() {
                ContentViewContainerUI contentViewContainerUI = (ContentViewContainerUI) LJFF(ContentViewContainerUI.class);
                if (contentViewContainerUI != null) {
                    return contentViewContainerUI.getContainerView();
                }
                return null;
            }

            @Override // X.InterfaceC581950MlK
            public final void LIZIZ(View.OnTouchListener onTouchListener) {
                c1702830uIw.q = onTouchListener;
            }

            @Override // X.InterfaceC581950MlK
            public final void LIZLLL(C0MFH c0mfh) {
                C1710570uVQ c1710570uVQ = c1702830uIw;
                c1710570uVQ.p = c0mfh;
                CellInteract cellInteract = c1710570uVQ.f3699t;
                if (cellInteract != null) {
                    cellInteract.H = c0mfh;
                }
            }

            @Override // X.InterfaceC581950MlK
            public final void LJI(C1710630uVW c1710630uVW) {
                C1710570uVQ c1710570uVQ = c1702830uIw;
                c1710570uVQ.r = c1710630uVW;
                CellInteract cellInteract = c1710570uVQ.f3699t;
                if (cellInteract != null) {
                    cellInteract.G = c1710630uVW;
                }
            }

            @Override // X.InterfaceC581950MlK
            public final void setLongClickListener(View.OnLongClickListener l) {
                Intrinsics.checkNotNullParameter(l, "l");
                c1702830uIw.n = l;
            }

            @Override // X.InterfaceC581950MlK
            public final <C extends InterfaceC1710670uVa<?>> C LIZJ(Class<C> holderClass) {
                Object next;
                Intrinsics.checkNotNullParameter(holderClass, "holderClass");
                Iterator it = ((ArrayList) c1702830uIw.l).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next.getClass() == holderClass) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (!(next instanceof InterfaceC1710670uVa)) {
                    return null;
                }
                return (C) next;
            }

            @Override // X.InterfaceC581950MlK
            public final <T extends InterfaceC1710680uVb> T LJFF(Class<T> containerClass) {
                Object next;
                Intrinsics.checkNotNullParameter(containerClass, "containerClass");
                Iterator it = ((ArrayList) c1702830uIw.f3698m).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next.getClass() == containerClass) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if (!(next instanceof InterfaceC1710680uVb)) {
                    return null;
                }
                return (T) next;
            }
        };
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 420));
        ViewGroup parent = (ViewGroup) shellView;
        if (!z) {
            if ((abstractViewOnClickListenerC1702500uIP instanceof BasicViewHolder) && (basicViewHolder = (BasicViewHolder) abstractViewOnClickListenerC1702500uIP) != null) {
                ViewGroup.LayoutParams layoutParams = parent.getLayoutParams();
                basicViewHolder.Y3(layoutParams instanceof RecyclerView.LayoutParams ? (RecyclerView.LayoutParams) layoutParams : null);
                basicViewHolder.B4 = this;
            }
        } else {
            arrayList.addAll(delegateCellHolder.LIZJ);
            arrayList2.addAll(delegateCellHolder.LIZLLL);
            if (delegateCellHolder.LIZ) {
                C1710640uVX c1710640uVX = (C1710640uVX) CellFactory.LIZ.getValue();
                C1710650uVY rootProvider = delegateCellHolder.LIZIZ;
                Intrinsics.checkNotNull(rootProvider);
                c1710640uVX.getClass();
                Intrinsics.checkNotNullParameter(rootProvider, "rootProvider");
                Intrinsics.checkNotNullParameter(parent, "parent");
                c1710640uVX.LIZ.getClass();
                Context context = parent.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ConstraintLayout constraintLayoutLIZ = rootProvider.LIZ(context, parent);
                constraintLayoutLIZ.setClipChildren(false);
                C1710770uVk c1710770uVkLJ = CellLayoutKt.LJ(arrayList, arrayList2, r6, parent);
                Intrinsics.checkNotNullExpressionValue(parent.getContext(), "getContext(...)");
                C1710730uVg.LIZIZ(constraintLayoutLIZ, c1710770uVkLJ);
                C1710830uVq c1710830uVq = C1710830uVq.LIZ;
                Context context2 = parent.getContext();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                C1710830uVq.LJ((FragmentActivity) context2, constraintLayoutLIZ);
                parent.addView(constraintLayoutLIZ);
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    InterfaceC1710680uVb interfaceC1710680uVb = (InterfaceC1710680uVb) it.next();
                    Context context3 = parent.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    interfaceC1710680uVb.viewCreated(context3, parent);
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    InterfaceC1710670uVa interfaceC1710670uVa = (InterfaceC1710670uVa) it2.next();
                    interfaceC1710670uVa.viewCreated(parent);
                    interfaceC1710670uVa.setClickListener(parent);
                }
            } else {
                ((C1710640uVX) CellFactory.LIZ.getValue()).LIZ(arrayList, arrayList2, r6, i, parent);
            }
        }
        IMLog.LIZ("CellComposeViewHolder create " + this);
    }
}
