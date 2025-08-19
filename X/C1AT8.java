package X;

import Y.AObjectS182S0100000_46;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.ugc.android.editor.components.album.data.model.MediaItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AT8, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1AT8 {
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public final C2183891ASi LIZJ;
    public ViewGroup LIZLLL;
    public MediaItem LJ;
    public final C20307014Rd LJFF;
    public final C1AT9 LJI;

    public void LIZ() {
    }

    public void LIZLLL(MediaItem mediaItem) {
        Intrinsics.checkNotNullParameter(mediaItem, "mediaItem");
    }

    public void LJ(boolean z) {
    }

    public abstract void LJFF();

    public LifecycleObserver LIZJ() {
        return this.LJFF;
    }

    public final ViewGroup LIZIZ() {
        ViewGroup viewGroup = this.LIZLLL;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentView");
        return null;
    }

    public final void LJI(MediaItem mediaItem) {
        Intrinsics.checkNotNullParameter(mediaItem, "mediaItem");
        this.LJ = mediaItem;
        LIZIZ().addOnAttachStateChangeListener(this.LJI);
        LJFF();
        LifecycleOwner lifecycleOwner = this.LIZIZ;
        C2183891ASi c2183891ASi = this.LIZJ;
        c2183891ASi.a.observe(lifecycleOwner, new AObjectS182S0100000_46(this, 238));
        c2183891ASi.b.observe(lifecycleOwner, new AObjectS182S0100000_46(this, 239));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.14Rd] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1AT9] */
    public C1AT8(Context context, LifecycleOwner lifecycleOwner, C2183891ASi materialPreViewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(materialPreViewModel, "materialPreViewModel");
        this.LIZ = context;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = materialPreViewModel;
        this.LJFF = new ByteXGenericLifecycleObserver() { // from class: X.14Rd
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
            }
        };
        this.LJI = new View.OnAttachStateChangeListener() { // from class: X.1AT9
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.LIZ();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.LIZIZ.getLifecycle().addObserver(this.a.LIZJ());
            }
        };
    }
}
