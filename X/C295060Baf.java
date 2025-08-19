package X;

import Y.AObjectS146S0100000_6;
import Y.ASListenerS2S0100000_6;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.linkpanel.viewholder.SimplePreApplyViewHolder;
import com.bytedance.android.live.liveinteract.linkpanel.viewholder.VideoRoomPreApplyTitleViewHolder;
import com.bytedance.android.live.liveinteract.linkpanel.vm.VideoRoomAudiencePreApplyViewModel;
import com.bytedance.android.live.liveinteract.plantform.model.PrepareApplyUser;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Baf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295060Baf extends LiveWidget implements OnMessageListener {
    public final VideoRoomAudiencePreApplyViewModel a;
    public final IRoom b;
    public RecyclerView c;
    public FrameLayout d;
    public TextView e;
    public HSImageView f;
    public TextView g;
    public TextView h;
    public View i;
    public final C849740XEz j = new C849740XEz();

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d398f;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        RecyclerView recyclerView;
        ViewGroup.LayoutParams layoutParams;
        MutableLiveData<List<Object>> mutableLiveData;
        MutableLiveData<PrepareApplyUser> mutableLiveData2;
        super.onCreate();
        this.c = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._475_res_0x7f0aca0c);
        this.d = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._474_res_0x7f0aca0b);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._123_res_0x7f0ab652);
        this.f = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.iv_avatar);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.tv_user_name);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._3iy_res_0x7f0abfbf);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._478_res_0x7f0aca0f);
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        this.j.LLLLJI(PrepareApplyUser.class, new C0XF0<PrepareApplyUser, SimplePreApplyViewHolder>() { // from class: X.0Bbz
            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, PrepareApplyUser prepareApplyUser) {
                SimplePreApplyViewHolder holder = (SimplePreApplyViewHolder) viewHolder;
                PrepareApplyUser item = prepareApplyUser;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.h2(item, holder.getAdapterPosition());
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                if (((Boolean) C0Q6W.LLLILZJ.getValue(null, C0Q6W.LIZ[171])).booleanValue()) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cc5, parent, false);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cc9, parent, false);
                }
                List<InterfaceC295990BcA> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC295990BcA[]{C295910Bc2.LIZ, C295930Bc4.LIZ, C296120BcN.LIZ});
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10)), 16));
                for (InterfaceC295990BcA interfaceC295990BcA : listListOf) {
                    AbstractC296050BcG abstractC296050BcGLIZIZ = interfaceC295990BcA.LIZIZ();
                    Context context = inflater.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Pair pair = new Pair(abstractC296050BcGLIZIZ, interfaceC295990BcA.LIZ(context, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rx5)));
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new SimplePreApplyViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, linkedHashMap);
            }
        });
        this.j.LLLLJI(C295030Bac.class, new C0XF0<C295030Bac, VideoRoomPreApplyTitleViewHolder>() { // from class: X.0Bag
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d57, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new VideoRoomPreApplyTitleViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C295030Bac item) {
                VideoRoomPreApplyTitleViewHolder holder = (VideoRoomPreApplyTitleViewHolder) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                Object value = holder.a.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((TextView) value).setText(R.string.__res_0x7f1106a3);
                Object value2 = holder.b.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                ((TextView) value2).setText(R.string.__res_0x7f11b81d);
            }
        });
        this.j.LLLLJI(C294150BYc.class, new C294130BYa());
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.j);
            recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
            recyclerView2.addOnScrollListener(new ASListenerS2S0100000_6(this, 6));
        }
        VideoRoomAudiencePreApplyViewModel videoRoomAudiencePreApplyViewModel = this.a;
        if (videoRoomAudiencePreApplyViewModel != null && (mutableLiveData2 = videoRoomAudiencePreApplyViewModel.i) != null) {
            mutableLiveData2.observe(this, new AObjectS146S0100000_6(this, 24));
        }
        VideoRoomAudiencePreApplyViewModel videoRoomAudiencePreApplyViewModel2 = this.a;
        if (videoRoomAudiencePreApplyViewModel2 != null && (mutableLiveData = videoRoomAudiencePreApplyViewModel2.j) != null) {
            mutableLiveData.observe(this, new AObjectS146S0100000_6(this, 25));
        }
        HSImageView hSImageView = this.f;
        if (hSImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, new View.OnClickListener() { // from class: X.05Gz
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1368205Gz.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1368205Gz viewOnClickListenerC1368205Gz, View view) {
                    String simpleName;
                    viewOnClickListenerC1368205Gz.getClass();
                    IBaseUser currentUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUser();
                    Intrinsics.checkNotNullExpressionValue(currentUser, "getCurrentUser(...)");
                    RxBus.LIZJ().LIZ(new UserProfileEvent(currentUser));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1368205Gz.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.lin16.w.GuestPreApplyContentWidget$onCreate$4", "com_bytedance_android_live_liveinteract_linkpanel_widget_GuestPreApplyContentWidget$onCreate$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        if (OrientationUtils.LJIIL() && (recyclerView = this.c) != null && (layoutParams = recyclerView.getLayoutParams()) != null) {
            layoutParams.height = (C1621630sBy.LJIL() - C1621630sBy.LIZJ(56.0f)) - C1621630sBy.LIZJ(98.0f);
            RecyclerView recyclerView3 = this.c;
            if (recyclerView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView3, layoutParams);
            }
        }
    }

    public C295060Baf(VideoRoomAudiencePreApplyViewModel videoRoomAudiencePreApplyViewModel, IRoom iRoom) {
        this.a = videoRoomAudiencePreApplyViewModel;
        this.b = iRoom;
    }
}
