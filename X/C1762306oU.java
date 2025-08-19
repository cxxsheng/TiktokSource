package X;

import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.floatwindow.applywindow.LinkmicApplyFloatWindowManager;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdk.chatroom.model.interact.IGetUserWaitingRankResult;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06oU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1762306oU extends FrameLayout {
    public final InterfaceC1657506Ug a;
    public HSImageView b;
    public HSImageView c;
    public RecyclerView d;
    public ViewGroup e;
    public TextView f;
    public TextView g;
    public ViewGroup h;
    public TextView i;
    public ViewGroup j;
    public TextView k;
    public IRoom l;

    /* renamed from: m, reason: collision with root package name */
    public final List<ILinkPlayerInfoBridge> f1223m;
    public IGetUserWaitingRankResult n;
    public C1762506oW o;

    public final void LIZJ(IGetUserWaitingRankResult waitingRankResult) {
        Intrinsics.checkNotNullParameter(waitingRankResult, "waitingRankResult");
        this.n = waitingRankResult;
        if (waitingRankResult.getRank() > 99) {
            TextView textView = this.i;
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119bc0, "99+"));
                return;
            }
            return;
        }
        TextView textView2 = this.i;
        if (textView2 == null) {
            return;
        }
        textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119bc0, Long.valueOf(waitingRankResult.getRank())));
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.fl.applywindow.LinkmicApplyFloatView", "com_bytedance_android_live_liveinteract_floatwindow_applywindow_LinkmicApplyFloatView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(List<? extends ILinkPlayerInfoBridge> newOnlineUserList) {
        String idString;
        Intrinsics.checkNotNullParameter(newOnlineUserList, "newOnlineUserList");
        ArrayList arrayList = (ArrayList) newOnlineUserList;
        if (arrayList.size() == ((ArrayList) this.f1223m).size()) {
            List<Pair> listZip = CollectionsKt___CollectionsKt.zip(arrayList, this.f1223m);
            if ((listZip instanceof Collection) && listZip.isEmpty()) {
                return;
            }
            for (Pair pair : listZip) {
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) pair.getFirst();
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = (ILinkPlayerInfoBridge) pair.getSecond();
                IBaseUser user = iLinkPlayerInfoBridge.getUser();
                String idString2 = null;
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                IBaseUser user2 = iLinkPlayerInfoBridge2.getUser();
                if (user2 != null) {
                    idString2 = user2.getIdString();
                }
                if (!Intrinsics.areEqual(idString, idString2)) {
                }
            }
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.f1223m;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        C1762506oW c1762506oW = this.o;
        if (c1762506oW != null) {
            c1762506oW.notifyDataSetChanged();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v2, types: [X.06oW] */
    public C1762306oU(Context context, LinkmicApplyFloatWindowManager listener) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        final ArrayList arrayList = new ArrayList();
        this.f1223m = arrayList;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3f01, this);
        this.b = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i_a_res_0x7f0a3fb2);
        this.c = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i_b_res_0x7f0a3fb3);
        this.d = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i_j_res_0x7f0a3fbb);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i_h_res_0x7f0a3fb9);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i_i_res_0x7f0a3fba);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i_9_res_0x7f0a3fad);
        this.h = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i_8_res_0x7f0a3fac);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i_m_res_0x7f0a3fbe);
        this.j = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i_7_res_0x7f0a3fab);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.i_f_res_0x7f0a3fb7);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS41S0100000_3(this, 56));
        HSImageView hSImageView = this.c;
        if (hSImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView, new ACListenerS41S0100000_3(this, 57));
        }
        final Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.o = new RecyclerView.Adapter<RecyclerView.ViewHolder>(context2, arrayList) { // from class: X.06oW
            public final Context a;
            public final List<? extends ILinkPlayerInfoBridge> b;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                if (this.b.size() > 4) {
                    return 4;
                }
                return this.b.size();
            }

            {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(arrayList, "onlineUserList");
                this.a = context2;
                this.b = arrayList;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d3cdd, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C1762606oX(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                IImageModel avatarThumb;
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                ILinkPlayerInfoBridge playerInfo = this.b.get(i);
                if (viewHolder instanceof C1762606oX) {
                    C1762606oX c1762606oX = (C1762606oX) viewHolder;
                    c1762606oX.getClass();
                    Intrinsics.checkNotNullParameter(playerInfo, "playerInfo");
                    HSImageView hSImageView2 = c1762606oX.a;
                    IBaseUser user = playerInfo.getUser();
                    if (user != null) {
                        avatarThumb = user.getAvatarThumb();
                    } else {
                        avatarThumb = null;
                    }
                    ImageUtil.LJIIL(hSImageView2, avatarThumb);
                }
                if (i > 0) {
                    View itemView = viewHolder.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                    int i2 = -C1621630sBy.LIZJ(10.0f);
                    if (itemView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.LayoutParams layoutParams = itemView.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(i2, 0, 0, 0);
                        itemView.requestLayout();
                    }
                }
            }
        };
        RecyclerView recyclerView = this.d;
        if (recyclerView != null) {
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
            linearLayoutManager.setOrientation(0);
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView2 = this.d;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.o);
        }
    }

    public final void LIZ(int i, int i2, String tips) {
        Intrinsics.checkNotNullParameter(tips, "tips");
        if (i == 5) {
            this.a.LIZIZ();
            ViewGroup viewGroup = this.e;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            }
            RecyclerView recyclerView = this.d;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            ViewGroup viewGroup2 = this.h;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
            ViewGroup viewGroup3 = this.j;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(8);
            }
        }
        TextView textView = this.f;
        if (textView != null) {
            textView.setText(tips);
        }
        TextView textView2 = this.f;
        if (textView2 != null) {
            textView2.setTextSize(i2);
        }
        TextView textView3 = this.g;
        if (textView3 != null) {
            textView3.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119b1b, Integer.valueOf(i)));
        }
    }
}
