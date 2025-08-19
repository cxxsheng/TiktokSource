package X;

import Y.ACListenerS53S0100000_16;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecordBigText;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemId;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.Effect;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qha, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C681550Qha extends AbstractC682440Qj1 implements RecordDockBarSlotItemStyle.SingleSlotItemStyle {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final AbstractC2274651Dts c;
    public final ObjectContainer d;
    public final C680160QfL e;
    public final C680150QfK f;

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle
    public final void LIZJ(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle
    public final void LIZLLL(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle.SingleSlotItemStyle
    public final void LJFF(DuxTextView textView) {
        Intrinsics.checkNotNullParameter(textView, "textView");
    }

    @Override // X.AbstractC682440Qj1
    public final RecordDockBarSlotItemStyle LJI() {
        return this;
    }

    @Override // X.AbstractC682440Qj1
    public final RecordDockBarSlotItemId LJIIJJI() {
        return RecordDockBarSlotItemId.EFFECT_CANCEL;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.d;
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle
    public final RecordDockBarSlotItemStyle.LOCATION getLocation() {
        return RecordDockBarSlotItemStyle.LOCATION.LEFT;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC682440Qj1
    public final boolean LJII() {
        return ((C682580QjF) ((InterfaceC684500QmL) this.f.getValue(this, g[2])).RP().getValue()).LIZJ;
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle.SingleSlotItemStyle
    public final RecordDockBarSlotItemStyle.SingleSlotItemStyle.SIZE getSize() {
        if (C687240Qql.LIZ() && StudioCreateCameraSpecificationsRecordBigText.LIZ()) {
            return RecordDockBarSlotItemStyle.SingleSlotItemStyle.SIZE.LARGE_FONT_SIZE;
        }
        return RecordDockBarSlotItemStyle.SingleSlotItemStyle.SIZE.NORMAL;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C681550Qha.class, "recordSlideEffectApi", "getRecordSlideEffectApi()Lcom/ss/android/ugc/aweme/sticker/slideslip/refactor/RecordSlideEffectApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C681550Qha.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C681550Qha.class, "recordUIApiComponent", "getRecordUIApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/component/RecordUIApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC682440Qj1
    public final boolean LJIIL() {
        Creation creation;
        CameraComposer camera;
        Effect effect;
        Object objLJII = this.d.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        C0RHN c0rhn = (C0RHN) ((InterfaceC419010GOi) objLJII).B41(C0RHN.class);
        if (c0rhn != null) {
            c0rhn.Z();
        }
        C680160QfL c680160QfL = this.e;
        KProperty<?>[] kPropertyArr = g;
        ShortVideoContext shortVideoContext = (ShortVideoContext) c680160QfL.getValue(this, kPropertyArr[1]);
        if ((shortVideoContext != null && (creation = shortVideoContext.U6) != null && (camera = creation.getCamera()) != null && (effect = camera.getEffect()) != null && Intrinsics.areEqual(effect.getAlwaysShowPanel(), Boolean.TRUE)) || !((C682580QjF) ((InterfaceC684500QmL) this.f.getValue(this, kPropertyArr[2])).RP().getValue()).LIZ) {
            return false;
        }
        Object objLJII2 = this.d.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) ((InterfaceC419010GOi) objLJII2).B41(InterfaceC688630Qt0.class);
        if (interfaceC688630Qt0 != null && interfaceC688630Qt0.Z()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarSlotItemStyle.SingleSlotItemStyle
    public final void LIZ(SimpleDraweeView imageView) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        imageView.setImageDrawable(ContextCompat.getDrawable(this.c.requireSceneContext(), R.drawable.__res_0x7f0805ed));
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS53S0100000_16(this, 151));
        imageView.setContentDescription(C680100QfF.LIZ(R.string.__res_0x7f118457));
        imageView.setAccessibilityTraversalBefore(R.id.r8w);
    }

    public C681550Qha(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.c = parentScene;
        this.d = diContainer;
        C680170QfM.LIZIZ(diContainer, C0RHN.class);
        this.e = C680170QfM.LIZIZ(diContainer, ShortVideoContext.class);
        this.f = C680170QfM.LIZ(diContainer, InterfaceC684500QmL.class);
    }
}
