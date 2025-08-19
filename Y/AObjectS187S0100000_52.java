package Y;

import X.AbstractC2386941IPh;
import X.C06EP;
import X.C0Q3R;
import X.C0Q6Y;
import X.C1001030c30;
import X.C1671020tTd;
import X.C1I54;
import X.C1IJW;
import X.C21337318Vk;
import X.C21337418Vl;
import X.C2378191HwU;
import X.C2381611I4u;
import X.C2381651I4y;
import X.C2381761I5j;
import X.InterfaceC2378211HwW;
import X.InterfaceC2381841I5r;
import android.os.Handler;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.livesdk.announcement.highlight.AnnouncementHighlightAudienceWidget;
import com.bytedance.android.livesdk.announcement.highlight.AnnouncementHighlightAudienceWidgetOpt;
import com.bytedance.android.livesdk.interactivity.api.DragContainer;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.component.NearbyDiamondComponent;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.portrait.DiamondUserPortraitViewModel;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.adaption.ContainerCornerComponent;
import com.ss.android.ugc.aweme.feed.ui.comps.FamiliarCompSkylight;
import com.ss.android.ugc.aweme.feed.widget.skylight.AbsSkylightComponent;
import com.ss.android.ugc.aweme.im.sdk.components.common.priority.PriorityVisibleWrapper;
import com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes49.dex */
public class AObjectS187S0100000_52 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
        }
    }

    public AObjectS187S0100000_52(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$14(AObjectS187S0100000_52 aObjectS187S0100000_52, Object obj) {
        ((PriorityVisibleWrapper) aObjectS187S0100000_52.l0).LIZIZ((AbstractC2386941IPh) obj);
    }

    public static final void onChanged$15(AObjectS187S0100000_52 aObjectS187S0100000_52, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((QLifecycleFragmentPresenter) aObjectS187S0100000_52.l0).onStop();
        }
    }

    public static final void onChanged$10(AObjectS187S0100000_52 aObjectS187S0100000_52, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((ContainerCornerComponent) aObjectS187S0100000_52.l0).LJLLI();
        } else {
            ((ContainerCornerComponent) aObjectS187S0100000_52.l0).LJLLLL();
        }
    }

    public static final void onChanged$0(AObjectS187S0100000_52 aObjectS187S0100000_52, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            InterfaceC2381841I5r value = ((C2381761I5j) aObjectS187S0100000_52.l0).a.el1().getValue();
            if (value != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("--------- playerClient _firstFrame, ");
                sb.append(bool);
                value.LJIILLIIL("AudioManager", StringBuilderCache.release(sb));
            }
        }
    }

    public static final void onChanged$1(AObjectS187S0100000_52 aObjectS187S0100000_52, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            InterfaceC2381841I5r value = ((C2381761I5j) aObjectS187S0100000_52.l0).a.el1().getValue();
            if (value != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("--------- playerClient playPrepared, ");
                sb.append(bool);
                value.LJIILLIIL("AudioManager", StringBuilderCache.release(sb));
            }
        }
    }

    public static final void onChanged$16(AObjectS187S0100000_52 aObjectS187S0100000_52, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            QLifecycleFragmentPresenter qLifecycleFragmentPresenter = (QLifecycleFragmentPresenter) aObjectS187S0100000_52.l0;
            qLifecycleFragmentPresenter.b = true;
            if (!qLifecycleFragmentPresenter.hasBind()) {
                Handler handler = (Handler) ((QLifecycleFragmentPresenter) aObjectS187S0100000_52.l0).a.getValue();
                final QLifecycleFragmentPresenter qLifecycleFragmentPresenter2 = (QLifecycleFragmentPresenter) aObjectS187S0100000_52.l0;
                handler.post(new Runnable() { // from class: X.1I57
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        qLifecycleFragmentPresenter2.LLJJL();
                    }
                });
                return;
            }
            ((QLifecycleFragmentPresenter) aObjectS187S0100000_52.l0).LLJJL();
        }
    }

    public static final void onChanged$17(AObjectS187S0100000_52 aObjectS187S0100000_52, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            QLifecycleFragmentPresenter qLifecycleFragmentPresenter = (QLifecycleFragmentPresenter) aObjectS187S0100000_52.l0;
            qLifecycleFragmentPresenter.b = false;
            QmiHandler.removeCallbacksAndMessages2((Handler) qLifecycleFragmentPresenter.a.getValue(), null);
            ((QLifecycleFragmentPresenter) aObjectS187S0100000_52.l0).LLJL();
        }
    }

    public static final void onChanged$18(AObjectS187S0100000_52 aObjectS187S0100000_52, Object obj) throws JSONException {
        InterfaceC2378211HwW interfaceC2378211HwW = ((C2378191HwU) aObjectS187S0100000_52.l0).e;
        if (interfaceC2378211HwW != null) {
            C2381611I4u c2381611I4u = ((C1I54) interfaceC2378211HwW).LIZ;
            C2381651I4y c2381651I4y = c2381611I4u.q;
            if (c2381651I4y != null) {
                c2381611I4u.a.LLJILLL(c2381611I4u.LIZIZ(c2381651I4y), ILiveEffectComposerManager.EffectInstanceType.DEFAULT, "StickerMessageManager_sendEffectMsg");
            }
            C2381651I4y c2381651I4y2 = c2381611I4u.r;
            if (c2381651I4y2 != null) {
                c2381611I4u.a.LLJILLL(c2381611I4u.LIZIZ(c2381651I4y2), ILiveEffectComposerManager.EffectInstanceType.DEFAULT, "StickerMessageManager_sendEffectMsg");
            }
        }
    }

    public static final void onChanged$3(AObjectS187S0100000_52 aObjectS187S0100000_52, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            InterfaceC2381841I5r value = ((C2381761I5j) aObjectS187S0100000_52.l0).a.el1().getValue();
            if (value != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("--------- playerClient _released, ");
                sb.append(bool);
                value.LJIILLIIL("AudioManager", StringBuilderCache.release(sb));
            }
        }
    }

    public static final void onChanged$4(AObjectS187S0100000_52 aObjectS187S0100000_52, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            InterfaceC2381841I5r value = ((C2381761I5j) aObjectS187S0100000_52.l0).a.el1().getValue();
            if (value != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("--------- playerClient _reset, ");
                sb.append(bool);
                value.LJIILLIIL("AudioManager", StringBuilderCache.release(sb));
            }
        }
    }

    public static final void onChanged$5(AObjectS187S0100000_52 aObjectS187S0100000_52, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            InterfaceC2381841I5r value = ((C2381761I5j) aObjectS187S0100000_52.l0).a.el1().getValue();
            if (value != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("--------- playerClient startPullStream, ");
                sb.append(bool);
                value.LJIILLIIL("AudioManager", StringBuilderCache.release(sb));
            }
        }
    }

    public static final void onChanged$6(AObjectS187S0100000_52 aObjectS187S0100000_52, Object obj) {
        C2381761I5j c2381761I5j;
        ILivePlayerClient iLivePlayerClient;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            InterfaceC2381841I5r value = ((C2381761I5j) aObjectS187S0100000_52.l0).a.el1().getValue();
            if (value != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("--------- playerClient _stopped, ");
                sb.append(bool);
                value.LJIILLIIL("AudioManager", StringBuilderCache.release(sb));
            }
            if (bool.booleanValue() && (iLivePlayerClient = (c2381761I5j = (C2381761I5j) aObjectS187S0100000_52.l0).l) != null) {
                c2381761I5j.LJII(iLivePlayerClient);
            }
        }
    }

    public static final void onChanged$7(AObjectS187S0100000_52 aObjectS187S0100000_52, Object obj) {
        Object data;
        int i;
        DragContainer dragContainer;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            data = kVData.getData();
        } else {
            data = null;
        }
        if (data instanceof C06EP) {
            C06EP c06ep = (C06EP) data;
            if (Intrinsics.areEqual(c06ep.LIZ, Boolean.TRUE) && (i = c06ep.LIZIZ) > C0Q3R.LIZLLL && (dragContainer = ((AnnouncementHighlightAudienceWidget) aObjectS187S0100000_52.l0).g) != null) {
                LayoutParamExtensionsKt.LJIILJJIL(i, dragContainer);
            }
        }
    }

    public static final void onChanged$8(AObjectS187S0100000_52 aObjectS187S0100000_52, Object obj) {
        Object data;
        int i;
        DragContainer dragContainer;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            data = kVData.getData();
        } else {
            data = null;
        }
        if (data instanceof C06EP) {
            C06EP c06ep = (C06EP) data;
            if (Intrinsics.areEqual(c06ep.LIZ, Boolean.TRUE) && (i = c06ep.LIZIZ) > C0Q3R.LIZLLL && (dragContainer = ((AnnouncementHighlightAudienceWidgetOpt) aObjectS187S0100000_52.l0).g) != null) {
                LayoutParamExtensionsKt.LJIILJJIL(i, dragContainer);
            }
        }
    }

    public static final void onChanged$11(AObjectS187S0100000_52 aObjectS187S0100000_52, Object obj) {
        C1671020tTd c1671020tTd = (C1671020tTd) obj;
        if (c1671020tTd.LIZIZ && ((AbsSkylightComponent) aObjectS187S0100000_52.l0).isShowing()) {
            ((FamiliarCompSkylight) ((AbsSkylightComponent) aObjectS187S0100000_52.l0)).hide("antiAddiction");
        }
        if (((AbsSkylightComponent) aObjectS187S0100000_52.l0).q != c1671020tTd.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("antiAddiction change to ");
            sb.append(c1671020tTd.LIZIZ);
            ALog.d("AbsSkylightComponent", StringBuilderCache.release(sb));
        }
        ((AbsSkylightComponent) aObjectS187S0100000_52.l0).q = c1671020tTd.LIZIZ;
    }

    public static final void onChanged$12(AObjectS187S0100000_52 aObjectS187S0100000_52, Object obj) {
        C21337418Vl c21337418Vl = (C21337418Vl) obj;
        if (c21337418Vl.LIZ && ((AbsSkylightComponent) aObjectS187S0100000_52.l0).isShowing()) {
            ((FamiliarCompSkylight) ((AbsSkylightComponent) aObjectS187S0100000_52.l0)).hide("topViewSplash");
        }
        if (((AbsSkylightComponent) aObjectS187S0100000_52.l0).r != c21337418Vl.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("topViewSplash change to ");
            sb.append(c21337418Vl.LIZ);
            ALog.d("AbsSkylightComponent", StringBuilderCache.release(sb));
        }
        ((AbsSkylightComponent) aObjectS187S0100000_52.l0).r = c21337418Vl.LIZ;
    }

    public static final void onChanged$13(AObjectS187S0100000_52 aObjectS187S0100000_52, Object obj) {
        C21337318Vk c21337318Vk = (C21337318Vk) obj;
        if (c21337318Vk.LIZ && ((AbsSkylightComponent) aObjectS187S0100000_52.l0).isShowing()) {
            ((FamiliarCompSkylight) ((AbsSkylightComponent) aObjectS187S0100000_52.l0)).hide("normalSplash");
        }
        if (((AbsSkylightComponent) aObjectS187S0100000_52.l0).s != c21337318Vk.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("normalSplash change to ");
            sb.append(c21337318Vk.LIZ);
            ALog.d("AbsSkylightComponent", StringBuilderCache.release(sb));
        }
        ((AbsSkylightComponent) aObjectS187S0100000_52.l0).s = c21337318Vk.LIZ;
    }

    public static final void onChanged$2(AObjectS187S0100000_52 aObjectS187S0100000_52, Object obj) {
        C2381761I5j c2381761I5j;
        ILivePlayerClient iLivePlayerClient;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            bool.booleanValue();
            InterfaceC2381841I5r value = ((C2381761I5j) aObjectS187S0100000_52.l0).a.el1().getValue();
            if (value != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("--------- playerClient _playing, ");
                sb.append(bool);
                value.LJIILLIIL("AudioManager", StringBuilderCache.release(sb));
            }
            if (bool.booleanValue()) {
                if (((Boolean) C0Q6Y.LJIIJ.getValue(null, C0Q6Y.LIZ[9])).booleanValue()) {
                    if (((C2381761I5j) aObjectS187S0100000_52.l0).c.LJIILJJIL().getValue() != null && (!r0.isEmpty()) && (iLivePlayerClient = (c2381761I5j = (C2381761I5j) aObjectS187S0100000_52.l0).l) != null) {
                        c2381761I5j.LIZ(iLivePlayerClient);
                        return;
                    }
                    return;
                }
                C2381761I5j c2381761I5j2 = (C2381761I5j) aObjectS187S0100000_52.l0;
                ILivePlayerClient iLivePlayerClient2 = c2381761I5j2.l;
                if (iLivePlayerClient2 == null) {
                    return;
                }
                c2381761I5j2.LIZ(iLivePlayerClient2);
            }
        }
    }

    public static final void onChanged$9(AObjectS187S0100000_52 aObjectS187S0100000_52, Object obj) {
        DiamondUserPortraitViewModel diamondUserPortraitViewModel;
        C1IJW c1ijwAl1;
        long j;
        C1001030c30 c1001030c30 = (C1001030c30) obj;
        if (c1001030c30.LIZIZ()) {
            DiamondUserPortraitViewModel diamondUserPortraitViewModel2 = ((NearbyDiamondComponent) aObjectS187S0100000_52.l0).l;
            if (diamondUserPortraitViewModel2 != null) {
                if (diamondUserPortraitViewModel2.b <= 0) {
                    diamondUserPortraitViewModel2.b = System.currentTimeMillis();
                }
                diamondUserPortraitViewModel2.c = true;
                diamondUserPortraitViewModel2.l = null;
                return;
            }
            return;
        }
        if (c1001030c30.LIZ != 3 || (diamondUserPortraitViewModel = ((NearbyDiamondComponent) aObjectS187S0100000_52.l0).l) == null) {
            return;
        }
        if (diamondUserPortraitViewModel.b > 0 && (c1ijwAl1 = diamondUserPortraitViewModel.al1()) != null) {
            C1IJW c1ijwAl12 = diamondUserPortraitViewModel.al1();
            if (c1ijwAl12 != null) {
                j = c1ijwAl12.LIZ;
            } else {
                j = 0;
            }
            c1ijwAl1.LIZ = j + (System.currentTimeMillis() - diamondUserPortraitViewModel.b);
        }
        diamondUserPortraitViewModel.b = 0L;
        diamondUserPortraitViewModel.c = false;
        diamondUserPortraitViewModel.l = null;
    }
}
