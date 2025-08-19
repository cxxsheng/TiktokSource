package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.praise.PraiseDialogSpi;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeFrom;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.cache.NoticeListCacheManager;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeConsistencyUnreadMonitorExp;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeCountClearBadCaseOpt;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeVHDeserializeMobParamOptExperiment;
import com.ss.android.ugc.aweme.socialnotice.monitor.NoticeUnreadConsistencyMonitor;
import com.ss.android.ugc.aweme.socialnotice.quick.repository.datasource.AbsNoticeDataSource;
import com.ss.android.ugc.aweme.userservice.BasicUserService;
import com.ss.android.ugc.aweme.userservice.api.SyncConfig;
import com.ss.android.ugc.aweme.utils.SocialLog;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cgb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2240941Cgb extends AbsNoticeDataSource<NoticeResponse> {
    public static final /* synthetic */ int LJIILIIL = 0;
    public long LJIIIZ;
    public long LJIIJ;
    public boolean LJIIJJI;
    public final int LJIIL;

    @Override // com.ss.android.ugc.aweme.socialnotice.quick.repository.datasource.AbsNoticeDataSource
    public final String LJFF() {
        return "type_net_notice";
    }

    public final void LJIIIIZZ(final C318860CVd c318860CVd) {
        final int iLJI;
        final int i = this.LIZIZ;
        if (this.LJIIJJI) {
            Lazy lazy = NoticeManager.LIZ;
            iLJI = NoticeManager.LJI(new int[]{i});
        } else {
            iLJI = 0;
        }
        final boolean z = this.LJIIJJI;
        this.LJIIJJI = false;
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.116g
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<NoticeResponse> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                int iLIZIZ = C19343610fH.LIZIZ.LIZIZ().LIZIZ();
                C2240941Cgb c2240941Cgb = this.LIZ;
                C2241281Ch9.LJI(c2240941Cgb.LJIIIZ, c2240941Cgb.LJIIJ, i, 0, 1, iLIZIZ, C1294110jfi.LIZIZ());
                try {
                    C2240941Cgb c2240941Cgb2 = this.LIZ;
                    NoticeResponse noticeResponseLIZ = C158T.LIZ(c2240941Cgb2.LJIIIZ, c2240941Cgb2.LJIIJ, i, 0, iLIZIZ, C1294110jfi.LIZIZ(), z, 2, "", iLJI, c318860CVd.LIZ, 0);
                    if (noticeResponseLIZ != null) {
                        emitter.onSuccess(noticeResponseLIZ);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.soc.q.rep.dat3.NoticeNetDataSource$rxFetchNotice$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                    if (!emitter.isDisposed()) {
                        emitter.onError(th);
                    }
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        this.LJFF = LJ(AbsNoticeDataSource.LIZJ(LIZLLL(singleCreate)));
    }

    public final void LJI(C318860CVd params, String str) {
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notice net loadMore start ==> reqSubType: ");
        sb.append(str);
        sb.append(" isLoading: ");
        sb.append(this.LIZLLL);
        sb.append(" detailType: ");
        sb.append(this.LIZ);
        sb.append(" group:");
        sb.append(this.LIZIZ);
        sb.append(" reqParams: ");
        sb.append(params);
        C20277214Fr.LIZJ(StringBuilderCache.release(sb));
        if (this.LIZLLL) {
            return;
        }
        this.LJ = str;
        this.LIZLLL = true;
        this.LIZJ = 4;
        LJIIIIZZ(params);
    }

    public final void LJII(C318860CVd params, String reqSubType) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(reqSubType, "reqSubType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notice net refresh start ==> reqSubType: ");
        sb.append(reqSubType);
        sb.append(" isLoading: ");
        sb.append(this.LIZLLL);
        sb.append(" detailType: ");
        sb.append(this.LIZ);
        sb.append(" group:");
        sb.append(this.LIZIZ);
        sb.append(" reqParams: ");
        sb.append(params);
        C20277214Fr.LIZJ(StringBuilderCache.release(sb));
        if (this.LIZLLL) {
            return;
        }
        this.LJ = reqSubType;
        this.LIZLLL = true;
        this.LIZJ = 1;
        this.LJIIIZ = 0L;
        this.LJIIJ = 0L;
        LJIIIIZZ(params);
    }

    public C2240941Cgb(final int i, final int i2) {
        super(i, i2);
        this.LJIIJJI = true;
        this.LJIIL = 1 ^ (C205160159n.LIZIZ() ? 1 : 0);
        LIZ(new InterfaceC2240921CgZ<NoticeResponse>() { // from class: X.1Cgc
            @Override // X.InterfaceC2240921CgZ
            public final void onError(int i3) {
            }

            @Override // X.InterfaceC2240921CgZ
            public final Object LIZ(int i3, Object obj, String str) {
                int i4;
                NoticeResponse response = (NoticeResponse) obj;
                Intrinsics.checkNotNullParameter(response, "response");
                C2241281Ch9.LJII(response);
                List<BaseNotice> list = response.items;
                if (list != null && !list.isEmpty()) {
                    i4 = 0;
                } else {
                    i4 = 1;
                }
                C2240941Cgb c2240941Cgb = this.LIZ;
                C2241281Ch9.LIZIZ(1, null, null, c2240941Cgb.LIZIZ, c2240941Cgb.LJIIL, Integer.valueOf(i4), null, 1, 0);
                return response;
            }
        });
        LIZ(new InterfaceC2240921CgZ<NoticeResponse>() { // from class: X.116f
            @Override // X.InterfaceC2240921CgZ
            public final void onError(int i3) {
            }

            @Override // X.InterfaceC2240921CgZ
            public final Object LIZ(int i3, Object obj, String str) {
                NoticeResponse response = (NoticeResponse) obj;
                Intrinsics.checkNotNullParameter(response, "response");
                List<BaseNotice> list = response.items;
                if (list != null) {
                    Iterator<BaseNotice> it = list.iterator();
                    while (it.hasNext()) {
                        BaseNotice next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        BaseNotice baseNotice = next;
                        if (!C19512111Fk.LIZIZ.showProfileVisitorSwitch(AccountProxyService.userService().getCurUser(), false) && baseNotice.getType() == 433) {
                            it.remove();
                            SocialLog socialLog = SocialLog.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("local remove item ");
                            sb.append(baseNotice.getNid());
                            sb.append(", profile visitor off");
                            socialLog.LIZLLL("Notice_Consis", StringBuilderCache.release(sb));
                        } else if (C112O.LIZJ.getDisableBrowserRecord() && baseNotice.getType() == 95) {
                            it.remove();
                            SocialLog socialLog2 = SocialLog.LIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("local remove item ");
                            sb2.append(baseNotice.getNid());
                            sb2.append(", browser record off");
                            socialLog2.LIZLLL("Notice_Consis", StringBuilderCache.release(sb2));
                        }
                    }
                }
                if (i3 != 1) {
                    if (i3 == 4) {
                        List<BaseNotice> list2 = response.items;
                        if (list2 != null && !list2.isEmpty()) {
                            C2240941Cgb c2240941Cgb = this.LIZ;
                            c2240941Cgb.LJIIIZ = response.maxTime;
                            c2240941Cgb.LJIIJ = response.minTime;
                        } else {
                            response.hasMore = false;
                            return response;
                        }
                    }
                } else {
                    List<BaseNotice> list3 = response.items;
                    if (list3 != null && !list3.isEmpty()) {
                        C2240941Cgb c2240941Cgb2 = this.LIZ;
                        c2240941Cgb2.LJIIIZ = response.maxTime;
                        c2240941Cgb2.LJIIJ = response.minTime;
                        return response;
                    }
                }
                return response;
            }
        });
        if (NoticeVHDeserializeMobParamOptExperiment.LIZ()) {
            LIZ(new C14G6());
        }
        LIZ(new C116Z());
        LIZ(new InterfaceC2240921CgZ<NoticeResponse>() { // from class: X.113o
            @Override // X.InterfaceC2240921CgZ
            public final void onError(int i3) {
            }

            @Override // X.InterfaceC2240921CgZ
            public final Object LIZ(int i3, Object obj, String str) {
                NoticeResponse response = (NoticeResponse) obj;
                Intrinsics.checkNotNullParameter(response, "response");
                ArrayList arrayList = new ArrayList();
                List<BaseNotice> list = response.items;
                if (list != null && !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        User userLIZIZ = C2240821CgP.LIZIZ((BaseNotice) it.next());
                        if (userLIZIZ != null) {
                            arrayList.add(userLIZIZ);
                        }
                    }
                }
                C556160Lkp.LIZ.LJJJJJ();
                BasicUserService basicUserService = BasicUserService.LIZ;
                C19343010fB c19343010fB = SyncConfig.Companion;
                AFLambdaS396S0000000_38 aFLambdaS396S0000000_38 = AFLambdaS396S0000000_38.get$arr$(707);
                c19343010fB.getClass();
                basicUserService.LJ(C19343010fB.LIZ(aFLambdaS396S0000000_38), arrayList);
                return response;
            }
        });
        LIZ(new InterfaceC2240921CgZ<NoticeResponse>() { // from class: X.158n
            public final Set<String> LIZ = new LinkedHashSet();

            @Override // X.InterfaceC2240921CgZ
            public final void onError(int i3) {
            }

            @Override // X.InterfaceC2240921CgZ
            public final Object LIZ(int i3, Object obj, String str) {
                C2242301Cin c2242301Cin;
                C2242301Cin c2242301Cin2;
                List<User> listLJJIJL;
                User user;
                String uid;
                NoticeResponse response = (NoticeResponse) obj;
                Intrinsics.checkNotNullParameter(response, "response");
                if (C205139158s.LIZIZ.LIZIZ().LIZIZ()) {
                    if (i3 == 1) {
                        this.LIZ.clear();
                    }
                    List<BaseNotice> noticeItems = response.getNoticeItems();
                    if (noticeItems != null && !noticeItems.isEmpty()) {
                        Iterator<BaseNotice> it = noticeItems.iterator();
                        boolean z = !noticeItems.isEmpty();
                        while (it.hasNext()) {
                            BaseNotice next = it.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            BaseNotice baseNotice = next;
                            if (C2240661Cg9.LJFF(baseNotice) && (c2242301Cin = baseNotice.interactiveGeneralNoticeStruct) != null && c2242301Cin.LJJIIZ() == 0 && (c2242301Cin2 = baseNotice.interactiveGeneralNoticeStruct) != null && (listLJJIJL = c2242301Cin2.LJJIJL()) != null && (user = listLJJIJL.get(0)) != null && (uid = user.getUid()) != null) {
                                if (this.LIZ.contains(uid)) {
                                    it.remove();
                                }
                                this.LIZ.add(uid);
                            }
                        }
                        response.setNoticeItems(noticeItems);
                        if (z && noticeItems.isEmpty() && SettingsManager.getInstance().getBooleanValue("notice_entrance_merge_auto_load_more", true)) {
                            response.allDeletedByFilter = true;
                        }
                    }
                }
                return response;
            }
        });
        LIZ(new InterfaceC2240921CgZ<NoticeResponse>(i2) { // from class: X.116c
            public final int LIZ;

            @Override // X.InterfaceC2240921CgZ
            public final void onError(int i3) {
            }

            {
                this.LIZ = i2;
            }

            @Override // X.InterfaceC2240921CgZ
            public final Object LIZ(int i3, Object obj, String str) {
                NoticeResponse response = (NoticeResponse) obj;
                Intrinsics.checkNotNullParameter(response, "response");
                if (i3 == 1) {
                    List<BaseNotice> list = response.items;
                    if (list != null && !list.isEmpty()) {
                        for (BaseNotice baseNotice : list) {
                            baseNotice.setNoticeFrom(NoticeFrom.FROM_NET.getFrom());
                            if (!baseNotice.hasRead && baseNotice.readTime == null) {
                                baseNotice.readTime = Long.valueOf(System.currentTimeMillis() / 1000);
                            }
                        }
                    }
                    NoticeListCacheManager.LIZLLL(this.LIZ, response, NoticeFrom.FROM_CACHE);
                }
                return response;
            }
        });
        LIZ(new C194878116b());
        LIZ(new C14G7(i));
        LIZ(new InterfaceC2240921CgZ<NoticeResponse>(i) { // from class: X.14Fu
            public final int LIZ;

            @Override // X.InterfaceC2240921CgZ
            public final void onError(int i3) {
            }

            {
                this.LIZ = i;
            }

            @Override // X.InterfaceC2240921CgZ
            public final Object LIZ(int i3, Object obj, String str) {
                List<BaseNotice> noticeItems;
                NoticeResponse response = (NoticeResponse) obj;
                Intrinsics.checkNotNullParameter(response, "response");
                if (i3 == 1 && this.LIZ == 64 && (noticeItems = response.getNoticeItems()) != null && (!noticeItems.isEmpty())) {
                    ArrayList arrayList = (ArrayList) C2240831CgQ.LIZ(1, noticeItems);
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        int i4 = 0;
                        while (it.hasNext()) {
                            if (!((BaseNotice) it.next()).hasRead) {
                                i4++;
                            }
                        }
                        PraiseDialogSpi.LIZIZ().enterLikeList(i4);
                    }
                }
                return response;
            }
        });
        if (NoticeCountClearBadCaseOpt.LIZ()) {
            LIZ(new C158M(Integer.valueOf(i2)));
        }
        if (NoticeConsistencyUnreadMonitorExp.LIZ()) {
            LIZ(new InterfaceC2240921CgZ<NoticeResponse>(i2) { // from class: X.116X
                public final int LIZ;

                @Override // X.InterfaceC2240921CgZ
                public final void onError(int i3) {
                }

                {
                    this.LIZ = i2;
                }

                @Override // X.InterfaceC2240921CgZ
                public final Object LIZ(int i3, Object obj, String str) {
                    Integer num;
                    NoticeResponse response = (NoticeResponse) obj;
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (Intrinsics.areEqual(str, "req_subtype_init")) {
                        num = 0;
                    } else {
                        if (Intrinsics.areEqual(str, "req_subtype_refresh_real")) {
                            num = 1;
                        }
                        return response;
                    }
                    if (num != null) {
                        int i4 = this.LIZ;
                        NoticeUnreadConsistencyMonitor noticeUnreadConsistencyMonitor = C194880116d.LIZLLL.get(Integer.valueOf((i4 * 100) + num.intValue()));
                        if (noticeUnreadConsistencyMonitor != null) {
                            noticeUnreadConsistencyMonitor.LIZ(response);
                        }
                    }
                    return response;
                }
            });
        }
    }
}
