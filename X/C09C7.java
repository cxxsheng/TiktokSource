package X;

import Y.ACListenerS42S0100000_4;
import android.view.View;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.favorites.presenter.CollectActionPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatusStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.09C7, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09C7 implements InterfaceC1341470ku6 {
    public final View a;
    public final String b;
    public final String c;
    public final Aweme d;
    public final String e;
    public final String f;
    public final String g;
    public final Function1<Boolean, Unit> h;
    public int i;
    public boolean j;
    public final FragmentActivity k;
    public final CollectActionPresenter l;

    /* renamed from: m, reason: collision with root package name */
    public MixStruct f1318m;

    public final void LIZIZ() {
        int i;
        String str;
        String str2;
        String authorUid;
        MixStruct mixInfo;
        String str3;
        String authorUid2;
        MixStruct mixInfo2;
        MixStatusStruct mixStatusStruct;
        MixStruct mixStruct = this.f1318m;
        boolean z = false;
        if (mixStruct != null && (mixStatusStruct = mixStruct.status) != null && mixStatusStruct.isCollected() == 1) {
            i = 1;
        } else {
            i = 0;
        }
        this.i = i ^ 1;
        this.j = true;
        CollectActionPresenter collectActionPresenter = this.l;
        Object[] objArr = new Object[3];
        objArr[0] = 5;
        MixStruct mixStruct2 = this.f1318m;
        if (mixStruct2 != null) {
            str = mixStruct2.mixId;
        } else {
            str = null;
        }
        objArr[1] = str;
        objArr[2] = Integer.valueOf(this.i);
        collectActionPresenter.sendRequest(objArr);
        Function1<Boolean, Unit> function1 = this.h;
        if (this.i == 1) {
            z = true;
        }
        function1.invoke(Boolean.valueOf(z));
        if (this.i == 0) {
            Aweme aweme = this.d;
            String str4 = this.b;
            String str5 = this.c;
            String str6 = this.e;
            String str7 = this.f;
            String str8 = this.g;
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("enter_from", str4);
            if (aweme != null && (mixInfo2 = aweme.getMixInfo()) != null) {
                str3 = mixInfo2.mixId;
            } else {
                str3 = null;
            }
            eventMapBuilder.appendParam("compilation_id", str3);
            eventMapBuilder.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme)));
            if (aweme != null) {
                authorUid2 = aweme.getAuthorUid();
            } else {
                authorUid2 = null;
            }
            eventMapBuilder.appendParam("author_id", authorUid2);
            eventMapBuilder.appendParam("previous_page", str5);
            eventMapBuilder.appendParamIfNotNull("feed_author_id", str7);
            eventMapBuilder.appendParamIfNotNull("feed_group_id", str6);
            eventMapBuilder.appendParamIfNotNull("compilation_play_scene", str8);
            eventMapBuilder.appendParam("is_landscape_status", 1);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("cancel_favourite_compilation", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logMixUnCollect", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
            return;
        }
        Aweme aweme2 = this.d;
        String str9 = this.b;
        String str10 = this.c;
        String str11 = this.e;
        String str12 = this.f;
        String str13 = this.g;
        EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
        eventMapBuilder2.appendParam("enter_from", str9);
        if (aweme2 != null && (mixInfo = aweme2.getMixInfo()) != null) {
            str2 = mixInfo.mixId;
        } else {
            str2 = null;
        }
        eventMapBuilder2.appendParam("compilation_id", str2);
        eventMapBuilder2.appendParam("log_pb", C1972707hK.LIZ.LIZIZ(C16EO.LJJIJ(aweme2)));
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilder2.appendParam("author_id", authorUid);
        eventMapBuilder2.appendParam("previous_page", str10);
        eventMapBuilder2.appendParamIfNotNull("feed_author_id", str12);
        eventMapBuilder2.appendParamIfNotNull("feed_group_id", str11);
        eventMapBuilder2.appendParamIfNotNull("compilation_play_scene", str13);
        eventMapBuilder2.appendParam("is_landscape_status", 1);
        C1697090u9g.LIZJ(eventMapBuilder2, aweme2, str9, "favourite_compilation");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("favourite_compilation", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logMixCollect", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void LIZ(MixStruct mixInfo) {
        Intrinsics.checkNotNullParameter(mixInfo, "mixInfo");
        this.f1318m = mixInfo;
        Function1<Boolean, Unit> function1 = this.h;
        MixStatusStruct mixStatusStruct = mixInfo.status;
        boolean z = false;
        if (mixStatusStruct != null && mixStatusStruct.isCollected() == 1) {
            z = true;
        }
        function1.invoke(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectFailed(Exception exc) {
        MixStatusStruct mixStatusStruct;
        boolean z = false;
        this.j = false;
        Function1<Boolean, Unit> function1 = this.h;
        MixStruct mixStruct = this.f1318m;
        if (mixStruct != null && (mixStatusStruct = mixStruct.status) != null && mixStatusStruct.isCollected() == 1) {
            z = true;
        }
        function1.invoke(Boolean.valueOf(z));
    }

    @Subscribe
    public final void updateCollectStatus(C09C8 mixAddCollectEvent) {
        MixStruct mixStruct;
        MixStatusStruct mixStatusStruct;
        Intrinsics.checkNotNullParameter(mixAddCollectEvent, "mixAddCollectEvent");
        String str = mixAddCollectEvent.LIZ;
        if (str != null && (mixStruct = this.f1318m) != null) {
            boolean z = false;
            if (StringsKt__StringsJVMKt.equals$default(str, mixStruct.mixId, false, 2, null)) {
                MixStruct mixStruct2 = this.f1318m;
                if (mixStruct2 != null && (mixStatusStruct = mixStruct2.status) != null) {
                    mixStatusStruct.setCollected(mixAddCollectEvent.LIZIZ);
                }
                Function1<Boolean, Unit> function1 = this.h;
                if (mixAddCollectEvent.LIZIZ == 1) {
                    z = true;
                }
                function1.invoke(Boolean.valueOf(z));
            }
        }
    }

    @Override // X.InterfaceC1341470ku6
    public final void onCollectSuccess(BaseResponse baseResponse) {
        String str;
        MixStatusStruct mixStatusStruct;
        this.j = false;
        MixStruct mixStruct = this.f1318m;
        if (mixStruct != null && (mixStatusStruct = mixStruct.status) != null) {
            mixStatusStruct.setCollected(this.i);
        }
        MixStruct mixStruct2 = this.f1318m;
        if (mixStruct2 != null) {
            str = mixStruct2.mixId;
        } else {
            str = null;
        }
        EventBusWrapper.post(new C09C8(this.i, null, str));
        if (this.k.isFinishing()) {
            return;
        }
        int i = this.i;
        if (i == 0) {
            Toast toast = DuxToast.lastShownToast.get();
            if (toast != null) {
                toast.cancel();
            }
            DuxToast.showText(this.k, "取消收藏成功");
            return;
        }
        if (i != 1) {
            return;
        }
        Toast toast2 = DuxToast.lastShownToast.get();
        if (toast2 != null) {
            toast2.cancel();
        }
        DuxToast.showText(this.k, "收藏成功，可到“我的收藏-合集”查看");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C09C7(Fragment fragment, View view, String enterFrom, String str, Aweme aweme, String str2, String str3, String str4, Function1<? super Boolean, Unit> bind) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(bind, "bind");
        this.a = view;
        this.b = enterFrom;
        this.c = str;
        this.d = aweme;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = bind;
        this.i = 1;
        FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        this.k = fragmentActivityRequireActivity;
        CollectActionPresenter collectActionPresenter = new CollectActionPresenter();
        this.l = collectActionPresenter;
        EventBusWrapper.register(this);
        collectActionPresenter.LJJ(this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS42S0100000_4(this, 619));
    }
}
