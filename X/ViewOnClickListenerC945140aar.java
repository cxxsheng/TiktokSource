package X;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.cover.AutoCoverChooserFragment;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.IEntranceContext;
import com.bytedance.android.live.room.ILiveSDKService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class ViewOnClickListenerC945140aar implements View.OnClickListener, IEntranceContext {
    public static int o = 1;
    public static int p = 1;
    public static int q = 750;
    public static int r = 750;
    public final HSImageView a;
    public final TextView b;
    public final Fragment c;
    public C0Q7I d;
    public String e;
    public final CompositeDisposable f;
    public LiveMode g;
    public C945150aas h;
    public final StartLiveViewModel i;
    public final int j;
    public final int k;
    public final AutoCoverChooserFragment l;

    /* renamed from: m, reason: collision with root package name */
    public final PreviewWidgetContext f2747m;
    public int n;

    @Override // com.bytedance.android.live.room.IEntranceContext
    public final boolean isPreviewScene() {
        return true;
    }

    public final void LJII() {
        if (this.e == null) {
            ((C1480900oWz) this.d).LJIJI();
        }
    }

    @Override // com.bytedance.android.live.room.IEntranceContext
    public final String getLiveType() {
        LiveMode value;
        PreviewWidgetContext previewWidgetContext = this.f2747m;
        if (previewWidgetContext != null) {
            value = previewWidgetContext.gl1().getValue();
        } else {
            value = LiveMode.VIDEO;
        }
        return C0C7G.LIZ(value);
    }

    public final void LIZ() {
        StartLiveViewModel startLiveViewModel = this.i;
        if (startLiveViewModel != null && startLiveViewModel.gl1().getValue() != null) {
            int iIntValue = this.i.gl1().getValue().intValue();
            if (iIntValue != 0) {
                if (iIntValue != 1) {
                    LIZIZ(1.0f, this.j, C1621630sBy.LJJIII(R.string.__res_0x7f11a0a1));
                    return;
                } else {
                    LIZIZ(1.0f, this.j, C1621630sBy.LJJIII(R.string.__res_0x7f11a0a2));
                    return;
                }
            }
            LIZIZ(1.0f, this.j, C1621630sBy.LJJIII(R.string.__res_0x7f11ab65));
        }
    }

    public final void LIZJ() {
        StartLiveViewModel startLiveViewModel;
        if (this.c.getContext() != null && this.c.getActivity() != null && (startLiveViewModel = this.i) != null && startLiveViewModel.yl1().getValue() != null && this.i.yl1().getValue().longValue() == 1) {
            LJIIIIZZ(this.i.yl1().getValue().longValue());
        }
    }

    public static C945150aas LJ(ImageModel imageModel) {
        if (imageModel == null) {
            return null;
        }
        C945150aas c945150aas = new C945150aas();
        c945150aas.LIZJ(imageModel.mUri);
        c945150aas.LIZLLL(imageModel.mUrls);
        return c945150aas;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZLLL(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC945140aar.class.getName());
            LIZLLL(this, view);
        }
    }

    public final void LJIIIIZZ(long j) {
        LiveMode liveMode = this.g;
        if (liveMode == null) {
            return;
        }
        int i = C04R0.LIZ[liveMode.ordinal()];
        if (i != 1 && i != 2) {
            LIZ();
        } else if (j == 1) {
            LIZIZ(0.75f, this.k, C1621630sBy.LJJIII(R.string.__res_0x7f1190c0));
        } else {
            LIZ();
        }
    }

    public final void LJI(Throwable th) {
        String strLJJIII;
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            strLJJIII = apiServerException.getPrompt();
            if (TextUtils.isEmpty(strLJJIII)) {
                strLJJIII = apiServerException.getErrorMsg();
            }
        } else {
            strLJJIII = null;
        }
        if (TextUtils.isEmpty(strLJJIII)) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aa34);
        }
        this.e = null;
        ActivityResultCaller activityResultCaller = this.c;
        if (!(activityResultCaller instanceof InterfaceC945170aau) || !((InterfaceC945170aau) activityResultCaller).isViewValidforCover()) {
            return;
        }
        ((C1480900oWz) this.d).LIZIZ();
        C1478810oTc.LIZIZ(this.c.getContext(), strLJJIII);
    }

    public static void LIZLLL(ViewOnClickListenerC945140aar viewOnClickListenerC945140aar, View view) throws JSONException {
        String simpleName;
        int id;
        RoomCreateInfo value;
        String strLIZIZ;
        LiveMode value2;
        viewOnClickListenerC945140aar.getClass();
        if (view != null && (((id = view.getId()) == R.id.o3n || id == R.id._2lk_res_0x7f0ab9df) && (value = viewOnClickListenerC945140aar.f2747m.kl1().getValue()) != null)) {
            C261070A4w c261070A4w = value.V;
            if (c261070A4w != null && c261070A4w.b && !TextUtils.isEmpty(c261070A4w.d)) {
                ToastUtil.centerToast(value.V.d);
            } else {
                StartLiveViewModel startLiveViewModel = viewOnClickListenerC945140aar.i;
                if (startLiveViewModel != null) {
                    startLiveViewModel.Ql1().setValue(Boolean.FALSE);
                }
                LiveMode liveMode = viewOnClickListenerC945140aar.g;
                if (liveMode != LiveMode.THIRD_PARTY && liveMode != LiveMode.SCREEN_RECORD) {
                    viewOnClickListenerC945140aar.LJII();
                } else {
                    AutoCoverChooserFragment autoCoverChooserFragment = viewOnClickListenerC945140aar.l;
                    if (autoCoverChooserFragment != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(autoCoverChooserFragment);
                    }
                }
                C945180aav.LIZ(viewOnClickListenerC945140aar.g, "live_preview_cover");
                HashMap map = new HashMap();
                map.put("live_type", C1444670naY.LIZJ(viewOnClickListenerC945140aar.g));
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                C274780Aj3 c274780Aj3 = new C274780Aj3();
                c274780Aj3.LJFF = "click";
                c274780Aj3.LIZ = "live";
                c274780Aj3.LIZIZ = "live_take_page";
                iLiveLoggerLIZLLL.sendLog("cover_modify_click", map, c274780Aj3);
                if (viewOnClickListenerC945140aar.i != null && (value2 = viewOnClickListenerC945140aar.f2747m.gl1().getValue()) != null) {
                    strLIZIZ = C1445270nbW.LIZIZ(value2);
                } else {
                    strLIZIZ = "";
                }
                HashMap map2 = new HashMap();
                map2.put("enter_from", strLIZIZ);
                C2359291HGy.LIZLLL().sendLog("livesdk_upload_cover_click", map2, new Object[0]);
                C936910aNa.LJIIIIZZ("ttlive_upload_cover_start", 0, new JSONObject());
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC945140aar.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.LiveNewCoverController", "com_bytedance_android_live_broadcast_widget_LiveNewCoverController_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZIZ(float f, int i, String str) {
        this.b.setText(str);
        this.b.setAlpha(f);
        this.b.setTextSize(1, i);
    }

    public final void LJFF(int i, ImageModel imageModel, boolean z) {
        LiveMode liveMode = this.g;
        LiveMode liveMode2 = LiveMode.MEDIA;
        if (liveMode == liveMode2) {
            this.a.setBackgroundResource(R.drawable.__res_0x7f0865ff);
        } else {
            this.a.setBackgroundResource(R.drawable.__res_0x7f0865fe);
        }
        if (i != 0) {
            if (i != 1) {
                this.b.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a0a1));
                this.b.setAlpha(0.64f);
            } else {
                this.b.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a0a2));
                this.b.setAlpha(1.0f);
                ImageLoader.LJI(this.a, imageModel, C1621630sBy.LIZJ(120.0f), C1621630sBy.LIZJ(120.0f));
                AutoCoverChooserFragment autoCoverChooserFragment = this.l;
                if (autoCoverChooserFragment != null) {
                    autoCoverChooserFragment.updateCoverImage(imageModel);
                }
            }
        } else {
            this.b.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11ab65));
            this.b.setAlpha(1.0f);
            ImageLoader.LJI(this.a, imageModel, C1621630sBy.LIZJ(120.0f), C1621630sBy.LIZJ(120.0f));
            AutoCoverChooserFragment autoCoverChooserFragment2 = this.l;
            if (autoCoverChooserFragment2 != null) {
                autoCoverChooserFragment2.updateCoverImage(imageModel);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleRemoteCover: status:");
        sb.append(i);
        ALogger.d("LiveNewCoverController", StringBuilderCache.release(sb));
        if (imageModel != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleRemoteCover: cover:");
            sb2.append(imageModel);
            ALogger.d("LiveNewCoverController", StringBuilderCache.release(sb2));
            this.h = LJ(imageModel);
        }
        StartLiveViewModel startLiveViewModel = this.i;
        if (startLiveViewModel != null && this.h != null) {
            startLiveViewModel.gl1().setValue(Integer.valueOf(i));
            this.i.fl1().setValue(this.h);
        }
        if (z) {
            IUser currentUser = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser();
            if (currentUser instanceof User) {
                this.b.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a0a2));
                ImageLoader.LJI(this.a, currentUser.getAvatarLarge(), C1621630sBy.LIZJ(120.0f), C1621630sBy.LIZJ(120.0f));
                if (this.i != null) {
                    this.h = LJ(currentUser.getAvatarLarge());
                    this.i.gl1().setValue(Integer.valueOf(i));
                    if (this.h != null) {
                        this.i.fl1().setValue(this.h);
                    }
                }
                AutoCoverChooserFragment autoCoverChooserFragment3 = this.l;
                if (autoCoverChooserFragment3 != null) {
                    autoCoverChooserFragment3.updateCoverImage(currentUser.getAvatarThumb());
                }
                this.h = LJ(currentUser.getAvatarThumb());
            }
        } else if (imageModel == null) {
            this.b.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a0a1));
            this.a.setScaleType(ImageView.ScaleType.FIT_XY);
            GenericDraweeHierarchy hierarchy = this.a.getHierarchy();
            if (hierarchy != null) {
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
                this.a.setHierarchy(hierarchy);
            }
            if (this.g == liveMode2) {
                this.a.setBackgroundResource(R.drawable.__res_0x7f0865ff);
            } else {
                this.a.setBackgroundResource(R.drawable.__res_0x7f0865fe);
            }
        }
        C945160aat c945160aat = new C945160aat();
        c945160aat.LIZ = 2;
        RxBus.LIZJ().LIZ(c945160aat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ViewOnClickListenerC945140aar(View view, Fragment fragment, StartLiveViewModel startLiveViewModel, int i, int i2) {
        ResizeOptions resizeOptions;
        int iLJIIIIZZ = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070cfa);
        int iLJIIIIZZ2 = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070cfb);
        this.f = new CompositeDisposable();
        this.j = 10;
        this.k = 8;
        PreviewWidgetContext.H.getClass();
        this.f2747m = C303170Bnk.LIZ();
        this.n = -1;
        o = iLJIIIIZZ;
        p = iLJIIIIZZ2;
        q = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070cfc);
        r = C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070cfd);
        this.c = fragment;
        this.i = startLiveViewModel;
        HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o3n);
        this.a = hSImageView;
        hSImageView.setImageResource(R.drawable.__res_0x7f086531);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, this);
        this.j = i2;
        this.k = i;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2lk_res_0x7f0ab9df);
        this.b = textView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        LiveAccessibilityHelper.LIZ(hSImageView, C1621630sBy.LJJIII(R.string.__res_0x7f119193));
        AutoCoverChooserFragment autoCoverChooserFragmentNewInstance = AutoCoverChooserFragment.newInstance(fragment.getContext(), startLiveViewModel, this);
        this.l = autoCoverChooserFragmentNewInstance;
        C0Q7I c0q7iCreateImagePicker = ((ILiveSDKService) ServiceManager.getService(ILiveSDKService.class)).createImagePicker(fragment.getActivity(), fragment, "cover", o, p, q, r, new C945110aao(this), this, null);
        this.d = c0q7iCreateImagePicker;
        C1480900oWz c1480900oWz = (C1480900oWz) c0q7iCreateImagePicker;
        c1480900oWz.LJIL = "live_take_page";
        c1480900oWz.LJIILIIL = new InterfaceC945220aaz() { // from class: X.0aap
            @Override // X.InterfaceC945220aaz
            public final void onClick(int i3) {
                String str;
                String str2;
                ViewOnClickListenerC945140aar viewOnClickListenerC945140aar = this.LIZ;
                viewOnClickListenerC945140aar.n = i3;
                LiveMode liveMode = viewOnClickListenerC945140aar.g;
                if (i3 != 0) {
                    if (i3 != 1) {
                        str = "error method";
                        if (i3 != 1) {
                            str2 = "error selected way";
                        }
                    } else {
                        str = "camera";
                    }
                    str2 = "picture_is_selected_from_camera";
                } else {
                    str = UGCMonitor.TYPE_PHOTO;
                    str2 = "picture_is_selected_from_gallery";
                }
                C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_REPLACE_COVER_METHOD, null, liveMode, null);
                c944660aa5LIZJ.LJIILIIL(0);
                c944660aa5LIZJ.LIZJ(str);
                c944660aa5LIZJ.LJIIIIZZ(str, str2);
                c944660aa5LIZJ.LIZ().LIZ();
            }
        };
        if ((fragment instanceof InterfaceC945170aau) && ((InterfaceC945170aau) fragment).isViewValidforCover()) {
            textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a0a2));
            textView.setAlpha(0.64f);
            if (startLiveViewModel != null && startLiveViewModel.fl1().getValue() != null) {
                if (startLiveViewModel.fl1().getValue().LIZJ != null) {
                    C945150aas value = startLiveViewModel.fl1().getValue();
                    String strRelease = value.LIZJ;
                    int iLIZJ = C1621630sBy.LIZJ(120.0f);
                    int iLIZJ2 = C1621630sBy.LIZJ(120.0f);
                    TransmitHandler transmitHandler = ImageLoader.LIZ;
                    if (!TextUtils.isEmpty(strRelease)) {
                        if (!strRelease.startsWith("file://")) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("file://");
                            sb.append(strRelease);
                            strRelease = StringBuilderCache.release(sb);
                        }
                        if (iLIZJ > 0 && iLIZJ2 > 0) {
                            resizeOptions = new ResizeOptions(iLIZJ, iLIZJ2);
                        } else {
                            resizeOptions = null;
                        }
                        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(strRelease));
                        if (resizeOptions != null) {
                            imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
                        }
                        hSImageView.setImageURI(imageRequestBuilderNewBuilderWithSource.build().getSourceUri());
                    }
                    if (autoCoverChooserFragmentNewInstance != null) {
                        autoCoverChooserFragmentNewInstance.updateCoverSdcardImage(value.LIZJ);
                        return;
                    }
                    return;
                }
                List<String> listLIZIZ = startLiveViewModel.fl1().getValue().LIZIZ();
                if (listLIZIZ == null || listLIZIZ.isEmpty()) {
                    return;
                }
                LiveImageUtils.LJIIL(hSImageView, ImageModel.genBy(listLIZIZ.get(0)), hSImageView.getMeasuredWidth(), hSImageView.getMeasuredHeight());
            }
        }
    }
}
