package X;

import X.C1102690egy;
import Y.ACallableS29S0400000_25;
import Y.ACallableS412S0100000_25;
import android.content.Context;
import android.graphics.drawable.Drawable;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.campaign.coin.manager.BaseCoinManager;
import com.ss.android.ugc.campaign.coin.pendant.CoinPendantManager;
import com.ss.android.ugc.campaign.coin.task.common.NotInPostListException;
import com.ss.android.ugc.campaign.coin.task.digg.CoinCollectFriendDiggTaskConnector;
import com.ss.android.ugc.campaign.coin.task.digg.CoinFriendDiggTaskServiceImpl;
import com.ss.android.ugc.campaign.coin.task.share.CoinShareTaskManager;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0egr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1102620egr implements InterfaceC1102650egu {
    public static volatile boolean LJIIIIZZ;
    public WeakReference<Function2<C1102690egy, Boolean, Unit>> LIZ;
    public String LIZIZ;
    public BaseCoinManager LIZJ;
    public final C527330KfQ LIZLLL;
    public String LJ;
    public final CoinCollectFriendDiggTaskConnector LJFF;
    public volatile boolean LJI;
    public volatile ArrayList<String> LJII;

    @Override // X.InterfaceC1102650egu
    public final void LJ(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LJ = aid;
    }

    @Override // X.InterfaceC1102650egu
    public final void LIZ(String str) {
        Context context;
        BaseCoinManager baseCoinManager = this.LIZJ;
        if (baseCoinManager != null && (context = baseCoinManager.d) != null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openSchema:");
            sb.append(str);
            campaignLogger.d("CoinFriendDiggTaskManager", StringBuilderCache.release(sb));
            SmartRouter.buildRoute(context, str).open();
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPublishMessage(C1004320c8J publishMessage) {
        String aid;
        String aid2;
        Intrinsics.checkNotNullParameter(publishMessage, "publishMessage");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPublishMessage: ");
        sb.append(publishMessage.LIZ);
        sb.append(" awemeId: ");
        Aweme aweme = publishMessage.LIZLLL;
        String aid3 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        campaignLogger.d("CoinFriendDiggTaskManager", StringBuilderCache.release(sb));
        int i = publishMessage.LIZ;
        if (i != -1) {
            if (i != 1) {
                if (i != 2) {
                    campaignLogger.e("CoinFriendDiggTaskManager", "the publish msg is not expected");
                    return;
                }
                campaignLogger.d("CoinFriendDiggTaskManager", "the publish is success");
                campaignLogger.d("CoinFriendDiggTaskManager", "handlePublishSuccess");
                Aweme aweme2 = publishMessage.LIZLLL;
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                } else {
                    aid2 = null;
                }
                this.LIZIZ = aid2;
                Aweme aweme3 = publishMessage.LIZLLL;
                if (aweme3 != null) {
                    aid3 = aweme3.getAid();
                }
                C1102600egp c1102600egp = new C1102600egp("collect_friend_like", aid3);
                ALambdaS909S0100000_25 aLambdaS909S0100000_25 = new ALambdaS909S0100000_25(this, 260);
                AFLambdaS383S0000000_25 onFailed = AFLambdaS383S0000000_25.get$arr$(611);
                Intrinsics.checkNotNullParameter(onFailed, "onFailed");
                campaignLogger.d("CoinFriendDiggTaskManager", "getCoinFriendDiggPanelInfo");
                Task.callInBackground(new ACallableS29S0400000_25(c1102600egp, aLambdaS909S0100000_25, this, onFailed, 2));
                return;
            }
            campaignLogger.d("CoinFriendDiggTaskManager", "the publish is Failed");
            return;
        }
        campaignLogger.d("CoinFriendDiggTaskManager", "the publish is concat");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00f6  */
    @Override // X.InterfaceC1102650egu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZIZ(boolean r17) {
        /*
            Method dump skipped, instructions count: 784
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1102620egr.LIZIZ(boolean):java.lang.String");
    }

    @Override // X.InterfaceC1102650egu
    public final void LIZJ(String url, final Function1<? super Drawable, Unit> function1) {
        Context context;
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        BaseCoinManager baseCoinManager = this.LIZJ;
        if (baseCoinManager != null && (context = baseCoinManager.d) != null) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) url, new String[]{"/"}, false, 0, 6, (Object) null);
            if (!listSplit$default.isEmpty()) {
                str = (String) CollectionsKt___CollectionsKt.last(listSplit$default);
            } else {
                str = "fcoin_feed_bar_icon_file_name";
            }
            if (this.LIZLLL != null) {
                C527330KfQ.LIZ(context, new C0LBI() { // from class: X.0egx
                    @Override // X.C0LBI
                    public final void LIZIZ(Drawable drawable) {
                        CampaignLogger.INSTANCE.d("ShareCoinTaskDownloadListener", "onShareCoinDownloadFailed");
                        Function1<Drawable, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(drawable);
                        }
                    }

                    @Override // X.C0LBI
                    public final void LIZJ(Drawable drawable) {
                        Intrinsics.checkNotNullParameter(drawable, "drawable");
                        CampaignLogger.INSTANCE.d("ShareCoinTaskDownloadListener", "onShareCoinDownloadSuccess");
                        Function1<Drawable, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(drawable);
                        }
                    }
                }, url, str);
            }
        }
    }

    public C1102620egr(CoinPendantManager coinManager, CoinShareTaskManager coinShareTaskManager) {
        C527330KfQ c527330KfQLJ;
        Intrinsics.checkNotNullParameter(coinManager, "coinManager");
        this.LIZJ = coinManager;
        if (coinShareTaskManager != null) {
            c527330KfQLJ = coinShareTaskManager.LJ();
        } else {
            c527330KfQLJ = null;
        }
        this.LIZLLL = c527330KfQLJ;
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) (obj instanceof InterfaceC1106530enA ? obj : null);
        if (interfaceC1106530enA != null && interfaceC1106530enA.isLogin()) {
            Task.callInBackground(new ACallableS412S0100000_25(this, 30));
            CoinFriendDiggTaskServiceImpl.LJI().LIZLLL(this);
        }
        EventBusWrapper.register(this);
        this.LJFF = new CoinCollectFriendDiggTaskConnector();
    }

    @Override // X.InterfaceC1102650egu
    public final void LIZLLL(C1102600egp c1102600egp, final boolean z) {
        final Function2<C1102690egy, Boolean, Unit> function2;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCurrentFeedBottomBar ");
        sb.append(c1102600egp);
        campaignLogger.d("CoinFriendDiggTaskManager", StringBuilderCache.release(sb));
        WeakReference<Function2<C1102690egy, Boolean, Unit>> weakReference = this.LIZ;
        if (weakReference != null && (function2 = weakReference.get()) != null) {
            LJFF(false, c1102600egp, new Function2<C1102690egy, Boolean, Unit>() { // from class: com.ss.android.ugc.campaign.coin.task.digg.CoinFriendDiggTaskManager$updateCurrentFeedBottomBar$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(C1102690egy c1102690egy, Boolean bool) {
                    C1102690egy it = c1102690egy;
                    bool.booleanValue();
                    Intrinsics.checkNotNullParameter(it, "it");
                    Function2<C1102690egy, Boolean, Unit> function22 = function2;
                    if (function22 != null) {
                        function22.invoke(it, Boolean.valueOf(z));
                    }
                    return Unit.INSTANCE;
                }
            }, AFLambdaS383S0000000_25.get$arr$(612), true);
        } else {
            LJFF(false, c1102600egp, null, AFLambdaS383S0000000_25.get$arr$(613), true);
        }
    }

    @Override // X.InterfaceC1102650egu
    public final void LJFF(boolean z, C1102600egp friendDiggTaskRequest, Function2<? super C1102690egy, ? super Boolean, Unit> function2, Function1<? super Exception, Unit> function1, boolean z2) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(friendDiggTaskRequest, "friendDiggTaskRequest");
        if (z) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("needUpdateCallback, req:");
            sb.append(friendDiggTaskRequest);
            campaignLogger.d("CoinFriendDiggTaskManager", StringBuilderCache.release(sb));
            if (Intrinsics.areEqual(this.LIZIZ, this.LJ)) {
                this.LIZ = new WeakReference<>(function2);
            }
        }
        ArrayList<String> arrayList = this.LJII;
        if (arrayList != null) {
            boolValueOf = Boolean.valueOf(arrayList.contains(friendDiggTaskRequest.LIZIZ));
        } else {
            boolValueOf = null;
        }
        CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getCoinFriendDiggBottomBarInfo list:");
        sb2.append(boolValueOf);
        sb2.append(", skip:");
        sb2.append(z2);
        sb2.append(" list: ");
        sb2.append(this.LJII);
        campaignLogger2.d("CoinFriendDiggTaskManager", StringBuilderCache.release(sb2));
        if (z2) {
            boolValueOf = Boolean.TRUE;
        }
        if (friendDiggTaskRequest.LIZIZ != null && Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getCoinFriendDiggBottomBarInfo ");
            sb3.append(friendDiggTaskRequest.LIZIZ);
            campaignLogger2.d("CoinFriendDiggTaskManager", StringBuilderCache.release(sb3));
            Task.callInBackground(new ACallableS29S0400000_25(friendDiggTaskRequest, function1, this, function2, 1));
            return;
        }
        campaignLogger2.e("CoinFriendDiggTaskManager", "onFailed NotInPostListException");
        if (function1 == null) {
            return;
        }
        function1.invoke(new NotInPostListException());
    }
}
