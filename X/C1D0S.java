package X;

import Y.AObjectS183S0100000_48;
import Y.AObjectS335S0100000_48;
import Y.AObserverS274S0100000_48;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.storytab.listdata.StoryTabSocialTabRepo;
import com.ss.android.ugc.aweme.storytab.logic.SocialStoryTabComponent;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1D0S, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D0S extends SocialStoryTabComponent {
    public final C2253121D0p d;
    public final C19382610lZ e;
    public C1D0W f;

    @Override // X.InterfaceC2253001D0d
    public final InterfaceC2253101D0n LJLLJ() {
        return this.e;
    }

    public final void LLFZ() {
        StoryTabSocialTabRepo storyTabSocialTabRepo;
        Object objInvoke = this.d.LJI.invoke(C1D0T.class);
        InterfaceC2252991D0c interfaceC2252991D0cLLJI = null;
        if (!(objInvoke instanceof C1D0T)) {
            objInvoke = null;
        }
        C1D0T c1d0t = (C1D0T) objInvoke;
        if (c1d0t != null) {
            interfaceC2252991D0cLLJI = c1d0t.LLJI();
        }
        if ((interfaceC2252991D0cLLJI instanceof StoryTabSocialTabRepo) && (storyTabSocialTabRepo = (StoryTabSocialTabRepo) interfaceC2252991D0cLLJI) != null) {
            storyTabSocialTabRepo.LIZ.LJ.LJFF = Boolean.TRUE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.10lZ] */
    public C1D0S(C2253121D0p socialTabContext) {
        super(socialTabContext);
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        this.d = socialTabContext;
        this.e = new InterfaceC2253101D0n() { // from class: X.10lZ
            @Override // X.InterfaceC2253101D0n
            public final int LJIIL() {
                return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - C2253271D1e.LIZ();
            }

            @Override // X.InterfaceC2253101D0n
            public final int LJJZ() {
                return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 88, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }

            @Override // X.InterfaceC2253101D0n
            public final View LJJZZIII(Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new View(context);
            }

            @Override // X.InterfaceC2253101D0n
            public final String LJJZZI(boolean z, boolean z2, boolean z3) {
                if (z) {
                    if (z2) {
                        String stringValue = SettingsManager.getInstance().getStringValue("storyV2_tab_not_mate_can_see_footer_hint", "未成为朋友时，最多可以查看 3 条{social_brand}");
                        Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                        return BrandService.INSTANCE.getString(stringValue);
                    }
                    return C1385350m2s.LIZ();
                }
                String strLJ = C2253271D1e.LIZIZ().LJ();
                if (strLJ != null) {
                    return strLJ;
                }
                return "";
            }
        };
    }

    public final boolean LLI(String str, boolean z) {
        boolean z2;
        User userLIZIZ = this.d.LIZIZ();
        Object objInvoke = this.d.LJI.invoke(C1D0T.class);
        if (!(objInvoke instanceof C1D0T)) {
            objInvoke = null;
        }
        C1D0T c1d0t = (C1D0T) objInvoke;
        if (c1d0t == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshIfLockStateChange:");
            sb.append(str);
            sb.append(", skip because not init");
            C2253271D1e.LIZLLL(StringBuilderCache.release(sb));
            return false;
        }
        getClass();
        boolean zLIZLLL = C1D01.LIZLLL(userLIZIZ);
        SocialTabStatus socialTabStatusLJJJI = c1d0t.LJJJI();
        SocialTabStatus socialTabStatus = SocialTabStatus.CUSTOM_STATUS;
        if (socialTabStatusLJJJI == socialTabStatus) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && z2 == zLIZLLL) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("refreshIfLockStateChange:");
            sb2.append(str);
            sb2.append(" -> lock:");
            sb2.append(zLIZLLL);
            sb2.append(", skip because not change");
            C2253271D1e.LIZLLL(StringBuilderCache.release(sb2));
            return false;
        }
        if (z2) {
            if (zLIZLLL) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("refreshIfLockStateChange:");
                sb3.append(str);
                sb3.append(" -> lock:");
                sb3.append(zLIZLLL);
                sb3.append(", skip because not change");
                C2253271D1e.LIZLLL(StringBuilderCache.release(sb3));
                return false;
            }
        } else if (zLIZLLL) {
            c1d0t.LLJJ(socialTabStatus);
            return false;
        }
        c1d0t.LLJJ(SocialTabStatus.NORMAL);
        c1d0t.LLILZLL();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.1D0V] */
    @Override // com.ss.android.ugc.aweme.storytab.logic.SocialStoryTabComponent, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        C1D0W c1d0w;
        MutableLiveData<C21293318Em> mutableLiveData;
        super.onViewCreated(view, bundle);
        Object objInvoke = this.d.LJI.invoke(C1D0T.class);
        Object obj = null;
        if (!(objInvoke instanceof C1D0T)) {
            objInvoke = null;
        }
        C1D0T c1d0t = (C1D0T) objInvoke;
        if (c1d0t != 0) {
            c1d0t.LLJIJIL(new C1D13() { // from class: X.1D0V
                @Override // X.C1D13
                public final boolean d0() {
                    return e0();
                }

                @Override // X.C1D13
                public final boolean e0() {
                    C1D0S c1d0s = this.LIZ;
                    C19382610lZ c19382610lZ = c1d0s.e;
                    User userLIZIZ = c1d0s.d.LIZIZ();
                    c19382610lZ.getClass();
                    return !C1D01.LIZLLL(userLIZIZ);
                }
            });
        }
        Fragment fragment = this.d.LJ;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment.isAdded() && fragment.getActivity() != null) {
            c1d0w = (C1D0W) ViewModelProviders.of(fragment).get(C1D0W.class);
        } else {
            c1d0w = null;
        }
        this.f = c1d0w;
        if (c1d0w != null) {
            C2253121D0p c2253121D0p = this.d;
            LifecycleOwner lifecycleOwner = c2253121D0p.LIZLLL;
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            c1d0w.a = c2253121D0p;
            boolean z = false;
            if (C1D09.LIZIZ.LIZ().LJ(c2253121D0p.LIZIZ())) {
                C382720Esl c382720EslLIZ = C1DCZ.LIZIZ.LIZIZ().LIZ();
                C103Q c103q = new C103Q(lifecycleOwner, "OtherStoryTabViewModel");
                c103q.LIZJ = true;
                c103q.LIZLLL = false;
                c382720EslLIZ.LIZ(c103q, new AObjectS335S0100000_48(c1d0w, 19));
                z = true;
            }
            if (!C19362310iI.LIZIZ.LJIIIIZZ() || !z) {
                C08CQ c08cqLIZ = C08CP.LIZ(new ALambdaS897S0100000_13(lifecycleOwner, 647));
                IUserService iUserService = C556160Lkp.LIZ;
                iUserService.LJJJ(c08cqLIZ, new AObjectS183S0100000_48(c1d0w, 101));
                iUserService.LJIJI(c08cqLIZ, new AObjectS183S0100000_48(c1d0w, 102));
            }
        }
        C1D0W c1d0w2 = this.f;
        if (c1d0w2 != null && (mutableLiveData = c1d0w2.b) != null) {
            mutableLiveData.observe(this.d.LIZLLL, new C1177004cH(new ALambdaS932S0100000_48(this, 464)));
        }
        Object objInvoke2 = this.d.LJI.invoke(C1D0X.class);
        if (objInvoke2 instanceof C1D0X) {
            obj = objInvoke2;
        }
        C1D0X c1d0x = (C1D0X) obj;
        if (c1d0x != null) {
            c1d0x.LJJIJLIJ(this.d.LIZLLL, new AObserverS274S0100000_48(this, 33));
        }
    }
}
