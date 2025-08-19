package com.bytedance.android.live.liveinteract.linkpanel.fragment;

import X.C05F3;
import X.C0BSY;
import X.C0XF0;
import X.C1621630sBy;
import X.C849740XEz;
import Y.ACListenerS7S0300000_6;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.MultiLinkIntegrationPlayMethodFragment;
import com.bytedance.android.live.liveinteract.linkpanel.util.OpenPanelSource;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MultiLinkIntegrationPlayMethodFragment extends C0BSY {
    public static final /* synthetic */ int q = 0;
    public View f;
    public ViewGroup g;
    public IRoom h;
    public DataCenter j;
    public List<? extends ILinkmicInteractItem> k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public int f5892m;
    public boolean n;
    public final CompositeDisposable o = new CompositeDisposable();
    public final C849740XEz p = new C849740XEz();

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/linkpanel/fragment/MultiLinkIntegrationPlayMethodFragment";
    }

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MultiLinkIntegrationPlayMethodFragment";
    }

    @Override // X.C0BW2
    public final String getTitle() {
        return "";
    }

    @Override // X.C0BW2
    public final float vV() {
        return 432.0f;
    }

    @Override // X.C0BW2
    public final ViewGroup zV() {
        return EV();
    }

    public final View CV() {
        View view = this.f;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRoot");
        return null;
    }

    public final ViewGroup EV() {
        ViewGroup viewGroup = this.g;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTopView");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        this.o.dispose();
    }

    public final class VideoTalkPlayMethodItemViewHolder extends RecyclerView.ViewHolder {
        public final Lazy a;
        public final Lazy b;
        public final Lazy c;
        public final Lazy d;
        public final Lazy e;
        public ILinkmicInteractItem f;
        public final /* synthetic */ MultiLinkIntegrationPlayMethodFragment g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public VideoTalkPlayMethodItemViewHolder(MultiLinkIntegrationPlayMethodFragment multiLinkIntegrationPlayMethodFragment, View itemView) {
            super(itemView);
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            this.g = multiLinkIntegrationPlayMethodFragment;
            this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 92));
            this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 93));
            this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 96));
            this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 95));
            this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(itemView, 94));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39d0, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3a35, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewInflate;
        Intrinsics.checkNotNullParameter(viewGroup2, "<set-?>");
        this.g = viewGroup2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.aor), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, BuildConfig.VERSION_CODE)));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.vz6)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b8a));
        UtilityKotlinExtentionsKt.LJIJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id._2_1_res_0x7f0abde1));
        if (this.n) {
            UtilityKotlinExtentionsKt.LJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.aor));
        } else {
            UtilityKotlinExtentionsKt.LJIJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.aor));
        }
        ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.wo6)).setLayoutManager(new SSLinearLayoutManager(getContext(), 1));
        this.p.LLLLJI(ILinkmicInteractItem.class, new C0XF0<ILinkmicInteractItem, VideoTalkPlayMethodItemViewHolder>() { // from class: X.0BS9
            @Override // X.C0XF0
            public final void LJ(RecyclerView.ViewHolder viewHolder) {
                String currentUserIdStr;
                IMiddlewareUserCenter iMiddlewareUserCenterUser;
                MultiLinkIntegrationPlayMethodFragment.VideoTalkPlayMethodItemViewHolder holder = (MultiLinkIntegrationPlayMethodFragment.VideoTalkPlayMethodItemViewHolder) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                ILinkmicInteractItem iLinkmicInteractItem = holder.f;
                if (iLinkmicInteractItem != null) {
                    int type = iLinkmicInteractItem.getType();
                    String value = OpenPanelSource.LINK_INTERACT_PANEL_TAB.getValue();
                    C295180Bar.LJIJJ(type, value);
                    if (type != 2) {
                        if (type != 7) {
                            if (type != 12) {
                                if (type == 1) {
                                    C295180Bar.LJIJJLI("link_interact_panel_tab");
                                }
                            } else {
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("request_page", "link_panel");
                                linkedHashMap.put("function_type", C295180Bar.LIZIZ());
                                IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                                if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
                                    currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
                                } else {
                                    currentUserIdStr = null;
                                }
                                linkedHashMap.put("user_id", String.valueOf(currentUserIdStr));
                                linkedHashMap.put("user_type", "anchor");
                                MiddlewareLiveLogger.inst().sendLog("livesdk_room_meetgame_icon_show", linkedHashMap, IRoom.class);
                            }
                        } else {
                            C295180Bar.LJJ(value);
                        }
                    } else {
                        C295180Bar.LJJI(value);
                    }
                    ILinkmicInteractItem iLinkmicInteractItem2 = holder.f;
                    if (iLinkmicInteractItem2 != null && iLinkmicInteractItem2.getGameDataType() == 0) {
                        return;
                    }
                    ILinkmicInteractItem iLinkmicInteractItem3 = holder.f;
                    Intrinsics.checkNotNull(iLinkmicInteractItem3);
                    C295180Bar.LJIILL(iLinkmicInteractItem3);
                }
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater2, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater2, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                MultiLinkIntegrationPlayMethodFragment multiLinkIntegrationPlayMethodFragment = this.b;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater2, R.layout.__res_0x7f0d3cdb, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                return new MultiLinkIntegrationPlayMethodFragment.VideoTalkPlayMethodItemViewHolder(multiLinkIntegrationPlayMethodFragment, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, ILinkmicInteractItem iLinkmicInteractItem) {
                int i;
                List<String> urls;
                String str;
                MultiLinkIntegrationPlayMethodFragment.VideoTalkPlayMethodItemViewHolder holder = (MultiLinkIntegrationPlayMethodFragment.VideoTalkPlayMethodItemViewHolder) viewHolder;
                ILinkmicInteractItem item = iLinkmicInteractItem;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                holder.f = item;
                TextView textView = (TextView) holder.c.getValue();
                String title = item.getTitle();
                title.toString();
                textView.setText(title);
                TextView textView2 = (TextView) holder.d.getValue();
                String desc = item.getDesc();
                desc.toString();
                textView2.setText(desc);
                View view = (View) holder.e.getValue();
                Set<Integer> set = C0BSA.LIZ;
                int type = item.getType();
                if (C0BSA.LIZIZ.contains(Integer.valueOf(type)) && !C0BSA.LIZ.contains(Integer.valueOf(type))) {
                    i = 0;
                } else {
                    i = 8;
                }
                view.setVisibility(i);
                IImageModel icon = item.getIcon();
                if (icon != null && (urls = icon.getUrls()) != null && (str = urls.get(0)) != null) {
                    C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(holder.itemView.getContext());
                    c1615680s2NLJIIJJI.LJII(str);
                    c1615680s2NLJIIJJI.LJFF((ImageView) holder.b.getValue());
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) holder.a.getValue(), new ACListenerS7S0300000_6(holder, holder.g, item, 13));
            }
        });
        ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.wo6)).setAdapter(this.p);
        ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.wo6)).setNestedScrollingEnabled(true);
        C849740XEz c849740XEz = this.p;
        List<? extends ILinkmicInteractItem> list = this.k;
        Intrinsics.checkNotNull(list);
        c849740XEz.a = list;
        String switchSceneSource = this.l;
        if (switchSceneSource == null) {
            switchSceneSource = OpenPanelSource.LINK_INTERACT_PANEL_TAB.getValue();
        }
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService() != null) {
            Intrinsics.checkNotNullParameter(switchSceneSource, "switchSceneSource");
            TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
            TalkRoomLogUtils.LLIILZL(switchSceneSource);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
            TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
            TalkRoomLogUtils.LLFF(linkedHashMap);
            linkedHashMap.put("request_page", "Link_panel");
            linkedHashMap.put("source", switchSceneSource);
            MiddlewareLiveLogger.inst().sendLog("livesdk_live_link_interact_playmode_panel_show", linkedHashMap, IRoom.class);
        }
        return CV();
    }
}
