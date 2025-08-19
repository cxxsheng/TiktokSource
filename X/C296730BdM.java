package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.livesdk.chatroom.ui.livesticker.StickerDecorationType;
import com.bytedance.android.livesdk.chatroom.viewmodule.AnchorStickerWrapperWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.RoomDecoration;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BdM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C296730BdM extends RecyclerView.Adapter<AbstractC296720BdL<RoomDecoration>> {
    public final StickerDecorationType a;
    public final List<RoomDecoration> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.a.getType();
    }

    public C296730BdM(StickerDecorationType itemType) {
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        this.a = itemType;
        this.b = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC296720BdL holder = (AbstractC296720BdL) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.h2(((ArrayList) this.b).get(i));
        View view = holder.itemView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("贴纸");
        sb.append(i + 1);
        view.setContentDescription(StringBuilderCache.release(sb));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup p0, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(p0, "p0");
        if (i == StickerDecorationType.TEXT_STICKER.getType()) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(p0.getContext()), R.layout.__res_0x7f0d417f, p0, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new AbstractC296720BdL<RoomDecoration>(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0BdI
                public final ImageView a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                    this.a = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y5p);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new View.OnClickListener() { // from class: X.0BK0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ViewEventTracker.onViewClick(view);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view);
                            } else {
                                OperateMonitor.onClick(view, C0BK0.class.getName());
                                LIZ(this, view);
                            }
                        }

                        public static void LIZ(C0BK0 c0bk0, View view) {
                            c0bk0.getClass();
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
                                    C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + c0bk0.toString() + ',' + view.getClass().getSimpleName() + ',' + v2.LIZ());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.livesticker.ada.RoomStickerDecorationTextViewHolder$itemClickListener$1", "com_bytedance_android_livesdk_chatroom_ui_livesticker_adapter_RoomStickerDecorationTextViewHolder$itemClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }

                @Override // X.AbstractC296720BdL
                public final void h2(RoomDecoration roomDecoration) {
                    int i2;
                    float f;
                    RoomDecoration roomDecoration2 = roomDecoration;
                    Intrinsics.checkNotNullParameter(roomDecoration2, "roomDecoration");
                    this.itemView.setTag(roomDecoration2);
                    View view = this.itemView;
                    ImageModel image = roomDecoration2.getImage();
                    if (image != null) {
                        i2 = image.height;
                    } else {
                        i2 = 0;
                    }
                    view.setTag(R.id._0_n_res_0x7f0ab13b, Integer.valueOf(i2));
                    ImageUtil.LJFF(this.a, roomDecoration2.getImage(), -1, -1, false, 0, ImageView.ScaleType.FIT_CENTER, null);
                    ImageView imageView = this.a;
                    if (imageView != null) {
                        if (roomDecoration2.getId() == AnchorStickerWrapperWidget.D) {
                            f = 0.3f;
                        } else {
                            f = 1.0f;
                        }
                        imageView.setAlpha(f);
                    }
                }
            };
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(p0.getContext()), R.layout.__res_0x7f0d417d, p0, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new C296700BdJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }
}
