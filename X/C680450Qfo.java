package X;

import com.bytedance.als.ui.UIStateComponent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qfo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C680450Qfo implements ReadOnlyProperty<Object, C681070Qgo> {
    public final /* synthetic */ UIStateComponent a;
    public final /* synthetic */ Class b;

    public C680450Qfo(UIStateComponent uIStateComponent, Class cls) {
        this.a = uIStateComponent;
        this.b = cls;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0Qgo, com.bytedance.als.ui.UIScene] */
    @Override // kotlin.properties.ReadOnlyProperty
    public final C681070Qgo getValue(Object thisRef, KProperty property) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        ?? CreateScene = this.a.createScene(this.b);
        if (CreateScene != 0) {
            this.a.attachStateAndAction(CreateScene);
            return CreateScene;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.dockbar.AIGCDockUIScene");
    }
}
