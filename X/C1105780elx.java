package X;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.promotion.campaign.task.AbsSocialCampaignTask;
import com.ss.android.ugc.aweme.promotion.campaign.task.PineappleF2fFollowTask$sendFollowCallback$1;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0elx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1105780elx extends AbsSocialCampaignTask implements ByteXGenericLifecycleObserver {
    public LifecycleOwner c;
    public String d;
    public final CompositeDisposable e;
    public final CoroutineScope f;

    @Override // com.ss.android.ugc.aweme.promotion.campaign.task.AbsSocialCampaignTask
    public final void LIZIZ(Bundle bundle, Function2<? super String, ? super String, Unit> handleSchema, Function0<Unit> completeCallback) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(handleSchema, "handleSchema");
        Intrinsics.checkNotNullParameter(completeCallback, "completeCallback");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Lifecycle lifecycle;
        EventBusWrapper.unregister(this);
        LifecycleOwner lifecycleOwner = this.c;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        this.e.clear();
        CoroutineScopeKt.cancel$default(this.f, null, 1, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1105780elx(C1105700elp params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.d = "";
        this.e = new CompositeDisposable();
        this.f = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFollowEvent(FollowStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if ((!StringsKt__StringsKt.isBlank(this.d)) && Intrinsics.areEqual(status.getUserId(), this.d)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFollowEvent, followStatus=");
            sb.append(status.getFollowStatus());
            sb.append(", status.isFollowSuccess=");
            sb.append(status.isFollowSuccess());
            C531701vU.LIZ("pineapple_f2f_follow", StringBuilderCache.release(sb));
            Set of = SetsKt__SetsKt.setOf((Object[]) new Integer[]{1, 4, 2});
            if (status.isFollowSuccess() && of.contains(Integer.valueOf(status.getFollowStatus()))) {
                C531701vU.LIZ("pineapple_f2f_follow", "sendFollowCallback");
                BuildersKt__Builders_commonKt.launch$default(this.f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new PineappleF2fFollowTask$sendFollowCallback$1(MapsKt__MapsKt.mapOf(TuplesKt.to("user_id", status.getUserId()), TuplesKt.to("sec_user_id", status.getSecUserId()), TuplesKt.to("token", this.a.LIZJ), TuplesKt.to("follow_status", String.valueOf(status.getFollowStatus())), TuplesKt.to("activity_id", this.a.LIZ)), this, null), 2, null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.promotion.campaign.task.AbsSocialCampaignTask
    public final void LIZLLL(Bundle bundle, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.LIZLLL(bundle, owner);
        C531701vU.LIZ("pineapple_f2f_follow", "follow task init");
        String string = bundle.getString("follow_target_uid");
        if (string == null) {
            string = "";
        }
        this.d = string;
        this.c = owner;
        EventBusWrapper.register(this);
        owner.getLifecycle().addObserver(this);
    }
}
