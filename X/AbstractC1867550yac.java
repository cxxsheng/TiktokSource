package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.awemenotice.api.NoticeApi;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.utils.NoticeLogger$ListLogger;
import com.ss.android.ugc.aweme.notification.session.GeneralNoticeSession;
import com.ss.android.ugc.aweme.notification.session.NoticeOp;
import com.ss.android.ugc.aweme.notification.session.NoticeSessionProcessor;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeResponse;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1867550yac extends AbstractC1859570yNk {
    @Override // X.AbstractC1859050yMu
    public final boolean LJJIJIL() {
        return true;
    }

    @Override // X.AbstractC1859570yNk
    public Integer LJJJJZ() {
        return null;
    }

    public int LJJJLZIJ() {
        return -1;
    }

    @Override // X.AbstractC1859050yMu
    public final String LJIIZILJ() {
        return LJJJLL(LJJJLZIJ());
    }

    public final void LJJJJZI() {
        Integer numValueOf = Integer.valueOf(LJJJLZIJ());
        NoticeApi noticeApi = C158S.b;
        C158S.LIZLLL(numValueOf.intValue(), 20).subscribeOn(Schedulers.newThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<NoticeResponse>() { // from class: X.14v5
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable th) {
            }

            @Override // io.reactivex.Observer
            public final void onNext(NoticeResponse noticeResponse) {
                NoticeLogger$ListLogger.LJFF(this.a.LJJJLZIJ(), this.a.LJIIZILJ());
                C20461414vB.LIZLLL(this.a.LJJJLZIJ(), this.a.LJIL() / 1000);
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable disposable) {
                C20461114v8 c20461114v8;
                String nid;
                Integer numValueOf2;
                AbstractC1867550yac abstractC1867550yac = this.a;
                NoticeSessionProcessor noticeSessionProcessor = C20460614v3.a;
                if (noticeSessionProcessor != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("deleteNoticeSession: session is :");
                    sb.append(abstractC1867550yac);
                    sb.append(' ');
                    CrashlyticsWrapper.log(4, "NoticeSessionManager", StringBuilderCache.release(sb));
                    NoticeOp noticeOp = NoticeOp.DELETE;
                    if (abstractC1867550yac != null) {
                        try {
                            int i = C0UKW.LIZ[noticeOp.ordinal()];
                            Long lValueOf = null;
                            if (i != 1) {
                                if (i == 2) {
                                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                                    if (platformAbility.getSocialNotice().LJJIJIIJI(abstractC1867550yac)) {
                                        numValueOf2 = Integer.valueOf(platformAbility.getSocialNotice().LJJIFFI(abstractC1867550yac));
                                    } else if (abstractC1867550yac instanceof GeneralNoticeSession) {
                                        numValueOf2 = Integer.valueOf(((GeneralNoticeSession) abstractC1867550yac).LJJJLZIJ());
                                    }
                                    if (numValueOf2 != null) {
                                        numValueOf2.intValue();
                                        noticeSessionProcessor.LIZIZ.remove(numValueOf2);
                                    }
                                } else {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
                                if (platformAbility2.getSocialNotice().LJJIJIIJI(abstractC1867550yac)) {
                                    c20461114v8 = platformAbility2.getSocialNotice().LJLLI(abstractC1867550yac);
                                    Intrinsics.checkNotNull(c20461114v8, "null cannot be cast to non-null type com.ss.android.ugc.aweme.notification.session.CoreNoticeInfo");
                                    if (c20461114v8 != null) {
                                        noticeSessionProcessor.LIZIZ.put(Integer.valueOf(c20461114v8.LIZ), c20461114v8);
                                    }
                                } else if (abstractC1867550yac instanceof GeneralNoticeSession) {
                                    int iLJJJLZIJ = ((GeneralNoticeSession) abstractC1867550yac).LJJJLZIJ();
                                    BaseNotice baseNotice = ((GeneralNoticeSession) abstractC1867550yac).q;
                                    if (baseNotice != null) {
                                        nid = baseNotice.getNid();
                                    } else {
                                        nid = null;
                                    }
                                    BaseNotice baseNotice2 = ((GeneralNoticeSession) abstractC1867550yac).q;
                                    if (baseNotice2 != null) {
                                        lValueOf = Long.valueOf(baseNotice2.getCreateTime());
                                    }
                                    c20461114v8 = new C20461114v8(iLJJJLZIJ, nid, lValueOf);
                                    noticeSessionProcessor.LIZIZ.put(Integer.valueOf(c20461114v8.LIZ), c20461114v8);
                                } else if (!(abstractC1867550yac instanceof AbstractC1867470yaU)) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("interceptSession error: session:");
                                    sb2.append(abstractC1867550yac);
                                    throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.ses.not11", "intses", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.catchException(e);
                        }
                    }
                    IMInternalProxy.get().getNoticeService().LIZJ(abstractC1867550yac);
                }
            }
        });
    }

    public void LJJLI() {
        int iLJJJLZIJ = LJJJLZIJ();
        if (iLJJJLZIJ == 59 || iLJJJLZIJ == 438) {
            NoticeManager.LIZ("NoticeBaseSession_markRead1", iLJJJLZIJ);
            IMInternalProxy.get().getNoticeService().LIZIZ(LJJII());
        }
        if (C1867430yaQ.LIZ()) {
            NoticeManager.LIZ("NoticeBaseSession_markRead2", iLJJJLZIJ);
        }
    }

    public static String LJJJLL(int i) {
        String strLIZJ = PlatformAbility.LIZIZ.getSocialNotice().LIZJ(i);
        if (!TextUtils.isEmpty(strLIZJ) && C018M.LIZ == 1) {
            return strLIZJ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("general_notice_");
        sb.append(i);
        return StringBuilderCache.release(sb);
    }
}
