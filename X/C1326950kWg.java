package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.ReadableMapWrapper;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedEventCardClientData;
import com.ss.android.ugc.aweme.hotspot.lynx.horizontallist.HotSpotHorizontalLayoutManager;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.ugc.aweme.FeedEventCardInfo;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0kWg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1326950kWg extends FrameLayout implements ByteXGenericLifecycleObserver {
    public boolean a;
    public final Lazy b;
    public String c;
    public String d;
    public final C1326920kWd e;
    public final C1326890kWa f;
    public final RecyclerView g;
    public boolean h;
    public final Lazy i;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    private final IAwemeService getAwemeManager() {
        return (IAwemeService) this.i.getValue();
    }

    private final C934320aJP getHolderStateViewModel() {
        return (C934320aJP) this.b.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Iterator<AbstractC1326900kWb> it = this.f.d.iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
    }

    public final void LIZIZ() {
        ComponentActivity componentActivity;
        Activity activity = ViewUtils.getActivity(getContext());
        if (!(activity instanceof FragmentActivity) || (componentActivity = (ComponentActivity) activity) == null || !componentActivity.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED) || !this.a) {
            return;
        }
        C1326890kWa c1326890kWa = this.f;
        Iterator<AbstractC1326900kWb> it = c1326890kWa.d.iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
        C1327020kWn c1327020kWn = c1326890kWa.a;
        c1327020kWn.LJIIJ = true;
        c1327020kWn.LIZ();
    }

    public final void setHolderHeight$hotspotfeed_release(int i) {
        this.e.LIZ = i;
        if (this.h) {
            this.f.notifyDataSetChanged();
        }
    }

    public final void setHolderWidth$hotspotfeed_release(int i) {
        this.e.LIZIZ = i;
        if (this.h) {
            this.f.notifyDataSetChanged();
        }
    }

    public final void setItemSpace$hotspotfeed_release(int i) {
        this.e.LJ = i;
        if (this.h) {
            this.f.notifyDataSetChanged();
        }
    }

    public final void setSchemaConfig$hotspotfeed_release(ReadableMapWrapper config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.e.LJFF = config;
    }

    public final void setLeftMargin$hotspotfeed_release(int i) {
        C1326920kWd c1326920kWd = this.e;
        c1326920kWd.LIZJ = i;
        this.g.setPadding(i, 0, c1326920kWd.LIZLLL, 0);
        if (this.h) {
            this.f.notifyDataSetChanged();
        }
    }

    public final void setRightMargin$hotspotfeed_release(int i) {
        C1326920kWd c1326920kWd = this.e;
        int i2 = i - c1326920kWd.LJ;
        c1326920kWd.LIZLLL = i2;
        this.g.setPadding(c1326920kWd.LIZJ, 0, i2, 0);
        if (this.h) {
            this.f.notifyDataSetChanged();
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hot.ly.horizontallist.HotSpotHorizontalVideoListView", "com_ss_android_ugc_aweme_hotspot_lynx_horizontallist_HotSpotHorizontalVideoListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1326950kWg(Context context) throws Throwable {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d15e7, this, true);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS553S0200000_28(context, this, 49));
        this.c = "";
        this.d = "";
        C1326920kWd c1326920kWd = new C1326920kWd();
        this.e = c1326920kWd;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4gd_res_0x7f0ac5ac);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.g = recyclerView;
        Activity activity = ViewUtils.getActivity(context);
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        C1326890kWa c1326890kWa = new C1326890kWa(new C1327020kWn(recyclerView, (FragmentActivity) activity, c1326920kWd), c1326920kWd);
        this.f = c1326890kWa;
        recyclerView.setLayoutManager(new HotSpotHorizontalLayoutManager(context));
        recyclerView.setHasFixedSize(true);
        recyclerView.setAdapter(c1326890kWa);
        this.i = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(357));
    }

    public final void LIZ(String id) {
        String str;
        int theme;
        FeedEventCardClientData feedEventCardClientData;
        List<Aweme> awemeList;
        FeedEventCardClientData feedEventCardClientData2;
        Intrinsics.checkNotNullParameter(id, "id");
        this.c = id;
        getHolderStateViewModel();
        Aweme awemeById = getAwemeManager().getAwemeById(id);
        if (!(awemeById instanceof Aweme)) {
            awemeById = null;
        }
        if (awemeById != null || ((awemeById = getHolderStateViewModel().a.getValue()) != null && StringsKt__StringsJVMKt.equals$default(awemeById.getAid(), id, false, 2, null))) {
            FeedEventCardInfo feedEventCardInfo = awemeById.feedEventCardInfo;
            if (feedEventCardInfo == null || (str = feedEventCardInfo.extra) == null) {
                str = "";
            }
            if (!TextUtils.isEmpty(str)) {
                String strOptString = new JSONObject(str).optString("libfinsert_task_id");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                this.d = strOptString;
            }
            C1326920kWd c1326920kWd = this.e;
            FeedEventCardInfo feedEventCardInfo2 = awemeById.feedEventCardInfo;
            if (feedEventCardInfo2 != null && (feedEventCardClientData2 = feedEventCardInfo2.clientData) != null) {
                theme = feedEventCardClientData2.getTheme();
            } else {
                theme = 0;
            }
            c1326920kWd.LJI = theme;
            boolean zIsLiveAvailable = LiveOuterService.LLLLLLIL().isLiveAvailable();
            FeedEventCardInfo feedEventCardInfo3 = awemeById.feedEventCardInfo;
            if (feedEventCardInfo3 != null && (feedEventCardClientData = feedEventCardInfo3.clientData) != null && (awemeList = feedEventCardClientData.getAwemeList()) != null && (!awemeList.isEmpty())) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : awemeList) {
                    Aweme aweme = (Aweme) obj;
                    if (zIsLiveAvailable || !aweme.isLive()) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((Aweme) it.next()).setRequestId(awemeById.getRequestId());
                }
                if (!arrayList.isEmpty()) {
                    this.h = true;
                    C1326890kWa c1326890kWa = this.f;
                    String taskId = this.d;
                    c1326890kWa.getClass();
                    Intrinsics.checkNotNullParameter(taskId, "taskId");
                    c1326890kWa.c = arrayList;
                    c1326890kWa.e = taskId;
                    c1326890kWa.notifyDataSetChanged();
                }
            }
        }
    }
}
