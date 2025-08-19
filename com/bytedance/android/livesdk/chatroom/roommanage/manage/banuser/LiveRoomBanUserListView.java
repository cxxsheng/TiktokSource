package com.bytedance.android.livesdk.chatroom.roommanage.manage.banuser;

import X.AnonymousClass0764;
import X.C05F3;
import X.C07IB;
import X.C07ID;
import X.C07IE;
import X.C07IF;
import X.C07IU;
import X.C0XF0;
import X.C0XNL;
import X.C1366720lYp;
import X.C1866107Cm;
import X.C1IDT;
import X.C21202517rQ;
import X.C21204617rl;
import X.C21238917xI;
import X.C21239117xK;
import X.C21239517xO;
import X.C21240017xT;
import X.C849740XEz;
import android.content.Context;
import android.graphics.drawable.NinePatchDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserHonor;
import com.bytedance.android.live.core.utils.ImageLoadListenerAdapter;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.TimeUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profit.fansclub.FansClubUserStatus;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.chatroom.roommanage.LiveRoomManageAppLogger;
import com.bytedance.android.livesdk.chatroom.roommanage.manage.banuser.LiveRoomBanUserPresenter;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS568S0200000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;
import me.drakeet.multitype.Items;

/* loaded from: classes39.dex */
public final class LiveRoomBanUserListView extends FrameLayout implements C1IDT {
    public final TextView a;
    public final RecyclerView b;
    public final LoadingStatusView c;
    public final C849740XEz d;
    public final LiveRoomBanUserPresenter e;
    public final C21238917xI f;
    public Items g;
    public final C21239117xK h;

    @Override // X.C1IDW
    public final void LIZJ() {
        LIZLLL();
        C21238917xI c21238917xI = this.f;
        if (c21238917xI != null) {
            this.b.addOnScrollListener(c21238917xI);
        }
    }

    @Override // X.C1IDW
    public final void LIZLLL() {
        C21238917xI c21238917xI = this.f;
        if (c21238917xI != null) {
            this.b.removeOnScrollListener(c21238917xI);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.e.LIZLLL();
    }

    @Override // X.InterfaceC1879207Hn
    public final void onPageSelected() {
        LiveRoomManageAppLogger.LJIIL(this.e.LJ());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LiveRoomBanUserPresenter liveRoomBanUserPresenter = this.e;
        Disposable disposable = liveRoomBanUserPresenter.LJIIIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        liveRoomBanUserPresenter.LJIIJ.clear();
        liveRoomBanUserPresenter.LJFF = false;
    }

    @Override // X.C07IL
    public void setList(Items items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.g = items;
        C849740XEz c849740XEz = this.d;
        c849740XEz.a = items;
        c849740XEz.notifyDataSetChanged();
    }

    @Override // X.C1IDW
    public final void LIZIZ(Items items) {
        Intrinsics.checkNotNullParameter(items, "items");
        int size = this.g.size();
        this.g.addAll(items);
        this.d.notifyItemRangeInserted(size, items.size());
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.roommanage.man7.banuser.LiveRoomBanUserListView", "com_bytedance_android_livesdk_chatroom_roommanage_manage_banuser_LiveRoomBanUserListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C07IL
    public void setEmptyViewShow(boolean z) {
        if (z) {
            UtilityKotlinExtentionsKt.LJIL(this.c);
            this.c.LIZIZ();
            UtilityKotlinExtentionsKt.LJIJI(this.b);
        } else {
            this.c.LIZ();
            UtilityKotlinExtentionsKt.LJIJI(this.c);
            UtilityKotlinExtentionsKt.LJIL(this.b);
        }
    }

    @Override // X.C07IL
    public void setErrorViewShow(boolean z) {
        if (z) {
            UtilityKotlinExtentionsKt.LJIL(this.c);
            this.c.LIZJ();
            UtilityKotlinExtentionsKt.LJIJI(this.b);
            UtilityKotlinExtentionsKt.LJIJI(this.a);
            return;
        }
        this.c.LIZ();
        UtilityKotlinExtentionsKt.LJIJI(this.c);
        UtilityKotlinExtentionsKt.LJIL(this.b);
        UtilityKotlinExtentionsKt.LJIL(this.a);
    }

    @Override // X.C1IDW
    public void setLoadingMore(boolean z) {
        Object objLastOrNull = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) this.g);
        if (z) {
            if (objLastOrNull != null && !(objLastOrNull instanceof C21239117xK) && !(objLastOrNull instanceof C07IU)) {
                int size = this.g.size();
                this.g.add(this.h);
                this.d.notifyItemInserted(size);
                return;
            }
            return;
        }
        if (!(objLastOrNull instanceof C21239117xK)) {
            return;
        }
        int size2 = this.g.size() - 1;
        this.g.remove(this.h);
        this.d.notifyItemRemoved(size2);
    }

    @Override // X.C07IL
    public void setLoadingViewShow(boolean z) {
        if (z) {
            UtilityKotlinExtentionsKt.LJIL(this.c);
            this.c.LIZLLL();
            UtilityKotlinExtentionsKt.LJIJI(this.b);
            UtilityKotlinExtentionsKt.LJIJI(this.a);
            return;
        }
        this.c.LIZ();
        UtilityKotlinExtentionsKt.LJIJI(this.c);
        UtilityKotlinExtentionsKt.LJIL(this.b);
        UtilityKotlinExtentionsKt.LJIL(this.a);
    }

    @Override // X.C07IL
    public final void LIZ(int i, int i2) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(getContext().getString(R.string.__res_0x7f11a470));
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(i);
        sb.append('/');
        sb.append(i2);
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        if (i == i2) {
            C1866107Cm.LIZ(spannableStringBuilder, strRelease, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55")));
        } else {
            spannableStringBuilder.append((CharSequence) strRelease);
        }
        this.a.setText(spannableStringBuilder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveRoomBanUserListView(Context context, Room room) throws Throwable {
        String strLIZIZ;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3e6d, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2nr_res_0x7f0aba36);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qgy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.mf2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        LoadingStatusView loadingStatusView = (LoadingStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.c = loadingStatusView;
        C849740XEz c849740XEz = new C849740XEz();
        this.d = c849740XEz;
        final LiveRoomBanUserPresenter liveRoomBanUserPresenter = new LiveRoomBanUserPresenter(this, room, context);
        this.e = liveRoomBanUserPresenter;
        this.g = new Items();
        this.h = new C21239117xK();
        C07ID c07id = new C07ID(context);
        String string = context.getString(R.string.__res_0x7f11a471);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C21204617rl value = C21202517rQ.LIZ.getValue();
        c07id.setEmptyConfig(new C07IE(string, (value == null || (strLIZIZ = value.LIZIZ()) == null) ? "" : strLIZIZ));
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d22a3, (ViewGroup) null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, C05F3.LIZ(500L, new ALambdaS927S0100000_43(this, 282)));
        AnonymousClass0764 anonymousClass0764 = new AnonymousClass0764(context);
        C07IB c07ibLIZ = C07IB.LIZ(context);
        c07ibLIZ.LIZJ = c07id;
        c07ibLIZ.LIZLLL = viewInflate;
        c07ibLIZ.LIZIZ = anonymousClass0764;
        loadingStatusView.setBuilder(c07ibLIZ);
        c849740XEz.LLLLJI(C07IU.class, new C07IF());
        c849740XEz.LLLLJI(C21239117xK.class, new C1366720lYp());
        c849740XEz.LLLLJI(C21240017xT.class, new C0XF0<C21240017xT, C21239517xO>(liveRoomBanUserPresenter) { // from class: X.17xM
            public final LiveRoomBanUserPresenter b;

            {
                Intrinsics.checkNotNullParameter(liveRoomBanUserPresenter, "presenter");
                this.b = liveRoomBanUserPresenter;
            }

            @Override // X.C0XF0
            public final void LJI(RecyclerView.ViewHolder holder) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                LiveRoomBanUserPresenter liveRoomBanUserPresenter2 = this.b;
                liveRoomBanUserPresenter2.LJIIJ.clear();
                liveRoomBanUserPresenter2.LJFF = false;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d433a, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C21239517xO(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C21240017xT c21240017xT) {
                C17X2 c17x2Vw0;
                final C17X1 c17x1;
                C296130BcO c296130BcO;
                IImageModel iImageModel;
                UserHonor userHonor;
                ImageModel newImIconWithLevel;
                final C21239517xO holder = (C21239517xO) viewHolder;
                C21240017xT item = c21240017xT;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                holder.e.setHandleListener(null);
                final User user = item.LIZ;
                String str = "";
                if (user != null) {
                    if (user.getAvatarThumb() != null) {
                        ImageUtil.LJIILIIL(holder.b, user.getAvatarThumb(), -1, -1, -1, new ImageLoadListenerAdapter() { // from class: X.17xS
                            @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                            public final void onLoadFailed(IImageModel iImageModel2, Exception exc) {
                                holder.b.setImageResource(R.drawable.__res_0x7f086941);
                            }
                        });
                    } else {
                        holder.b.setImageResource(R.drawable.__res_0x7f086941);
                    }
                    String nickName = user.getNickName();
                    if (nickName == null) {
                        nickName = "";
                    }
                    if (nickName.length() <= 7) {
                        holder.c.setText(nickName);
                    } else {
                        TextView textView = holder.c;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(StringsKt___StringsKt.take(nickName, 7));
                        sb.append("...");
                        textView.setText(StringBuilderCache.release(sb));
                    }
                    if (user.getUserHonor() != null && (userHonor = user.getUserHonor()) != null && (newImIconWithLevel = userHonor.getNewImIconWithLevel()) != null && !CollectionUtils.isEmpty(newImIconWithLevel.getUrls())) {
                        LiveImageUtils.LJIILIIL(holder.d, newImIconWithLevel, new ImageLoadListenerAdapter() { // from class: X.04dh
                            @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                            public final void onLoadSuccess(IImageModel iImageModel2, int i, int i2, boolean z) {
                                ViewGroup.LayoutParams layoutParams = holder.d.getLayoutParams();
                                Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
                                int iLIZJ = C1621630sBy.LIZJ(28.0f);
                                layoutParams.width = iLIZJ;
                                layoutParams.height = (i2 * iLIZJ) / i;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.d, layoutParams);
                            }
                        });
                        UtilityKotlinExtentionsKt.LJIL(holder.d);
                    } else {
                        UtilityKotlinExtentionsKt.LJIJI(holder.d);
                    }
                    InterfaceC1614080rzn interfaceC1614080rznLIZJ = C1635900sYz.LIZJ();
                    if (interfaceC1614080rznLIZJ != null && (c17x2Vw0 = interfaceC1614080rznLIZJ.Vw0(user)) != null && (c17x1 = c17x2Vw0.LIZ) != null && (!TextUtils.isEmpty(c17x1.LIZ)) && c17x1.LIZJ.LIZ != FansClubUserStatus.Unknown && (c296130BcO = c17x1.LIZLLL) != null && (iImageModel = c296130BcO.LIZIZ) != null && !CollectionUtils.isEmpty(iImageModel.getUrls())) {
                        ResizableImageLoader.Companion companion = ResizableImageLoader.LIZLLL;
                        LinearLayout linearLayout = holder.h;
                        InterfaceC1606730rnw interfaceC1606730rnw = new InterfaceC1606730rnw() { // from class: X.17xQ
                            @Override // X.InterfaceC1606730rnw
                            public final void onFail() {
                            }

                            @Override // X.InterfaceC1606730rnw
                            public final void LIZ(NinePatchDrawable ninePatchDrawable) {
                                Intrinsics.checkNotNullParameter(ninePatchDrawable, "ninePatchDrawable");
                                holder.i.setText(c17x1.LIZ);
                            }
                        };
                        companion.getClass();
                        ResizableImageLoader.Companion.LIZ(linearLayout, iImageModel, interfaceC1606730rnw, 0.0f);
                        UtilityKotlinExtentionsKt.LJIL(holder.h);
                        UtilityKotlinExtentionsKt.LJIL(holder.i);
                    } else {
                        UtilityKotlinExtentionsKt.LJIJI(holder.h);
                        UtilityKotlinExtentionsKt.LJIJI(holder.i);
                    }
                    holder.e.setHandleListener(new InterfaceC1882607Iv() { // from class: com.bytedance.android.livesdk.chatroom.roommanage.manage.banuser.binder.LiveRoomBanUserViewHolder$bindUser$1
                        @Override // X.InterfaceC1882607Iv
                        public final void LIZ() {
                            C21239517xO c21239517xO = holder;
                            LiveRoomBanUserPresenter liveRoomBanUserPresenter2 = c21239517xO.a;
                            User user2 = user;
                            liveRoomBanUserPresenter2.LIZJ(user2, new ALambdaS568S0200000_43(c21239517xO, user2, 17));
                        }

                        @Override // X.InterfaceC1882607Iv
                        public final void LIZIZ() {
                            C21239517xO c21239517xO = holder;
                            LiveRoomBanUserPresenter liveRoomBanUserPresenter2 = c21239517xO.a;
                            User user2 = user;
                            liveRoomBanUserPresenter2.LIZIZ(user2, new ALambdaS568S0200000_43(c21239517xO, user2, 18));
                        }
                    });
                } else {
                    holder.b.setImageResource(R.drawable.__res_0x7f086941);
                    holder.c.setText("");
                    UtilityKotlinExtentionsKt.LJIJI(holder.h);
                }
                User user2 = item.LIZIZ;
                if (user2 != null) {
                    String nickName2 = user2.getNickName();
                    if (nickName2 != null) {
                        str = nickName2;
                    }
                    if (str.length() <= 7) {
                        holder.g.setText(str);
                    } else {
                        TextView textView2 = holder.g;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(StringsKt___StringsKt.take(str, 7));
                        sb2.append("...");
                        textView2.setText(StringBuilderCache.release(sb2));
                    }
                } else {
                    holder.g.setText("");
                }
                if (item.LIZJ >= 0) {
                    UtilityKotlinExtentionsKt.LJIL(holder.f);
                    holder.f.setText(TimeUtils.formatLiveRoomOpTime(item.LIZJ * 1000));
                } else {
                    UtilityKotlinExtentionsKt.LJIJI(holder.f);
                }
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(context);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(c849740XEz);
        this.f = new C21238917xI(linearLayoutManager, liveRoomBanUserPresenter);
    }
}
