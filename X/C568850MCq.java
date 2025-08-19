package X;

import Y.ASListenerS2S0200000_13;
import android.animation.Animator;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResultLauncher;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.abtest.IMExperienceOpt;
import com.ss.android.ugc.aweme.im.abtest.SettingsQuickAlbumBehaviorTrack;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.helper.MediaChooseHelper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewholder.MediaChooseViewHolder2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploaderSpeedProbe;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.exview.ExViewStub;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0MCq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C568850MCq extends ExViewStub {
    public final SessionInfo a;
    public final ActivityResultLauncher<Intent> b;
    public RecyclerView c;
    public C560770LsG d;
    public MediaChooseViewModel2 e;
    public Function0<Unit> f;
    public Animator g;
    public boolean h;
    public FrameLayout i;
    public Drawable j;
    public final int k;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1cf0;
    }

    public final void LIZJ() {
        InterfaceC560780LsH interfaceC560780LsH;
        MediaChooseViewModel2 mediaChooseViewModel2 = this.e;
        if (mediaChooseViewModel2 != null) {
            mediaChooseViewModel2.ul1().setValue(new ArrayList());
        }
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            recyclerView.scrollToPosition(0);
        }
        MediaChooseHelper.LIZIZ("clearData swapCursor null");
        C560770LsG c560770LsG = this.d;
        if (c560770LsG != null && (interfaceC560780LsH = c560770LsG.LIZ) != null) {
            interfaceC560780LsH.LIZJ(null);
        }
    }

    public final int LIZLLL() {
        int paddingBottom;
        boolean z = C568870MCs.LIZ;
        if (!C568870MCs.LIZ) {
            return this.k;
        }
        int i = this.k;
        FrameLayout frameLayout = this.i;
        int paddingTop = 0;
        if (frameLayout != null) {
            paddingBottom = frameLayout.getPaddingBottom();
        } else {
            paddingBottom = 0;
        }
        int i2 = i + paddingBottom;
        FrameLayout frameLayout2 = this.i;
        if (frameLayout2 != null) {
            paddingTop = frameLayout2.getPaddingTop();
        }
        return i2 + paddingTop;
    }

    @Override // com.ss.android.ugc.exview.ExViewStub, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.exview.ExViewStub, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        EventBusWrapper.unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C558270LoE e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (this.a.isSameConversation(e.LIZ) && !this.a.getFromHalfScreen()) {
            if (e.LIZIZ) {
                FrameLayout frameLayout = this.i;
                if (frameLayout != null) {
                    frameLayout.setBackgroundColor(0);
                }
                RecyclerView recyclerView = this.c;
                if (recyclerView != null) {
                    recyclerView.setBackgroundColor(0);
                    return;
                }
                return;
            }
            FrameLayout frameLayout2 = this.i;
            if (frameLayout2 != null) {
                frameLayout2.setBackground(this.j);
            }
            RecyclerView recyclerView2 = this.c;
            if (recyclerView2 == null) {
                return;
            }
            recyclerView2.setBackground(this.j);
        }
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        RecyclerView recyclerView;
        ViewGroup.LayoutParams layoutParams;
        RecyclerView.Adapter<MediaChooseViewHolder2> adapterLIZ;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        MediaChooseViewModel2 mediaChooseViewModel2 = this.e;
        Drawable background = null;
        if (mediaChooseViewModel2 != null) {
            this.i = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.iug);
            RecyclerView recyclerView2 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.wl_);
            this.c = recyclerView2;
            if (recyclerView2 != null) {
                recyclerView2.setLayoutManager(new LinearLayoutManager(parentView.getContext(), 0, false));
            }
            C560770LsG c560770LsG = new C560770LsG(mediaChooseViewModel2, this.b, this.a.getConversationId());
            RecyclerView recyclerView3 = this.c;
            if (recyclerView3 != null) {
                layoutParams = recyclerView3.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (IMExperienceOpt.LIZ(12)) {
                Context context = parentView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                marginLayoutParams.height = ZoomUtils.LJI(context, 82);
            } else {
                marginLayoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 82, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            RecyclerView recyclerView4 = this.c;
            if (recyclerView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView4, marginLayoutParams);
            }
            RecyclerView recyclerView5 = this.c;
            if (recyclerView5 != null) {
                InterfaceC560780LsH interfaceC560780LsH = c560770LsG.LIZ;
                if (interfaceC560780LsH != null) {
                    adapterLIZ = interfaceC560780LsH.LIZ();
                } else {
                    adapterLIZ = null;
                }
                recyclerView5.setAdapter(adapterLIZ);
            }
            this.d = c560770LsG;
            BDUploaderSpeedProbe.LIZIZ();
        }
        if (ABIMExperienceOptPart1.LJIILJJIL()) {
            FrameLayout frameLayout = this.i;
            if (frameLayout != null) {
                frameLayout.setBackgroundColor(ABIMExperienceOptPart1.LIZIZ());
            }
            RecyclerView recyclerView6 = this.c;
            if (recyclerView6 != null) {
                recyclerView6.setBackgroundColor(ABIMExperienceOptPart1.LIZIZ());
            }
        } else {
            String str = C1720520ulT.LIZ;
            C1720520ulT.LIZIZ(this.i);
            C1720520ulT.LIZIZ(this.c);
        }
        FrameLayout frameLayout2 = this.i;
        if (frameLayout2 != null) {
            background = frameLayout2.getBackground();
        }
        this.j = background;
        if (C1722330uoO.LIZ(Boolean.valueOf(this.a.getFromHalfScreen()), this.a.getConversationId())) {
            FrameLayout frameLayout3 = this.i;
            if (frameLayout3 != null) {
                frameLayout3.setBackgroundColor(0);
            }
            RecyclerView recyclerView7 = this.c;
            if (recyclerView7 != null) {
                recyclerView7.setBackgroundColor(0);
            }
        }
        if (((Boolean) SettingsQuickAlbumBehaviorTrack.LIZ.getValue()).booleanValue() && (recyclerView = this.c) != null) {
            recyclerView.addOnScrollListener(new ASListenerS2S0200000_13(this, 1));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C568850MCq(ViewStub viewStub, SessionInfo sessionInfo, ActivityResultLauncher<Intent> launcher) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        this.a = sessionInfo;
        this.b = launcher;
        Context context = viewStub.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.k = C568860MCr.LIZ(context, 82.0d);
    }
}
