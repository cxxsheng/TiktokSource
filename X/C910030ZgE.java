package X;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.log.FloatWindowDebugLog;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.view.MenuType;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZgE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C910030ZgE extends LinearLayout implements InterfaceC1458260nwT {
    public final CompositeDisposable a;
    public final String b;
    public HybridCard c;

    @Override // X.InterfaceC1458260nwT
    public final RecyclerView LLLLII() {
        return null;
    }

    @Override // X.InterfaceC1458260nwT
    public final List<View> e1() {
        return null;
    }

    @Override // android.view.View, X.InterfaceC1458260nwT
    public View getRootView() {
        return this;
    }

    @Override // X.InterfaceC1458260nwT
    public RecyclerView.ViewHolder getViewHolder() {
        return null;
    }

    @Override // X.InterfaceC1458260nwT
    public MenuType getType() {
        return MenuType.MANAGEMENT;
    }

    @Override // X.InterfaceC1458260nwT
    public final void bind() {
        setVisibility(8);
    }

    @Override // X.InterfaceC1458260nwT
    public final void onHide() {
        FloatWindowDebugLog.LIZIZ("MessagePanelHolder", "onHide");
        this.a.clear();
        ALogger.d("team_apply_tag", "releaseHybridCard");
        HybridCard hybridCard = this.c;
        if (hybridCard != null) {
            hybridCard.release();
        }
        this.c = null;
    }

    private final HybridCard getHybridCard() {
        Object objCreateFailure;
        try {
            objCreateFailure = C1472005il.LIZIZ(this.b, MapsKt__MapsKt.emptyMap());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.bg.gam.fl.v.hol.man23", "gelysc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String str = this.b;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = str;
        }
        String str2 = (String) objCreateFailure;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynxSchema:");
        sb.append(str2);
        ALogger.d("team_apply_tag", StringBuilderCache.release(sb));
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.getService(IBrowserService.class);
        if (iBaseBrowserService == null) {
            return null;
        }
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Uri uri = Uri.parse(str2);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return iBaseBrowserService.getHybridCard(context, uri, null);
    }

    @Override // X.InterfaceC1458260nwT
    public final void onShow() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHybridCard==null:");
        if (this.c == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        ALogger.d("team_apply_tag", StringBuilderCache.release(sb));
        ALogger.d("team_apply_tag", "releaseHybridCard");
        HybridCard hybridCard = this.c;
        if (hybridCard != null) {
            hybridCard.release();
        }
        this.c = null;
        HybridCard hybridCard2 = getHybridCard();
        this.c = hybridCard2;
        if (hybridCard2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            addView(hybridCard2, new LinearLayout.LayoutParams(-1, -1));
        }
        HybridCard hybridCard3 = this.c;
        if (hybridCard3 != null) {
            hybridCard3.load(null, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C910030ZgE(Context context) throws Throwable {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3c05, this, true);
        this.a = new CompositeDisposable();
        this.b = new SSettingKey<String>() { // from class: X.0ZMo
        }.getValue();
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.bg.gam.fl.v.hol.man23", "com_bytedance_android_live_broadcast_bgbroadcast_game_floatwindow_view_holder_ManageTeamPanelHolderV3_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
