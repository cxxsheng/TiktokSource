package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarIconProvider;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel;
import com.ss.android.ugc.gamora.editor.toolbar.StaticImageVideoAutoMusicLoader;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0S90, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S90 implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final Context a;
    public final ObjectContainer b;
    public final EditToolbarViewModel c;
    public final boolean d;
    public final C680150QfK e;
    public final C680150QfK f;
    public final C680150QfK g;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0S90.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0S90.class, "staticImageVideoOptMusicLoader", "getStaticImageVideoOptMusicLoader()Lcom/ss/android/ugc/gamora/editor/toolbar/StaticImageVideoAutoMusicLoader;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0S90.class, "compositeDisposable", "getCompositeDisposable()Lio/reactivex/disposables/CompositeDisposable;", 0);
        Reflection.property1(propertyReference1Impl3);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public static final void LIZ(C0S90 c0s90) {
        c0s90.c.dl1(false);
        EditToolbarViewModel editToolbarViewModel = c0s90.c;
        Drawable drawable = ContextCompat.getDrawable(c0s90.a, EditToolbarIconProvider.LIZ(1, 2));
        Intrinsics.checkNotNull(drawable);
        editToolbarViewModel.cl1(drawable);
        c0s90.c.el1(false);
    }

    public C0S90(Context context, ObjectContainer diContainer, EditToolbarViewModel editToolbarViewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(editToolbarViewModel, "editToolbarViewModel");
        this.a = context;
        this.b = diContainer;
        this.c = editToolbarViewModel;
        this.d = true;
        this.e = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.f = C680170QfM.LIZ(diContainer, StaticImageVideoAutoMusicLoader.class);
        this.g = C680170QfM.LIZ(diContainer, CompositeDisposable.class);
    }
}
