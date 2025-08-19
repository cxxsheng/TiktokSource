package X;

import X.C1897750zNK;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.als.ui.UIScene;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.ChapterSmartActionView;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.0zNI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1897730zNI extends UIScene<C1897750zNK, C1897710zNG> implements InterfaceC680210QfQ {
    public final ObjectContainer a;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public C1897730zNI(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = getView();
        Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.ChapterSmartActionView");
        ChapterSmartActionView chapterSmartActionView = (ChapterSmartActionView) view2;
        chapterSmartActionView.LIZ(this.a);
        chapterSmartActionView.setOnSmartActionListener(new InterfaceC1897590zN4() { // from class: X.0zNH
            @Override // X.InterfaceC1897590zN4
            public final void LIZ() {
                this.LIZ.getUiActions().LIZ.invoke();
            }

            @Override // X.InterfaceC1897590zN4
            public final void LIZIZ() {
                this.LIZ.getUiActions().LIZIZ.invoke();
            }
        });
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterGenerateActionComponentScene$initState$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1897750zNK) obj).LIZ);
            }
        }, null, new ALambdaS920S0100000_36(this, 473), 2, null);
        UIScene.observe$default(this, getUiStates(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterGenerateActionComponentScene$initState$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1897750zNK) obj).LIZIZ);
            }
        }, null, new ALambdaS921S0100000_37(this, 470), 2, null);
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ChapterSmartActionView chapterSmartActionView = new ChapterSmartActionView(context, null);
        chapterSmartActionView.setGravity(1);
        return chapterSmartActionView;
    }
}
