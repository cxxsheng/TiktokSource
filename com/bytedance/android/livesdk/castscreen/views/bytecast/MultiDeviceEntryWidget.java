package com.bytedance.android.livesdk.castscreen.views.bytecast;

import X.C04OS;
import X.C04YG;
import X.C06HF;
import X.C06YA;
import X.C06YG;
import X.C07HT;
import X.C1616606En;
import X.C1621630sBy;
import X.C1648906Qy;
import X.InterfaceC1162204Zt;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.room.api.IVisibilityControlService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostMultiDeviceResume;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdk.castscreen.utils.LivePadPcLogger;
import com.bytedance.android.livesdk.castscreen.views.bytecast.MultiDeviceEntryWidget;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

@PlayerViewControl(key = PlayerViewControl.KEY.MultiDeviceEntry, type = PlayerViewControl.Type.TOP)
/* loaded from: classes34.dex */
public final class MultiDeviceEntryWidget extends LiveRecyclableWidget {
    public ImageView a;
    public View b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(82));
    public Disposable d;
    public ObjectAnimator e;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e1d;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final boolean Jg() {
        if (!C1616606En.LIZ.getValue().booleanValue() || !LivePlatformPlayerManager.INSTANCE.isVideoHorizontal()) {
            return false;
        }
        return true;
    }

    public final boolean Ig() {
        if (PadConfigUtils.LIZJ() && C1621630sBy.LJIJI() != null && C1621630sBy.LJIJI().getConfiguration() != null && C1621630sBy.LJIJI().getConfiguration().orientation == 2 && Intrinsics.areEqual(C1648906Qy.LIZ.getValue(), Boolean.TRUE)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Disposable disposable;
        Disposable disposable2 = this.d;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.d) != null) {
            disposable.dispose();
        }
        ObjectAnimator objectAnimator = this.e;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.e;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        this.e = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        Observable map;
        Observable observableObserveOn;
        Disposable disposable;
        if (Jg() && !Ig()) {
            super.onResume();
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
            Kg(true);
            Disposable disposable2 = this.d;
            if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.d) != null) {
                disposable.dispose();
            }
            C06YA.p.getClass();
            Disposable disposableSubscribe = null;
            if (C06YG.LIZ() && C06HF.LJII(this.dataCenter) != null) {
                IVisibilityControlService iVisibilityControlServiceLJII = C06HF.LJII(this.dataCenter);
                if (iVisibilityControlServiceLJII != null) {
                    map = iVisibilityControlServiceLJII.startVisibilityTimer();
                }
                this.d = disposableSubscribe;
            }
            map = Observable.timer(C04OS.LIZ.getValue().LIZ(), TimeUnit.SECONDS).map(new AFunctionS439S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(99), 11));
            if (map != null && (observableObserveOn = map.observeOn(AndroidSchedulers.mainThread())) != null) {
                disposableSubscribe = observableObserveOn.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(roomContextLIZLLL, this, 28), 90));
            }
            this.d = disposableSubscribe;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        ImageView imageView = (ImageView) findViewById(R.id._1fs_res_0x7f0ab2a8);
        this.a = imageView;
        if (imageView != null) {
            imageView.setBackgroundResource(R.drawable.__res_0x7f084377);
        }
        this.b = findViewById(R.id._1ft_res_0x7f0ab2a9);
    }

    public final void Kg(final boolean z) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimator;
        if (VSMediaUIConfigHelper.LIZJ(this.dataCenter)) {
            return;
        }
        ObjectAnimator objectAnimator2 = this.e;
        if (objectAnimator2 != null && objectAnimator2.isRunning() && (objectAnimator = this.e) != null) {
            objectAnimator.cancel();
        }
        if (z) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.contentView, "alpha", 0.0f, 1.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.contentView, "alpha", 1.0f, 0.0f);
        }
        this.e = objectAnimatorOfFloat;
        if (objectAnimatorOfFloat != null) {
            objectAnimatorOfFloat.setDuration(200L);
        }
        ObjectAnimator objectAnimator3 = this.e;
        if (objectAnimator3 != null) {
            objectAnimator3.removeAllListeners();
        }
        ObjectAnimator objectAnimator4 = this.e;
        if (objectAnimator4 != null) {
            objectAnimator4.start();
        }
        ObjectAnimator objectAnimator5 = this.e;
        if (objectAnimator5 != null) {
            TimonTransmit.android_animation_Animator_addListener(objectAnimator5, new AnimatorListenerAdapter() { // from class: X.06Qz
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    if (!z) {
                        this.contentView.setVisibility(8);
                    }
                    MultiDeviceEntryWidget multiDeviceEntryWidget = this;
                    boolean z2 = z;
                    View view = multiDeviceEntryWidget.contentView;
                    if (view != null) {
                        float alpha = view.getAlpha();
                        float f = 1.0f;
                        if (z2) {
                            if (alpha == 1.0f) {
                                return;
                            }
                        } else if (alpha == 0.0f) {
                            return;
                        } else {
                            f = 0.0f;
                        }
                        view.setAlpha(f);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNn1;
        Observable<Boolean> observableOnValueChanged;
        InterfaceC918970Zue interfaceC918970Zue;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNn12;
        if (!Jg()) {
            return;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        LivePadPcLogger.LIZLLL("continued_broadcast_button_show", this.dataCenter, "portrait_control", AFLambdaS355S0000000_3.get$arr$(96));
        ImageView imageView = this.a;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new C07HT() { // from class: X.07HA
                @Override // X.C07HT
                public final void LIZ() throws JSONException {
                    Room room;
                    Room room2;
                    String str;
                    String strLJII;
                    String previousPage;
                    boolean z;
                    Object obj;
                    IHostMultiDeviceResume iHostMultiDeviceResume;
                    boolean z2;
                    String str2;
                    String strLJII2;
                    String previousPage2;
                    Map<String, String> map;
                    Map<String, String> map2;
                    if (!C07NN.LIZLLL(this.d.dataCenter).hg(PaidInteractEntry.CONTROL_PAD_OPEN)) {
                        return;
                    }
                    LivePadPcLogger.LIZ("livesdk_screen_share_click", this.d.dataCenter, AFLambdaS355S0000000_3.get$arr$(97));
                    LivePadPcLogger.LIZLLL("continued_broadcast_button_click", this.d.dataCenter, "portrait_control", AFLambdaS355S0000000_3.get$arr$(98));
                    DataCenter dataCenter = this.d.dataCenter;
                    if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
                        long roomId = room.getRoomId();
                        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
                        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this.d, 68));
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("url_source", "app_continued");
                        DataCenter dataCenter2 = this.d.dataCenter;
                        if (dataCenter2 != null && (room2 = DataCenterExtensionsKt.room(dataCenter2)) != null) {
                            MultiDeviceEntryWidget multiDeviceEntryWidget = this.d;
                            long roomId2 = room2.getRoomId();
                            Pair[] pairArr = new Pair[12];
                            pairArr[0] = TuplesKt.to("author_id", room2.getOwnerUserIdString());
                            String serverDeviceId = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getServerDeviceId();
                            serverDeviceId.toString();
                            pairArr[1] = TuplesKt.to("from_device_id", serverDeviceId);
                            pairArr[2] = TuplesKt.to("from_user_id", interfaceC1485280oe3User.getCurrentUserIdStr());
                            pairArr[3] = TuplesKt.to("is_login", Boolean.valueOf(interfaceC1485280oe3User.isLogin()));
                            if (filter != null && (map2 = filter.getMap()) != null) {
                                str = map2.get("action_type");
                            } else {
                                str = null;
                            }
                            pairArr[4] = TuplesKt.to("action_type", str);
                            pairArr[5] = TuplesKt.to("is_app_login", C279740Ar3.LIZIZ(interfaceC1485280oe3User.isLogin()));
                            pairArr[6] = TuplesKt.to(Scene.SCENE_SERVICE, "live");
                            C04MP c04mp = (C04MP) lazy.getValue();
                            if (c04mp != null) {
                                strLJII = c04mp.LJII();
                            } else {
                                strLJII = null;
                            }
                            pairArr[7] = TuplesKt.to("enter_from_on_cellphone", strLJII);
                            C04MP c04mp2 = (C04MP) lazy.getValue();
                            if (c04mp2 != null) {
                                previousPage = c04mp2.getPreviousPage();
                            } else {
                                previousPage = null;
                            }
                            pairArr[8] = TuplesKt.to("previous_page_on_cellphone", previousPage);
                            DataCenter dataCenter3 = multiDeviceEntryWidget.dataCenter;
                            if (dataCenter3 != null && !DataCenterExtensionsKt.isPortrait(dataCenter3, true)) {
                                z = true;
                            } else {
                                z = false;
                            }
                            String str3 = ProfileManager.VERSION;
                            if (!z) {
                                obj = "0";
                            } else {
                                obj = ProfileManager.VERSION;
                            }
                            pairArr[9] = TuplesKt.to("is_landscape_status_on_cellphone", obj);
                            pairArr[10] = TuplesKt.to("enter_method_on_cellphone", "portrait_control");
                            JSONObject jSONObject2 = new JSONObject();
                            jSONObject2.put("common_data", jSONObject);
                            pairArr[11] = TuplesKt.to("event_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                            String strLIZ = C1163004a1.LIZ(roomId2, pairArr);
                            IHostMultiDeviceResume iHostMultiDeviceResume2 = (IHostMultiDeviceResume) multiDeviceEntryWidget.c.getValue();
                            if (iHostMultiDeviceResume2 != null && iHostMultiDeviceResume2.canUseNew() && (iHostMultiDeviceResume = (IHostMultiDeviceResume) multiDeviceEntryWidget.c.getValue()) != null) {
                                DataCenter dataCenter4 = multiDeviceEntryWidget.dataCenter;
                                if (dataCenter4 != null && !DataCenterExtensionsKt.isPortrait(dataCenter4, true)) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                String anchorId = room2.getAnchorId();
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("author_id", room2.getOwnerUserIdString());
                                String serverDeviceId2 = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).getServerDeviceId();
                                serverDeviceId2.toString();
                                jSONObject3.put("from_device_id", serverDeviceId2);
                                jSONObject3.put("from_user_id", interfaceC1485280oe3User.getCurrentUserIdStr());
                                jSONObject3.put("is_login", interfaceC1485280oe3User.isLogin());
                                if (filter != null && (map = filter.getMap()) != null) {
                                    str2 = map.get("action_type");
                                } else {
                                    str2 = null;
                                }
                                jSONObject3.put("action_type", str2);
                                jSONObject3.put("is_app_login", C279740Ar3.LIZIZ(interfaceC1485280oe3User.isLogin()));
                                jSONObject3.put(Scene.SCENE_SERVICE, "live");
                                jSONObject3.put("room_id", room2.getRoomId());
                                jSONObject3.put("request_id", room2.getRequestId());
                                jSONObject3.put("aweme_type", 101);
                                C04MP c04mp3 = (C04MP) lazy.getValue();
                                if (c04mp3 != null) {
                                    strLJII2 = c04mp3.LJII();
                                } else {
                                    strLJII2 = null;
                                }
                                jSONObject3.put("enter_from_on_cellphone", strLJII2);
                                C04MP c04mp4 = (C04MP) lazy.getValue();
                                if (c04mp4 != null) {
                                    previousPage2 = c04mp4.getPreviousPage();
                                } else {
                                    previousPage2 = null;
                                }
                                jSONObject3.put("previous_page_on_cellphone", previousPage2);
                                DataCenter dataCenter5 = multiDeviceEntryWidget.dataCenter;
                                if (dataCenter5 == null || DataCenterExtensionsKt.isPortrait(dataCenter5, true)) {
                                    str3 = "0";
                                }
                                jSONObject3.put("is_landscape_status_on_cellphone", str3);
                                jSONObject3.put("enter_method_on_cellphone", "portrait_control");
                                JSONObject jSONObject4 = new JSONObject();
                                jSONObject4.put("common_data", jSONObject);
                                jSONObject3.put("event_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                iHostMultiDeviceResume.startResume(z2, roomId, anchorId, strLIZ, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            }
                        }
                    }
                }
            });
        }
        if (roomContextLIZLLL != null && (interfaceC1162204ZtNn12 = roomContextLIZLLL.Nn1()) != null && (!VSMediaUIConfigHelper.LIZJ(this.dataCenter))) {
            interfaceC1162204ZtNn12.setValue(Boolean.TRUE);
        }
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        if ((!DataCenterExtensionsKt.isPortrait(dataCenter, true) || !VSMediaUIConfigHelper.LIZJ(this.dataCenter)) && roomContextLIZLLL != null && (interfaceC1162204ZtNn1 = roomContextLIZLLL.Nn1()) != null && (observableOnValueChanged = interfaceC1162204ZtNn1.onValueChanged()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableOnValueChanged.as(autoDispose())) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 185), 90));
        }
    }
}
