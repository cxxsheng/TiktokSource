package X;

import Y.AConsumerS91S0100000_3;
import android.app.Dialog;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.business.ILiveRenQiBaoService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06v4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1803106v4 implements C078W, C07CX {
    public static final /* synthetic */ int e = 0;
    public final Context a;
    public DataCenter b;
    public Dialog c;
    public Disposable d;

    @Override // X.C078W
    public final /* synthetic */ void Fq(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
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
    public final RedDot q() {
        return C1770006pj.LJFF;
    }

    @Override // X.C07CX
    public final void onShow() {
        boolean z;
        String str;
        LIZIZ("livesdk_show_popular_treasure");
        DataCenter dataCenter = this.b;
        if (dataCenter != null && DataCenterExtensionsKt.isAnchor(dataCenter, false)) {
            z = true;
        } else {
            z = false;
        }
        if (C18581079k.LIZ(z)) {
            DataCenter dataCenter2 = this.b;
            if (dataCenter2 != null && Intrinsics.areEqual(dataCenter2.get("data_is_anchor", (String) Boolean.FALSE), Boolean.TRUE)) {
                str = "tool_panel";
            } else {
                str = "share_panel";
            }
            C1803506v8.LIZ(1, str, "", "");
        }
    }

    @Override // X.C078W
    public final boolean showRedDot() {
        Intrinsics.checkNotNullExpressionValue(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser(), "getCurrentUser(...)");
        return !C077Q.LIZLLL(r1.getSecUid()).LIZ().booleanValue();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1803106v4.class.getName());
            LIZ(this, view);
        }
    }

    public final void LIZIZ(String str) {
        String str2;
        String string;
        String str3;
        Room room;
        IUser iUserAuthor;
        String idString;
        Room room2;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        Mob.Extra extraObtain = Mob.Extra.obtain();
        if (DataCenterExtensionsKt.isAnchor(this.b, false)) {
            str2 = "tool_panel";
        } else {
            str2 = "share_panel";
        }
        extraObtain.put("entrance_type", str2);
        DataCenter dataCenter = this.b;
        String str4 = "0";
        if (dataCenter == null || (room2 = DataCenterExtensionsKt.room(dataCenter)) == null || (string = Long.valueOf(room2.getId()).toString()) == null) {
            string = "0";
        }
        extraObtain.put("room_id", string);
        DataCenter dataCenter2 = this.b;
        if (dataCenter2 != null && (room = DataCenterExtensionsKt.room(dataCenter2)) != null && (iUserAuthor = room.author()) != null && (idString = iUserAuthor.getIdString()) != null) {
            str4 = idString;
        }
        extraObtain.put("anchor_id", str4);
        if (DataCenterExtensionsKt.isAnchor(this.b, false)) {
            str3 = "my_group";
        } else {
            str3 = "other_group";
        }
        extraObtain.put("serving_type", str3);
        extraObtain.put("enter_from", "live");
        iLiveLoggerLIZLLL.sendLog(str, extraObtain.map(), new Object[0]);
    }

    public C1803106v4(Context context, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = dataCenter;
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        if (this.b == null) {
            this.b = dataCenter;
        }
    }

    public static void LIZ(final C1803106v4 c1803106v4, View view) {
        Room room;
        String secUid;
        LiveMode liveMode;
        String str;
        String str2;
        String secUid2;
        boolean zIsEnableUserCard;
        c1803106v4.getClass();
        IUser currentUser = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser();
        Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
        C289910BHu.LJ(C077Q.LIZLLL(currentUser.getSecUid()), Boolean.TRUE);
        DataCenter dataCenter = c1803106v4.b;
        String simpleName = null;
        if (dataCenter != null && (room = (Room) dataCenter.get("data_room", (String) null)) != null) {
            IUser currentUser2 = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser();
            Intrinsics.checkNotNullExpressionValue(currentUser2, "getCurrentUser(...)");
            DataCenter dataCenter2 = c1803106v4.b;
            boolean z = false;
            if (dataCenter2 != null && DataCenterExtensionsKt.isAnchor(dataCenter2, false)) {
                z = true;
            }
            if (currentUser2.getSecret() == 1 && z) {
                ToastUtil.centerToast(R.string.__res_0x7f11921c);
            } else {
                HashMap map = new HashMap();
                map.put("is_live", ProfileManager.VERSION);
                map.put(Scene.SCENE_SERVICE, "dou_plus");
                IUser iUserAuthor = room.author();
                if (iUserAuthor == null || (secUid = iUserAuthor.getSecUid()) == null) {
                    secUid = "";
                }
                map.put("sec_anchor_id", secUid);
                DataCenter dataCenter3 = c1803106v4.b;
                if (dataCenter3 != null) {
                    liveMode = DataCenterExtensionsKt.getLiveMode(dataCenter3);
                } else {
                    liveMode = null;
                }
                map.put("live_type", C0C7G.LIZ(liveMode));
                Uri.Builder builderBuildUpon = Uri.parse(C077Z.LIZ.getValue().LIZLLL()).buildUpon();
                if (z) {
                    str = "tool_panel";
                } else {
                    str = "share_panel";
                }
                Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("entrance_type", str).appendQueryParameter("enter_from", "live");
                if (z) {
                    str2 = "my_group";
                } else {
                    str2 = "other_group";
                }
                Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("serving_type", str2).appendQueryParameter("font_scale", "1.0");
                IUser iUserAuthor2 = room.author();
                if (iUserAuthor2 != null) {
                    secUid2 = iUserAuthor2.getSecUid();
                } else {
                    secUid2 = null;
                }
                Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("sec_anchor_id", secUid2).appendQueryParameter("room_id", room.getIdStr());
                RoomAuthStatus roomAuthStatus = room.getRoomAuthStatus();
                if (roomAuthStatus != null) {
                    zIsEnableUserCard = roomAuthStatus.isEnableUserCard();
                } else {
                    zIsEnableUserCard = true;
                }
                builderAppendQueryParameter3.appendQueryParameter("encrypt_audience", String.valueOf(!zIsEnableUserCard));
                ILiveRenQiBaoService iLiveRenQiBaoService = (ILiveRenQiBaoService) ServiceManager.LJIIJ(ILiveRenQiBaoService.class);
                Context context = c1803106v4.a;
                String string = builderBuildUpon.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                c1803106v4.c = iLiveRenQiBaoService.showRenQiBaoDialog(context, map, string, new InterfaceC20721315w0() { // from class: X.06v5
                    @Override // X.InterfaceC20721315w0
                    public final void onDismiss() {
                        C1803106v4 c1803106v42 = this.LIZ;
                        c1803106v42.c = null;
                        Disposable disposable = c1803106v42.d;
                        if (disposable != null && (!disposable.isDisposed())) {
                            disposable.dispose();
                        }
                        DataCenter dataCenter4 = this.LIZ.b;
                        if (dataCenter4 != null) {
                            dataCenter4.lambda$put$1("data_ren_qi_bao_dialog_showing", Boolean.FALSE);
                        }
                    }

                    @Override // X.InterfaceC20721315w0
                    public final void onShow() {
                        C1803106v4 c1803106v42 = this.LIZ;
                        c1803106v42.getClass();
                        c1803106v42.d = RxBus.LIZJ().LIZIZ(C1803306v6.class).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(c1803106v42, 644), 414));
                        DataCenter dataCenter4 = this.LIZ.b;
                        if (dataCenter4 != null) {
                            dataCenter4.lambda$put$1("data_ren_qi_bao_dialog_showing", Boolean.TRUE);
                        }
                    }
                });
                c1803106v4.LIZIZ("livesdk_click_popular_treasure");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1803106v4.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.vie2.too.ToolbarRenqibaoBehavior", "com_bytedance_android_livesdk_chatroom_viewmodule_toolbar_behavior_ToolbarRenqibaoBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
