package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback;
import com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsService;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06tY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1793706tY implements C078W {
    public boolean a;
    public Disposable b;
    public TextView c;
    public View d;
    public DataCenter e;
    public boolean f;
    public final CompositeDisposable g = new CompositeDisposable();

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    public final void LIZIZ(boolean z) {
        if (!z) {
            TextView textView = this.c;
            if (textView != null) {
                textView.setText(R.string.__res_0x7f11acf8);
            }
        } else {
            TextView textView2 = this.c;
            if (textView2 != null) {
                textView2.setText(R.string.__res_0x7f11acf5);
            }
        }
        View view = this.d;
        if (view != null) {
            view.setSelected(z);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1793706tY.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        if (!C1793506tW.LIZ.getValue().booleanValue()) {
            Disposable disposable = this.b;
            if (disposable != null && (!disposable.isDisposed())) {
                disposable.dispose();
            }
            this.b = null;
        }
    }

    public static void LIZ(C1793706tY c1793706tY, View view) {
        final long roomId;
        Room room;
        Room room2;
        DataCenter dataCenter = c1793706tY.e;
        if (dataCenter != null && (room2 = DataCenterExtensionsKt.room(dataCenter)) != null) {
            roomId = room2.getRoomId();
        } else {
            roomId = 0;
        }
        DataCenter dataCenter2 = c1793706tY.e;
        String simpleName = null;
        if (dataCenter2 != null) {
            room = DataCenterExtensionsKt.room(dataCenter2);
        } else {
            room = null;
        }
        if (!c1793706tY.a) {
            ILiveRecommendToFriendsService iLiveRecommendToFriendsServiceLIZIZ = C1794006tb.LIZIZ();
            if (iLiveRecommendToFriendsServiceLIZIZ != null && !iLiveRecommendToFriendsServiceLIZIZ.isFirstRecommend()) {
                C1794006tb.LIZLLL(room, "shared", "more_function");
                C1794006tb.LJFF(roomId, new ILiveRecommendToFriendsCallback() { // from class: X.06te
                    @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback
                    public final void onFailed() {
                        ToastUtil.centerToast(R.string.__res_0x7f11b170);
                    }

                    @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback
                    public final void onSuccess(long j) {
                        long j2 = roomId;
                        ILiveRecommendToFriendsService iLiveRecommendToFriendsServiceLIZIZ2 = C1794006tb.LIZIZ();
                        if (iLiveRecommendToFriendsServiceLIZIZ2 != null) {
                            iLiveRecommendToFriendsServiceLIZIZ2.setRoomRecommended(j2);
                        }
                        ToastUtil.centerToast(R.string.__res_0x7f11b171);
                        long j3 = roomId;
                        ILiveRecommendToFriendsService iLiveRecommendToFriendsServiceLIZIZ3 = C1794006tb.LIZIZ();
                        if (iLiveRecommendToFriendsServiceLIZIZ3 != null) {
                            iLiveRecommendToFriendsServiceLIZIZ3.postRecommendEvent(j3, true);
                        }
                    }
                });
            } else {
                RxBus rxBusLIZJ = RxBus.LIZJ();
                C1528205rp c1528205rp = new C1528205rp(roomId);
                c1528205rp.LIZIZ = true;
                rxBusLIZJ.LIZ(c1528205rp);
                ILiveRecommendToFriendsService iLiveRecommendToFriendsServiceLIZIZ2 = C1794006tb.LIZIZ();
                if (iLiveRecommendToFriendsServiceLIZIZ2 != null) {
                    iLiveRecommendToFriendsServiceLIZIZ2.setIsFirstRecommend();
                }
            }
        } else {
            C1794006tb.LIZLLL(room, "not_shared", "more_function");
            ILiveRecommendToFriendsCallback iLiveRecommendToFriendsCallback = new ILiveRecommendToFriendsCallback() { // from class: X.06tf
                @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback
                public final void onFailed() {
                    ToastUtil.centerToast(R.string.__res_0x7f11b170);
                }

                @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback
                public final void onSuccess(long j) {
                    long j2 = roomId;
                    ILiveRecommendToFriendsService iLiveRecommendToFriendsServiceLIZIZ3 = C1794006tb.LIZIZ();
                    if (iLiveRecommendToFriendsServiceLIZIZ3 != null) {
                        iLiveRecommendToFriendsServiceLIZIZ3.removeRoomRecommended(j2);
                    }
                    ToastUtil.centerToast(R.string.__res_0x7f11b16f);
                    long j3 = roomId;
                    ILiveRecommendToFriendsService iLiveRecommendToFriendsServiceLIZIZ4 = C1794006tb.LIZIZ();
                    if (iLiveRecommendToFriendsServiceLIZIZ4 != null) {
                        iLiveRecommendToFriendsServiceLIZIZ4.postRecommendEvent(j3, false);
                    }
                }
            };
            ILiveRecommendToFriendsService iLiveRecommendToFriendsServiceLIZIZ3 = C1794006tb.LIZIZ();
            if (iLiveRecommendToFriendsServiceLIZIZ3 != null) {
                iLiveRecommendToFriendsServiceLIZIZ3.cancelRecommendRoom(roomId, false, iLiveRecommendToFriendsCallback);
            }
        }
        C2359291HGy.LIZLLL().sendLogNoPrefix("recommend_video_toast", MapsKt__MapsKt.mapOf(TuplesKt.to("enter_method", "live_click_more"), TuplesKt.to("action_type", "click")), C274780Aj3.class, Room.class);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1793706tY.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.too.FollowerShareBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_FollowerShareBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        long roomId;
        String str;
        Disposable disposable;
        Room room;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.f = false;
        this.e = dataCenter;
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ob2);
        DataCenter dataCenter2 = this.e;
        if (dataCenter2 != null && (room = DataCenterExtensionsKt.room(dataCenter2)) != null) {
            roomId = room.getRoomId();
        } else {
            roomId = 0;
        }
        boolean zLIZJ = C1794006tb.LIZJ(roomId);
        this.a = zLIZJ;
        LIZIZ(zLIZJ);
        Room room2 = null;
        if (!C1793506tW.LIZ.getValue().booleanValue() && (disposable = this.b) != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        Disposable disposableLIZ = C1794006tb.LIZ(DataCenterExtensionsKt.room(dataCenter).getRoomId(), new ILiveRecommendToFriendsCallback() { // from class: X.06tg
            @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback
            public final void onFailed() {
            }

            @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback
            public final void onSuccess(long j) {
                boolean z;
                C1793706tY c1793706tY = this.LIZ;
                if (j == 1) {
                    z = true;
                } else {
                    z = false;
                }
                c1793706tY.a = z;
                c1793706tY.LIZIZ(z);
            }
        });
        if (disposableLIZ != null) {
            RxUtilKt.LIZIZ(disposableLIZ, this.g);
        } else {
            disposableLIZ = null;
        }
        this.b = disposableLIZ;
        if (!this.f) {
            this.f = true;
            DataCenter dataCenter3 = this.e;
            if (dataCenter3 != null) {
                room2 = DataCenterExtensionsKt.room(dataCenter3);
            }
            if (this.a) {
                str = "shared";
            } else {
                str = "not_shared";
            }
            C1794006tb.LJ(room2, str, "more_function");
            C2359291HGy.LIZLLL().sendLogNoPrefix("recommend_video_toast", MapsKt__MapsKt.mapOf(TuplesKt.to("enter_method", "live_click_more"), TuplesKt.to("action_type", "show")), C274780Aj3.class, Room.class);
        }
    }
}
