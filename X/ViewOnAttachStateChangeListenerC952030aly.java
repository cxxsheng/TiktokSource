package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aly, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class ViewOnAttachStateChangeListenerC952030aly extends Fragment implements View.OnAttachStateChangeListener, InterfaceC952060am1, SceneInterface {
    public boolean c;
    public boolean d;
    public ViewOnAttachStateChangeListenerC952030aly e;
    public final ArrayList<InterfaceC952060am1> f = new ArrayList<>();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/livecommerce/iron/ui/BaseVisibilityFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseVisibilityFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        this.c = false;
        uV(false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.c = true;
        uV(true);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        ViewOnAttachStateChangeListenerC952030aly viewOnAttachStateChangeListenerC952030aly = this.e;
        if (viewOnAttachStateChangeListenerC952030aly != null) {
            viewOnAttachStateChangeListenerC952030aly.f.remove(this);
        }
        super.onDetach();
        uV(false);
        this.e = null;
    }

    @Override // X.InterfaceC952060am1
    public void S2(boolean z) {
        uV(z);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        uV(z);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        uV(true);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        v.removeOnAttachStateChangeListener(this);
        uV(false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null && (parentFragment instanceof ViewOnAttachStateChangeListenerC952030aly)) {
            ViewOnAttachStateChangeListenerC952030aly viewOnAttachStateChangeListenerC952030aly = (ViewOnAttachStateChangeListenerC952030aly) parentFragment;
            this.e = viewOnAttachStateChangeListenerC952030aly;
            viewOnAttachStateChangeListenerC952030aly.f.add(this);
        }
        uV(true);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setUserVisibleHint = ");
        sb.append(z);
        StringBuilderCache.release(sb);
        super.setUserVisibleHint(z);
        uV(z);
    }

    public final void uV(boolean z) {
        boolean z2;
        boolean z3;
        if (z == this.d) {
            return;
        }
        ViewOnAttachStateChangeListenerC952030aly viewOnAttachStateChangeListenerC952030aly = this.e;
        if (viewOnAttachStateChangeListenerC952030aly == null) {
            z2 = this.c;
        } else {
            z2 = viewOnAttachStateChangeListenerC952030aly.d;
        }
        boolean zIsVisible = isVisible();
        boolean userVisibleHint = getUserVisibleHint();
        if (z2 && zIsVisible && userVisibleHint) {
            z3 = true;
        } else {
            z3 = false;
        }
        Intrinsics.checkNotNullExpressionValue(String.format("==> checkVisibility = %s  ( parent = %s, super = %s, hint = %s )", Arrays.copyOf(new Object[]{Boolean.valueOf(z3), Boolean.valueOf(z2), Boolean.valueOf(zIsVisible), Boolean.valueOf(userVisibleHint)}, 4)), "format(...)");
        if (z3 != this.d) {
            this.d = z3;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("==> onVisibilityChanged = ");
            sb.append(z3);
            StringBuilderCache.release(sb);
            Iterator<InterfaceC952060am1> it = this.f.iterator();
            while (it.hasNext()) {
                it.next().S2(z3);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        view.addOnAttachStateChangeListener(this);
    }
}
