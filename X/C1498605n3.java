package X;

import Y.ACListenerS16S0200000_2;
import Y.AObjectS142S0100000_2;
import Y.AObjectS64S0200000_2;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxCheckBox;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.05n3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1498605n3 extends C2ItemViewHolder {
    public final C1499105n8 h;
    public final C564870Lys i;
    public final String j;
    public DuxCheckBox k;
    public DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public DuxTextView f1188m;
    public AppCompatImageView n;
    public final AObjectS142S0100000_2 o;
    public final AObjectS64S0200000_2 p;
    public final AObjectS142S0100000_2 q;
    public final AObjectS142S0100000_2 r;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
    public final void i2() {
        MutableLiveData<Boolean> mutableLiveData;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        C1499105n8 c1499105n8 = this.h;
        if (c1499105n8 != null && (nextLiveData2 = c1499105n8.c) != null) {
            nextLiveData2.removeObserver(this.o);
        }
        C1499105n8 c1499105n82 = this.h;
        if (c1499105n82 != null && (nextLiveData = c1499105n82.d) != null) {
            nextLiveData.removeObserver(this.r);
        }
        C1499105n8 c1499105n83 = this.h;
        if (c1499105n83 != null && (mutableLiveData = c1499105n83.i) != null) {
            mutableLiveData.removeObserver(this.q);
        }
        DuxCheckBox duxCheckBox = this.k;
        if (duxCheckBox != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxCheckBox, null);
        }
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    public final boolean j2() {
        C1B9D c1b9d;
        Aweme aweme;
        C2Model mCurrentData = getMCurrentData();
        if ((mCurrentData instanceof C1B9D) && (c1b9d = (C1B9D) mCurrentData) != null && (aweme = c1b9d.b) != null) {
            DownLoadUtils.LIZ.getClass();
            if (DownLoadUtils.LIZ(aweme) && !DownLoadUtils.LIZLLL(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder
    public final void bind() {
        C1B9D c1b9d;
        Aweme aweme;
        boolean zAreEqual;
        boolean zBooleanValue;
        HashMap<Aweme, Boolean> map;
        Boolean bool;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        NextLiveData<Boolean> nextLiveData3;
        NextLiveData<Boolean> nextLiveData4;
        MutableLiveData<Boolean> mutableLiveData;
        boolean zBooleanValue2;
        NextLiveData<Boolean> nextLiveData5;
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        C2Model mCurrentData = getMCurrentData();
        if (!(mCurrentData instanceof C1B9D) || (c1b9d = (C1B9D) mCurrentData) == null || (aweme = c1b9d.b) == null) {
            return;
        }
        this.k = (DuxCheckBox) getView(R.id.xn__res_0x7f0a9ab2);
        this.l = (DuxTextView) getView(R.id._4cj_res_0x7f0ac50f);
        this.f1188m = (DuxTextView) getView(R.id._4ew_res_0x7f0ac56d);
        this.n = (AppCompatImageView) getView(R.id.fu__res_0x7f0a2a0b);
        C1499105n8 c1499105n8 = this.h;
        if (c1499105n8 != null && (nextLiveData5 = c1499105n8.d) != null) {
            zAreEqual = Intrinsics.areEqual(nextLiveData5.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            DuxCheckBox duxCheckBox = this.k;
            if (duxCheckBox != null) {
                Boolean bool2 = this.h.k.get(aweme);
                if (bool2 != null) {
                    zBooleanValue2 = bool2.booleanValue();
                } else {
                    zBooleanValue2 = true;
                }
                duxCheckBox.setChecked(zBooleanValue2);
            }
        } else {
            DuxCheckBox duxCheckBox2 = this.k;
            if (duxCheckBox2 != null) {
                C1499105n8 c1499105n82 = this.h;
                if (c1499105n82 != null && (map = c1499105n82.k) != null && (bool = map.get(aweme)) != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                duxCheckBox2.setChecked(zBooleanValue);
            }
        }
        DuxCheckBox duxCheckBox3 = this.k;
        if (duxCheckBox3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxCheckBox3, new ACListenerS16S0200000_2(this, aweme, 1192));
        }
        AppCompatImageView appCompatImageView = this.n;
        if (appCompatImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatImageView, new ACListenerS16S0200000_2(this, aweme, 1193));
        }
        C1499105n8 c1499105n83 = this.h;
        if (c1499105n83 != null && (mutableLiveData = c1499105n83.i) != null) {
            Object context = this.itemView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            mutableLiveData.observe((LifecycleOwner) context, this.q);
        }
        C1499105n8 c1499105n84 = this.h;
        if (c1499105n84 != null && (nextLiveData4 = c1499105n84.d) != null) {
            Object context2 = this.itemView.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            nextLiveData4.observe((LifecycleOwner) context2, this.r);
        }
        C1499105n8 c1499105n85 = this.h;
        if (c1499105n85 != null && (nextLiveData3 = c1499105n85.c) != null) {
            Object context3 = this.itemView.getContext();
            Intrinsics.checkNotNull(context3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            nextLiveData3.observe((LifecycleOwner) context3, this.o, true);
        }
        if (C1498705n4.LIZ) {
            C1499105n8 c1499105n86 = this.h;
            if (c1499105n86 != null && (nextLiveData2 = c1499105n86.b) != null) {
                Object context4 = this.itemView.getContext();
                Intrinsics.checkNotNull(context4, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                nextLiveData2.observe((LifecycleOwner) context4, this.p, true);
            }
            C1499105n8 c1499105n87 = this.h;
            if (c1499105n87 != null && (nextLiveData = c1499105n87.b) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE)) {
                if (j2()) {
                    this.itemView.setBackgroundColor(0);
                } else {
                    this.itemView.setBackgroundResource(R.color.__res_0x7f060040);
                }
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C21629419e5 event) {
        C1B9D c1b9d;
        Aweme aweme;
        String str;
        Aweme awemeById;
        long diggCount;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 13) {
            C2Model mCurrentData = getMCurrentData();
            if ((mCurrentData instanceof C1B9D) && (c1b9d = (C1B9D) mCurrentData) != null && (aweme = c1b9d.b) != null) {
                Object obj = event.LIZIZ;
                if ((obj instanceof String) && (str = (String) obj) != null && (awemeById = AwemeService.LJIJI().getAwemeById(str)) != null && Intrinsics.areEqual(aweme.getAid(), awemeById.getAid())) {
                    aweme.setUserDigg(awemeById.getUserDigg());
                    AwemeStatistics statistics = awemeById.getStatistics();
                    if (statistics != null) {
                        long jLongValue = Long.valueOf(statistics.getDiggCount()).longValue();
                        AwemeStatistics statistics2 = aweme.getStatistics();
                        if (statistics2 != null) {
                            statistics2.setDiggCount(jLongValue);
                        }
                    }
                    DuxTextView duxTextView = this.f1188m;
                    if (duxTextView != null) {
                        AwemeStatistics statistics3 = aweme.getStatistics();
                        if (statistics3 != null) {
                            diggCount = statistics3.getDiggCount();
                        } else {
                            diggCount = 0;
                        }
                        duxTextView.setText(C1HGI.LIZIZ(diggCount));
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1498605n3(View itemView, IC2DisplayListener mDisplayListener, C1499105n8 c1499105n8, C564870Lys c564870Lys, String str) {
        super(itemView, mDisplayListener);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        this.h = c1499105n8;
        this.i = c564870Lys;
        this.j = str;
        this.o = new AObjectS142S0100000_2(this, 105);
        this.p = new AObjectS64S0200000_2(itemView, this, 6);
        this.q = new AObjectS142S0100000_2(this, 106);
        this.r = new AObjectS142S0100000_2(this, 107);
    }
}
