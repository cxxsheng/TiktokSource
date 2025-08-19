package X;

import Y.AConsumerS128S0100000_41;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.notification.session.NoticeOp;
import com.ss.android.ugc.aweme.notification.session.NoticeSessionProcessor;
import com.ss.android.ugc.aweme.notification.session.storage.GeneralNoticeCacheManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.MultiNoticeResponse;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.ALambdaS107S0110000_41;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14v3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20460614v3 implements InterfaceC19388710mY {
    public static volatile NoticeSessionProcessor a;

    static {
        NoticeSessionProcessor noticeSessionProcessor;
        PlatformAbility.LIZIZ.getAccount().LIZLLL(new C20460614v3());
        boolean zLIZJ = C1857550yKU.LIZJ();
        IMLog.i("NoticeSessionManager", "init processor with login state:" + zLIZJ);
        if (zLIZJ) {
            try {
                noticeSessionProcessor = new NoticeSessionProcessor();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.ses.not43", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        } else {
            noticeSessionProcessor = null;
        }
        a = noticeSessionProcessor;
    }

    @JvmStatic
    public static final List<C20460314v0> LIZJ() {
        GeneralNoticeCacheManager generalNoticeCacheManagerLIZIZ;
        List<C20460314v0> list;
        NoticeSessionProcessor noticeSessionProcessor = a;
        List<C20460314v0> list2 = null;
        if (noticeSessionProcessor != null && (generalNoticeCacheManagerLIZIZ = noticeSessionProcessor.LIZIZ()) != null) {
            synchronized (generalNoticeCacheManagerLIZIZ) {
                try {
                    C20460414v1 c20460414v1LIZJ = generalNoticeCacheManagerLIZIZ.LIZJ();
                    if (c20460414v1LIZJ.LIZIZ) {
                        Collection<C20460314v0> collectionValues = c20460414v1LIZJ.LIZ.values();
                        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                        list = CollectionsKt___CollectionsKt.toList(collectionValues);
                    } else {
                        list = null;
                    }
                    if (list == null && (list = generalNoticeCacheManagerLIZIZ.LIZIZ().LIZ()) != null) {
                        generalNoticeCacheManagerLIZIZ.LIZJ().LIZIZ(list);
                    }
                    list2 = list;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.ses.sto1.gen40", "gald", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                }
            }
        }
        return list2;
    }

    @JvmStatic
    public static final void LJFF() {
        int iIntValue;
        NoticeSessionProcessor noticeSessionProcessor = a;
        if (noticeSessionProcessor != null) {
            ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
            Iterator<T> it = noticeSessionProcessor.LIZIZ.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Integer numLJJLIIIJJIZ = PlatformAbility.LIZIZ.getSocialNotice().LJJLIIIJJIZ(((Number) entry.getKey()).intValue());
                if (numLJJLIIIJJIZ != null) {
                    iIntValue = numLJJLIIIJJIZ.intValue();
                } else {
                    iIntValue = ((Number) entry.getKey()).intValue();
                }
                concurrentHashMap.put(Integer.valueOf(iIntValue), entry.getValue());
            }
            noticeSessionProcessor.LIZIZ.clear();
            noticeSessionProcessor.LIZIZ.putAll(concurrentHashMap);
        }
    }

    public static void LIZ(int i) {
        if (a != null) {
            NoticeSessionProcessor.LIZ(i);
        }
    }

    @JvmStatic
    public static final void LIZIZ(AbstractC1861480yQp abstractC1861480yQp) {
        String str;
        NoticeSessionProcessor noticeSessionProcessor = a;
        if (noticeSessionProcessor != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deleteNoticeSession: session is :");
            sb.append(abstractC1861480yQp);
            sb.append(' ');
            CrashlyticsWrapper.log(4, "NoticeSessionManager", StringBuilderCache.release(sb));
            noticeSessionProcessor.LIZJ(abstractC1861480yQp, NoticeOp.DELETE);
            InterfaceC20461314vA noticeService = IMInternalProxy.get().getNoticeService();
            if (abstractC1861480yQp != null) {
                str = abstractC1861480yQp.a;
            } else {
                str = null;
            }
            noticeService.LIZ(str);
        }
    }

    @JvmStatic
    public static final void LJI(List<C20461914vG> pushMsgList) {
        GeneralNoticeCacheManager generalNoticeCacheManagerLIZIZ;
        Intrinsics.checkNotNullParameter(pushMsgList, "pushMsgList");
        NoticeSessionProcessor noticeSessionProcessor = a;
        if (noticeSessionProcessor != null && (generalNoticeCacheManagerLIZIZ = noticeSessionProcessor.LIZIZ()) != null) {
            Observable.just(pushMsgList).subscribeOn(Schedulers.io()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS925S0100000_41(generalNoticeCacheManagerLIZIZ, 96), 48), new AConsumerS128S0100000_41((Function1) AFLambdaS356S0000000_4.get$arr$(464), 48));
        }
    }

    @JvmStatic
    public static final void LJII(AbstractC1861480yQp abstractC1861480yQp) {
        boolean z;
        NoticeSessionProcessor noticeSessionProcessor = a;
        if (noticeSessionProcessor != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateNoticeSession: session is :");
            if (abstractC1861480yQp == null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append(' ');
            CrashlyticsWrapper.log(4, "NoticeSessionManager", StringBuilderCache.release(sb));
            noticeSessionProcessor.LIZJ(abstractC1861480yQp, NoticeOp.UPDATE);
            if (abstractC1861480yQp != null) {
                IMInternalProxy.get().getNoticeService().LJI(abstractC1861480yQp);
            }
        }
    }

    @JvmStatic
    public static final void LJ(MultiNoticeResponse multiNoticeResponse, boolean z) {
        NoticeSessionProcessor noticeSessionProcessor;
        List<AnonymousClass1561> listLJJLIIIJLJLI;
        GeneralNoticeCacheManager generalNoticeCacheManagerLIZIZ;
        if (multiNoticeResponse != null && (noticeSessionProcessor = a) != null && (listLJJLIIIJLJLI = multiNoticeResponse.LJJLIIIJLJLI()) != null && (generalNoticeCacheManagerLIZIZ = noticeSessionProcessor.LIZIZ()) != null) {
            Observable observableSubscribeOn = Observable.fromIterable(listLJJLIIIJLJLI).subscribeOn(Schedulers.io());
            final AFLambdaS399S0000000_41 aFLambdaS399S0000000_41 = AFLambdaS399S0000000_41.get$arr$(72);
            observableSubscribeOn.filter(new Predicate(aFLambdaS399S0000000_41) { // from class: X.0Ugv
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS399S0000000_41, "function");
                    this.a = aFLambdaS399S0000000_41;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).toList().subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS107S0110000_41(generalNoticeCacheManagerLIZIZ, z, 2), 48), new AConsumerS128S0100000_41((Function1) AFLambdaS356S0000000_4.get$arr$(463), 48));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000c, code lost:
    
        if (r5.isEmpty() != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(java.util.List r5, int r6, boolean r7, java.lang.String r8) {
        /*
            com.ss.android.ugc.aweme.notification.session.NoticeSessionProcessor r2 = X.C20460614v3.a
            if (r2 == 0) goto L68
            if (r7 == 0) goto L12
            if (r5 == 0) goto Le
            boolean r0 = r5.isEmpty()     // Catch: java.lang.Exception -> L59
            if (r0 == 0) goto L12
        Le:
            com.ss.android.ugc.aweme.notification.session.NoticeSessionProcessor.LIZ(r6)     // Catch: java.lang.Exception -> L59
            return
        L12:
            if (r5 == 0) goto L53
            boolean r0 = r5.isEmpty()     // Catch: java.lang.Exception -> L59
            if (r0 != 0) goto L53
            r0 = 0
            java.lang.Object r3 = r5.get(r0)     // Catch: java.lang.Exception -> L59
            com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r3 = (com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice) r3     // Catch: java.lang.Exception -> L59
            if (r3 == 0) goto L68
            int r0 = r5.size()     // Catch: java.lang.Exception -> L59
            r1 = 1
            if (r0 <= r1) goto L4c
            boolean r0 = com.ss.android.ugc.aweme.experiment.AbTestNoticeClassification.LIZJ     // Catch: java.lang.Exception -> L59
            if (r0 == 0) goto L4c
            int r0 = r3.noticePinned     // Catch: java.lang.Exception -> L59
            if (r0 != r1) goto L4c
            java.lang.Object r4 = r5.get(r1)     // Catch: java.lang.Exception -> L59
            com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r4 = (com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice) r4     // Catch: java.lang.Exception -> L59
        L38:
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, X.14v8> r1 = r2.LIZIZ     // Catch: java.lang.Exception -> L59
            java.lang.Integer r0 = java.lang.Integer.valueOf(r6)     // Catch: java.lang.Exception -> L59
            java.lang.Object r5 = r1.get(r0)     // Catch: java.lang.Exception -> L59
            X.14v8 r5 = (X.C20461114v8) r5     // Catch: java.lang.Exception -> L59
            if (r5 != 0) goto L4f
            java.lang.String r0 = "save_obj_is_null"
            X.C20460714v4.LIZIZ(r0)     // Catch: java.lang.Exception -> L59
            goto L4e
        L4c:
            r4 = 0
            goto L38
        L4e:
            return
        L4f:
            r2.LIZLLL(r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L59
            return
        L53:
            java.lang.String r0 = "list_is_null"
            X.C20460714v4.LIZIZ(r0)     // Catch: java.lang.Exception -> L59
            return
        L59:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.no.ses.not11"
            java.lang.String r0 = "maysylatseswrefli"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.catchException(r4)
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20460614v3.LIZLLL(java.util.List, int, boolean, java.lang.String):void");
    }

    @Override // X.InterfaceC19388710mY
    public final void onAccountResult(int i, boolean z, int i2, User user) {
        NoticeSessionProcessor noticeSessionProcessor;
        PlatformAbility platformAbility;
        GeneralNoticeCacheManager generalNoticeCacheManagerLIZIZ;
        NoticeSessionProcessor noticeSessionProcessor2;
        GeneralNoticeCacheManager generalNoticeCacheManagerLIZIZ2;
        synchronized (this) {
            IMLog.i("NoticeSessionManager", "onAccountResult:" + i + ", success:" + z);
            if (!z) {
                return;
            }
            try {
                platformAbility = PlatformAbility.LIZIZ;
                platformAbility.getAccount().LJIJI();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.ses.not43", "oacc1res", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
            if (i != 1) {
                platformAbility.getAccount().LJIIJ();
                if (i != 2) {
                    platformAbility.getAccount().LJIILLIIL();
                    if (i == 3 && (noticeSessionProcessor2 = a) != null && (generalNoticeCacheManagerLIZIZ2 = noticeSessionProcessor2.LIZIZ()) != null) {
                        generalNoticeCacheManagerLIZIZ2.LIZIZ().LIZ.close();
                    }
                    noticeSessionProcessor = null;
                    a = noticeSessionProcessor;
                }
            }
            NoticeSessionProcessor noticeSessionProcessor3 = a;
            if (noticeSessionProcessor3 != null && (generalNoticeCacheManagerLIZIZ = noticeSessionProcessor3.LIZIZ()) != null) {
                generalNoticeCacheManagerLIZIZ.LIZIZ().LIZ.close();
            }
            noticeSessionProcessor = new NoticeSessionProcessor();
            a = noticeSessionProcessor;
        }
    }
}
