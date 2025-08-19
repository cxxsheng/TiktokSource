package Y;

import X.C0FWJ;
import X.C1723450uqC;
import X.C1743610vMi;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C19586211dJ;
import X.C20433414qf;
import X.C20433614qh;
import X.C785840UlP;
import X.InterfaceC559030LpS;
import com.aweme.im.platform.host.business.download.wrapper.DownloadSceneStub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.self.SelfEmojiDataOperationHelper;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.sdk.live.LiveChatChannelGroupHelper;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public class ACallableS21S0301000_34 implements Callable {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object, java.util.List] */
    public static final Object call$1(ACallableS21S0301000_34 aCallableS21S0301000_34) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aCallableS21S0301000_34.l0;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        int i = aCallableS21S0301000_34.i3;
        c20433414qfLIZ.getClass();
        ?? groupListByCoreExt = C20433614qh.LJ().getGroupListByCoreExt("a:s_group_create_type", "17", CameraPositionSearchWaitTime.DEFAULT, i);
        Intrinsics.checkNotNullExpressionValue(groupListByCoreExt, "getGroupListByCoreExt(...)");
        objectRef.element = groupListByCoreExt;
        ((Ref.ObjectRef) aCallableS21S0301000_34.l1).element = LiveChatChannelGroupHelper.LIZIZ((List) ((Ref.ObjectRef) aCallableS21S0301000_34.l0).element);
        LiveChatChannelGroupHelper.LIZ((List) ((Ref.ObjectRef) aCallableS21S0301000_34.l1).element, aCallableS21S0301000_34.i3, (Function1) aCallableS21S0301000_34.l2);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS21S0301000_34 aCallableS21S0301000_34) throws InterruptedException {
        boolean z;
        String str;
        long jCurrentTimeMillis = System.currentTimeMillis();
        List list = (List) aCallableS21S0301000_34.l0;
        final C1743610vMi c1743610vMi = (C1743610vMi) aCallableS21S0301000_34.l1;
        final int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Pair pair = (Pair) obj;
            Object first = pair.getFirst();
            Intrinsics.checkNotNullExpressionValue(first, "<get-first>(...)");
            final String str2 = (String) first;
            Object second = pair.getSecond();
            Intrinsics.checkNotNullExpressionValue(second, "<get-second>(...)");
            final String str3 = (String) second;
            Set<Integer> set = c1743610vMi.LIZIZ;
            final String strValueOf = String.valueOf(str3.hashCode());
            final String strLIZ = C0FWJ.LIZ();
            IDownloadListener iDownloadListener = new IDownloadListener() { // from class: X.0vMj
                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFirstStart(DownloadInfo downloadInfo) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFirstSuccess(DownloadInfo downloadInfo) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onPause(DownloadInfo downloadInfo) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onPrepare(DownloadInfo downloadInfo) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onProgress(DownloadInfo downloadInfo) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onStart(DownloadInfo downloadInfo) {
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onCanceled(DownloadInfo downloadInfo) {
                    c1743610vMi.LIZ(downloadInfo, "cancel");
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(DownloadInfo downloadInfo) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLIZ);
                    sb.append('/');
                    sb.append(strValueOf);
                    String strRelease = StringBuilderCache.release(sb);
                    EmojiServiceProxy.get().LJIILLIIL();
                    String strLIZLLL = SelfEmojiDataOperationHelper.LIZLLL(strRelease);
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    ((CopyOnWriteArrayList) c1743610vMi.LIZ).add(new C785840UlP(str2, str3, strRelease, strLIZLLL, i));
                    c1743610vMi.LIZ(downloadInfo, "success");
                }

                @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                    String errorMessage;
                    C1743610vMi c1743610vMi2 = c1743610vMi;
                    if (baseException != null) {
                        errorMessage = baseException.getErrorMessage();
                    } else {
                        errorMessage = null;
                    }
                    c1743610vMi2.LIZJ = errorMessage;
                    c1743610vMi.LIZ(downloadInfo, "failed");
                }
            };
            C19586211dJ c19586211dJWith = PlatformAbility.LIZIZ.getDownload().with(str3);
            c19586211dJWith.LIZIZ.name(strValueOf);
            c19586211dJWith.LIZIZ.savePath(strLIZ);
            c19586211dJWith.LIZIZ.monitorScene("collect_to_emoji");
            c19586211dJWith.LIZIZ.subThreadListener(iDownloadListener);
            c19586211dJWith.LIZIZ.autoRemoveListener(true);
            set.add(Integer.valueOf(c19586211dJWith.LJJIIJZLJL(DownloadSceneStub.IMAGE)));
            i = i2;
        }
        CountDownLatch countDownLatch = ((C1743610vMi) aCallableS21S0301000_34.l1).LIZLLL;
        if (countDownLatch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownLatch");
            countDownLatch = null;
        }
        boolean zAwait = countDownLatch.await(7000L, TimeUnit.MILLISECONDS);
        C1743610vMi c1743610vMi2 = (C1743610vMi) aCallableS21S0301000_34.l1;
        if (!c1743610vMi2.LIZIZ.isEmpty()) {
            PlatformAbility.LIZIZ.getDownload().cancelAll(CollectionsKt___CollectionsKt.toList(c1743610vMi2.LIZIZ));
            c1743610vMi2.LIZIZ = new LinkedHashSet();
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        boolean z2 = !zAwait;
        int i3 = aCallableS21S0301000_34.i3;
        int size = ((CopyOnWriteArrayList) ((C1743610vMi) aCallableS21S0301000_34.l1).LIZ).size();
        String str4 = ((C1743610vMi) aCallableS21S0301000_34.l1).LIZJ;
        String str5 = "";
        if (str4 == null) {
            str4 = "";
        }
        if (i3 == size) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        String str6 = ProfileManager.VERSION;
        if (!z2) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("is_time_out", str);
        if (!z) {
            str6 = "0";
        }
        c1849320y7D.LJJIFFI("download_result", str6);
        if (!z) {
            str5 = str4;
        }
        c1849320y7D.LJJIFFI("error_msg", str5);
        c1849320y7D.LJIJJLI(jCurrentTimeMillis2, "cost_time");
        c1849320y7D.LJIL(i3, "task_count");
        c1849320y7D.LJIL(size, "success_cnt");
        C1866710yZG.LJFF("rd_cte_download_event", c1849320y7D.builder());
        ((Function1) aCallableS21S0301000_34.l2).invoke(((C1743610vMi) aCallableS21S0301000_34.l1).LIZ);
        return Unit.INSTANCE;
    }

    public ACallableS21S0301000_34(Ref.ObjectRef objectRef, Function1 function1, Ref.ObjectRef objectRef2, int i) {
        this.$t = i;
        this.l0 = objectRef;
        this.i3 = 3;
        this.l1 = objectRef2;
        this.l2 = function1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS21S0301000_34(List list, List<Pair<String, String>> list2, C1743610vMi c1743610vMi, int i, Function1<? super List<C785840UlP>, Unit> function1) {
        this.$t = function1;
        this.l0 = list;
        this.l1 = list2;
        this.i3 = c1743610vMi;
        this.l2 = i;
    }
}
