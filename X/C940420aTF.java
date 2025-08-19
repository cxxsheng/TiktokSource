package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.Appointment;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.xtab.LiveXtabMoreFooterUtils;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aTF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C940420aTF extends FrameLayout implements C1ER7 {
    public final RecyclerView a;
    public final C940430aTG b;
    public final int c;
    public float d;
    public final C931200aEN e;

    @Override // X.C1ER7
    public final void LJIJJLI() {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        this.b.LJIJJLI();
        int itemCount = this.b.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            RecyclerView recyclerView = this.a;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            boolean z = viewHolderFindViewHolderForAdapterPosition instanceof AbstractViewOnAttachStateChangeListenerC940390aTC;
        }
    }

    @Override // X.C1ER7
    public final void LJIILIIL() {
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
        if (!LiveXtabMoreFooterUtils.LIZLLL) {
            this.e.d.clear();
        }
        LiveXtabMoreFooterUtils.LIZLLL = false;
        this.b.getClass();
        int itemCount = this.b.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            RecyclerView recyclerView = this.a;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            } else {
                viewHolderFindViewHolderForAdapterPosition = null;
            }
            boolean z = viewHolderFindViewHolderForAdapterPosition instanceof AbstractViewOnAttachStateChangeListenerC940390aTC;
        }
    }

    @Override // X.C1ER7
    public final void LLII() {
        AbstractViewOnAttachStateChangeListenerC940390aTC abstractViewOnAttachStateChangeListenerC940390aTC;
        this.e.d.clear();
        C940430aTG c940430aTG = this.b;
        c940430aTG.d = false;
        int itemCount = c940430aTG.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            RecyclerView recyclerView = this.a;
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            }
            if ((viewHolderFindViewHolderForAdapterPosition instanceof AbstractViewOnAttachStateChangeListenerC940390aTC) && (abstractViewOnAttachStateChangeListenerC940390aTC = (AbstractViewOnAttachStateChangeListenerC940390aTC) viewHolderFindViewHolderForAdapterPosition) != null) {
                abstractViewOnAttachStateChangeListenerC940390aTC.l2();
            }
        }
    }

    @Override // X.C1ER7
    public final void LLJIJIL() {
        AbstractViewOnAttachStateChangeListenerC940390aTC abstractViewOnAttachStateChangeListenerC940390aTC;
        this.b.getClass();
        int itemCount = this.b.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            RecyclerView recyclerView = this.a;
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            }
            if ((viewHolderFindViewHolderForAdapterPosition instanceof AbstractViewOnAttachStateChangeListenerC940390aTC) && (abstractViewOnAttachStateChangeListenerC940390aTC = (AbstractViewOnAttachStateChangeListenerC940390aTC) viewHolderFindViewHolderForAdapterPosition) != null) {
                abstractViewOnAttachStateChangeListenerC940390aTC.j2();
            }
        }
    }

    @Override // X.C1ER7
    public final void LLLFFI() {
        AbstractViewOnAttachStateChangeListenerC940390aTC abstractViewOnAttachStateChangeListenerC940390aTC;
        this.e.d.clear();
        this.b.notifyDataSetChanged();
        int itemCount = this.b.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            RecyclerView recyclerView = this.a;
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            }
            if ((viewHolderFindViewHolderForAdapterPosition instanceof AbstractViewOnAttachStateChangeListenerC940390aTC) && (abstractViewOnAttachStateChangeListenerC940390aTC = (AbstractViewOnAttachStateChangeListenerC940390aTC) viewHolderFindViewHolderForAdapterPosition) != null) {
                abstractViewOnAttachStateChangeListenerC940390aTC.i2();
            }
        }
    }

    @Override // X.C1ER7
    public final void onPageRefresh() {
        AbstractViewOnAttachStateChangeListenerC940390aTC abstractViewOnAttachStateChangeListenerC940390aTC;
        int itemCount = this.b.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            RecyclerView recyclerView = this.a;
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            }
            if ((viewHolderFindViewHolderForAdapterPosition instanceof AbstractViewOnAttachStateChangeListenerC940390aTC) && (abstractViewOnAttachStateChangeListenerC940390aTC = (AbstractViewOnAttachStateChangeListenerC940390aTC) viewHolderFindViewHolderForAdapterPosition) != null) {
                abstractViewOnAttachStateChangeListenerC940390aTC.k2();
            }
        }
    }

    @Override // X.C1ER7
    public final void onSkyLightShow() {
        AbstractViewOnAttachStateChangeListenerC940390aTC abstractViewOnAttachStateChangeListenerC940390aTC;
        this.e.d.clear();
        this.b.onSkyLightShow();
        int itemCount = this.b.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            RecyclerView recyclerView = this.a;
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
            if (recyclerView != null) {
                viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            }
            if ((viewHolderFindViewHolderForAdapterPosition instanceof AbstractViewOnAttachStateChangeListenerC940390aTC) && (abstractViewOnAttachStateChangeListenerC940390aTC = (AbstractViewOnAttachStateChangeListenerC940390aTC) viewHolderFindViewHolderForAdapterPosition) != null) {
                abstractViewOnAttachStateChangeListenerC940390aTC.m2();
            }
        }
    }

    @Override // X.C1ER7
    public final void LJJJJ(List<? extends FeedItem> list) {
        this.b.LJJJJ(list);
    }

    public final void setSkylightShowingAction(Function0<Boolean> function0) {
        this.e.e = function0;
    }

    @Override // X.C1ER7
    public final boolean LJLLLL(List<? extends FeedItem> list) {
        if (list == null || list.size() != 0) {
            return true;
        }
        return false;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.sky.LiveXTabSkyLightListView", "com_ss_android_ugc_aweme_xtab_skylight_LiveXTabSkyLightListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0aTS] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0aTE] */
    public C940420aTF(final Context context) throws Throwable {
        final float f;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C940430aTG c940430aTG = new C940430aTG();
        this.b = c940430aTG;
        this.c = C915890Zpg.LIZIZ(40);
        C931200aEN c931200aEN = new C931200aEN(context, new InterfaceC931210aEO() { // from class: X.0aTE
            @Override // X.InterfaceC931210aEO
            public final void LIZ(int i) {
                AbstractViewOnAttachStateChangeListenerC940390aTC abstractViewOnAttachStateChangeListenerC940390aTC;
                FeedItem feedItemLLLLIL;
                RecyclerView recyclerView = this.LIZ.a;
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = null;
                if (recyclerView != null) {
                    viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                }
                if ((viewHolderFindViewHolderForAdapterPosition instanceof AbstractViewOnAttachStateChangeListenerC940390aTC) && (abstractViewOnAttachStateChangeListenerC940390aTC = (AbstractViewOnAttachStateChangeListenerC940390aTC) viewHolderFindViewHolderForAdapterPosition) != null && (feedItemLLLLIL = this.LIZ.b.LLLLIL(i)) != null) {
                    abstractViewOnAttachStateChangeListenerC940390aTC.h2(feedItemLLLLIL);
                }
            }

            @Override // X.InterfaceC931210aEO
            public final long getItemId(int i) {
                FeedItem feedItemLLLLIL = this.LIZ.b.LLLLIL(i);
                if (feedItemLLLLIL == null) {
                    return 0L;
                }
                if (feedItemLLLLIL.getRoom() != null) {
                    return feedItemLLLLIL.getRoom().getRoomId();
                }
                Appointment appointment = feedItemLLLLIL.appointment;
                if (appointment == null) {
                    return 0L;
                }
                return appointment.appointmentId;
            }
        });
        this.e = c931200aEN;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2283, this, true);
        final RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wok);
        this.a = recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
            recyclerView.setAdapter(c940430aTG);
            recyclerView.addItemDecoration(c931200aEN);
            if (C0ZUU.LIZ()) {
                f = 0.75f;
            } else {
                f = 1.5f;
            }
            final float f2 = C0ZUU.LIZ() ? 1.5f : 3.0f;
            final ?? r0 = new C1IHS() { // from class: X.0aTS
                @Override // X.C1IHS
                public final View getView() {
                    return recyclerView;
                }

                @Override // X.C1IHS
                public final boolean LIZ() {
                    return !recyclerView.canScrollHorizontally(1);
                }

                @Override // X.C1IHS
                public final boolean LIZIZ() {
                    return !recyclerView.canScrollHorizontally(-1);
                }
            };
            C1IHO c1iho = new C1IHO(r0, f, f2) { // from class: X.1IHH
                @Override // X.C1IHO
                public final C1IHL LIZIZ() {
                    return new C1IHL() { // from class: X.1IHJ
                        {
                            this.LIZ = View.TRANSLATION_X;
                        }

                        @Override // X.C1IHL
                        public final void LIZ(View view) {
                            this.LIZIZ = view.getTranslationX();
                            this.LIZJ = view.getWidth();
                        }
                    };
                }

                @Override // X.C1IHO
                public final C1IHG LIZJ() {
                    return new C1IHG() { // from class: X.1IHE
                        @Override // X.C1IHG
                        public final boolean LIZ(MotionEvent motionEvent, View view) {
                            boolean z = false;
                            if (motionEvent.getHistorySize() == 0) {
                                return false;
                            }
                            float y = motionEvent.getY(0) - motionEvent.getHistoricalY(0, 0);
                            float x = motionEvent.getX(0) - motionEvent.getHistoricalX(0, 0);
                            if (Math.abs(x) < Math.abs(y)) {
                                return false;
                            }
                            this.LIZ = view.getTranslationX();
                            this.LIZIZ = x;
                            if (x > 0.0f) {
                                z = true;
                            }
                            this.LIZJ = z;
                            return true;
                        }
                    };
                }

                @Override // X.C1IHO
                public final void LIZLLL(float f3, View view) {
                    view.setTranslationX(f3);
                }

                @Override // X.C1IHO
                public final void LJ(View view, float f3, MotionEvent motionEvent) {
                    view.setTranslationX(f3);
                    motionEvent.offsetLocation(f3 - motionEvent.getX(0), 0.0f);
                }
            };
            c1iho.LIZ(new C1IHU() { // from class: X.0aTJ
                @Override // X.C1IHU
                public final void LIZ(float f3) {
                    this.LIZ.d = f3;
                }
            });
            c1iho.g = new C1IHV() { // from class: X.0aTH
                public final /* synthetic */ String LIZJ = "homepage_xlive";

                @Override // X.C1IHV
                public final void LIZ(int i, int i2) {
                    if (this.LIZ.b.isShowFooter() && i == 2 && i2 == 3 && Math.abs(this.LIZ.d) > this.LIZ.c) {
                        Lazy lazy = LiveXtabMoreFooterUtils.LIZ;
                        LiveXtabMoreFooterUtils.LIZ(context, MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from_merge", this.LIZJ), TuplesKt.to("enter_method", "card_cover_more"), TuplesKt.to("action_type", "click")));
                    }
                }
            };
        }
    }
}
