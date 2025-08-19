package Y;

import X.C08VT;
import X.C0UQT;
import X.C1289670jYY;
import X.C1765850vwa;
import X.C1FCM;
import X.C1FEX;
import X.C1FGW;
import X.C2307211FCq;
import X.C2307751FEs;
import X.C2308341FGz;
import X.C722170SEi;
import X.C821360W3v;
import android.content.res.Resources;
import android.view.SurfaceView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.CircleLoadingDialog;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.NetworkStateManager;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposer;
import com.ss.android.ugc.aweme.services.social.composer.VideoComposerDslKt;
import com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker.UploadPicStickerARPresenter;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.creation.edit.PublishPresenter;
import com.ss.android.ugc.aweme.teen.creation.edit.PublishPresenter$publishWorksActually$1;
import com.ss.android.ugc.tools.utils.FileUtils;
import dmt.av.video.editorfactory.VEVideoEditor;
import java.io.File;
import java.util.UUID;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.ALambdaS625S0200000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class AObjectS293S0100000_50 implements C08VT {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObjectS293S0100000_50 aObjectS293S0100000_50, Object obj) {
        ((C2307751FEs) aObjectS293S0100000_50.l0).LJIIIIZZ();
    }

    public static final void onChanged$3(AObjectS293S0100000_50 aObjectS293S0100000_50, Object obj) {
        C1FGW.t0((C1FGW) aObjectS293S0100000_50.l0);
    }

    public static final void onChanged$4(AObjectS293S0100000_50 aObjectS293S0100000_50, Object obj) {
        C1FGW.t0((C1FGW) aObjectS293S0100000_50.l0);
    }

    public AObjectS293S0100000_50(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$0(AObjectS293S0100000_50 aObjectS293S0100000_50, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((C2307751FEs) aObjectS293S0100000_50.l0).LJIIIIZZ();
        }
    }

    public static final void onChanged$11(AObjectS293S0100000_50 aObjectS293S0100000_50, Object obj) throws Resources.NotFoundException {
        Integer num = (Integer) obj;
        ViewPager viewPager = ((C2308341FGz) aObjectS293S0100000_50.l0).p;
        if (viewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            viewPager = null;
        }
        Intrinsics.checkNotNull(num);
        viewPager.setCurrentItem(num.intValue(), true);
    }

    public static final void onChanged$2(AObjectS293S0100000_50 aObjectS293S0100000_50, Object obj) {
        Integer num = (Integer) obj;
        if (num != null && num.intValue() == 0) {
            return;
        }
        C1FGW.t0((C1FGW) aObjectS293S0100000_50.l0);
    }

    public static final void onChanged$6(AObjectS293S0100000_50 aObjectS293S0100000_50, Object obj) {
        Boolean bool = (Boolean) obj;
        C1FCM c1fcm = ((UploadPicStickerARPresenter) aObjectS293S0100000_50.l0).V;
        if (c1fcm != null) {
            Intrinsics.checkNotNull(bool);
            c1fcm.LJIILIIL(bool.booleanValue());
        }
    }

    public static final void onChanged$10(AObjectS293S0100000_50 aObjectS293S0100000_50, Object obj) throws Resources.NotFoundException {
        Integer num = (Integer) obj;
        ViewPager viewPager = null;
        if (num != null && num.intValue() == 0) {
            ViewPager viewPager2 = ((C2308341FGz) aObjectS293S0100000_50.l0).p;
            if (viewPager2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            } else {
                viewPager = viewPager2;
            }
            viewPager.setCurrentItem(num.intValue(), false);
            return;
        }
        ViewPager viewPager3 = ((C2308341FGz) aObjectS293S0100000_50.l0).p;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
        } else {
            viewPager = viewPager3;
        }
        Intrinsics.checkNotNull(num);
        viewPager.setCurrentItem(num.intValue(), true);
    }

    public static final void onChanged$5(AObjectS293S0100000_50 aObjectS293S0100000_50, Object obj) {
        if (Intrinsics.areEqual(obj, "auto_open_aigc_album")) {
            UploadPicStickerARPresenter uploadPicStickerARPresenter = (UploadPicStickerARPresenter) aObjectS293S0100000_50.l0;
            if (!uploadPicStickerARPresenter.v2 && !uploadPicStickerARPresenter.u2) {
                uploadPicStickerARPresenter.u2 = true;
                ((C2307211FCq) uploadPicStickerARPresenter.V2.getValue()).LIZIZ(true);
                return;
            }
            return;
        }
        ((C2307211FCq) ((UploadPicStickerARPresenter) aObjectS293S0100000_50.l0).V2.getValue()).LIZIZ(true);
    }

    public static final void onChanged$9(AObjectS293S0100000_50 aObjectS293S0100000_50, Object obj) {
        Float f = (Float) obj;
        PublishPresenter publishPresenter = (PublishPresenter) aObjectS293S0100000_50.l0;
        if (publishPresenter.o) {
            CircleLoadingDialog circleLoadingDialog = publishPresenter.f12947t;
            if (circleLoadingDialog != null) {
                circleLoadingDialog.LIZJ((int) (f.floatValue() * 60));
                return;
            }
            return;
        }
        CircleLoadingDialog circleLoadingDialog2 = publishPresenter.s;
        if (circleLoadingDialog2 == null) {
            return;
        }
        circleLoadingDialog2.LIZJ((int) (f.floatValue() * 100));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$7(AObjectS293S0100000_50 aObjectS293S0100000_50, Object obj) {
        C0UQT c0uqt = (C0UQT) obj;
        PublishPresenter publishPresenter = (PublishPresenter) aObjectS293S0100000_50.l0;
        if (publishPresenter.o) {
            String str = c0uqt.LIZ;
            String string = C722170SEi.LIZLLL;
            if (string == null) {
                string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            publishPresenter.p = string;
            VideoComposer videoComposer = VideoComposerDslKt.videoComposer(new ALambdaS137S1100000_12(publishPresenter, str, 93));
            C1289670jYY.LJ(C722170SEi.LIZJ);
            IExternalService orDefault$default = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null);
            orDefault$default.videoComposerService().silentPublish(publishPresenter.LIZJ(), videoComposer, new PublishPresenter$publishWorksActually$1(publishPresenter, null), new ALambdaS625S0200000_50(orDefault$default.publishService(), publishPresenter, 19));
            NetworkStateManager.getInstance().registerChangeListener((NetworkStateManager.NetworkStateChangeListener) publishPresenter.y.getValue());
            return;
        }
        CircleLoadingDialog circleLoadingDialog = publishPresenter.s;
        if (circleLoadingDialog != null) {
            circleLoadingDialog.LIZ();
        }
        PublishPresenter publishPresenter2 = (PublishPresenter) aObjectS293S0100000_50.l0;
        String str2 = c0uqt.LIZ;
        publishPresenter2.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getAbsolutePath());
        sb.append("/Pictures/douyin/");
        String strLJIL = FileUtils.LJIL(UiExtKt.LJI(), StringBuilderCache.release(sb), str2, C1FEX.LIZIZ(".mp4"), null, true);
        if (strLJIL == null) {
            strLJIL = "";
        }
        if (FileUtils.LIZJ(strLJIL)) {
            C722170SEi.LIZ("success");
            DuxToast.showToast(UiExtKt.LJI(), R.string.__res_0x7f118831, R.drawable.__res_0x7f085d42);
            VEVideoEditor vEVideoEditorSA = publishPresenter2.LJ().sA();
            if (vEVideoEditorSA != null) {
                vEVideoEditorSA.LJJ().LJLLLL();
            }
            VEVideoEditor vEVideoEditorSA2 = publishPresenter2.LJ().sA();
            if (vEVideoEditorSA2 != null) {
                vEVideoEditorSA2.LJJ().LLILLIZIL((SurfaceView) publishPresenter2.LJ().wF0().getValue());
            }
            VEVideoEditor vEVideoEditorSA3 = publishPresenter2.LJ().sA();
            if (vEVideoEditorSA3 != null) {
                vEVideoEditorSA3.LJJ().prepare();
            }
            VEVideoEditor vEVideoEditorSA4 = publishPresenter2.LJ().sA();
            if (vEVideoEditorSA4 != null) {
                vEVideoEditorSA4.LJJ().play();
            }
            File file = new File(str2);
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            C821360W3v.LIZJ("teen_creation_works_save_event", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("isSuccess", Boolean.TRUE)));
            CrashlyticsWrapper.log(4, "PublishPresenter", "save success");
            return;
        }
        VEVideoEditor vEVideoEditorSA5 = publishPresenter2.LJ().sA();
        if (vEVideoEditorSA5 != null) {
            vEVideoEditorSA5.LJJ().LJLLLL();
        }
        VEVideoEditor vEVideoEditorSA6 = publishPresenter2.LJ().sA();
        if (vEVideoEditorSA6 != null) {
            vEVideoEditorSA6.LJJ().LLILLIZIL((SurfaceView) publishPresenter2.LJ().wF0().getValue());
        }
        VEVideoEditor vEVideoEditorSA7 = publishPresenter2.LJ().sA();
        if (vEVideoEditorSA7 != null) {
            vEVideoEditorSA7.LJJ().prepare();
        }
        VEVideoEditor vEVideoEditorSA8 = publishPresenter2.LJ().sA();
        if (vEVideoEditorSA8 != null) {
            vEVideoEditorSA8.LJJ().play();
        }
        C722170SEi.LIZ("failed");
        String strLJIILJJIL = UiExtKt.LJIILJJIL(R.string.__res_0x7f118829);
        DmtToast.makeNeutralToast(UiExtKt.LJI(), strLJIILJJIL).show();
        C821360W3v.LIZJ("teen_creation_works_save_event", MapsKt__MapsKt.mapOf(TuplesKt.to("isSuccess", Boolean.FALSE), TuplesKt.to("errorCode", -6), TuplesKt.to("errorDesc", strLJIILJJIL)));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("save failed: ");
        sb2.append(strLJIILJJIL);
        CrashlyticsWrapper.log(4, "PublishPresenter", StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$8(AObjectS293S0100000_50 aObjectS293S0100000_50, Object obj) {
        C1765850vwa c1765850vwa = (C1765850vwa) obj;
        PublishPresenter publishPresenter = (PublishPresenter) aObjectS293S0100000_50.l0;
        if (publishPresenter.o) {
            CircleLoadingDialog circleLoadingDialog = publishPresenter.f12947t;
            if (circleLoadingDialog != null) {
                circleLoadingDialog.LIZ();
            }
        } else {
            CircleLoadingDialog circleLoadingDialog2 = publishPresenter.s;
            if (circleLoadingDialog2 != null) {
                circleLoadingDialog2.LIZ();
            }
        }
        VEVideoEditor vEVideoEditorSA = ((PublishPresenter) aObjectS293S0100000_50.l0).LJ().sA();
        if (vEVideoEditorSA != null) {
            vEVideoEditorSA.LJJ().LJLLLL();
        }
        VEVideoEditor vEVideoEditorSA2 = ((PublishPresenter) aObjectS293S0100000_50.l0).LJ().sA();
        if (vEVideoEditorSA2 != null) {
            vEVideoEditorSA2.LJJ().LLILLIZIL((SurfaceView) ((PublishPresenter) aObjectS293S0100000_50.l0).LJ().wF0().getValue());
        }
        VEVideoEditor vEVideoEditorSA3 = ((PublishPresenter) aObjectS293S0100000_50.l0).LJ().sA();
        if (vEVideoEditorSA3 != null) {
            vEVideoEditorSA3.LJJ().prepare();
        }
        VEVideoEditor vEVideoEditorSA4 = ((PublishPresenter) aObjectS293S0100000_50.l0).LJ().sA();
        if (vEVideoEditorSA4 != null) {
            vEVideoEditorSA4.LJJ().play();
        }
        PublishPresenter publishPresenter2 = (PublishPresenter) aObjectS293S0100000_50.l0;
        if (!publishPresenter2.o) {
            if (c1765850vwa.LIZIZ == -1) {
                DuxToast.showText(publishPresenter2.LIZJ(), R.string.__res_0x7f118828);
                C722170SEi.LIZ("cancel");
                return;
            }
            DuxToast.showToast(publishPresenter2.LIZJ(), R.string.__res_0x7f11882f, R.drawable.__res_0x7f085d41);
            C722170SEi.LIZ("failed");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("save failed: ");
            sb.append(c1765850vwa.LIZLLL);
            CrashlyticsWrapper.log(4, "PublishPresenter", StringBuilderCache.release(sb));
            C821360W3v.LIZJ("teen_creation_works_save_event", MapsKt__MapsKt.mapOf(TuplesKt.to("isSuccess", Boolean.FALSE), TuplesKt.to("errorCode", Integer.valueOf(c1765850vwa.LIZIZ)), TuplesKt.to("errorDesc", c1765850vwa.LIZLLL)));
            return;
        }
        if (c1765850vwa.LIZIZ == -1) {
            if (publishPresenter2.q) {
                publishPresenter2.q = false;
                DuxToast.showText(publishPresenter2.LIZJ(), R.string.__res_0x7f118824);
                return;
            } else {
                DuxToast.showText(publishPresenter2.LIZJ(), R.string.__res_0x7f118822);
                return;
            }
        }
        DuxToast.showToast(publishPresenter2.LIZJ(), R.string.__res_0x7f118823, R.drawable.__res_0x7f085d41);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("publish failed in compile: ");
        sb2.append(c1765850vwa.LIZLLL);
        CrashlyticsWrapper.log(4, "PublishPresenter", StringBuilderCache.release(sb2));
        PublishPresenter publishPresenter3 = (PublishPresenter) aObjectS293S0100000_50.l0;
        String strValueOf = String.valueOf(c1765850vwa.LIZIZ);
        String str = c1765850vwa.LIZLLL;
        publishPresenter3.getClass();
        PublishPresenter.LJFF(strValueOf, str, false);
    }
}
