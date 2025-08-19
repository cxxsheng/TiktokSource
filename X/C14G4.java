package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.cache.NoticeCacheRefreshController;
import com.ss.android.ugc.aweme.socialnotice.cache.NoticeListCacheManager;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeSmartPreloadExp;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeVHDeserializeMobParamOptExperiment;
import com.ss.android.ugc.aweme.socialnotice.quick.repository.datasource.AbsNoticeDataSource;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14G4, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14G4 extends AbsNoticeDataSource<NoticeResponse> {
    public String LJIIIZ;

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.repository.datasource.AbsNoticeDataSource
    public final String LJFF() {
        return "type_cache";
    }

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.repository.datasource.AbsNoticeDataSource
    public final boolean LIZIZ() {
        ((NoticeCacheRefreshController) NoticeListCacheManager.LIZLLL.getValue()).LIZ = null;
        return super.LIZIZ();
    }

    public C14G4(int i, int i2, final int i3) {
        super(i, i2);
        LIZ(new InterfaceC2240921CgZ<NoticeResponse>() { // from class: X.14Fw
            @Override // X.InterfaceC2240921CgZ
            public final void onError(int i4) {
            }

            @Override // X.InterfaceC2240921CgZ
            public final Object LIZ(int i4, Object obj, String str) {
                List<BaseNotice> list;
                NoticeResponse response = (NoticeResponse) obj;
                Intrinsics.checkNotNullParameter(response, "response");
                String str2 = this.LIZ.LJIIIZ;
                if (str2 != null && (list = response.items) != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (Intrinsics.areEqual(((BaseNotice) next).getNid(), str2)) {
                            if (next != null) {
                                TrackerAttributionWrapper.LIZLLL("notice_push_repeated", "com.ss.android.ugc.aweme.socialnotice.quick.repository.datasource.NoticeCacheDataSource", "com.ss.android.ugc.aweme.socialnotice.quick.repository.datasource.NoticeCacheDataSource$ReportRepeatedNoticeProcessor", "process", "(Lcom/ss/android/ugc/aweme/socialnotice/bean/NoticeResponse;ILjava/lang/String;)Lcom/ss/android/ugc/aweme/socialnotice/bean/NoticeResponse;", "0");
                            }
                        }
                    }
                }
                return response;
            }
        });
        LIZ(new InterfaceC2240921CgZ<NoticeResponse>() { // from class: X.14Ft
            @Override // X.InterfaceC2240921CgZ
            public final void onError(int i4) {
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
            @Override // X.InterfaceC2240921CgZ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object LIZ(int r5, java.lang.Object r6, java.lang.String r7) {
                /*
                    r4 = this;
                    com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse r6 = (com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse) r6
                    java.lang.String r0 = "response"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.util.List r1 = r6.getNoticeItems()
                    if (r1 == 0) goto L50
                    java.util.ArrayList r3 = new java.util.ArrayList
                    r0 = 10
                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
                    r3.<init>(r0)
                    java.util.Iterator r2 = r1.iterator()
                L1c:
                    boolean r0 = r2.hasNext()
                    if (r0 == 0) goto L37
                    java.lang.Object r1 = r2.next()
                    com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r1 = (com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice) r1
                    boolean r0 = r1.hasRead
                    if (r0 != 0) goto L34
                    java.lang.String r0 = "update"
                L2e:
                    r1.loadMethod = r0
                    r3.add(r1)
                    goto L1c
                L34:
                    java.lang.String r0 = "cache"
                    goto L2e
                L37:
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.socialnotice.expriment.NoticeCacheMaxSizeExp.LIZ
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r0 = r0.intValue()
                    java.util.List r0 = kotlin.collections.CollectionsKt.take(r3, r0)
                    if (r0 == 0) goto L50
                    java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r0)
                    if (r0 == 0) goto L50
                    goto L55
                L50:
                    java.util.ArrayList r0 = new java.util.ArrayList
                    r0.<init>()
                L55:
                    r6.setNoticeItems(r0)
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20277414Ft.LIZ(int, java.lang.Object, java.lang.String):java.lang.Object");
            }
        });
        if (NoticeVHDeserializeMobParamOptExperiment.LIZ()) {
            LIZ(new C14G6());
        }
        LIZ(new C14G7(i));
        if (NoticeSmartPreloadExp.LIZ()) {
            LIZ(new InterfaceC2240921CgZ<NoticeResponse>(i3) { // from class: X.14Fs
                public final int LIZ;

                @Override // X.InterfaceC2240921CgZ
                public final void onError(int i4) {
                }

                {
                    this.LIZ = i3;
                }

                /* JADX WARN: Removed duplicated region for block: B:32:0x00bb A[PHI: r5
                  0x00bb: PHI (r5v5 int) = (r5v1 int), (r5v7 int), (r5v8 int) binds: [B:45:0x017b, B:41:0x0105, B:31:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:35:0x00db A[ADDED_TO_REGION] */
                @Override // X.InterfaceC2240921CgZ
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object LIZ(int r13, java.lang.Object r14, java.lang.String r15) {
                    /*
                        Method dump skipped, instructions count: 384
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20277314Fs.LIZ(int, java.lang.Object, java.lang.String):java.lang.Object");
                }
            });
        }
    }
}
