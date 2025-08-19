package Y;

import X.AbstractC1826340xW9;
import X.C0QTW;
import X.C0R0P;
import X.C0R3F;
import X.C0RE2;
import X.C0RPQ;
import X.C0RSR;
import X.C0RSZ;
import X.C0RW5;
import X.C0RWB;
import X.C0RWC;
import X.C0RWD;
import X.C1339120kqJ;
import X.C1361520lQR;
import X.C1403205Ul;
import X.C1825320xUV;
import X.C1AM2;
import X.C1G59;
import X.C2274291DtI;
import X.C2383091IAm;
import X.C414260G6b;
import X.C414270G6c;
import X.C418520GMl;
import X.C533890Kq0;
import X.C682850Qjg;
import X.C691290QxI;
import X.C693000R0d;
import X.C693020R0f;
import X.C693630R2o;
import X.C693640R2p;
import X.C693780R3d;
import X.C698240RKh;
import X.C698360RKt;
import X.C699370ROq;
import X.C700330RSi;
import X.C701060RVd;
import X.C703670RcA;
import X.C703690RcC;
import X.C707800Rip;
import X.C707850Riu;
import X.InterfaceC1327120kWx;
import X.InterfaceC500110Jcc;
import X.InterfaceC678630Qcs;
import X.InterfaceC698250RKi;
import X.InterfaceC700400RSp;
import X.InterfaceC709010Rkm;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.creativex.recorder.filter.core.FilterLogicComponent;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.FetchDataState;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.choosemusic.activity.ChooseMusicActivity;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.ui.SearchFragment;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.framework.services.StickerTagChangeData;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.MiniAppLandingPageActivityV2;
import com.ss.android.ugc.aweme.music.choosemusic.ChooseMusicDResult;
import com.ss.android.ugc.aweme.music.model.ChooseMusicFinishEvent;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.poi.content.viewmodel.PoiToolBarViewModel;
import com.ss.android.ugc.aweme.property.EnableTopbarItemsAlignment;
import com.ss.android.ugc.aweme.shortvideo.ckbeauty.CkBeautyDataGlobalFetcherDelegate;
import com.ss.android.ugc.aweme.shortvideo.duet.DuetLayoutScene;
import com.ss.android.ugc.aweme.shortvideo.edit.MaxHeightScrollView;
import com.ss.android.ugc.aweme.shortvideo.scan.permission.ScanRecordPermissionStatus;
import com.ss.android.ugc.aweme.sticker.types.resolution.StickerPreviewResolutionHandler;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.toolbar.ToolbarViewModel;
import com.ss.android.ugc.aweme.tools.RecordingSpeed;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.component.preview.DraftPreviewScene;
import com.ss.android.ugc.aweme.tools.draftui.draftpreview.widgets.DraftReShootBarView;
import com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniChangeMaterialsConfig;
import com.ss.android.ugc.aweme.tools.live.sticker.model.LiveFavoriteCategoryEffectModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.story.EnhanceAddTextScene;
import com.ss.android.ugc.gamora.editor.toolbar.BirthdayBlessToolbarScene;
import com.ss.android.ugc.gamora.editor.toolbar.EditBottomBarScene;
import com.ss.android.ugc.gamora.editor.toolbar.EditTitlebarScene;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel;
import com.ss.android.ugc.gamora.editor.toolbar.StoryEditToolbarScene;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.OptimizeEditToolbarApiComponent;
import com.ss.android.ugc.gamora.editor.toolbar.optimize.config.ChangeMaterialsConfig;
import com.ss.android.ugc.tools.view.widget.BgAnimRadioGroup;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import java.io.File;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class AObjectS154S0100000_16 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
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
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onChanged$23(this, obj);
                break;
            case 24:
                onChanged$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onChanged$25(this, obj);
                break;
            case 26:
                onChanged$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onChanged$27(this, obj);
                break;
            case 28:
                onChanged$28(this, obj);
                break;
            case 29:
                onChanged$29(this, obj);
                break;
            case 30:
                onChanged$30(this, obj);
                break;
            case 31:
                onChanged$31(this, obj);
                break;
            case 32:
                onChanged$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onChanged$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onChanged$34(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                onChanged$35(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                onChanged$36(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                onChanged$37(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                onChanged$38(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                onChanged$39(this, obj);
                break;
            case 40:
                onChanged$40(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                onChanged$41(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                onChanged$42(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                onChanged$43(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                onChanged$44(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                onChanged$45(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                onChanged$46(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                onChanged$47(this, obj);
                break;
            case 48:
                onChanged$48(this, obj);
                break;
            case 49:
                onChanged$49(this, obj);
                break;
            case 50:
                onChanged$50(this, obj);
                break;
        }
    }

    public AObjectS154S0100000_16(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$0(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        FilterLogicComponent.A0((FilterLogicComponent) aObjectS154S0100000_16.l0, false, false, 4);
    }

    public static final void onChanged$1(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        FilterLogicComponent.A0((FilterLogicComponent) aObjectS154S0100000_16.l0, false, false, 4);
    }

    public static final void onChanged$21(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        if (((C0RW5) obj).LIZIZ != null) {
            ((C1825320xUV) aObjectS154S0100000_16.l0).getClass();
        }
    }

    public static final void onChanged$23(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        LiveDataWrapper<CategoryEffectModel> liveDataWrapper = (LiveDataWrapper) obj;
        if (liveDataWrapper != null) {
            ((C707800Rip) aObjectS154S0100000_16.l0).handleLoadResult(liveDataWrapper);
        }
    }

    public static final void onChanged$24(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        Activity activity = ((DraftPreviewScene) aObjectS154S0100000_16.l0).getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public static final void onChanged$34(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        View view = ((EnhanceAddTextScene) aObjectS154S0100000_16.l0).k;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public static final void onChanged$35(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        View view = ((EnhanceAddTextScene) aObjectS154S0100000_16.l0).k;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public static final void onChanged$36(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        View view = ((EnhanceAddTextScene) aObjectS154S0100000_16.l0).k;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public static final void onChanged$4(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        if (obj != null) {
            ((InterfaceC1327120kWx) aObjectS154S0100000_16.l0).render(obj);
        }
    }

    public static final void onChanged$46(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        ((C1361520lQR) aObjectS154S0100000_16.l0).LIZIZ((List) obj);
    }

    public static final void onChanged$10(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        Float f = (Float) obj;
        if (f != null) {
            C693000R0d c693000R0d = (C693000R0d) aObjectS154S0100000_16.l0;
            c693000R0d.getView().setAlpha(f.floatValue());
        }
    }

    public static final void onChanged$12(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        float fLIZ;
        Float f = (Float) obj;
        C693000R0d c693000R0d = (C693000R0d) aObjectS154S0100000_16.l0;
        if (f != null) {
            fLIZ = f.floatValue();
        } else {
            Activity activityRequireActivity = c693000R0d.requireActivity();
            Intrinsics.checkNotNullExpressionValue(activityRequireActivity, "requireActivity(...)");
            fLIZ = C693020R0f.LIZ(activityRequireActivity, 163.0f);
        }
        c693000R0d.f = fLIZ;
    }

    public static final void onChanged$13(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        Float f = (Float) obj;
        if (f != null) {
            C1AM2 c1am2 = (C1AM2) aObjectS154S0100000_16.l0;
            c1am2.getView().setAlpha(f.floatValue());
        }
    }

    public static final void onChanged$19(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            AbstractC1826340xW9 abstractC1826340xW9 = (AbstractC1826340xW9) aObjectS154S0100000_16.l0;
            if (bool.booleanValue()) {
                abstractC1826340xW9.D.onNext(C0RSR.LIZ);
            } else {
                abstractC1826340xW9.getClass();
            }
        }
    }

    public static final void onChanged$20(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        C693630R2o c693630R2o = (C693630R2o) obj;
        if (c693630R2o != null) {
            c693630R2o.checkHandled(new ALambdaS900S0100000_16((StickerCategoryFragment) aObjectS154S0100000_16.l0, 879));
        }
    }

    public static final void onChanged$25(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        AwemeDraft awemeDraft = (AwemeDraft) obj;
        DraftReShootBarView draftReShootBarView = ((DraftPreviewScene) aObjectS154S0100000_16.l0).g;
        if (draftReShootBarView != null) {
            draftReShootBarView.a = awemeDraft;
            draftReShootBarView.setVisibility(8);
        }
    }

    public static final void onChanged$27(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        Boolean bool = (Boolean) obj;
        C691290QxI c691290QxI = (C691290QxI) aObjectS154S0100000_16.l0;
        Intrinsics.checkNotNull(bool);
        c691290QxI.p = bool.booleanValue();
        ((C691290QxI) aObjectS154S0100000_16.l0).LJIILLIIL(true);
    }

    public static final void onChanged$28(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        ((InfiniChangeMaterialsConfig) aObjectS154S0100000_16.l0).LIZJ(!((Boolean) obj).booleanValue() ? 1 : 0, true);
    }

    public static final void onChanged$30(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        InterfaceC500110Jcc interfaceC500110Jcc;
        StickerTagChangeData stickerTagChangeData = (StickerTagChangeData) obj;
        if (stickerTagChangeData != null && (interfaceC500110Jcc = (InterfaceC500110Jcc) aObjectS154S0100000_16.l0) != null) {
            String tabName = stickerTagChangeData.getTabName();
            stickerTagChangeData.getTabKey();
            ((C701060RVd) interfaceC500110Jcc).LIZ.onTabChanged(tabName);
        }
    }

    public static final void onChanged$33(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        View view;
        if (((Pair) obj).getFirst() != null && (view = ((EnhanceAddTextScene) aObjectS154S0100000_16.l0).k) != null) {
            view.setVisibility(8);
        }
    }

    public static final void onChanged$38(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        int i;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            C693780R3d c693780R3d = (C693780R3d) aObjectS154S0100000_16.l0;
            boolean zBooleanValue = bool.booleanValue();
            View view = c693780R3d.LIZ;
            if (zBooleanValue) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
    }

    public static final void onChanged$39(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        String str = (String) obj;
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) ((BirthdayBlessToolbarScene) aObjectS154S0100000_16.l0).findViewById(R.id.mnq);
        if (simpleDraweeView != null) {
            simpleDraweeView.setImageURI(Uri.fromFile(new File(str)));
        }
    }

    public static final void onChanged$44(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        ((ChangeMaterialsConfig) aObjectS154S0100000_16.l0).LIZJ(!((Boolean) obj).booleanValue() ? 1 : 0, true);
    }

    public static final void onChanged$49(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        Task.call(new ACallableS112S0200000_16((C699370ROq) aObjectS154S0100000_16.l0, (C0RPQ) obj, 10), ThreadPoolHelper.getIOExecutor());
    }

    public static final void onChanged$5(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        String str = (String) obj;
        TextView textView = ((MiniAppLandingPageActivityV2) aObjectS154S0100000_16.l0).f11255m;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchHint");
            textView = null;
        }
        textView.setHint(str);
    }

    public static final void onChanged$6(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        ((EditToolbarViewModel) ((C0R3F) aObjectS154S0100000_16.l0).z0()).Zk1(((Boolean) ((Triple) obj).getFirst()).booleanValue());
    }

    public static final void onChanged$7(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        ((PoiToolBarViewModel) ((C693640R2p) aObjectS154S0100000_16.l0).z0()).Yk1(((Boolean) ((Triple) obj).getFirst()).booleanValue());
    }

    public static final void onChanged$11(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        RecordingSpeed recordingSpeed = (RecordingSpeed) obj;
        if (recordingSpeed != null) {
            C693000R0d c693000R0d = (C693000R0d) aObjectS154S0100000_16.l0;
            c693000R0d.g = recordingSpeed;
            BgAnimRadioGroup bgAnimRadioGroup = c693000R0d.b;
            if (bgAnimRadioGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("speedView");
                bgAnimRadioGroup = null;
            }
            int i = C682850Qjg.LIZ[recordingSpeed.ordinal()];
            int i2 = 1;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        i2 = -1;
                    } else {
                        i2 = 2;
                    }
                }
            } else {
                i2 = 0;
            }
            bgAnimRadioGroup.setCurrentItem(i2);
        }
    }

    public static final void onChanged$14(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        C533890Kq0 c533890Kq0 = (C533890Kq0) obj;
        if (c533890Kq0 != null && c533890Kq0.LIZ == 20 && c533890Kq0.LIZIZ == 16176) {
            DuetLayoutScene duetLayoutScene = (DuetLayoutScene) aObjectS154S0100000_16.l0;
            duetLayoutScene.e = c533890Kq0.LIZJ;
            InterfaceC700400RSp interfaceC700400RSpLLJJJIL = duetLayoutScene.LLJJJIL();
            int i = 2;
            if (c533890Kq0.LIZJ == 2) {
                i = 1;
            }
            interfaceC700400RSpLLJJJIL.Nd0(i);
        }
    }

    public static final void onChanged$15(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        if (obj != ScanRecordPermissionStatus.REQUEST_PERMISSION) {
            if (!((C2383091IAm) aObjectS154S0100000_16.l0).u0().BK()) {
                ((C2383091IAm) aObjectS154S0100000_16.l0).z0();
            }
            ((C2383091IAm) aObjectS154S0100000_16.l0).u0().L50().removeObserver(aObjectS154S0100000_16);
        }
    }

    public static final void onChanged$16(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        Boolean bool = (Boolean) obj;
        if (((C703670RcA) aObjectS154S0100000_16.l0).n4 != null && bool.booleanValue()) {
            C703690RcC c703690RcC = ((C703670RcA) aObjectS154S0100000_16.l0).n4;
            FilterBean filterBean = c703690RcC.LIZJ;
            if (filterBean != null) {
                c703690RcC.LJJI(filterBean, c703690RcC.LIZLLL);
            }
            ((C703670RcA) aObjectS154S0100000_16.l0).J4.removeObserver(aObjectS154S0100000_16);
        }
    }

    public static final void onChanged$18(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        StickerTagChangeData stickerTagChangeData = (StickerTagChangeData) obj;
        if (stickerTagChangeData != null) {
            C418520GMl c418520GMl = C418520GMl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StickerTabChanged to:");
            sb.append(stickerTagChangeData.getTabKey());
            C1G59.LJIILJJIL(c418520GMl, "StickerResolution", StringBuilderCache.release(sb));
            ((StickerPreviewResolutionHandler) aObjectS154S0100000_16.l0).f = stickerTagChangeData.getTabKey();
        }
    }

    public static final void onChanged$2(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        android.util.Pair pair = (android.util.Pair) obj;
        if (pair != null) {
            ChooseMusicActivity chooseMusicActivity = (ChooseMusicActivity) aObjectS154S0100000_16.l0;
            Intent intent = new Intent();
            intent.putExtra(ChooseMusicDResult.class.getName(), (Serializable) pair.first);
            chooseMusicActivity.setResult(-1, intent);
            if (((Boolean) pair.second).booleanValue()) {
                EventBusWrapper.post(new ChooseMusicFinishEvent());
                chooseMusicActivity.finish();
            }
        }
    }

    public static final void onChanged$26(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        ((C0QTW) aObjectS154S0100000_16.l0).d = ((List) obj).size();
        C0QTW c0qtw = (C0QTW) aObjectS154S0100000_16.l0;
        C1403205Ul c1403205Ul = c0qtw.c;
        if (c1403205Ul != null) {
            String string = c0qtw.b.getString(R.string.__res_0x7f113ea9, Integer.valueOf(c0qtw.d));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            c1403205Ul.setNextBtnText(string);
        }
    }

    public static final void onChanged$3(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        ViewGroup viewGroup;
        if (((Boolean) obj).booleanValue()) {
            SearchFragment searchFragment = (SearchFragment) aObjectS154S0100000_16.l0;
            if (searchFragment.s == null) {
                View view = searchFragment.getView();
                if (view != null) {
                    viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xci);
                } else {
                    viewGroup = null;
                }
                searchFragment.s = viewGroup;
            }
            ViewGroup viewGroup2 = ((SearchFragment) aObjectS154S0100000_16.l0).s;
            if (viewGroup2 != null) {
                viewGroup2.setImportantForAccessibility(4);
                return;
            }
            return;
        }
        ViewGroup viewGroup3 = ((SearchFragment) aObjectS154S0100000_16.l0).s;
        if (viewGroup3 == null) {
            return;
        }
        viewGroup3.setImportantForAccessibility(1);
    }

    public static final void onChanged$32(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Integer num = (Integer) obj;
        if (num != null) {
            EnhanceAddTextScene enhanceAddTextScene = (EnhanceAddTextScene) aObjectS154S0100000_16.l0;
            int iIntValue = num.intValue();
            View view = enhanceAddTextScene.g;
            ViewGroup.LayoutParams layoutParams = null;
            if (view != null) {
                layoutParams = view.getLayoutParams();
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.height = iIntValue + ((int) UIUtils.dip2Px(enhanceAddTextScene.getActivity(), 32.0f));
                View view2 = enhanceAddTextScene.g;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
                }
            }
        }
    }

    public static final void onChanged$40(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Integer num = (Integer) obj;
        if (num != null) {
            RelativeLayout relativeLayout = ((EditBottomBarScene) aObjectS154S0100000_16.l0).e;
            RelativeLayout relativeLayout2 = null;
            if (relativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
                relativeLayout = null;
            }
            ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                EditBottomBarScene editBottomBarScene = (EditBottomBarScene) aObjectS154S0100000_16.l0;
                marginLayoutParams.height = num.intValue();
                RelativeLayout relativeLayout3 = editBottomBarScene.e;
                if (relativeLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomLayout");
                } else {
                    relativeLayout2 = relativeLayout3;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout2, marginLayoutParams);
            }
        }
    }

    public static final void onChanged$42(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        ToolbarViewModel toolbarViewModel;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            ((ToolbarViewModel) ((OptimizeEditToolbarApiComponent) aObjectS154S0100000_16.l0).z0()).j.setValue(bool);
            JediViewModel jediViewModelZ0 = ((OptimizeEditToolbarApiComponent) aObjectS154S0100000_16.l0).z0();
            if ((jediViewModelZ0 instanceof ToolbarViewModel) && (toolbarViewModel = (ToolbarViewModel) jediViewModelZ0) != null) {
                toolbarViewModel.Zk1(bool.booleanValue());
            }
        }
    }

    public static final void onChanged$45(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Integer num = (Integer) obj;
        if (num != null) {
            ConstraintLayout constraintLayout = ((EditTitlebarScene) aObjectS154S0100000_16.l0).c;
            ConstraintLayout constraintLayout2 = null;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleLayout");
                constraintLayout = null;
            }
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                EditTitlebarScene editTitlebarScene = (EditTitlebarScene) aObjectS154S0100000_16.l0;
                marginLayoutParams.topMargin = num.intValue();
                ConstraintLayout constraintLayout3 = editTitlebarScene.c;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleLayout");
                } else {
                    constraintLayout2 = constraintLayout3;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, marginLayoutParams);
            }
        }
    }

    public static final void onChanged$47(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        Task.call(new ACallableS403S0100000_16((C699370ROq) aObjectS154S0100000_16.l0, 21), ThreadPoolHelper.getIOExecutor()).continueWith(new AContinuationS302S0200000_16((C699370ROq) aObjectS154S0100000_16.l0, (C0RPQ) obj, 2), ThreadPoolHelper.getIOExecutor());
    }

    public static final void onChanged$48(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        Task.call(new ACallableS403S0100000_16((C699370ROq) aObjectS154S0100000_16.l0, 22), ThreadPoolHelper.getIOExecutor()).continueWith(new AContinuationS665S0100000_16((C0RPQ) obj, 9), Task.UI_THREAD_EXECUTOR);
    }

    public static final void onChanged$50(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        int i;
        List<Effect> list = (List) obj;
        C0RWB c0rwb = (C0RWB) aObjectS154S0100000_16.l0;
        C0RWC c0rwc = c0rwb.h;
        if (c0rwc != null) {
            C700330RSi c700330RSi = c0rwb.j;
            if (c700330RSi != null) {
                i = c700330RSi.LIZIZ;
            } else {
                i = -1;
            }
            c0rwc.LJFF = list;
            C0RWD c0rwd = c0rwc.LIZIZ;
            c0rwd.a = list;
            c0rwd.c = i;
            c0rwd.notifyDataSetChanged();
            c0rwd.e = false;
        }
    }

    public static final void onChanged$8(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Integer num = (Integer) obj;
        if (num != null) {
            ConstraintLayout constraintLayout = ((C0R0P) aObjectS154S0100000_16.l0).b;
            ConstraintLayout constraintLayout2 = null;
            if (constraintLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("titleLayout");
                constraintLayout = null;
            }
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                C0R0P c0r0p = (C0R0P) aObjectS154S0100000_16.l0;
                marginLayoutParams.topMargin = num.intValue();
                ConstraintLayout constraintLayout3 = c0r0p.b;
                if (constraintLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleLayout");
                } else {
                    constraintLayout2 = constraintLayout3;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout2, marginLayoutParams);
            }
        }
    }

    public static final void onChanged$22(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        if (liveDataWrapper != null) {
            C0RSZ c0rsz = (C0RSZ) aObjectS154S0100000_16.l0;
            LiveDataWrapper.STATUS status = liveDataWrapper.LIZIZ;
            if (status != null) {
                int i = C414260G6b.LIZ[status.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            c0rsz.h.setValue(CommonUiState.LOADING);
                            return;
                        }
                        return;
                    }
                    c0rsz.h.setValue(CommonUiState.ERROR);
                    return;
                }
                c0rsz.h.setValue(CommonUiState.NONE);
                c0rsz.Yk1();
                c0rsz.c.LIZ(System.currentTimeMillis() - c0rsz.d);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$29(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        CategoryEffectModel categoryEffectModel;
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        if (liveDataWrapper != null) {
            C707850Riu c707850Riu = (C707850Riu) aObjectS154S0100000_16.l0;
            LiveDataWrapper.STATUS status = liveDataWrapper.LIZIZ;
            if (status != null) {
                int i = C414270G6c.LIZ[status.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            c707850Riu.i.setValue(CommonUiState.ERROR);
                            return;
                        }
                        return;
                    }
                    M m2 = liveDataWrapper.LIZ;
                    if ((m2 instanceof LiveFavoriteCategoryEffectModel) && (categoryEffectModel = (CategoryEffectModel) m2) != null) {
                        List<Effect> effects = categoryEffectModel.getEffects();
                        if (effects != null && !effects.isEmpty()) {
                            c707850Riu.i.setValue(CommonUiState.NONE);
                        } else {
                            c707850Riu.i.setValue(CommonUiState.EMPTY);
                            effects = CollectionsKt__CollectionsKt.emptyList();
                        }
                        c707850Riu.n.setValue(categoryEffectModel);
                        ((InterfaceC709010Rkm) c707850Riu.l.getValue()).LIZ(0, effects);
                        c707850Riu.getListDataInternal().setValue(effects);
                        return;
                    }
                    c707850Riu.i.setValue(CommonUiState.ERROR);
                    return;
                }
                c707850Riu.i.setValue(CommonUiState.LOADING);
            }
        }
    }

    public static final void onChanged$31(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        Integer num = (Integer) obj;
        if (num != null) {
            EnhanceAddTextScene enhanceAddTextScene = (EnhanceAddTextScene) aObjectS154S0100000_16.l0;
            int iIntValue = num.intValue();
            View view = enhanceAddTextScene.f;
            ViewGroup.LayoutParams layoutParams2 = null;
            if (view != null) {
                layoutParams = view.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams2.topMargin = iIntValue;
                View view2 = enhanceAddTextScene.f;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams2);
                }
            }
            View view3 = enhanceAddTextScene.h;
            if (view3 != null) {
                layoutParams2 = view3.getLayoutParams();
            }
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams.topMargin = iIntValue;
                View view4 = enhanceAddTextScene.h;
                if (view4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, marginLayoutParams);
                }
            }
        }
    }

    public static final void onChanged$41(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        int i;
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            ViewGroup viewGroupLLJLIL = ((EditTitlebarScene) aObjectS154S0100000_16.l0).LLJLIL();
            int i2 = 0;
            if (bool.booleanValue()) {
                i = 0;
            } else {
                i = 8;
            }
            viewGroupLLJLIL.setVisibility(i);
            ConstraintLayout constraintLayout = ((EditTitlebarScene) aObjectS154S0100000_16.l0).n;
            if (constraintLayout != null) {
                if (!bool.booleanValue()) {
                    i2 = 8;
                }
                constraintLayout.setVisibility(i2);
            }
            EditTitlebarScene editTitlebarScene = (EditTitlebarScene) aObjectS154S0100000_16.l0;
            boolean zBooleanValue = bool.booleanValue();
            if (editTitlebarScene.LLJZIJLIL()) {
                if (zBooleanValue) {
                    ((InterfaceC678630Qcs) editTitlebarScene.B.getValue()).XO();
                }
                ViewGroup viewGroup = editTitlebarScene.o;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
            }
        }
    }

    public static final void onChanged$43(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        float f;
        if (((Integer) obj) != null) {
            float f2 = 0.0f;
            if (C0RE2.LIZ()) {
                f = 84.0f;
            } else {
                f = 0.0f;
            }
            ((OptimizeEditToolbarApiComponent) aObjectS154S0100000_16.l0).l.LLJLIL(UnitUtils.dp2px(UIUtils.px2dip(((OptimizeEditToolbarApiComponent) aObjectS154S0100000_16.l0).n, r5.intValue()) + f));
            if (EnableTopbarItemsAlignment.LIZ()) {
                f2 = 4.0f;
            }
            OptimizeEditToolbarApiComponent optimizeEditToolbarApiComponent = (OptimizeEditToolbarApiComponent) aObjectS154S0100000_16.l0;
            optimizeEditToolbarApiComponent.l.LLJZIJLIL((int) UIUtils.dip2Px(C2274291DtI.LJFF(optimizeEditToolbarApiComponent), f2), true);
        }
    }

    public static final void onChanged$37(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        float f;
        if (((Integer) obj) != null) {
            MaxHeightScrollView maxHeightScrollView = (MaxHeightScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(((StoryEditToolbarScene) aObjectS154S0100000_16.l0).LLJLIL(), R.id.wyw);
            if (C0RE2.LIZ()) {
                f = 84.0f;
            } else {
                f = 0.0f;
            }
            float fPx2dip = ((((UIUtils.px2dip(((StoryEditToolbarScene) aObjectS154S0100000_16.l0).getActivity(), UIUtils.getScreenHeight(((StoryEditToolbarScene) aObjectS154S0100000_16.l0).getActivity())) - UIUtils.px2dip(((StoryEditToolbarScene) aObjectS154S0100000_16.l0).getActivity(), r7.intValue())) - 28.5f) - 56.0f) - 12.0f) - f;
            float f2 = (((fPx2dip - 20.0f) / 60.0f) * 60.0f) + 20.0f;
            if (((StoryEditToolbarScene) aObjectS154S0100000_16.l0).getActivity() != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("maxHeightFromScreenDp: ");
                sb.append(fPx2dip);
                sb.append(", realMaxHeightDp: ");
                sb.append(f2);
                StringBuilderCache.release(sb);
            }
            if (maxHeightScrollView != null) {
                maxHeightScrollView.setMaxHeightDp((int) f2);
            }
        }
    }

    public static final void onChanged$9(AObjectS154S0100000_16 aObjectS154S0100000_16, Object obj) {
        C698360RKt c698360RKt;
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Map<String, String> map = CkBeautyDataGlobalFetcherDelegate.LIZJ;
        if (map != null) {
            ((InterfaceC698250RKi) aObjectS154S0100000_16.l0).LIZIZ(map);
        }
        int i = C698240RKh.LIZ[((FetchDataState) it.getFirst()).ordinal()];
        boolean z = true;
        if (i != 1) {
            if (i != 2 && i != 3) {
                return;
            }
            ((InterfaceC698250RKi) aObjectS154S0100000_16.l0).onError(String.valueOf(it.getFirst()));
            C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("queryBeautyData error state:");
            sb.append(it.getFirst());
            sb.append(", msg=");
            sb.append(it.getSecond());
            C1G59.LJII(c1339120kqJ, "PreFetchBeautyData", StringBuilderCache.release(sb));
            CkBeautyDataGlobalFetcherDelegate.LIZLLL.removeObserver(aObjectS154S0100000_16);
            return;
        }
        Object second = it.getSecond();
        if ((second instanceof C698360RKt) && (c698360RKt = (C698360RKt) second) != null) {
            ((InterfaceC698250RKi) aObjectS154S0100000_16.l0).LIZ(c698360RKt);
        } else {
            ((InterfaceC698250RKi) aObjectS154S0100000_16.l0).onError("success but data is null");
        }
        C1339120kqJ c1339120kqJ2 = C1339120kqJ.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("queryBeautyData success data:");
        if (it.getSecond() == null) {
            z = false;
        }
        sb2.append(z);
        C1G59.LJIILJJIL(c1339120kqJ2, "PreFetchBeautyData", StringBuilderCache.release(sb2));
        CkBeautyDataGlobalFetcherDelegate.LIZLLL.removeObserver(aObjectS154S0100000_16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x030c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$17(Y.AObjectS154S0100000_16 r15, java.lang.Object r16) {
        /*
            Method dump skipped, instructions count: 921
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS154S0100000_16.onChanged$17(Y.AObjectS154S0100000_16, java.lang.Object):void");
    }
}
