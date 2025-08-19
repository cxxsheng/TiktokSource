package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.profile.edit.ProfileEditItemView;
import com.ss.android.ugc.aweme.profile.edit.fragment.ProfileEditFragmentV2;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.107W, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C107W implements View.OnClickListener {
    public ProfileEditItemView a;
    public C192355107a b;
    public Fragment c;
    public ViewGroup d;
    public AnonymousClass1082 e;

    public abstract void LJI(User user);

    public void LJIIIIZZ() {
    }

    public void LJIIIZ() {
    }

    public abstract boolean LJIIJ(User user);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
    }

    public final AnonymousClass1082 LIZ() {
        AnonymousClass1082 anonymousClass1082 = this.e;
        if (anonymousClass1082 != null) {
            return anonymousClass1082;
        }
        Intrinsics.throwUninitializedPropertyAccessException("committer");
        return null;
    }

    public final Fragment LIZIZ() {
        Fragment fragment = this.c;
        if (fragment != null) {
            return fragment;
        }
        Intrinsics.throwUninitializedPropertyAccessException("fragment");
        return null;
    }

    public final ProfileEditItemView LIZJ() {
        ProfileEditItemView profileEditItemView = this.a;
        if (profileEditItemView != null) {
            return profileEditItemView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("itemView");
        return null;
    }

    public final C192355107a LIZLLL() {
        C192355107a c192355107a = this.b;
        if (c192355107a != null) {
            return c192355107a;
        }
        Intrinsics.throwUninitializedPropertyAccessException("profileEditVM");
        return null;
    }

    public final String LJ(int i) {
        ViewGroup viewGroup = this.d;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewGroup");
            viewGroup = null;
        }
        String string = viewGroup.getContext().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void LJII(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        LIZLLL().b.postValue(new C0L5H(eventName));
    }

    public void LJFF(ProfileEditFragmentV2 fragment, ViewGroup viewGroup, AnonymousClass1082 committer) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(committer, "committer");
        this.c = fragment;
        this.d = viewGroup;
        this.e = committer;
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.a = new ProfileEditItemView(context);
        C192355107a c192355107a = (C192355107a) ViewModelProviders.of(fragment.requireActivity()).get(C192355107a.class);
        Intrinsics.checkNotNullParameter(c192355107a, "<set-?>");
        this.b = c192355107a;
        viewGroup.addView(LIZJ());
        LIZJ().setOnClick(this);
        LJIIIIZZ();
    }
}
