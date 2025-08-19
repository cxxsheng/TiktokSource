package X;

import android.content.res.Resources;
import android.os.Bundle;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.AlbumSmartVideoBanCondition;
import com.ss.android.ugc.aweme.album.PreviewSmartVideoBanCondition;
import com.ss.android.ugc.aweme.album.poi.content.PoiChoosePhotoBottomTabScene;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiCreation;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiImageEditConfig;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiRecordConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.AlbumVBoost;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qi4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C681850Qi4 extends LogicComponent<InterfaceC688250QsO> implements InterfaceC688250QsO, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final Runnable d;
    public final C681850Qi4 e;
    public PoiChoosePhotoBottomTabScene f;
    public final C680160QfL g;
    public final C680160QfL h;
    public volatile boolean i;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.e;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC688250QsO
    public final void mobEnterAlbumPage() {
        PoiChoosePhotoBottomTabScene poiChoosePhotoBottomTabScene = this.f;
        if (poiChoosePhotoBottomTabScene != null) {
            poiChoosePhotoBottomTabScene.mobEnterAlbumPage();
        }
    }

    public final PoiCreation s0() {
        return (PoiCreation) this.g.getValue(this, j[0]);
    }

    @Override // X.InterfaceC688240QsN
    public final void Bp0() {
        PoiChoosePhotoBottomTabScene poiChoosePhotoBottomTabScene = this.f;
        if (poiChoosePhotoBottomTabScene != null && this.a.isAdded(poiChoosePhotoBottomTabScene)) {
            this.a.remove(poiChoosePhotoBottomTabScene);
        }
        this.f = null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C681850Qi4.class, "poiCreation", "getPoiCreation()Lcom/ss/android/ugc/aweme/services/external/poi/content/PoiCreation;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C681850Qi4.class, "shortVideoContext", "getShortVideoContext()Lcom/ss/android/ugc/aweme/shortvideo/ShortVideoContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.InterfaceC688240QsN
    public final void o40(ShortVideoContext shortVideoContext) throws Resources.NotFoundException {
        PoiImageEditConfig poiImageEditConfig;
        String creationId;
        int iIntValue;
        String enterFrom;
        String shootWay;
        String musicId;
        String poiId;
        boolean needLoadMusic;
        boolean skipEditPage;
        PoiRecordConfig poiRecordConfig;
        PoiRecordConfig poiRecordConfig2;
        Integer imagesModeMaxCount;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        PoiChoosePhotoBottomTabScene poiChoosePhotoBottomTabScene = this.f;
        if (poiChoosePhotoBottomTabScene != null && this.a.isShowing(poiChoosePhotoBottomTabScene)) {
            return;
        }
        Bp0();
        AlbumVBoost.LIZ();
        PoiChoosePhotoBottomTabScene poiChoosePhotoBottomTabScene2 = new PoiChoosePhotoBottomTabScene(this.b, this.d);
        PoiCreation poiCreationS0 = s0();
        String poiBackendType = null;
        if (poiCreationS0 != null) {
            poiImageEditConfig = poiCreationS0.getPoiImageEditConfig();
        } else {
            poiImageEditConfig = null;
        }
        C681840Qi3 c681840Qi3 = new C681840Qi3(20);
        if (poiImageEditConfig != null) {
            creationId = poiImageEditConfig.getCreationId();
        } else {
            creationId = null;
        }
        c681840Qi3.LIZIZ = creationId;
        c681840Qi3.LIZ.putInt("key_support_flag", 3);
        PoiCreation poiCreationS02 = s0();
        if (poiCreationS02 != null && (poiRecordConfig2 = poiCreationS02.getPoiRecordConfig()) != null && (imagesModeMaxCount = poiRecordConfig2.getImagesModeMaxCount()) != null) {
            iIntValue = imagesModeMaxCount.intValue();
        } else {
            iIntValue = -1;
        }
        c681840Qi3.LJFF(-1, iIntValue);
        c681840Qi3.LJ(3);
        c681840Qi3.LJIILJJIL(3.0f, null);
        AlbumSmartVideoBanCondition condition = AlbumSmartVideoBanCondition.NO_VIDEO_INCLUDED;
        Intrinsics.checkNotNullParameter(condition, "condition");
        c681840Qi3.LIZ.putString("key_ban_album_smart_video_condition", condition.name());
        PreviewSmartVideoBanCondition condition2 = PreviewSmartVideoBanCondition.ALL;
        Intrinsics.checkNotNullParameter(condition2, "condition");
        c681840Qi3.LIZ.putString("key_ban_preview_smart_video_condition", condition2.name());
        c681840Qi3.LJFF = "click_upload_entrance";
        if (poiImageEditConfig != null) {
            enterFrom = poiImageEditConfig.getEnterFrom();
        } else {
            enterFrom = null;
        }
        c681840Qi3.LIZLLL = enterFrom;
        c681840Qi3.LJIIIZ(true);
        if (poiImageEditConfig != null) {
            shootWay = poiImageEditConfig.getShootWay();
        } else {
            shootWay = null;
        }
        c681840Qi3.LIZJ = shootWay;
        c681840Qi3.LJIIL(C739390Ssg.LIZJ(R.string.__res_0x7f11139b));
        Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
        if (poiImageEditConfig != null) {
            musicId = poiImageEditConfig.getMusicId();
        } else {
            musicId = null;
        }
        bundleLIZLLL.putString("extra_images_music_id", musicId);
        bundleLIZLLL.putString("enter_method", "click_upload_entrance");
        if (poiImageEditConfig != null) {
            poiId = poiImageEditConfig.getPoiId();
        } else {
            poiId = null;
        }
        bundleLIZLLL.putString("poi_id", poiId);
        if (poiImageEditConfig != null) {
            poiBackendType = poiImageEditConfig.getPoiBackendType();
        }
        bundleLIZLLL.putString("poi_backend_type", poiBackendType);
        if (poiImageEditConfig != null) {
            needLoadMusic = poiImageEditConfig.getNeedLoadMusic();
        } else {
            needLoadMusic = true;
        }
        bundleLIZLLL.putBoolean("extra_need_load_music", needLoadMusic);
        bundleLIZLLL.putSerializable("poi_creation", s0());
        bundleLIZLLL.putString("extra_perf_pre_page", "multi_photo_tab");
        bundleLIZLLL.putParcelable("key_short_video_context", shortVideoContext);
        if (poiImageEditConfig != null) {
            skipEditPage = poiImageEditConfig.getSkipEditPage();
        } else {
            skipEditPage = false;
        }
        bundleLIZLLL.putBoolean("poi_skip_edit_page", skipEditPage);
        poiChoosePhotoBottomTabScene2.setArguments(bundleLIZLLL);
        this.a.add(this.c, poiChoosePhotoBottomTabScene2, "PoiChoosePhotoBottomTabScene");
        this.f = poiChoosePhotoBottomTabScene2;
        PoiCreation poiCreationS03 = s0();
        if (poiCreationS03 != null && (poiRecordConfig = poiCreationS03.getPoiRecordConfig()) != null && poiRecordConfig.getShowQuickShoot() && !this.i) {
            this.i = true;
            CreativeMonitorExperiment.LJII("content_source_btn_show", new ALambdaS900S0100000_16(this, 149));
        }
    }

    public C681850Qi4(AbstractC2274651Dts mParentScene, ObjectContainer diContainer, RunnableC681970QiG runnableC681970QiG) {
        Intrinsics.checkNotNullParameter(mParentScene, "mParentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = mParentScene;
        this.b = diContainer;
        this.c = R.id.von;
        this.d = runnableC681970QiG;
        this.e = this;
        this.g = C680170QfM.LIZIZ(diContainer, PoiCreation.class);
        this.h = C680170QfM.LIZIZ(diContainer, ShortVideoContext.class);
    }
}
