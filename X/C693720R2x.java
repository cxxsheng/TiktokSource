package X;

import android.content.res.Resources;
import androidx.lifecycle.Lifecycle;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EditPageSlideSlipEffectShootWayBlockList;
import com.ss.android.ugc.gamora.editor.gesture.EditGestureViewModel;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ugc.aweme.social.SocialData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0R2x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C693720R2x extends UiComponent<EditGestureViewModel> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final C680150QfK j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Function1<Lifecycle, EditGestureViewModel> f2057m;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EditGestureViewModel> x0() {
        return this.f2057m;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C693720R2x.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        n = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        if (this.h.isAdded((Scene) this.l.getValue())) {
            this.h.hide((Scene) this.l.getValue());
        }
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() throws Resources.NotFoundException {
        if (!this.h.isAdded((Scene) this.l.getValue())) {
            this.h.add(this.i, (Scene) this.l.getValue(), "EditGestureScene");
        }
        if (!C679530QeK.LIZ() || EditPageSlideSlipEffectShootWayBlockList.LIZ(((BaseShortVideoContext) this.j.getValue(this, n[0])).getEditReportModel().getShootWay())) {
            SocialData socialData = ((BaseShortVideoContext) this.j.getValue(this, n[0])).getSocialData();
            if (socialData != null && socialData.getExtraSocialExpressType() == 6) {
                return;
            }
            ((C0R7N) this.k.getValue()).Vh0(true);
        }
    }

    public C693720R2x(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id._4ie_res_0x7f0ac5fd;
        this.j = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.k = GamoraAlsExtKt.LIZ(this, C0R7N.class);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 1141));
        this.f2057m = AFLambdaS371S0000000_16.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }
}
