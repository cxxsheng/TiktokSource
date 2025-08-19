package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.setting.checkable.DmtSettingSwitch;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.chapter.IChapterEditData;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterAsyncV2Experiment;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.smart.SmartChapterConfigSettings;
import com.ss.ugc.aweme.creative.PublishModel;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0zNn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898040zNn extends AbstractC770800U5j implements InterfaceC763910Tr8 {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final AbstractC2274651Dts b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680150QfK e;
    public final C680150QfK f;
    public View g;
    public View h;
    public DmtSettingSwitch i;

    public final ChapterMob LLJJJ() {
        return (ChapterMob) this.f.getValue(this, j[4]);
    }

    public final IChapterEditData LLJJJIL() {
        return (IChapterEditData) this.e.getValue(this, j[3]);
    }

    @Override // com.bytedance.scene.Scene
    public final void onResume() {
        super.onResume();
        DmtSettingSwitch dmtSettingSwitch = this.i;
        if (dmtSettingSwitch != null) {
            dmtSettingSwitch.setChecked(LLJJL());
        }
    }

    @Override // X.InterfaceC763910Tr8
    public final boolean onBackPressed() {
        Boolean boolValueOf;
        ChapterMob chapterMobLLJJJ = LLJJJ();
        DmtSettingSwitch dmtSettingSwitch = this.i;
        if (dmtSettingSwitch != null) {
            boolValueOf = Boolean.valueOf(dmtSettingSwitch.isChecked());
        } else {
            boolValueOf = null;
        }
        chapterMobLLJJJ.LJJII("cancel", boolValueOf, false, true);
        return false;
    }

    public final boolean LLJJL() {
        if (LLJJJIL().getPublishModel().getRecommendChapterApplyStatus() != null) {
            Integer recommendChapterApplyStatus = LLJJJIL().getPublishModel().getRecommendChapterApplyStatus();
            if (recommendChapterApplyStatus != null && recommendChapterApplyStatus.intValue() == 1) {
                return true;
            }
            return false;
        }
        C19UD.LIZ.getClass();
        return C19UD.LIZ();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1898040zNn.class, "backPressProcessorManager", "getBackPressProcessorManager()Lcom/ss/android/ugc/aweme/shortvideo/edit/newcover/utils/BackPressProcessorManager;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1898040zNn.class, "naviComponent", "getNaviComponent()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoChapterNaviComponent;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1898040zNn.class, "chapterContext", "getChapterContext()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/VideoEditChapterContext;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C1898040zNn.class, "editData", "getEditData()Lcom/ss/android/ugc/aweme/shortvideo/chapter/IChapterEditData;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C1898040zNn.class, "chapterMob", "getChapterMob()Lcom/ss/android/ugc/aweme/shortvideo/edit/chapter/ChapterMob;", 0);
        Reflection.property1(propertyReference1Impl5);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public final void LLJJIJIIJIL() {
        Boolean boolValueOf;
        Integer num;
        C19UD.LIZ.getClass();
        Boolean boolValueOf2 = null;
        if (C19UD.LIZIZ()) {
            PublishModel publishModel = LLJJJIL().getPublishModel();
            DmtSettingSwitch dmtSettingSwitch = this.i;
            if (dmtSettingSwitch != null) {
                boolValueOf = Boolean.valueOf(dmtSettingSwitch.isChecked());
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                num = 1;
            } else if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                num = 0;
            } else {
                num = null;
            }
            publishModel.setRecommendChapterApplyStatus(num);
        }
        LLJJJIL().getPublishModel().setChapterRecommendSource(1);
        ChapterMob chapterMobLLJJJ = LLJJJ();
        DmtSettingSwitch dmtSettingSwitch2 = this.i;
        if (dmtSettingSwitch2 != null) {
            boolValueOf2 = Boolean.valueOf(dmtSettingSwitch2.isChecked());
        }
        chapterMobLLJJJ.LJJII("confirm", boolValueOf2, false, false);
        ((C1897920zNb) this.d.getValue(this, j[1])).LLLIIIL();
    }

    public final void LLJJIJIL() {
        Boolean boolValueOf = null;
        LLJJJIL().getPublishModel().setChapterRecommendSource(null);
        LLJJJIL().getPublishModel().setRecommendChapterApplyStatus(null);
        ChapterMob chapterMobLLJJJ = LLJJJ();
        DmtSettingSwitch dmtSettingSwitch = this.i;
        if (dmtSettingSwitch != null) {
            boolValueOf = Boolean.valueOf(dmtSettingSwitch.isChecked());
        }
        chapterMobLLJJJ.LJJII("cancel", boolValueOf, false, false);
        C1115310f1K.LIZ("ChapterGenerateScene", "AsynchideGenerateScene");
        AbstractC2274651Dts abstractC2274651Dts = this.b;
        if ((abstractC2274651Dts instanceof AbstractC2274651Dts) && abstractC2274651Dts != null) {
            abstractC2274651Dts.hide(this, R.anim.bottom_out);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1898040zNn(AbstractC2274651Dts parentScene, ObjectContainer diContainer) {
        super(diContainer);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.b = parentScene;
        this.c = C680170QfM.LIZ(this.a, C763960TrD.class);
        this.d = C680170QfM.LIZ(this.a, C1897920zNb.class);
        C680170QfM.LIZ(this.a, C1897580zN3.class);
        this.e = C680170QfM.LIZ(this.a, IChapterEditData.class);
        this.f = C680170QfM.LIZ(this.a, ChapterMob.class);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1115310f1K.LIZ("ChapterGenerateScene", "(Async)initView");
        this.g = findViewById(R.id.pix);
        this.h = findViewById(R.id.pc5);
        C19UD.LIZ.getClass();
        if (C19UD.LIZIZ()) {
            View view2 = this.g;
            if (view2 != null) {
                ViewExtensionsKt.makeGone(view2);
            }
            View view3 = this.h;
            if (view3 != null) {
                ViewExtensionsKt.LJIIIIZZ(view3);
            }
            DuxImageView duxImageView = (DuxImageView) findViewById(R.id.a_0_res_0x7f0a0cdc);
            DuxButton duxButton = (DuxButton) findViewById(R.id.a_y_res_0x7f0a0cda);
            DuxButton duxButton2 = (DuxButton) findViewById(R.id.a_z_res_0x7f0a0cdb);
            View viewFindViewById = findViewById(R.id.a_5_res_0x7f0a0ce1);
            DmtSettingSwitch dmtSettingSwitch = (DmtSettingSwitch) findViewById(R.id.a_4_res_0x7f0a0ce0);
            this.i = dmtSettingSwitch;
            if (dmtSettingSwitch != null) {
                dmtSettingSwitch.setEnableTouch(false);
            }
            DmtSettingSwitch dmtSettingSwitch2 = this.i;
            if (dmtSettingSwitch2 != null) {
                dmtSettingSwitch2.setClickable(false);
            }
            DmtSettingSwitch dmtSettingSwitch3 = this.i;
            if (dmtSettingSwitch3 != null) {
                dmtSettingSwitch3.setChecked(LLJJL());
            }
            if (viewFindViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 3905));
            }
            if (duxImageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS16S0200000_2(duxImageView, this, 1048));
            }
            if (duxButton != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS16S0200000_2(duxButton, this, 1049));
            }
            if (duxButton2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ACListenerS16S0200000_2(duxButton2, this, 1050));
            }
            LLJJJ().LJJI(false);
        } else {
            View view4 = this.h;
            if (view4 != null) {
                ViewExtensionsKt.makeGone(view4);
            }
            View view5 = this.g;
            if (view5 != null) {
                ViewExtensionsKt.LJIIIIZZ(view5);
            }
            TextView textView = (TextView) findViewById(R.id._2b7_res_0x7f0ab860);
            View viewFindViewById2 = findViewById(R.id.cig);
            View viewFindViewById3 = findViewById(R.id._2_i_res_0x7f0abe46);
            TextView textView2 = (TextView) findViewById(R.id._2b8_res_0x7f0ab861);
            if (viewFindViewById2 != null) {
                ViewExtensionsKt.LJIIIIZZ(viewFindViewById2);
                C1373670lk2.LIZLLL(viewFindViewById2, new ALambdaS868S0100000_37(this, 383));
            }
            if (viewFindViewById3 != null) {
                ViewExtensionsKt.LJIIIIZZ(viewFindViewById3);
                C1373670lk2.LIZLLL(viewFindViewById3, new ALambdaS868S0100000_37(this, 384));
            }
            if (SmartChapterAsyncV2Experiment.LIZ()) {
                if (textView != null) {
                    textView.setText(getString(R.string.__res_0x7f1111b8));
                }
            } else if (textView != null) {
                textView.setText(getString(R.string.__res_0x7f1111b7));
            }
            if (LLJJJIL().getVideoDurationMS() >= SmartChapterConfigSettings.LIZIZ().LJFF()) {
                if (textView2 != null) {
                    textView2.setText(getString(R.string.__res_0x7f1111ba));
                }
            } else if (textView2 != null) {
                textView2.setText(getString(R.string.__res_0x7f1111b9));
            }
        }
        ((C763960TrD) this.c.getValue(this, j[0])).LIZ(this);
    }

    @Override // com.bytedance.scene.Scene
    public final View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0190, container, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
