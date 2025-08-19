package X;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.activity.result.ActivityResultCaller;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.BroadcastUserApi;
import com.bytedance.android.live.broadcast.cover.AutoCoverChooserFragment;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IThemeShowArea;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.mime.MultipartTypedOutput;
import com.bytedance.retrofit2.mime.TypedFile;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aao, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945110aao implements InterfaceC1480980oX7 {
    public final /* synthetic */ ViewOnClickListenerC945140aar a;

    @Override // X.InterfaceC1480980oX7
    public final void onCanceled() {
    }

    @Override // X.InterfaceC1480980oX7
    public final /* synthetic */ void onCustomEmojiPicked(String str, int i) {
    }

    @Override // X.InterfaceC1480980oX7
    public final /* synthetic */ void onCustomPanelPicked(String str, String str2, String str3) {
    }

    @Override // X.InterfaceC1480980oX7
    public final /* synthetic */ void onError(String str) {
    }

    @Override // X.InterfaceC1480980oX7
    public final /* synthetic */ void onVipEmojiTemplatePicked(Drawable drawable, String str) {
    }

    public C945110aao(ViewOnClickListenerC945140aar viewOnClickListenerC945140aar) {
        this.a = viewOnClickListenerC945140aar;
    }

    @Override // X.InterfaceC1480980oX7
    public final void onPicked(final String str, String str2, IThemeShowArea iThemeShowArea, C0QAJ c0qaj, int i) throws Throwable {
        String str3;
        String str4;
        ((C1480900oWz) this.a.d).LJIJJ();
        ViewOnClickListenerC945140aar viewOnClickListenerC945140aar = this.a;
        LiveMode liveMode = viewOnClickListenerC945140aar.g;
        int i2 = viewOnClickListenerC945140aar.n;
        viewOnClickListenerC945140aar.n = -1;
        if (i2 != 0) {
            if (i2 != 1) {
                str3 = "error method";
                if (i2 != 1) {
                    str4 = "error selected way";
                }
            } else {
                str3 = "camera";
            }
            str4 = "picture_is_selected_from_camera";
        } else {
            str3 = UGCMonitor.TYPE_PHOTO;
            str4 = "picture_is_selected_from_gallery";
        }
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_GET_COVER_IMAGE, null, liveMode, null);
        c944660aa5LIZJ.LJIILIIL(0);
        c944660aa5LIZJ.LIZJ(str3);
        c944660aa5LIZJ.LJIIIIZZ(str3, str4);
        c944660aa5LIZJ.LIZ().LIZ();
        File file = new File(str);
        if (!file.exists()) {
            ViewOnClickListenerC945140aar viewOnClickListenerC945140aar2 = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("avatar file don't exists in path ");
            sb.append(str);
            viewOnClickListenerC945140aar2.LJI(new Exception(StringBuilderCache.release(sb)));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ImagePickListener onPicked, file does not exist, filPath = ");
            sb2.append(str);
            ALogger.e("LiveNewCoverController", StringBuilderCache.release(sb2));
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        MultipartTypedOutput multipartTypedOutput = new MultipartTypedOutput();
        multipartTypedOutput.addPart("file", new TypedFile("multipart/form-data", file));
        C1445410nbk.LIZJ().LIZ().getClass();
        Single<C941030aUE<C945150aas>> singleUploadAvatar = ((BroadcastUserApi) LiveBroadcastBaseClient.LIZ(BroadcastUserApi.class)).uploadAvatar(multipartTypedOutput);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        singleUploadAvatar.compose(new C945080aal()).subscribe(new SingleObserver<C941030aUE<C945150aas>>() { // from class: X.0aaq
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
                this.c.a.f.add(disposable);
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) throws JSONException {
                int errorCode;
                int iIntValue;
                String strLIZIZ;
                LiveMode value;
                HashMap map = new HashMap();
                map.put("is_live", "0");
                map.put(Scene.SCENE_SERVICE, "cover_upload");
                map.put("live_type", this.c.a.getLiveType());
                map.put("duration", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                C2359291HGy.LIZLLL().sendLog("livesdk_performance_anchor_bhv_monitor", map, new Object[0]);
                this.c.a.LJI(th);
                if (th instanceof ApiException) {
                    errorCode = ((ApiException) th).getErrorCode();
                } else {
                    errorCode = 1;
                }
                LiveMode liveMode2 = this.c.a.g;
                Integer numValueOf = Integer.valueOf(errorCode);
                String message = th.getMessage();
                C944660aa5 c944660aa5LIZJ2 = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_UPLOAD_COVER_RESULT, null, liveMode2, null);
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 1;
                }
                c944660aa5LIZJ2.LJIILIIL(iIntValue);
                c944660aa5LIZJ2.LJIIIIZZ(message, "err_msg");
                c944660aa5LIZJ2.LJIILL(th);
                c944660aa5LIZJ2.LIZ().LIZ();
                JSONObject jSONObject = new JSONObject();
                BaseMonitor.LJIILJJIL(jSONObject, "error_code", ProfileManager.VERSION);
                BaseMonitor.LJIILJJIL(jSONObject, "error_msg", th.toString());
                C936910aNa.LJIIIIZZ("ttlive_upload_cover_all", 1, jSONObject);
                C936910aNa.LJIIIIZZ("ttlive_upload_cover_error", 1, jSONObject);
                PreviewWidgetContext previewWidgetContext = this.c.a.f2747m;
                if (previewWidgetContext != null && (value = previewWidgetContext.gl1().getValue()) != null) {
                    strLIZIZ = C1445270nbW.LIZIZ(value);
                } else {
                    strLIZIZ = "";
                }
                HashMap map2 = new HashMap();
                map2.put("enter_from", strLIZIZ);
                C2359291HGy.LIZLLL().sendLog("livesdk_upload_cover_fail", map2, new Object[0]);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("uploadAvatar onError, error msg: ");
                sb3.append(th.getMessage());
                ALogger.e("LiveNewCoverController", StringBuilderCache.release(sb3));
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C941030aUE<C945150aas> c941030aUE) throws JSONException {
                String strLIZ;
                PreviewWidgetContext previewWidgetContext;
                Object obj;
                String strLIZIZ;
                LiveMode value;
                C941030aUE<C945150aas> c941030aUE2 = c941030aUE;
                HashMap map = new HashMap();
                map.put("is_live", "0");
                map.put(Scene.SCENE_SERVICE, "cover_upload");
                map.put("live_type", this.c.a.getLiveType());
                map.put("duration", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                C2359291HGy.LIZLLL().sendLog("livesdk_performance_anchor_bhv_monitor", map, new Object[0]);
                C945150aas c945150aas = c941030aUE2.data;
                c945150aas.LIZJ = str;
                ViewOnClickListenerC945140aar viewOnClickListenerC945140aar3 = this.c.a;
                ActivityResultCaller activityResultCaller = viewOnClickListenerC945140aar3.c;
                String str5 = "";
                if (activityResultCaller instanceof InterfaceC945170aau) {
                    if (!((InterfaceC945170aau) activityResultCaller).isViewValidforCover()) {
                        viewOnClickListenerC945140aar3.e = null;
                    } else {
                        GenericDraweeHierarchy hierarchy = viewOnClickListenerC945140aar3.a.getHierarchy();
                        if (hierarchy != null) {
                            hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                            viewOnClickListenerC945140aar3.a.setHierarchy(hierarchy);
                        }
                        ImageLoader.LJIJJLI(viewOnClickListenerC945140aar3.a, c945150aas.LIZJ);
                        AutoCoverChooserFragment autoCoverChooserFragment = viewOnClickListenerC945140aar3.l;
                        if (autoCoverChooserFragment != null) {
                            autoCoverChooserFragment.updateCoverSdcardImage(c945150aas.LIZJ);
                        }
                        viewOnClickListenerC945140aar3.b.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a0a2));
                        viewOnClickListenerC945140aar3.b.setAlpha(1.0f);
                        ((C1480900oWz) viewOnClickListenerC945140aar3.d).LIZIZ();
                        if (!TextUtils.isEmpty(c945150aas.LIZ())) {
                            viewOnClickListenerC945140aar3.h = c945150aas;
                        }
                        StartLiveViewModel startLiveViewModel = viewOnClickListenerC945140aar3.i;
                        if (startLiveViewModel != null) {
                            startLiveViewModel.fl1().setValue(viewOnClickListenerC945140aar3.h);
                            viewOnClickListenerC945140aar3.i.gl1().setValue(1);
                        }
                        HashMap map2 = new HashMap();
                        LiveMode liveMode2 = viewOnClickListenerC945140aar3.g;
                        LiveMode liveMode3 = LiveMode.AUDIO;
                        String str6 = "voice_live";
                        if (liveMode2 == liveMode3) {
                            obj = "voice_live";
                        } else {
                            obj = "video_live";
                        }
                        map2.put("live_type", obj);
                        map2.put("shooting_date", viewOnClickListenerC945140aar3.e);
                        map2.put("current_date", String.valueOf(System.currentTimeMillis()));
                        map2.put("cover_url", viewOnClickListenerC945140aar3.h.LIZ());
                        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                        C274780Aj3 c274780Aj3 = new C274780Aj3();
                        c274780Aj3.LJFF = "click";
                        c274780Aj3.LIZ = "live";
                        c274780Aj3.LIZIZ = "cover_edit";
                        iLiveLoggerLIZLLL.sendLog("cover_modify_over", map2, c274780Aj3);
                        PreviewWidgetContext previewWidgetContext2 = viewOnClickListenerC945140aar3.f2747m;
                        if (previewWidgetContext2 == null || (value = previewWidgetContext2.gl1().getValue()) == null) {
                            strLIZIZ = "";
                        } else {
                            strLIZIZ = C1445270nbW.LIZIZ(value);
                        }
                        HashMap map3 = new HashMap();
                        map3.put("enter_from", strLIZIZ);
                        C2359291HGy.LIZLLL().sendLog("livesdk_upload_cover_done", map3, new Object[0]);
                        viewOnClickListenerC945140aar3.e = null;
                        StartLiveViewModel startLiveViewModel2 = viewOnClickListenerC945140aar3.i;
                        ((InterfaceC1162304Zu) startLiveViewModel2.D.LIZ(startLiveViewModel2, StartLiveViewModel.B4[25])).setValue(Boolean.TRUE);
                        LiveMode liveMode4 = viewOnClickListenerC945140aar3.g;
                        IUser currentUser = ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser();
                        if (currentUser instanceof User) {
                            User user = (User) currentUser;
                            HashMap map4 = new HashMap();
                            if (liveMode4 != liveMode3) {
                                str6 = "video_live";
                            }
                            map4.put("live_type", str6);
                            map4.put("anchor_id", user.getIdString());
                            ILiveLogger iLiveLoggerLIZLLL2 = C2359291HGy.LIZLLL();
                            C274780Aj3 c274780Aj32 = new C274780Aj3();
                            c274780Aj32.LIZ = "live";
                            c274780Aj32.LJFF = "click";
                            c274780Aj32.LIZIZ = "live_take_page";
                            iLiveLoggerLIZLLL2.sendLog("pm_live_photo_upload", map4, c274780Aj32);
                        }
                    }
                }
                ViewOnClickListenerC945140aar viewOnClickListenerC945140aar4 = this.c.a;
                StartLiveViewModel startLiveViewModel3 = viewOnClickListenerC945140aar4.i;
                if (startLiveViewModel3 != null && startLiveViewModel3.yl1().getValue() != null) {
                    viewOnClickListenerC945140aar4.LJIIIIZZ(viewOnClickListenerC945140aar4.i.yl1().getValue().longValue());
                }
                if (viewOnClickListenerC945140aar4.l != null && (previewWidgetContext = viewOnClickListenerC945140aar4.f2747m) != null && (previewWidgetContext.gl1().getValue() == LiveMode.THIRD_PARTY || viewOnClickListenerC945140aar4.f2747m.gl1().getValue() == LiveMode.SCREEN_RECORD)) {
                    viewOnClickListenerC945140aar4.l.cancelAutoCover();
                }
                C945150aas c945150aas2 = c941030aUE2.data;
                if (c945150aas2 == null || c945150aas2.LIZ() == null) {
                    strLIZ = "";
                } else {
                    strLIZ = c941030aUE2.data.LIZ();
                }
                C944660aa5 c944660aa5LIZJ2 = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_UPLOAD_COVER_RESULT, null, this.c.a.g, null);
                c944660aa5LIZJ2.LJIILIIL(0);
                if (strLIZ != null) {
                    str5 = strLIZ;
                }
                c944660aa5LIZJ2.LJIIIIZZ(str5, "uri");
                c944660aa5LIZJ2.LIZ().LIZ();
                C936910aNa.LJIIIIZZ("ttlive_upload_cover_all", 0, new JSONObject());
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("uploadAvatar onSuccess, filPath = ");
                sb3.append(str);
                ALogger.i("LiveNewCoverController", StringBuilderCache.release(sb3));
            }
        });
        this.a.e = str2;
        ((IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)).monitorPerformance("upload_cover");
    }
}
