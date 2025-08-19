package X;

import Y.AObjectS155S0100000_17;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T0o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744070T0o extends Fragment implements SceneInterface {
    public FrameLayout c;
    public C744000T0h d;
    public final C744050T0m e;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/gamora/editor/cover/title/EffectTextFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "EffectTextFragment";
    }

    public C744070T0o() {
        EffectTextMgr effectTextMgrLIZJ = C2268221DjV.LIZ().LJJJLIIL().LIZJ();
        if (effectTextMgrLIZJ instanceof C744050T0m) {
            this.e = (C744050T0m) effectTextMgrLIZJ;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        FrameLayout frameLayout = null;
        if (getContext() instanceof FragmentActivity) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            this.d = (C744000T0h) C0R63.LIZIZ(this, (FragmentActivity) context, null).get(C744000T0h.class);
        }
        C744050T0m c744050T0m = this.e;
        if (c744050T0m != null) {
            C744080T0p c744080T0p = c744050T0m.LJIJI;
            c744050T0m.LJFF(c744080T0p.LIZ, c744080T0p.LIZIZ, NetworkUtils.isWifi(getContext()));
            FrameLayout frameLayout2 = this.c;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                frameLayout = frameLayout2;
            }
            c744050T0m.LIZIZ(frameLayout, true);
        }
        C744000T0h c744000T0h = this.d;
        if (c744000T0h != null) {
            c744000T0h.a.observe(this, new AObjectS155S0100000_17(this, 106));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context != null) {
            FrameLayout frameLayout = new FrameLayout(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
            this.c = frameLayout;
            return frameLayout;
        }
        return null;
    }
}
