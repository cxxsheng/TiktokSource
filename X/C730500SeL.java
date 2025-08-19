package X;

import X.C730490SeK;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.ui.UIScene;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.components.base.fullscreen.transition.DavinciTransitionController;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0SeL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C730500SeL extends UIScene<C730490SeK, C730510SeM> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680150QfK b;
    public DavinciTransitionController c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.AbstractC2274651Dts
    public final void onPostActivityCreated() {
        super.onPostActivityCreated();
        getUiActions().LIZIZ.invoke();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C730500SeL.class, "videoEditChapterContext", "getVideoEditChapterContext()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoEditChapterContext;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    public C730500SeL(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, C1897580zN3.class);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C2274291DtI.LIZIZ(this, false, AFLambdaS373S0000000_17.get$arr$(39), 3);
        AlsDSLKt.LIZIZ(this, new ALambdaS933S0100000_49(this, 237));
        observe(getUiStates().getState(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.root.ChapterDetailRootScene$observeState$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C730490SeK) obj).LIZ;
            }
        }), new ALambdaS901S0100000_17(this, 138));
        UIScene.observeEvent$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.root.ChapterDetailRootScene$observeState$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C730490SeK) obj).LIZIZ;
            }
        }, null, new ALambdaS901S0100000_17(this, 139), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0188, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
