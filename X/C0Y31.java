package X;

import android.app.Activity;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y31, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y31 implements ByteXGenericLifecycleObserver {
    public final SearchPlayer a;
    public Boolean b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        Boolean bool = this.b;
        if (bool != null) {
            this.a.mutePlayer(bool.booleanValue());
            this.b = null;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        this.b = Boolean.valueOf(this.a.isMutePlayer());
        this.a.mutePlayer(true);
    }

    public C0Y31(SearchPlayer searchPlayer) {
        Intrinsics.checkNotNullParameter(searchPlayer, "searchPlayer");
        this.a = searchPlayer;
    }

    public final void LIZ(boolean z) {
        View view;
        ComponentActivity componentActivity;
        Lifecycle lifecycle;
        View view2;
        ComponentActivity componentActivity2;
        Lifecycle lifecycle2;
        if (z) {
            Object obj = this.a;
            if (obj instanceof View) {
                view2 = (View) obj;
            } else {
                view2 = null;
            }
            Activity activity = ViewUtils.getActivity(view2);
            if ((activity instanceof FragmentActivity) && (componentActivity2 = (ComponentActivity) activity) != null && (lifecycle2 = componentActivity2.getLifecycle()) != null) {
                lifecycle2.addObserver(this);
                return;
            }
            return;
        }
        Object obj2 = this.a;
        if (obj2 instanceof View) {
            view = (View) obj2;
        } else {
            view = null;
        }
        Activity activity2 = ViewUtils.getActivity(view);
        if ((activity2 instanceof FragmentActivity) && (componentActivity = (ComponentActivity) activity2) != null && (lifecycle = componentActivity.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        Boolean bool = this.b;
        if (bool == null) {
            return;
        }
        this.a.mutePlayer(bool.booleanValue());
        this.b = null;
    }
}
