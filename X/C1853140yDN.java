package X;

import android.util.TypedValue;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingChangeReason;
import com.ss.android.ugc.aweme.closefriends.colorring.ColorRingScene;
import com.ss.android.ugc.aweme.closefriends.colorring.common.ImChatTitleColorRingStrategy;
import com.ss.android.ugc.aweme.closefriends.colorring.common.ImSearchColorRingStrategy;
import com.ss.android.ugc.aweme.closefriends.colorring.common.ImSessionColorRingStrategy;
import com.ss.android.ugc.aweme.closefriends.colorring.common.NotificationMomentColorRingStrategy;
import com.ss.android.ugc.aweme.closefriends.colorring.common.SkylightColorRingStrategy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.SocialLog;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0yDN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853140yDN implements InterfaceC1853100yDJ {
    public static final List<InterfaceC1789650wYy> LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC1789650wYy[]{SkylightColorRingStrategy.LIZ, NotificationMomentColorRingStrategy.LIZ, ImChatTitleColorRingStrategy.LIZ, ImSessionColorRingStrategy.LIZ, new InterfaceC1789650wYy() { // from class: X.0yDL
        @Override // X.InterfaceC1789650wYy
        public final List<ColorRingScene> LIZJ() {
            return CollectionsKt__CollectionsJVMKt.listOf(ColorRingScene.DEFAULT);
        }

        @Override // X.InterfaceC1789650wYy
        public final int LIZIZ(C1853130yDM c1853130yDM) {
            C1853500yDx c1853500yDx = C1853500yDx.LIZIZ;
            String str = c1853130yDM.LIZ;
            if (str == null) {
                str = "";
            }
            return c1853500yDx.LIZ(str);
        }

        @Override // X.InterfaceC1789650wYy
        public final C1877290yqK LIZ(C1853130yDM info) {
            float f;
            boolean z;
            int iRoundToInt;
            Intrinsics.checkNotNullParameter(info, "info");
            C1853500yDx c1853500yDx = C1853500yDx.LIZIZ;
            String str = info.LIZ;
            if (str == null) {
                str = "";
            }
            int iLIZ = c1853500yDx.LIZ(str);
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = 0;
            if (iLIZ != 0) {
                if (iLIZ != 1) {
                    if (iLIZ == 2) {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getMiscService().getNewMomentColorByUidWithScopeCheck(info.LIZ);
                        iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 2.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    }
                    f = 0.0f;
                    z = false;
                } else {
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ActivityStack.getValidTopActivity(), R.color.__res_0x7f0600f3);
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 1.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                f = iRoundToInt;
                z = true;
            } else {
                f = 0.0f;
                z = false;
            }
            return new C1877290yqK(z, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, f, 0.0f, 0.0f, null, null, 120);
        }
    }, ImSearchColorRingStrategy.LIZ});
    public final ColorRingScene LIZ;
    public InterfaceC1853210yDU LIZIZ;
    public C1853130yDM LIZJ;
    public InterfaceC1853200yDT LIZLLL;
    public final C1853160yDP LJ;

    @Override // X.InterfaceC1853100yDJ
    public final void detach() {
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC1853100yDJ
    public final void LIZ(InterfaceC1853200yDT callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZLLL = callback;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onCloseFriendsActionEvent(C1407020mbp event) {
        Intrinsics.checkNotNullParameter(event, "event");
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(" event action is ");
        sb.append(event.LIZ);
        sb.append(", event uid: ");
        sb.append(event.LIZIZ);
        socialLog.LIZLLL("ColorRingController", StringBuilderCache.release(sb));
        int i = event.LIZ;
        if (i == 1 || i == 0) {
            LIZLLL(ColorRingChangeReason.OBSERVABLE_CHANGE, null);
        }
    }

    @Override // X.InterfaceC1853100yDJ
    public final void LIZIZ(C1853130yDM info, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(info, "info");
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(" on bind call info = ");
        sb.append(info);
        socialLog.LIZLLL("ColorRingController", StringBuilderCache.release(sb));
        this.LIZJ = info;
        LIZLLL(ColorRingChangeReason.BIND, function0);
        if (!C1853050yDE.LIZ()) {
            EventBusWrapper.register(this);
        }
    }

    @Override // X.InterfaceC1853100yDJ
    public final void LIZJ(InterfaceC1853210yDU interfaceC1853210yDU, Boolean bool) {
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(" setColorRingView, needUpdate = ");
        sb.append(bool);
        socialLog.LIZLLL("ColorRingController", StringBuilderCache.release(sb));
        this.LIZIZ = interfaceC1853210yDU;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            LIZLLL(ColorRingChangeReason.DELAY_INIT, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0wXt, X.0yDP] */
    public C1853140yDN(final LifecycleOwner lifecycleOwner, ColorRingScene scene) {
        final Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        ?? r3 = new InterfaceC1788980wXt() { // from class: X.0yDP
            @Override // X.InterfaceC1788980wXt
            public final void onChanged() {
                SocialLog socialLog = SocialLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(hashCode());
                sb.append(" onChangeListener call");
                socialLog.LIZLLL("ColorRingController", StringBuilderCache.release(sb));
                this.LIZ.LIZLLL(ColorRingChangeReason.OBSERVABLE_CHANGE, null);
            }
        };
        this.LJ = r3;
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(" init lifeCycleOwner = ");
        sb.append(lifecycleOwner);
        socialLog.LIZLLL("ColorRingController", StringBuilderCache.release(sb));
        C1853500yDx.LIZIZ.LJIILJJIL(r3);
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0yDO
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    SocialLog socialLog2 = SocialLog.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(hashCode());
                    sb2.append(" lifecycle onDestroy lifeCycleOwner = ");
                    sb2.append(lifecycleOwner);
                    socialLog2.LIZLLL("ColorRingController", StringBuilderCache.release(sb2));
                    C1853500yDx.LIZIZ.LIZJ(this.LJ);
                    C1853140yDN c1853140yDN = this;
                    c1853140yDN.LIZIZ = null;
                    c1853140yDN.LIZJ = null;
                    lifecycle.removeObserver(this);
                    EventBusWrapper.unregister(this);
                }
            });
        }
        EventBusWrapper.register(this);
    }

    public final void LIZLLL(ColorRingChangeReason colorRingChangeReason, Function0<Unit> function0) {
        C1877290yqK uIState;
        C1877290yqK c1877290yqKLIZ;
        int iLIZIZ;
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(" update start, info = ");
        sb.append(this.LIZJ);
        socialLog.LIZLLL("ColorRingController", StringBuilderCache.release(sb));
        C1853130yDM c1853130yDM = this.LIZJ;
        if (c1853130yDM == null) {
            return;
        }
        InterfaceC1853210yDU interfaceC1853210yDU = this.LIZIZ;
        if (interfaceC1853210yDU != null) {
            uIState = interfaceC1853210yDU.getUIState();
        } else {
            uIState = null;
        }
        InterfaceC1789650wYy interfaceC1789650wYyLIZ = C1788990wXu.LIZ(this.LIZ);
        if (interfaceC1789650wYyLIZ != null && (c1877290yqKLIZ = interfaceC1789650wYyLIZ.LIZ(c1853130yDM)) != null) {
            InterfaceC1789650wYy interfaceC1789650wYyLIZ2 = C1788990wXu.LIZ(this.LIZ);
            if (interfaceC1789650wYyLIZ2 != null) {
                iLIZIZ = interfaceC1789650wYyLIZ2.LIZIZ(c1853130yDM);
            } else {
                iLIZIZ = 0;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(hashCode());
            sb2.append(" update call old = ");
            sb2.append(uIState);
            sb2.append(", new = ");
            sb2.append(c1877290yqKLIZ);
            sb2.append(", info = ");
            sb2.append(c1853130yDM);
            socialLog.LIZLLL("ColorRingController", StringBuilderCache.release(sb2));
            if (!Intrinsics.areEqual(uIState, c1877290yqKLIZ)) {
                InterfaceC1853210yDU interfaceC1853210yDU2 = this.LIZIZ;
                if (interfaceC1853210yDU2 != null) {
                    interfaceC1853210yDU2.LIZ(c1877290yqKLIZ, function0);
                }
                InterfaceC1853200yDT interfaceC1853200yDT = this.LIZLLL;
                if (interfaceC1853200yDT != null) {
                    if (uIState != null) {
                        uIState.LIZ();
                    }
                    interfaceC1853200yDT.LIZ(c1877290yqKLIZ.LIZ(), c1853130yDM, colorRingChangeReason);
                }
            }
            InterfaceC1853200yDT interfaceC1853200yDT2 = this.LIZLLL;
            if (interfaceC1853200yDT2 != null) {
                interfaceC1853200yDT2.LIZIZ(c1853130yDM, iLIZIZ);
            }
        }
    }
}
