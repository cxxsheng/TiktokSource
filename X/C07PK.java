package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdkapi.depend.model.live.IQuality;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07PK, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07PK implements InterfaceC1912107Ue, C07VH {
    public final IPaidScope a;
    public final String b;
    public final LinkedHashMap<PaidSceneEnum, C07PL> c;
    public C07PL d;
    public PaidSceneEnum e;
    public ViewGroup f;

    @Override // X.InterfaceC1912107Ue
    public final String Q4(String targetResolutionName, boolean z) {
        Intrinsics.checkNotNullParameter(targetResolutionName, "targetResolutionName");
        return "";
    }

    @Override // X.InterfaceC1912107Ue
    public final IQuality h1(String sdkKey) {
        Intrinsics.checkNotNullParameter(sdkKey, "sdkKey");
        return null;
    }

    @Override // X.InterfaceC1912107Ue
    public final void n4() {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.d = null;
        this.e = null;
    }

    public final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append("}(");
        sb.append(hashCode());
        sb.append(')');
        ALogger.i(StringBuilderCache.release(sb), msg);
    }

    @Override // X.InterfaceC1912107Ue
    public final boolean La(PaidSceneEnum paidScene) {
        C07PL c07pl;
        ViewParent parent;
        C07PL c07pl2;
        View view;
        Intrinsics.checkNotNullParameter(paidScene, "paidScene");
        if ((paidScene != PaidSceneEnum.ALL && this.e != paidScene) || (c07pl = this.d) == null) {
            return false;
        }
        View view2 = c07pl.getView();
        if (view2 != null) {
            parent = view2.getParent();
        } else {
            parent = null;
        }
        if (!Intrinsics.areEqual(parent, this.f) || (c07pl2 = this.d) == null || (view = c07pl2.getView()) == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public C07PK(IPaidScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidLivePresenterMaskViewContainer[");
        sb.append(hashCode());
        sb.append(']');
        this.b = StringBuilderCache.release(sb);
        this.c = new LinkedHashMap<>();
        if (scope.getPaidSceneViewEntry().isPreview()) {
            C07NN.LIZIZ(scope).Lg(InterfaceC1912107Ue.class, this);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("register to scope:");
            sb2.append(scope);
            sb2.append('[');
            sb2.append(scope.getPaidSceneViewEntry());
            sb2.append(']');
            LIZ(StringBuilderCache.release(sb2));
        }
    }

    @Override // X.InterfaceC1912107Ue
    public final void c3(PaidSceneEnum paidScene) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(paidScene, "paidScene");
        C07PL c07pl = this.c.get(paidScene);
        if (c07pl != null) {
            ViewParent parent = c07pl.getView().getParent();
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, c07pl.getView());
                c07pl.uM();
                ALogger.d(this.b, "remove paid floating layer");
            }
            if (Intrinsics.areEqual(this.d, c07pl)) {
                this.d = null;
                if (this.e == paidScene) {
                    this.e = null;
                }
                LIZ("set currentLayerEndView null");
            }
            this.c.remove(paidScene);
        }
    }

    @Override // X.InterfaceC1912107Ue
    public final void R9(PaidSceneEnum paidScene, C07PL c07pl, boolean z) {
        View view;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(paidScene, "paidScene");
        ViewGroup viewGroup2 = this.f;
        if (viewGroup2 == null) {
            LIZ("addPaidFloatingLayer failed! playerContainer is null!");
            return;
        }
        if (viewGroup2.getVisibility() != 0) {
            ViewGroup viewGroup3 = this.f;
            if (viewGroup3 != null) {
                UtilityKotlinExtentionsKt.LJIL(viewGroup3);
            }
            LIZ("addPaidFloatingLayer set container visible");
        }
        if (c07pl != null && (view = c07pl.getView()) != null) {
            if (view.getParent() == null || !Intrinsics.areEqual(view.getParent(), this.f)) {
                try {
                    ViewParent parent = view.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.pai.pai15", "apai1flolay1", "java/lang/Exception", ProfileManager.VERSION);
                    LIZ("addPaidFloatingLayer: remove view error");
                }
                LIZ("start paid floating layer");
                ViewGroup viewGroup4 = this.f;
                if (viewGroup4 != null) {
                    viewGroup4.addView(view);
                }
                this.c.put(paidScene, c07pl);
            }
            c07pl.aL0(null, z);
            this.d = c07pl;
            this.e = paidScene;
            return;
        }
        ALogger.d(this.b, "addPaidFloatingLayer failed! androidView is null!");
    }
}
