package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.ui.SSGridLayoutManager;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.EmojiDetail;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.FixedChatInfo;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.widget.ui.ogc.OGCFixedSelectPanel$initView$1$1;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r9L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581560r9L extends RelativeLayout {
    public FixedChatInfo a;
    public RecyclerView b;
    public C849740XEz c;
    public InterfaceC1581650r9U d;
    public final CompositeDisposable e;
    public int f;
    public int g;

    public final FixedChatInfo getOgcFixedChatInfo() {
        return this.a;
    }

    private final RecyclerView.ItemDecoration getItemDecoration() {
        return new RecyclerView.ItemDecoration() { // from class: X.0rCo
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                if (childAdapterPosition < this.a.f) {
                    outRect.top = C1621630sBy.LIZJ(17.0f);
                }
                outRect.left = this.a.getHorSpaceOffset() * (childAdapterPosition % this.a.f);
                outRect.right = 0;
                outRect.bottom = C1621630sBy.LIZJ(8.0f);
            }
        };
    }

    public final int getHorSpaceOffset() {
        int iLJJI;
        if (this.g == -1) {
            if (PadConfigUtils.LIZJ()) {
                iLJJI = UtilityKotlinExtentionsKt.LJIIJ(375);
            } else {
                iLJJI = C1621630sBy.LJJI();
            }
            int iLIZJ = (iLJJI - C1621630sBy.LIZJ(32.0f)) - (this.f * C1621630sBy.LIZJ(80.0f));
            int i = this.f;
            this.g = iLIZJ / (i * (i - 1));
        }
        return this.g;
    }

    public final void setOgcFixedChatInfo(FixedChatInfo fixedChatInfo) {
        this.a = fixedChatInfo;
    }

    public final void setOnSubscribeEmojiSendListener(InterfaceC1581650r9U listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d = listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1581560r9L(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new CompositeDisposable();
        this.f = 4;
        this.g = -1;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d42b1, this);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.ui.ogc.OGCFixedSelectPanel", "com_bytedance_android_livesdk_widget_ui_ogc_OGCFixedSelectPanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(boolean z) {
        int i;
        List<EmojiDetail> list;
        if (z) {
            i = 4;
        } else {
            i = 8;
        }
        this.f = i;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sh9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C849740XEz c849740XEz = new C849740XEz();
        final OGCFixedSelectPanel$initView$1$1 oGCFixedSelectPanel$initView$1$1 = new OGCFixedSelectPanel$initView$1$1(this);
        c849740XEz.LLLLJI(EmojiDetail.class, new C0XF0<EmojiDetail, C1268804r5>(oGCFixedSelectPanel$initView$1$1) { // from class: X.04r6
            public final Function1<EmojiDetail, Unit> b;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(oGCFixedSelectPanel$initView$1$1, "clickListener");
                this.b = oGCFixedSelectPanel$initView$1$1;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cf9, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C1268804r5(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, EmojiDetail emojiDetail) {
                C1268804r5 holder = (C1268804r5) viewHolder;
                EmojiDetail item = emojiDetail;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.getClass();
                ImageLoader.LJFF(holder.a, item.b);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS16S0200000_2(holder, item, 1308));
                Function1<EmojiDetail, Unit> listener = this.b;
                Intrinsics.checkNotNullParameter(listener, "listener");
                holder.b = listener;
            }
        });
        this.c = c849740XEz;
        RecyclerView recyclerView = this.b;
        C849740XEz c849740XEz2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        C849740XEz c849740XEz3 = this.c;
        if (c849740XEz3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("multiAdapter");
            c849740XEz3 = null;
        }
        recyclerView.setAdapter(c849740XEz3);
        recyclerView.setLayoutManager(new SSGridLayoutManager(recyclerView.getContext(), this.f, 1));
        recyclerView.addItemDecoration(getItemDecoration());
        recyclerView.setHasFixedSize(true);
        FixedChatInfo fixedChatInfo = this.a;
        if (fixedChatInfo != null && (list = fixedChatInfo.b) != null && (!list.isEmpty())) {
            C849740XEz c849740XEz4 = this.c;
            if (c849740XEz4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("multiAdapter");
                c849740XEz4 = null;
            }
            List<EmojiDetail> listEmptyList = fixedChatInfo.b;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            c849740XEz4.setItems(listEmptyList);
            C849740XEz c849740XEz5 = this.c;
            if (c849740XEz5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("multiAdapter");
            } else {
                c849740XEz2 = c849740XEz5;
            }
            c849740XEz2.notifyDataSetChanged();
        }
    }
}
