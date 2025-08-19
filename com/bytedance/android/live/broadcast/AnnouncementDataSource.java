package com.bytedance.android.live.broadcast;

import X.C09B5;
import X.C1430760nE7;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C183P;
import X.C945080aal;
import Y.AActionS601S0100000_42;
import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.broadcast.model.AnnouncePage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.announce.AnnouncementAnchorGetResponseV2;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announcement.AnnouncementApi;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceChooseConfig;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS119S0400000_43;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnnouncementDataSource extends C1627510sLS {
    public static final /* synthetic */ int i = 0;
    public final C09B5<AnnouncementInfo> b = new C09B5<>();
    public AnnouncementInfo c;
    public long d;
    public final CompositeDisposable e;
    public Disposable f;
    public AnnouncementAnchorGetResponseV2 g;
    public final PublishSubject<Boolean> h;

    public AnnouncementDataSource() {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.e = compositeDisposable;
        RxUtilKt.LIZIZ(Yk1().subscribe(new AActionS602S0100000_43(this, 0)), compositeDisposable);
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.h = publishSubjectCreate;
    }

    public static final class Companion {
        public static boolean LIZIZ(Long l) {
            if (l != null && l.longValue() != 0) {
                return false;
            }
            return true;
        }

        public static AnnouncementDataSource LIZJ(Context context) {
            if (context != null && (context instanceof FragmentActivity)) {
                AnnouncementDataSource announcementDataSource = (AnnouncementDataSource) C183P.LIZJ((FragmentActivity) context, AFLambdaS402S0000000_43.get$arr$(9)).LIZ(AnnouncementDataSource.class);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get announce view model instance : ");
                sb.append(announcementDataSource);
                ALogger.i("announcement", StringBuilderCache.release(sb));
                return announcementDataSource;
            }
            ALogger.i("announcement", "get announce view model with error context");
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x0057  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static boolean LIZ(com.bytedance.android.livesdk.announce.AnnouncementInfo r5, com.bytedance.android.livesdk.announce.AnnouncementInfo r6) {
            /*
                java.lang.String r0 = "<this>"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                r4 = 1
                if (r6 != 0) goto L9
                return r4
            L9:
                java.lang.String r1 = r5.content
                java.lang.String r0 = r6.content
                boolean r0 = com.bytedance.android.live.base.utils.StringUtils.LIZ(r1, r0)
                r0 = r0 ^ 1
                if (r0 != 0) goto L57
                java.lang.String r1 = r5.scheduledTimeText
                java.lang.String r0 = r6.scheduledTimeText
                boolean r0 = com.bytedance.android.live.base.utils.StringUtils.LIZ(r1, r0)
                if (r0 == 0) goto L57
                boolean r1 = r5.groupSwitch
                boolean r0 = r6.groupSwitch
                if (r1 != r0) goto L57
                java.util.List<java.lang.Long> r3 = r5.checkedGroupIdList
                java.util.List<java.lang.Long> r2 = r6.checkedGroupIdList
                if (r3 != 0) goto L6a
                if (r2 != 0) goto L57
            L2d:
                java.lang.Integer r1 = r6.autoPublishSwitch
                java.lang.Integer r0 = r5.autoPublishSwitch
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 == 0) goto L57
                java.lang.Long r1 = r6.expireTime
                java.lang.Long r0 = r5.expireTime
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 == 0) goto L57
                java.lang.Long r1 = r6.groupRemindTime
                java.lang.Long r0 = r5.groupRemindTime
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 == 0) goto L57
                X.182W r1 = r6.dateInfo
                if (r1 == 0) goto L68
                X.182W r0 = r5.dateInfo
                boolean r0 = r1.equals(r0)
                if (r0 != 0) goto L68
            L57:
                r1 = 1
            L58:
                boolean r0 = X.C1414460mnp.LIZIZ()
                if (r0 == 0) goto L93
                if (r1 != 0) goto L67
                boolean r0 = r5.redPacketChanged(r6)
                if (r0 != 0) goto L67
                r4 = 0
            L67:
                return r4
            L68:
                r1 = 0
                goto L58
            L6a:
                if (r2 == 0) goto L57
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                int r1 = r3.size()
                kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
                int r0 = r2.size()
                if (r1 != r0) goto L57
                java.util.ArrayList r1 = new java.util.ArrayList
                r1.<init>(r3)
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>(r2)
                java.util.Collections.sort(r1)
                java.util.Collections.sort(r0)
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 != 0) goto L2d
                goto L57
            L93:
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.AnnouncementDataSource.Companion.LIZ(com.bytedance.android.livesdk.announce.AnnouncementInfo, com.bytedance.android.livesdk.announce.AnnouncementInfo):boolean");
        }
    }

    public final void bl1(OpenAnnounceChooseConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable announcementInfoListV2$default = AnnouncementApi.CC.getAnnouncementInfoListV2$default((AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class), 0, 0, 3, null);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.f = announcementInfoListV2$default.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(config, 38), 76));
    }

    public final void Zk1(AnnouncePage page, Function1<? super C1430760nE7<AnnouncementAnchorGetResponseV2, Extra>, Unit> onSuccess, final Function1<? super Throwable, Unit> onFailed, Function1<? super Disposable, Unit> onSubscribe, Function0<Unit> doFinally, Long l) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        Intrinsics.checkNotNullParameter(onSubscribe, "onSubscribe");
        Intrinsics.checkNotNullParameter(doFinally, "doFinally");
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        Observable announcementInfoListV2$default = AnnouncementApi.CC.getAnnouncementInfoListV2$default((AnnouncementApi) LiveClient.get().getService(AnnouncementApi.class), 0, 0, 3, null);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.f = announcementInfoListV2$default.compose(new C945080aal()).doOnSubscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS885S0100000_1(onSubscribe, (Function1<? super Boolean, Unit>) 8), 76)).doFinally(new AActionS601S0100000_42(doFinally, 0)).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS119S0400000_43(this, (AnnouncementDataSource) page, (AnnouncePage) onSuccess, (Function1<? super C1430760nE7<AnnouncementAnchorGetResponseV2, Extra>, Unit>) l, (Long) 0), 76), new AConsumerS130S0100000_43((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.broadcast.AnnouncementDataSource$fetchAnnouncements$6
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                Function1<Throwable, Unit> function1 = onFailed;
                Intrinsics.checkNotNull(th2);
                function1.invoke(th2);
                return Unit.INSTANCE;
            }
        }, 76));
    }
}
