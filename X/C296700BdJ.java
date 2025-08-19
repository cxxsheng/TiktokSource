package X;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.AnchorStickerWrapperWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BdJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C296700BdJ extends AbstractC296720BdL<RoomDecoration> {
    public final ImageView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C296700BdJ(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y4l);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new View.OnClickListener() { // from class: X.0BJz
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC290480BJz.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC290480BJz viewOnClickListenerC290480BJz, View view) {
                viewOnClickListenerC290480BJz.getClass();
                Intrinsics.checkNotNull(view);
                if (C0BK3.LIZ(view)) {
                    Object tag = view.getTag();
                    Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration");
                    RoomDecoration roomDecoration = (RoomDecoration) tag;
                    C290450BJw.LIZJ(roomDecoration);
                    RxBus.LIZJ().LIZ(new C0BK1(roomDecoration));
                    C1448530ngm.LIZIZ(0);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC290480BJz.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.livesticker.ada.RoomStickerDecorationImageViewHolder$itemClickListener$1", "com_bytedance_android_livesdk_chatroom_ui_livesticker_adapter_RoomStickerDecorationImageViewHolder$itemClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // X.AbstractC296720BdL
    public final void h2(RoomDecoration roomDecoration) {
        float f;
        RoomDecoration roomDecoration2 = roomDecoration;
        Intrinsics.checkNotNullParameter(roomDecoration2, "roomDecoration");
        this.itemView.setTag(roomDecoration2);
        if (roomDecoration2.getImage() != null && roomDecoration2.getImage().getUrls() != null && roomDecoration2.getImage().getUrls().size() > 0) {
            ((C1486070ofK) TTLiveSDKContext.getHostService()).LJ().LJJLIIIJL(roomDecoration2.getImage(), new InterfaceC915670ZpK() { // from class: X.0BdK
                @Override // X.InterfaceC915670ZpK
                public final void LIZ(Bitmap bitmap) {
                    if (bitmap == null) {
                        return;
                    }
                    ImageView imageView = this.LIZ.a;
                    if (imageView != null) {
                        imageView.setImageBitmap(bitmap.copy(Bitmap.Config.ARGB_8888, false));
                    }
                    this.LIZ.itemView.setTag(R.id._0_n_res_0x7f0ab13b, Integer.valueOf(bitmap.getHeight()));
                }
            });
        }
        ImageView imageView = this.a;
        if (imageView != null) {
            if (roomDecoration2.getId() == AnchorStickerWrapperWidget.E) {
                f = 0.3f;
            } else {
                f = 1.0f;
            }
            imageView.setAlpha(f);
        }
    }
}
