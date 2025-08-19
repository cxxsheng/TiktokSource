package com.bytedance.android.livesdk.chatroom.roommanage.permission;

import X.C183P;
import X.C1878007Hb;
import X.InterfaceC1878707Hi;
import X.InterfaceC1879207Hn;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.roommanage.LiveRoomManageAppLogger;
import com.bytedance.android.livesdk.chatroom.roommanage.binder.RefineSettingItemBinder;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ChatRoomAdminPermissionDialog extends CommonBottomDialog implements InterfaceC1878707Hi {
    public C1878007Hb adminPermissionView;
    public Room mRoom;

    @Override // X.InterfaceC1878707Hi
    public /* bridge */ /* synthetic */ void dismissDialog() {
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3e08;
    }

    @Override // X.InterfaceC1878707Hi
    public void switchToPermissionView() {
    }

    @Override // X.InterfaceC1878707Hi
    public void backToAction() {
        dismiss();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // X.InterfaceC1878707Hi
    public void switchToManageView() {
        dismiss();
    }

    private final void initData() {
        CommonRoomContext commonRoomContext = (CommonRoomContext) C183P.LJFF(RoomContext.class);
        Intrinsics.checkNotNull(commonRoomContext);
        this.mRoom = commonRoomContext.getRoom().getValue();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        C1878007Hb c1878007Hb = this.adminPermissionView;
        if (c1878007Hb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adminPermissionView");
            c1878007Hb = null;
        }
        c1878007Hb.unbind();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.07Hb] */
    private final void initView() {
        final Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final Room room = this.mRoom;
        if (room == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoom");
            room = null;
        }
        this.adminPermissionView = new AnchorModifyAdminPermissionView(context, room, this) { // from class: X.07Hb
            @Override // android.view.ViewGroup, android.view.View
            public final void onAttachedToWindow() {
                super.onAttachedToWindow();
            }

            @Override // com.bytedance.android.livesdk.chatroom.roommanage.permission.AnchorModifyAdminPermissionView
            public final void LJII() {
                C849740XEz multiTypeAdapter = getMultiTypeAdapter();
                multiTypeAdapter.LLLLJI(C1879807Ht.class, new C1878607Hh());
                multiTypeAdapter.LLLLJI(C07HZ.class, new RefineSettingItemBinder() { // from class: X.07Hd
                    @Override // X.C1904007Rb
                    /* renamed from: LJIIIIZZ */
                    public final C07RT LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                        Intrinsics.checkNotNullParameter(inflater, "inflater");
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d4335, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        C07RT c07rt = new C07RT(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        c07rt.e.setEnableEffect(false);
                        return c07rt;
                    }
                });
                multiTypeAdapter.LLLLJI(C1879407Hp.class, new C1879307Ho() { // from class: X.07Hc
                    @Override // X.C1879307Ho, X.C0XF0
                    public final /* bridge */ /* synthetic */ void LIZIZ(RecyclerView.ViewHolder viewHolder, C1879407Hp c1879407Hp) {
                        LIZIZ(viewHolder, c1879407Hp);
                    }

                    @Override // X.C1879307Ho
                    /* renamed from: LJII */
                    public final void LIZIZ(RecyclerView.ViewHolder holder, C1879407Hp item) {
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        Intrinsics.checkNotNullParameter(item, "item");
                        super.LIZIZ(holder, item);
                        View view = holder.itemView;
                        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
                        ((TextView) view).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823"));
                    }
                });
                multiTypeAdapter.LLLLJI(C1878807Hj.class, new C1878907Hk());
            }

            @Override // com.bytedance.android.livesdk.chatroom.roommanage.permission.AnchorModifyAdminPermissionView, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.roommanage.per.ChatRoomAnchorAdminPermissionView", "com_bytedance_android_livesdk_chatroom_roommanage_permission_ChatRoomAnchorAdminPermissionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, room, this, "from_chat_room");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(this, "panelHandle");
            }
        };
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.o_b_res_0x7f0a65cd);
        C1878007Hb c1878007Hb = this.adminPermissionView;
        if (c1878007Hb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adminPermissionView");
            c1878007Hb = null;
        }
        viewGroup.addView(c1878007Hb, layoutParams);
        C1878007Hb c1878007Hb2 = this.adminPermissionView;
        if (c1878007Hb2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adminPermissionView");
            c1878007Hb2 = null;
        }
        c1878007Hb2.bind();
        C1878007Hb c1878007Hb3 = this.adminPermissionView;
        if (c1878007Hb3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adminPermissionView");
            c1878007Hb3 = null;
        }
        if ((c1878007Hb3 instanceof InterfaceC1879207Hn) && c1878007Hb3 != null) {
            c1878007Hb3.onPageSelected();
        }
        LiveRoomManageAppLogger.LJII();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatRoomAdminPermissionDialog(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setCanceledOnTouchOutside(true);
        initData();
        initView();
    }
}
