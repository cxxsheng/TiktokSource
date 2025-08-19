package X;

import com.bytedance.als.ui.UIStateComponent;
import com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.topbar.AIGCTopBarScene;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qfr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C680480Qfr implements ReadOnlyProperty<Object, AIGCTopBarScene> {
    public final /* synthetic */ UIStateComponent a;
    public final /* synthetic */ Class b;

    public C680480Qfr(UIStateComponent uIStateComponent, Class cls) {
        this.a = uIStateComponent;
        this.b = cls;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [com.bytedance.als.ui.UIScene, com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.topbar.AIGCTopBarScene] */
    @Override // kotlin.properties.ReadOnlyProperty
    public final AIGCTopBarScene getValue(Object thisRef, KProperty property) throws IllegalAccessException, InstantiationException {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        ?? CreateScene = this.a.createScene(this.b);
        if (CreateScene != 0) {
            this.a.attachStateAndAction(CreateScene);
            return CreateScene;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.servicimpl.aicreation.camera.component.topbar.AIGCTopBarScene");
    }
}
