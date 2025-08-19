package X;

import Y.ACListenerS29S0200000_16;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemId;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qi0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C681810Qi0 extends AbstractC682440Qj1 implements RecordDockBarSlotItemStyle.SingleSlotItemStyle {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final AbstractC2274651Dts c;
    public final ObjectContainer d;
    public final ShortVideoContext e;
    public final C680150QfK f;

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle
    public final void LIZJ(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    @Override // X.AbstractC682440Qj1
    public final RecordDockBarSlotItemStyle LJI() {
        return this;
    }

    @Override // X.AbstractC682440Qj1
    public final boolean LJIIL() {
        return true;
    }

    @Override // X.AbstractC682440Qj1
    public final RecordDockBarSlotItemId LJIIJJI() {
        return RecordDockBarSlotItemId.CUSTOM;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.d;
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle
    public final RecordDockBarSlotItemStyle.LOCATION getLocation() {
        return RecordDockBarSlotItemStyle.LOCATION.LEFT;
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle.SingleSlotItemStyle
    public final RecordDockBarSlotItemStyle.SingleSlotItemStyle.SIZE getSize() {
        return RecordDockBarSlotItemStyle.SingleSlotItemStyle.SIZE.NORMAL;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C681810Qi0.class, "cameraApiComponent", "getCameraApiComponent()Lcom/bytedance/creativex/recorder/camera/api/CameraApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle
    public final void LIZLLL(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(container, new ACListenerS29S0200000_16(container, this, 58));
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle.SingleSlotItemStyle
    public final void LJFF(DuxTextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        textView.setText("翻转");
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle.SingleSlotItemStyle
    public final void LIZ(SimpleDraweeView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(this.c.requireSceneContext().getResources());
        genericDraweeHierarchyBuilder.setPlaceholderImage(R.drawable.__res_0x7f0825d8);
        genericDraweeHierarchyBuilder.setPlaceholderImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
        imageView.setHierarchy(genericDraweeHierarchyBuilder.build());
    }

    public C681810Qi0(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.c = parentScene;
        this.d = diContainer;
        this.e = (ShortVideoContext) diContainer.LJII(null, ShortVideoContext.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC687550QrG.class);
    }
}
