package X;

import Y.ARunnableS164S0200000_32;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.uikit.rtl.AutoRTLImageView;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.bl.PlatformMessageHelper;
import com.bytedance.android.livesdk.log.MobLogger;
import com.bytedance.android.livesdk.message.model.RoomNotifyMessageExtra;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0ruZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1610840ruZ extends LiveRecyclableWidget implements WeakHandler.IHandler, Observer<KVData>, OnMessageListener {
    public View a;
    public AutoRTLImageView b;
    public TextView c;
    public Room d;
    public WeakHandler e;
    public int f;
    public AnimatorSet g;
    public AnimatorSet h;
    public AnimatorSet i;
    public boolean j;
    public CompositeDisposable k;

    /* renamed from: m, reason: collision with root package name */
    public int f3494m;
    public View n;
    public ViewOnTouchListenerC1610940ruj o;
    public View p;

    /* renamed from: t, reason: collision with root package name */
    public Boolean f3495t;
    public Boolean u;
    public Disposable v;
    public Boolean w;
    public final boolean x;
    public IMessageManager y;
    public long l = 2000;
    public int q = 4;
    public final ArrayList<C2536909q8> r = new ArrayList<>();
    public Boolean s = Boolean.TRUE;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3f8d;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a128";
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final int supportClearScene() {
        return 256;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        this.f3495t = Boolean.TRUE;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        this.f3495t = Boolean.FALSE;
    }

    public C1610840ruZ() {
        Boolean bool = Boolean.FALSE;
        this.f3495t = bool;
        this.u = bool;
        this.v = null;
        this.w = bool;
        this.x = new SettingKey<Boolean>() { // from class: X.082X
            {
                Boolean bool2 = Boolean.TRUE;
            }
        }.getValue().booleanValue();
        this.y = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        String currentUserIdStr;
        InterfaceC1162204Zt<Room> room;
        Room value;
        String string;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        if (C1608950rrW.LIZ.booleanValue()) {
            if (C1608950rrW.LIZIZ > 0) {
                HashMap map = new HashMap();
                map.put("show_msg_cnt", String.valueOf(C1608950rrW.LIZIZ));
                map.put("show_msg_cost", String.valueOf(C1608950rrW.LIZJ / C1608950rrW.LIZIZ));
                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                String str = "0";
                if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                    currentUserIdStr = "0";
                }
                map.put("user_id", currentUserIdStr);
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (string = Long.valueOf(value.getRoomId()).toString()) != null) {
                    str = string;
                }
                map.put("room_id", str);
                C2359291HGy.LIZLLL().sendLog("ttlive_global_msg_performance", map, new Object[0]);
            }
            C1608950rrW.LIZJ = 0L;
            C1608950rrW.LIZIZ = 0;
        }
        this.contentView.setVisibility(8);
        QmiHandler.removeCallbacksAndMessages2(this.e, null);
        this.r.clear();
        this.g.cancel();
        this.h.cancel();
        this.i.cancel();
        CompositeDisposable compositeDisposable = this.k;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        ViewOnTouchListenerC1610940ruj viewOnTouchListenerC1610940ruj = this.o;
        if (viewOnTouchListenerC1610940ruj != null) {
            ValueAnimator valueAnimator = viewOnTouchListenerC1610940ruj.f3496m;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimator2 = viewOnTouchListenerC1610940ruj.l;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
            }
        }
        IMessageManager iMessageManager = this.y;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        Disposable disposable = this.v;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onEnterClear(int i) {
        if (i == 256) {
            this.u = Boolean.TRUE;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget
    public final void onExitClear(int i) {
        if (i == 256) {
            this.u = Boolean.FALSE;
        }
    }

    public final void Ig(C2536909q8 c2536909q8) {
        if (c2536909q8 != null && c2536909q8.getSchema() != null) {
            ARunnableS164S0200000_32 aRunnableS164S0200000_32 = new ARunnableS164S0200000_32(this, c2536909q8, 2);
            Boolean bool = C1608950rrW.LIZ;
            if (!C1608950rrW.LIZ.booleanValue()) {
                aRunnableS164S0200000_32.run();
                return;
            }
            long jNanoTime = System.nanoTime();
            aRunnableS164S0200000_32.run();
            C1608950rrW.LIZJ += System.nanoTime() - jNanoTime;
            C1608950rrW.LIZIZ++;
        }
    }

    public final void Kg(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(MiPushCommandMessage.KEY_REASON, "unrecognised schema");
            jSONObject.put("schema", str);
            MobLogger.with(this.context).send("live_notifycation_forward", "failed", 0L, "0", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.not3.liv35", "lrojufai", "org/json/JSONException", ProfileManager.VERSION);
            ALogger.e("LiveRoomNotifyWidget", e);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null && !TextUtils.isEmpty(kVData.getKey()) && kVData.getData() != null) {
            String key = kVData.getKey();
            key.getClass();
            int i = 4;
            if (!key.equals("cmd_live_clear_screen_notify")) {
                if (key.equals("data_keyboard_status_douyin")) {
                    boolean zBooleanValue = ((Boolean) kVData.getData()).booleanValue();
                    ViewGroup viewGroup = this.containerView;
                    if (!zBooleanValue) {
                        i = 0;
                    }
                    UIUtils.setViewVisibility(viewGroup, i);
                    return;
                }
                return;
            }
            if (!(kVData.getData() instanceof Boolean)) {
                return;
            }
            ViewGroup viewGroup2 = this.containerView;
            if (!((Boolean) kVData.getData()).booleanValue()) {
                i = 0;
            }
            UIUtils.setViewVisibility(viewGroup2, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ea A[RETURN] */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.bytedance.android.livesdk.message.model.BaseLiveMessage
            if (r0 == 0) goto Lf0
            r0 = r8
            com.bytedance.android.livesdk.message.model.BaseLiveMessage r0 = (com.bytedance.android.livesdk.message.model.BaseLiveMessage) r0
            com.bytedance.android.live.api.IMessageType r0 = r0.getMessageType()
            com.bytedance.android.livesdkapi.depend.message.MessageType r0 = (com.bytedance.android.livesdkapi.depend.message.MessageType) r0
            int[] r1 = X.C068S.LIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r2 = 1
            if (r0 != r2) goto Lf0
            X.09q8 r8 = (X.C2536909q8) r8
            com.bytedance.android.livesdk.config.PerformanceTestSettingKey<java.lang.Boolean> r0 = com.bytedance.android.livesdk.config.PerformanceTestSettings.TEST_DISABLE_NOTIFY
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lf0
            java.lang.Boolean r0 = r7.w
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Leb
            kotlin.Lazy r0 = com.bytedance.android.live.room.api.experience.utils.PlatformExpUtils.LIZ
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Class<com.bytedance.android.live.user.IMiddlewareUserService> r0 = com.bytedance.android.live.user.IMiddlewareUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IMiddlewareUserService r0 = (com.bytedance.android.live.user.IMiddlewareUserService) r0
            r4 = 0
            if (r0 == 0) goto Ld2
            com.bytedance.android.livesdk.user.IMiddlewareUserCenter r0 = r0.user()
            if (r0 == 0) goto Ld2
            java.lang.String r0 = r0.getCurrentUserIdStr()
            if (r0 == 0) goto Ld2
            com.bytedance.android.live.base.model.message.ICommonMessageData r0 = r8.getBaseMessage()
            if (r0 == 0) goto Ld2
            com.bytedance.android.live.base.model.message.IText r0 = r0.getDisplayText()
            if (r0 == 0) goto Ld2
            java.util.List r0 = r0.getPieces()
            if (r0 == 0) goto Ld2
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r5 = r0.iterator()
        L69:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L86
            java.lang.Object r3 = r5.next()
            r0 = r3
            com.bytedance.android.live.base.model.message.ITextPiece r0 = (com.bytedance.android.live.base.model.message.ITextPiece) r0
            int r1 = r0.getType()
            com.bytedance.android.live.base.model.message.PieceType r0 = com.bytedance.android.live.base.model.message.PieceType.USER
            int r0 = r0.getPieceType()
            if (r1 != r0) goto L69
            r6.add(r3)
            goto L69
        L86:
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r6, r0)
            r3.<init>(r0)
            java.util.Iterator r1 = r6.iterator()
        L95:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lb7
            java.lang.Object r0 = r1.next()
            com.bytedance.android.live.base.model.message.ITextPiece r0 = (com.bytedance.android.live.base.model.message.ITextPiece) r0
            com.bytedance.android.live.base.model.message.ITextPieceUser r0 = r0.getUserValue()
            if (r0 == 0) goto Lb5
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto Lb5
            java.lang.String r0 = r0.getIdString()
        Lb1:
            r3.add(r0)
            goto L95
        Lb5:
            r0 = r4
            goto Lb1
        Lb7:
            java.lang.Class<com.bytedance.android.live.user.IMiddlewareUserService> r0 = com.bytedance.android.live.user.IMiddlewareUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IMiddlewareUserService r0 = (com.bytedance.android.live.user.IMiddlewareUserService) r0
            if (r0 == 0) goto Lcb
            com.bytedance.android.livesdk.user.IMiddlewareUserCenter r0 = r0.user()
            if (r0 == 0) goto Lcb
            java.lang.String r4 = r0.getCurrentUserIdStr()
        Lcb:
            boolean r0 = r3.contains(r4)
            if (r0 != r2) goto Ld2
            goto Ld3
        Ld2:
            r2 = 0
        Ld3:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "filter notify msg , the msg is related with us:"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "LiveRoomNotify"
            com.bytedance.android.live.core.log.ALogger.d(r0, r1)
            if (r2 != 0) goto Leb
            return
        Leb:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r7.th(r8, r0)
        Lf0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1610840ruZ.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object... objArr) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        ObjectAnimator objectAnimatorOfFloat3;
        this.j = "huawei&honor".contains(Build.BRAND.toLowerCase(Locale.getDefault()));
        View view = this.contentView;
        this.a = view;
        this.b = (AutoRTLImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ao2);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.seo);
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.v_j_res_0x7f0a9190);
        if (C1639130seC.LIZ(this.context) && this.j) {
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.sep);
            this.c = textView;
            textView.setGravity(8388613);
        } else if (!C1639130seC.LIZ(this.context)) {
            this.c.setTextDirection(3);
        }
        this.f = UIUtils.getScreenWidth(this.context);
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "LiveRoomNotifyWidget_onInit_mHandler");
        this.e = weakHandler;
        if (C1639130seC.LIZ(this.context) && !this.j) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.a, "translationX", -this.f, 12.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.a, "translationX", this.f, -12.0f);
        }
        objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.01f, 0.34f, 0.07f, 1.12f));
        objectAnimatorOfFloat.setDuration(1500L);
        if (C1639130seC.LIZ(this.context) && !this.j) {
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.a, "translationX", 12.0f, 0.0f);
        } else {
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.a, "translationX", -12.0f, 0.0f);
        }
        objectAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.01f, 0.34f, 0.07f, 1.12f));
        objectAnimatorOfFloat2.setDuration(200L);
        if (C1639130seC.LIZ(this.context) && !this.j) {
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.a, "translationX", 0.0f, this.f);
        } else {
            objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.a, "translationX", 0.0f, -this.f);
        }
        objectAnimatorOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.4f, 0.0f, 0.68f, 0.06f));
        objectAnimatorOfFloat3.setDuration(1000L);
        this.g = new AnimatorSet();
        this.i = new AnimatorSet();
        this.h = new AnimatorSet();
        this.g.playSequentially(objectAnimatorOfFloat);
        this.i.playSequentially(objectAnimatorOfFloat2);
        this.h.playSequentially(objectAnimatorOfFloat3);
        TimonTransmit.android_animation_Animator_addListener(this.g, new C1610850rua(this));
        TimonTransmit.android_animation_Animator_addListener(this.h, new AnimatorListenerAdapter() { // from class: X.0rud
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                this.a.a.setVisibility(8);
                PlatformMessageHelper.INSTANCE.onMessageFinish();
                C1610840ruZ c1610840ruZ = this.a;
                if (!c1610840ruZ.r.isEmpty()) {
                    C2536909q8 c2536909q8 = c1610840ruZ.r.get(0);
                    c1610840ruZ.r.remove(0);
                    c1610840ruZ.th(c2536909q8, Boolean.TRUE);
                    return;
                }
                c1610840ruZ.s = Boolean.TRUE;
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0108  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object... r9) {
        /*
            Method dump skipped, instructions count: 715
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1610840ruZ.onLoad(java.lang.Object[]):void");
    }

    public final void Jg(C2536909q8 c2536909q8, String str) {
        String strValueOf;
        String str2;
        Map<String, String> mapLIZJ;
        HashMap map = new HashMap(7);
        Room room = this.d;
        if (room != null) {
            map.put("room_id", room.getIdStr());
            map.put("anchor_id", this.d.getOwnerUserIdString());
        }
        if (c2536909q8 != null) {
            int iLJIJ = (int) c2536909q8.LJIJ();
            if (iLJIJ != 1) {
                if (iLJIJ != 2) {
                    if (iLJIJ != 3) {
                        if (iLJIJ != 4) {
                            if (iLJIJ != 6) {
                                if (iLJIJ != 16) {
                                    if (iLJIJ != 19) {
                                        if (iLJIJ != 999) {
                                            switch (iLJIJ) {
                                                case 10:
                                                    strValueOf = "vehicle";
                                                    break;
                                                case 11:
                                                    strValueOf = "endless_gift";
                                                    break;
                                                case 12:
                                                    strValueOf = "vip";
                                                    break;
                                                case 13:
                                                    strValueOf = "rank_hour";
                                                    break;
                                                case 14:
                                                    strValueOf = "rank_region";
                                                    break;
                                                default:
                                                    switch (iLJIJ) {
                                                        case 66:
                                                            strValueOf = "rank_ktv";
                                                            break;
                                                        case 67:
                                                            strValueOf = "rank_game";
                                                            break;
                                                        case 68:
                                                            strValueOf = "mystery_shop";
                                                            break;
                                                        case 69:
                                                            strValueOf = "barrage_game_rank";
                                                            break;
                                                        default:
                                                            strValueOf = String.valueOf(c2536909q8.LJIJ());
                                                            break;
                                                    }
                                            }
                                        } else {
                                            strValueOf = "999";
                                        }
                                    } else {
                                        strValueOf = "rank_fresh";
                                    }
                                } else {
                                    strValueOf = "privilege_buff";
                                }
                            } else {
                                strValueOf = "warden_buy";
                            }
                        } else {
                            strValueOf = "fans_club";
                        }
                    } else {
                        strValueOf = "activity";
                    }
                } else {
                    strValueOf = "upgrade";
                }
            } else {
                strValueOf = "gift";
            }
            map.put(PushMessageHelper.MESSAGE_TYPE, strValueOf);
            map.put("action_type", str);
            if (((Boolean) this.dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue()) {
                str2 = "anchor";
            } else {
                IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user();
                if (iMiddlewareUserCenterUser != null && iMiddlewareUserCenterUser.isAdmin()) {
                    str2 = "admin";
                } else {
                    str2 = "user";
                }
            }
            map.put("user_type", str2);
            try {
                Uri uri = Uri.parse(c2536909q8.getSchema());
                if (!TextUtils.isEmpty(uri.getQueryParameter("room_id"))) {
                    map.put("to_room_id", uri.getQueryParameter("room_id"));
                }
                if (!TextUtils.isEmpty(uri.getQueryParameter("user_id"))) {
                    map.put("to_anchor_id", uri.getQueryParameter("user_id"));
                }
                if (!TextUtils.isEmpty(uri.getQueryParameter("gift_id"))) {
                    map.put("present_id", uri.getQueryParameter("gift_id"));
                    map.put("gift_id", uri.getQueryParameter("gift_id"));
                }
                if (!TextUtils.isEmpty(c2536909q8.getScene())) {
                    map.put("biz_scene", c2536909q8.getScene());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.not3.liv35", "lglnot2ms", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("LiveRoomNotifyWidget", e);
            }
            RoomNotifyMessageExtra roomNotifyMessageExtraLJIILJJIL = c2536909q8.LJIILJJIL();
            if (roomNotifyMessageExtraLJIILJJIL != null && (mapLIZJ = roomNotifyMessageExtraLJIILJJIL.LIZJ()) != null) {
                map.putAll(mapLIZJ);
            }
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_top_message", map, new C274780Aj3(), Room.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0202  */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.widget.TextView] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void th(X.C2536909q8 r11, java.lang.Boolean r12) {
        /*
            Method dump skipped, instructions count: 750
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1610840ruZ.th(X.09q8, java.lang.Boolean):void");
    }

    public final void Lg(int i, int i2, long j, User user, String str) throws JSONException {
        String strRelease;
        if (i2 == 999) {
            if (!this.x) {
                return;
            }
            if (TextUtils.isEmpty(str)) {
                ALogger.i("notify_widget_inroom_jump", "jumpfailed empty schema");
                return;
            }
            Uri uri = Uri.parse(str);
            String host = uri.getHost();
            if (TextUtils.isEmpty(host)) {
                ALogger.i("notify_widget_inroom_jump", "jump failed host invalidate");
                return;
            }
            if (this.dataCenter == null) {
                ALogger.i("notify_widget_inroom_jump", "jump failed datacenter null");
                return;
            }
            if ("webcast_room".equals(host)) {
                if (getContext() == null) {
                    ALogger.i("notify_widget_inroom_jump", "failed , context null");
                    return;
                }
                if (((Boolean) this.dataCenter.get("data_is_anchor", (String) Boolean.FALSE)).booleanValue()) {
                    LiveDialog.Builder builder = new LiveDialog.Builder(this.context, 0);
                    builder.LIZ.LJIIJ = false;
                    builder.LJFF(R.string.__res_0x7f11a7e7);
                    builder.LIZJ(0, getContext().getString(R.string.__res_0x7f119d40), new DialogInterface.OnClickListener() { // from class: X.0ruh
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i3) {
                            dialogInterface.dismiss();
                        }
                    });
                    builder.LJII();
                    return;
                }
                try {
                    String queryParameter = uri.getQueryParameter("room_id");
                    if (queryParameter != null && String.valueOf(this.dataCenter.get("data_room_id", (String) 0L)).equals(queryParameter)) {
                        ALogger.i("notify_widget_inroom_jump", "jump failed ,same room");
                        return;
                    }
                    String strValueOf = null;
                    Room room = (Room) this.dataCenter.get("data_room", (String) null);
                    if (room != null) {
                        strValueOf = String.valueOf(room.getOwnerUserIdString());
                    }
                    String queryParameter2 = uri.getQueryParameter("user_id");
                    if (strValueOf != null && strValueOf.equals(queryParameter2)) {
                        ALogger.i("notify_widget_inroom_jump", "jump failed ,same room");
                        return;
                    }
                    String queryParameter3 = uri.getQueryParameter("anchor_id");
                    if (strValueOf != null && strValueOf.equals(queryParameter3)) {
                        ALogger.i("notify_widget_inroom_jump", "jump failed ,same room");
                        return;
                    }
                } catch (NullPointerException | UnsupportedOperationException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.not3.liv35", "prtra3", "java/lang/UnsupportedOperationException", ProfileManager.VERSION);
                    ALogger.i("notify_widget_inroom_jump", "jump failed, query decode exception");
                    return;
                }
            }
            if (!((IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class)).handle(this.context, str)) {
                Kg(str);
                return;
            }
            return;
        }
        if (!TextUtils.isEmpty(str) && !str.equals("sslocal://webcast_room")) {
            if (Uri.parse(str).getQuery() == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("enter_from_widget=notify&msg_type=");
                sb.append(i);
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(str);
                sb2.append("&enter_from_widget=notify&msg_type=");
                sb2.append(i);
                strRelease = StringBuilderCache.release(sb2);
            }
            if (!TextUtils.isEmpty(r3.getQueryParameter("gift_id"))) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append("&enter_live_source=top_message&enter_from_v3=live_detail&enter_from_module=top_message&top_message_type=gift");
                strRelease = StringBuilderCache.release(sb3);
                ((IRoomService) ServiceManager.getService(IRoomService.class)).setCrossRoomGift(new C1478670oTO(j, user, strRelease));
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(strRelease);
            sb4.append("&back_room=true");
            String strRelease2 = StringBuilderCache.release(sb4);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(strRelease2);
            sb5.append(String.format(Locale.US, "&%s=%s", "data_live_new_feed_style", Boolean.valueOf(C278000AoF.LIZ(this.dataCenter))));
            String strRelease3 = StringBuilderCache.release(sb5);
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(strRelease3);
            sb6.append("&enter_from_merge=live_detail&enter_method=top_message");
            String strRelease4 = StringBuilderCache.release(sb6);
            if (!((IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class)).handle(this.context, strRelease4)) {
                Kg(strRelease4);
                return;
            }
            return;
        }
        Kg(str);
    }
}
