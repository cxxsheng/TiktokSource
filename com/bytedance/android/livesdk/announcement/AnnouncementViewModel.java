package com.bytedance.android.livesdk.announcement;

import X.C0BJH;
import X.C1430760nE7;
import X.C1488010oiS;
import X.C1488080oiZ;
import X.C1488120oid;
import X.C1637570sbg;
import X.C182W;
import X.C945080aal;
import Y.AActionS591S0100000_30;
import Y.ACallableS417S0100000_30;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import com.bytedance.android.livesdk.announcement.entities.AnnouncementRandomContent;
import com.bytedance.android.livesdk.calendar.CalendarManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.ALambdaS99S0110000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class AnnouncementViewModel extends C0BJH {
    public static final /* synthetic */ int x = 0;
    public C182W h;
    public Boolean i;
    public Integer k;
    public long l;
    public boolean v;
    public String d = "";
    public String e = "";
    public String f = "";
    public String g = "";
    public Set<Long> j = SetsKt__SetsKt.emptySet();

    /* renamed from: m, reason: collision with root package name */
    public final NextLiveData<AnnouncementInfo> f6226m = new NextLiveData<>();
    public final NextLiveData<C1488080oiZ> n = new NextLiveData<>();
    public final NextLiveData<C182W> o = new NextLiveData<>();
    public final NextLiveData<AnnouncementRandomContent> p = new NextLiveData<>();
    public final NextLiveData<Boolean> q = new NextLiveData<>();
    public final NextLiveData<C1488010oiS> r = new NextLiveData<>();
    public final NextLiveData<C1488010oiS> s = new NextLiveData<>();

    /* renamed from: t, reason: collision with root package name */
    public final NextLiveData<Boolean> f6227t = new NextLiveData<>();
    public final NextLiveData<Boolean> u = new NextLiveData<>();
    public final NextLiveData<Boolean> w = new NextLiveData<>();

    public final void fl1() {
        String str;
        AnnouncementApi announcementApi = (AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class);
        AnnouncementInfo value = this.f6226m.getValue();
        if (value == null || (str = value.content) == null) {
            str = "";
        }
        Observable<C1430760nE7<AnnouncementRandomContent, Extra>> randomRecommendAnnouncementContent = announcementApi.getRandomRecommendAnnouncementContent(str);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Yk1(randomRecommendAnnouncementContent.compose(new C945080aal()).doOnSubscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1035), 449)).doFinally(new AActionS591S0100000_30(this, 22)).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1036), 449), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1037), 449)));
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e8 A[PHI: r3
      0x00e8: PHI (r3v1 boolean) = (r3v0 boolean), (r3v3 boolean) binds: [B:61:0x00e5, B:50:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ea A[PHI: r5
      0x00ea: PHI (r5v2 boolean) = (r5v0 boolean), (r5v3 boolean) binds: [B:29:0x006f, B:43:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Zk1() {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.announcement.AnnouncementViewModel.Zk1():void");
    }

    public final void il1(C182W c182w) {
        if (c182w == null) {
            return;
        }
        this.o.setValue(c182w);
        AnnouncementInfo value = this.f6226m.getValue();
        if (value != null) {
            value.editTime = !Intrinsics.areEqual(this.h, c182w);
        }
    }

    public final void hl1(String content) {
        String str;
        Intrinsics.checkNotNullParameter(content, "content");
        AnnouncementInfo value = this.f6226m.getValue();
        if (value != null) {
            str = value.content;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(content, str)) {
            ALogger.d("announcement", "updateContent with same content !");
        } else if (value != null) {
            value.editContent = !Intrinsics.areEqual(this.g, content);
            value.content = content;
        }
    }

    public static void al1(AnnouncementViewModel announcementViewModel) {
        Observable announcementInfo$default = AnnouncementApi.CC.getAnnouncementInfo$default((AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class), 0, 1, null);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        announcementViewModel.Yk1(announcementInfo$default.compose(new C945080aal()).doOnSubscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(announcementViewModel, 1030), 449)).doFinally(new AActionS591S0100000_30(announcementViewModel, 23)).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS99S0110000_30(announcementViewModel, false, 10), 449), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(announcementViewModel, 1031), 449)));
    }

    public final void jl1(CalendarManager calendarManager) {
        if (calendarManager != null) {
            Disposable disposableSubscribe = Single.fromCallable(new ACallableS417S0100000_30(calendarManager, 3)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS516S0200000_43(this, calendarManager, 61), 449), new AConsumerS117S0100000_30((Function1) AFLambdaS378S0000000_20.get$arr$(17), 449));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            Yk1(disposableSubscribe);
        }
    }

    public final void el1(boolean z) {
        C182W value;
        String str;
        if (z) {
            AnnouncementInfo value2 = this.f6226m.getValue();
            if (value2 != null && (value = this.o.getValue()) != null) {
                if (value.LIZ == null && value.LIZIZ.isEmpty()) {
                    str = "预告时间未填写";
                } else {
                    String content = value2.content;
                    Intrinsics.checkNotNullExpressionValue(content, "content");
                    if (content.length() == 0) {
                        str = "公告内容未填写";
                    } else if (value.LJFF()) {
                        str = "预告时间不合规";
                    } else {
                        int i = value2.auditStatus;
                        if (i == 2) {
                            str = "公告内容不合规";
                        } else if (i == 1) {
                            str = "公告内容审核中";
                        }
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cannot open announce : ");
                sb.append(str);
                ALogger.d("announcement", StringBuilderCache.release(sb));
                this.s.postValue(new C1488010oiS(str));
            }
            ALogger.d("announcement", "local check announce switch status failed! cannot open");
            return;
        }
        Observable<C1430760nE7<AnnouncementApi.ResponseWithMsg, Extra>> observableSwitchAnnouncementOpenStatus = ((AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class)).switchAnnouncementOpenStatus(z);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Yk1(observableSwitchAnnouncementOpenStatus.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS99S0110000_30(this, z, 11), 449), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1034), 449)));
    }

    public static boolean cl1(List list, Set set) {
        if (list.size() != set.size()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!set.contains(Long.valueOf(((Number) it.next()).longValue()))) {
                return true;
            }
        }
        return false;
    }

    public final boolean bl1(List<Long> list, List<Long> list2) {
        Iterator<Long> it = list.iterator();
        while (it.hasNext()) {
            if (list2.contains(Long.valueOf(it.next().longValue()))) {
                return true;
            }
        }
        return false;
    }

    public final void gl1(AnnouncementInfo announcementInfo, boolean z) {
        boolean z2;
        if (announcementInfo == null) {
            return;
        }
        announcementInfo.selectedVideoItemIds = announcementInfo.videoItemIds;
        if (!announcementInfo.isValid()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.v = z2;
        C1488120oid value = new SSettingKey<C1488120oid>() { // from class: X.0oib
            {
                new C1488120oid(0);
                new C1488120oid(0);
            }
        }.getValue();
        announcementInfo.tipUrl = value.LIZIZ;
        announcementInfo.tip = value.LIZ;
        announcementInfo.urlDesc = "查看示例";
        this.f6226m.postValue(announcementInfo);
        C182W c182wGenerateDateInfo = announcementInfo.generateDateInfo(announcementInfo.scheduledTimeText);
        String content = announcementInfo.content;
        Intrinsics.checkNotNullExpressionValue(content, "content");
        this.g = content;
        if (!z) {
            this.o.postValue(c182wGenerateDateInfo);
        }
        this.h = c182wGenerateDateInfo;
        this.i = Boolean.valueOf(announcementInfo.groupSwitch);
        List<Long> checkedGroupIdList = announcementInfo.checkedGroupIdList;
        Intrinsics.checkNotNullExpressionValue(checkedGroupIdList, "checkedGroupIdList");
        this.j = CollectionsKt___CollectionsKt.toSet(checkedGroupIdList);
        this.k = announcementInfo.autoPublishSwitch;
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x0130, code lost:
    
        if (1 != 0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void dl1(final com.bytedance.android.livesdk.announcement.AnnouncementViewModel r25, int r26, boolean r27, boolean r28, kotlin.jvm.functions.Function1 r29, int r30) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.announcement.AnnouncementViewModel.dl1(com.bytedance.android.livesdk.announcement.AnnouncementViewModel, int, boolean, boolean, kotlin.jvm.functions.Function1, int):void");
    }
}
