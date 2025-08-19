package X;

import O.O;
import Y.AObjectS183S0100000_48;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.basic.alog.PandaProfileAlogUtils;
import com.ss.android.ugc.aweme.profile.panda.basic.alog.data.TriggerType;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DcR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2263841DcR extends C10TV implements InterfaceC2263961Dcd, C0LQF {
    public final String d = "PandaProfileAlog";
    public final HashMap<TriggerType, AbstractC2263891DcW<?>> e = new HashMap<>();
    public User f;

    @Override // X.C10TV
    public final void LJJIIZI() {
        this.f = null;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return null;
    }

    @Override // X.InterfaceC565670M0k
    public final void eC() {
    }

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.d;
    }

    @Override // X.InterfaceC2263961Dcd
    public final String LJ() {
        Lazy lazy = PandaProfileAlogUtils.LIZ;
        String strLIZ = PandaProfileAlogUtils.LIZ(this.f, "toUser");
        String strLIZ2 = PandaProfileAlogUtils.LIZ(AccountProxyService.userService().getCurUser(), "curUser");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append(',');
        sb.append(strLIZ2);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC2263961Dcd
    public final String LJIIL() {
        String str;
        Lazy lazy = PandaProfileAlogUtils.LIZ;
        C602402Gl c602402Gl = new C602402Gl();
        NetworkStateManager networkStateManager = NetworkStateManager.getInstance();
        if (networkStateManager.LIZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c602402Gl.LIZIZ("available", str);
        c602402Gl.LIZIZ("type", networkStateManager.getNetworkType().toString());
        return c602402Gl.LIZ("network");
    }

    @Override // X.InterfaceC2263961Dcd
    public final String LJIILL() {
        String str = LJJIL().LJIIJJI;
        String str2 = LJJIL().LJIIJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSelf=[");
        sb.append(LJJJLIIL());
        sb.append("],isInMainTab=[");
        sb.append(LJJJLL());
        sb.append("],isMainActivity=[");
        sb.append(LJJIJIIJI() instanceof IMainActivity);
        sb.append("],previousPage=[");
        sb.append(str);
        sb.append("],enterMethod=[");
        sb.append(str2);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.f = user;
        oi0(new C547110LRa(TriggerType.LOAD_USER, "load_full_user"));
    }

    @Override // X.C10TV
    public final void LJJLI(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.f = user;
        oi0(new C547110LRa(TriggerType.LOAD_USER, "load_simple_user"));
    }

    public final void LJJLJ(AbstractC2263891DcW<?> abstractC2263891DcW) {
        try {
            this.e.put(abstractC2263891DcW.LIZIZ(), abstractC2263891DcW);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.bas1.PandaProfileAlog", "reg", "java/lang/Exception", ProfileManager.VERSION);
            new StringBuilder();
            EnsureManager.ensureNotReachHere(e, O.C(this.d, "_register"));
        }
    }

    @Override // X.C0LQF
    public final void oi0(C547110LRa trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        try {
            AbstractC2263891DcW<?> abstractC2263891DcW = this.e.get(trigger.LIZ);
            if (abstractC2263891DcW != null) {
                abstractC2263891DcW.LIZLLL(trigger.LIZIZ);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.bas1.PandaProfileAlog", "tri", "java/lang/Exception", ProfileManager.VERSION);
            new StringBuilder();
            EnsureManager.ensureNotReachHere(e, O.C(this.d, "_trigger"));
        }
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C10TV.LJJIIJ(this, C0LQF.class, this);
        LJJLJ(new AbstractC2263891DcW<PandaEventViewModel.PageVisibleChangedEvent>(this) { // from class: X.1DcX
            @Override // X.AbstractC2263891DcW
            public final Class<PandaEventViewModel.PageVisibleChangedEvent> LIZ() {
                return PandaEventViewModel.PageVisibleChangedEvent.class;
            }

            @Override // X.AbstractC2263891DcW
            public final TriggerType LIZIZ() {
                return TriggerType.SHOW_OR_HIDE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "proxy");
            }

            @Override // X.AbstractC2263891DcW
            public final void LIZJ(PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent) {
                if (pageVisibleChangedEvent != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(pageVisibleChangedEvent);
                    sb.append(',');
                    sb.append(this.LIZ.LJIIL());
                    sb.append(',');
                    sb.append(this.LIZ.LJ());
                    sb.append(',');
                    sb.append(this.LIZ.LJIILL());
                    String strRelease = StringBuilderCache.release(sb);
                    Lazy lazy = PandaProfileAlogUtils.LIZ;
                    PandaProfileAlogUtils.LIZIZ(TriggerType.SHOW_OR_HIDE, strRelease);
                }
            }
        });
        LJJLJ(new AbstractC2263891DcW<String>(this) { // from class: X.1Dcb
            @Override // X.AbstractC2263891DcW
            public final Class<String> LIZ() {
                return String.class;
            }

            @Override // X.AbstractC2263891DcW
            public final TriggerType LIZIZ() {
                return TriggerType.LOAD_USER;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "proxy");
            }

            @Override // X.AbstractC2263891DcW
            public final void LIZJ(String str) {
                String str2 = str;
                if (str2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str2);
                    sb.append(',');
                    sb.append(this.LIZ.LJ());
                    String strRelease = StringBuilderCache.release(sb);
                    Lazy lazy = PandaProfileAlogUtils.LIZ;
                    PandaProfileAlogUtils.LIZIZ(TriggerType.LOAD_USER, strRelease);
                }
            }
        });
        LJJLJ(new AbstractC2263891DcW<C10RZ>(this) { // from class: X.1DcY
            @Override // X.AbstractC2263891DcW
            public final Class<C10RZ> LIZ() {
                return C10RZ.class;
            }

            @Override // X.AbstractC2263891DcW
            public final TriggerType LIZIZ() {
                return TriggerType.TAB_CHANGED;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "proxy");
            }

            @Override // X.AbstractC2263891DcW
            public final void LIZJ(C10RZ c10rz) {
                C10RZ c10rz2 = c10rz;
                if (c10rz2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fromPos=[");
                    sb.append(c10rz2.LIZ);
                    sb.append("],toPos=[");
                    sb.append(c10rz2.LIZIZ);
                    sb.append("],lastTab=[");
                    sb.append(c10rz2.LIZJ);
                    sb.append("],curTab=[");
                    sb.append(c10rz2.LIZLLL);
                    sb.append(']');
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(',');
                    sb2.append(this.LIZ.LJIIL());
                    sb2.append(',');
                    sb2.append(this.LIZ.LJ());
                    sb2.append('}');
                    String strRelease2 = StringBuilderCache.release(sb2);
                    Lazy lazy = PandaProfileAlogUtils.LIZ;
                    PandaProfileAlogUtils.LIZIZ(TriggerType.TAB_CHANGED, strRelease2);
                }
            }
        });
        LJJLJ(new AbstractC2263891DcW<C2263951Dcc>(this) { // from class: X.1DcV
            @Override // X.AbstractC2263891DcW
            public final Class<C2263951Dcc> LIZ() {
                return C2263951Dcc.class;
            }

            @Override // X.AbstractC2263891DcW
            public final TriggerType LIZIZ() {
                return TriggerType.POST_REQUEST;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "proxy");
            }

            @Override // X.AbstractC2263891DcW
            public final void LIZJ(C2263951Dcc c2263951Dcc) {
                C2263951Dcc c2263951Dcc2 = c2263951Dcc;
                if (c2263951Dcc2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("reqUid=[");
                    sb.append(C2262561DaN.LIZ(c2263951Dcc2.LIZ));
                    sb.append("],reqSecUid=[");
                    sb.append(c2263951Dcc2.LIZIZ);
                    sb.append("],queryType=[");
                    sb.append(c2263951Dcc2.LIZJ);
                    sb.append("],filterType=[");
                    sb.append(c2263951Dcc2.LIZLLL);
                    sb.append("],isPreload=[");
                    sb.append(c2263951Dcc2.LJ);
                    sb.append(']');
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(',');
                    sb2.append(this.LIZ.LJIIL());
                    sb2.append(',');
                    sb2.append(this.LIZ.LJ());
                    sb2.append('}');
                    String strRelease2 = StringBuilderCache.release(sb2);
                    Lazy lazy = PandaProfileAlogUtils.LIZ;
                    PandaProfileAlogUtils.LIZIZ(TriggerType.POST_REQUEST, strRelease2);
                }
            }
        });
        LJJLJ(new AbstractC2263891DcW<C2263931Dca>(this) { // from class: X.1DcU
            @Override // X.AbstractC2263891DcW
            public final Class<C2263931Dca> LIZ() {
                return C2263931Dca.class;
            }

            @Override // X.AbstractC2263891DcW
            public final TriggerType LIZIZ() {
                return TriggerType.POST_RESPONSE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "proxy");
            }

            @Override // X.AbstractC2263891DcW
            public final void LIZJ(C2263931Dca c2263931Dca) {
                C2263931Dca c2263931Dca2 = c2263931Dca;
                if (c2263931Dca2 != null) {
                    TriggerType type = TriggerType.POST_RESPONSE;
                    if (!c2263931Dca2.LIZIZ) {
                        Lazy lazy = PandaProfileAlogUtils.LIZ;
                        PandaProfileAlogUtils.LIZIZ(type, this.LIZ.LJIIL());
                    }
                    Throwable th = c2263931Dca2.LJI;
                    if (th != null) {
                        Lazy lazy2 = PandaProfileAlogUtils.LIZ;
                        Intrinsics.checkNotNull(th);
                        Intrinsics.checkNotNullParameter(type, "type");
                        ((InterfaceC1240890iHs) PandaProfileAlogUtils.LIZ.getValue()).e("PANDA_Alog", type.toString(), th);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("result=[");
                    sb.append(c2263931Dca2.LIZIZ);
                    sb.append("],itemCount=[");
                    sb.append(c2263931Dca2.LIZLLL);
                    sb.append("],hasMore=[");
                    sb.append(c2263931Dca2.LIZJ);
                    sb.append("],queryType=[");
                    sb.append(c2263931Dca2.LIZ);
                    sb.append("],filterType=[");
                    sb.append(c2263931Dca2.LJ);
                    sb.append("],serverUid=[");
                    sb.append(C2262561DaN.LIZ(c2263931Dca2.LJFF));
                    sb.append(']');
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(',');
                    sb2.append(this.LIZ.LJ());
                    sb2.append('}');
                    PandaProfileAlogUtils.LIZIZ(type, StringBuilderCache.release(sb2));
                }
            }
        });
        LJJLJ(new AbstractC2263891DcW<C547370LSa>(this) { // from class: X.1DcS
            @Override // X.AbstractC2263891DcW
            public final Class<C547370LSa> LIZ() {
                return C547370LSa.class;
            }

            @Override // X.AbstractC2263891DcW
            public final TriggerType LIZIZ() {
                return TriggerType.FAV_REQUEST;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "proxy");
            }

            @Override // X.AbstractC2263891DcW
            public final void LIZJ(C547370LSa c547370LSa) {
                C547370LSa c547370LSa2 = c547370LSa;
                if (c547370LSa2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("uid=[");
                    sb.append(C2262561DaN.LIZ(c547370LSa2.LIZ));
                    sb.append("],maxCursor=[");
                    sb.append(c547370LSa2.LIZIZ);
                    sb.append("],reqCount=[");
                    sb.append(c547370LSa2.LIZJ);
                    sb.append(']');
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(',');
                    sb2.append(this.LIZ.LJIIL());
                    sb2.append(',');
                    sb2.append(this.LIZ.LJ());
                    sb2.append('}');
                    String strRelease2 = StringBuilderCache.release(sb2);
                    Lazy lazy = PandaProfileAlogUtils.LIZ;
                    PandaProfileAlogUtils.LIZIZ(TriggerType.FAV_REQUEST, strRelease2);
                }
            }
        });
        LJJLJ(new AbstractC2263891DcW<C2263921DcZ>(this) { // from class: X.1DcT
            @Override // X.AbstractC2263891DcW
            public final Class<C2263921DcZ> LIZ() {
                return C2263921DcZ.class;
            }

            @Override // X.AbstractC2263891DcW
            public final TriggerType LIZIZ() {
                return TriggerType.FAV_RESPONSE;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "proxy");
            }

            @Override // X.AbstractC2263891DcW
            public final void LIZJ(C2263921DcZ c2263921DcZ) {
                C2263921DcZ c2263921DcZ2 = c2263921DcZ;
                if (c2263921DcZ2 != null) {
                    TriggerType type = TriggerType.FAV_RESPONSE;
                    if (!c2263921DcZ2.LIZ) {
                        Lazy lazy = PandaProfileAlogUtils.LIZ;
                        PandaProfileAlogUtils.LIZIZ(type, this.LIZ.LJIIL());
                    }
                    Throwable th = c2263921DcZ2.LJFF;
                    if (th != null) {
                        Lazy lazy2 = PandaProfileAlogUtils.LIZ;
                        Intrinsics.checkNotNull(th);
                        Intrinsics.checkNotNullParameter(type, "type");
                        ((InterfaceC1240890iHs) PandaProfileAlogUtils.LIZ.getValue()).e("PANDA_Alog", type.toString(), th);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("result=[");
                    sb.append(c2263921DcZ2.LIZ);
                    sb.append("],maxCursor=[");
                    sb.append(c2263921DcZ2.LIZIZ);
                    sb.append("],hasMore=[");
                    sb.append(c2263921DcZ2.LIZJ);
                    sb.append("],itemCount=[");
                    sb.append(c2263921DcZ2.LIZLLL);
                    sb.append("],serverUid=[");
                    sb.append(C2262561DaN.LIZ(c2263921DcZ2.LJ));
                    sb.append(']');
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(',');
                    sb2.append(this.LIZ.LJ());
                    sb2.append('}');
                    PandaProfileAlogUtils.LIZIZ(type, StringBuilderCache.release(sb2));
                }
            }
        });
        LJJLIIJ(new AObjectS183S0100000_48(this, 103));
        return null;
    }
}
