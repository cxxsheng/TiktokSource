package X;

import Y.AObjectS326S0100000_36;
import Y.AObjectS515S0100000_36;
import Y.ARunnableS372S0100000_36;
import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.business.b2c.libra.B2CLibraConfigUtils;
import com.ss.android.ugc.aweme.im.business.b2c.libra.IMB2CDisableReachMsgHintSetting;
import com.ss.android.ugc.aweme.im.consult.session.IMConsultSession;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImStrangerBlockOptimize;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.module.session.action.SessionListCellViewManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.event.SessionPageEventUtils;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.MultiTabPagerApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.ChatSession;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.GroupSession;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.hint.SessionHintGenerator;
import com.ss.android.ugc.aweme.im.sdk.utils.report.RedPointReporter;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.exview.ExTextView;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0yMr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1859020yMr extends RecyclerView.ViewHolder {
    public IMUser A;
    public int B;
    public SessionHintGenerator C;
    public final C0B7U D;
    public InterfaceC778660UZp E;
    public boolean F;
    public final View a;
    public final AvatarImageView b;
    public final ImageView c;
    public final LinearLayout d;
    public final AppCompatTextView e;
    public final ExTextView f;
    public final C1704930uMK g;
    public final ImageView h;
    public final TextView i;
    public final AppCompatImageView j;
    public final C1718290uhs k;
    public final C1859080yMx l;

    /* renamed from: m, reason: collision with root package name */
    public C1859450yNY f3827m;
    public final AppCompatTextView n;
    public final SmartImageView o;
    public final ViewStub p;
    public ImageView q;
    public final C1858990yMo r;
    public final ViewStub s;

    /* renamed from: t, reason: collision with root package name */
    public final View f3828t;
    public final C1859060yMv u;
    public SessionListCellViewManager v;
    public Boolean w;
    public String x;
    public AbstractC1859050yMu y;
    public User z;

    public Boolean x2() {
        return Boolean.TRUE;
    }

    public final String o2() {
        SessionListCellViewManager sessionListCellViewManager = this.v;
        if (sessionListCellViewManager != null) {
            return sessionListCellViewManager.getShowDotType();
        }
        return "";
    }

    public final void t2() {
        this.C.LIZ(new AObjectS326S0100000_36(this, 6));
    }

    public void detachView() {
        this.r.getClass();
        this.F = true;
        if (C01G3.LIZ(1)) {
            EventBusWrapper.unregister(this);
        } else {
            C482901nc.LIZ(new ARunnableS372S0100000_36(this, 12));
        }
    }

    public final void m2() {
        String strLJII = this.y.LJJIJL().LJII();
        if (!TextUtils.isEmpty(strLJII)) {
            this.f.setText(strLJII);
            this.f.setVisibility(0);
        } else {
            this.f.setVisibility(8);
        }
    }

    public final int p2() {
        if (this.y.LJJIJIL() && this.y.LJJIJIIJIL() && this.y.LJJII() > 0) {
            return 1;
        }
        return this.y.LJJII();
    }

    public final void l2() {
        String customVerify;
        ImageView imageView = this.h;
        if (imageView == null) {
            return;
        }
        imageView.setVisibility(8);
        this.h.setTag(null);
        TextView textView = this.i;
        if (textView != null && textView.getVisibility() == 0) {
            return;
        }
        if (!TextUtils.isEmpty(this.y.LJJIJL().LIZJ())) {
            this.h.setImageResource(R.drawable.im_common_feed_enterprise_verify_blue_icon);
            this.h.setVisibility(0);
            IMUser iMUser = this.A;
            if (iMUser != null) {
                C1709920uUN.LIZIZ(iMUser.getUid(), "blue_v");
                return;
            }
            return;
        }
        if (this.y.LJJIJL().LIZIZ != null) {
            if (this.y.LJJIJL().LIZIZ != null) {
                customVerify = this.y.LJJIJL().LIZIZ.getCustomVerify();
            } else {
                customVerify = "";
            }
            if (!TextUtils.isEmpty(customVerify)) {
                this.h.setImageResource(R.drawable.im_ic_verifiy);
                this.h.setVisibility(0);
                IMUser iMUser2 = this.A;
                if (iMUser2 != null) {
                    C1709920uUN.LIZIZ(iMUser2.getUid(), "yellow_v");
                }
            }
        }
    }

    public void h2(LifecycleOwner lifecycleOwner) {
        this.r.getClass();
        if (C01G4.LIZ(16)) {
            C482901nc.LIZ(new ARunnableS372S0100000_36(this, 10));
        } else {
            C482901nc.LIZ(new ARunnableS372S0100000_36(this, 11));
        }
        C1858880yMd c1858880yMd = new C1858870yMc().LIZ;
        c1858880yMd.LIZ = "attachView";
        c1858880yMd.LIZIZ = lifecycleOwner;
        s2(c1858880yMd);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onSessionUpdate(C1859100yMz c1859100yMz) {
        if (!TextUtils.equals(this.y.LJIIZILJ(), c1859100yMz.LIZ)) {
            return;
        }
        String str = c1859100yMz.LIZIZ;
        if ((this.y instanceof GroupSession) && !TextUtils.isEmpty(str)) {
            this.y.LJJJ(str);
            try {
                this.r.LIZJ(this.y);
                t2();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.str3.ses.ses3", "osesu", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onUserUpdate(C1853250yDY c1853250yDY) {
        String strLJII;
        if (!TextUtils.isEmpty(this.x) && TextUtils.equals(this.x, c1853250yDY.LIZ)) {
            IMUser iMUser = c1853250yDY.LIZJ;
            if (iMUser == null) {
                return;
            }
            AbstractC1859050yMu abstractC1859050yMu = this.y;
            if (abstractC1859050yMu instanceof IMConsultSession) {
                u2((IMConsultSession) abstractC1859050yMu, iMUser, c1853250yDY.LIZLLL);
                return;
            }
            if (abstractC1859050yMu instanceof C1859640yNr) {
                this.r.LIZJ(abstractC1859050yMu);
                t2();
                return;
            }
            q2(R.drawable.im_ic_img_signin_defaultavatar, C0FXC.LIZIZ(iMUser));
            AbstractC1859050yMu abstractC1859050yMu2 = this.y;
            if (abstractC1859050yMu2 != null && !TextUtils.isEmpty(abstractC1859050yMu2.LJIIZILJ())) {
                z2(iMUser, this.y.LJIIZILJ());
            }
            AbstractC1859050yMu session = this.y;
            Intrinsics.checkNotNullParameter(session, "session");
            if (session instanceof C1859640yNr) {
                C1859640yNr c1859640yNr = (C1859640yNr) session;
                c1859640yNr.getClass();
                strLJII = C579200Mgt.LJII("session.name.stranger_v2", iMUser, c1859640yNr.LLFZ());
            } else if (session instanceof C1754790vek) {
                session.LJIIZILJ();
                strLJII = C579200Mgt.LJII("session.name.stranger_v2", iMUser, session.LJIIZILJ());
            } else {
                session.LJIIZILJ();
                strLJII = C579200Mgt.LJII("session.name", iMUser, session.LJIIZILJ());
            }
            w2(strLJII, "onUserUpdate");
            C1859060yMv c1859060yMv = this.u;
            c1859060yMv.getClass();
            C1859060yMv.LIZJ(c1859060yMv.LIZ, C1859060yMv.LIZIZ(iMUser));
        }
        IMUser iMUser2 = this.A;
        if (iMUser2 != null && TextUtils.equals(iMUser2.getUid(), c1853250yDY.LIZ)) {
            IMUser iMUser3 = this.A;
            if (iMUser3 != null) {
                iMUser3.copy(c1853250yDY.LIZJ);
            } else {
                this.A = c1853250yDY.LIZJ;
            }
            AbstractC1859050yMu abstractC1859050yMu3 = this.y;
            if (abstractC1859050yMu3 != null && abstractC1859050yMu3.LJJ() == 0) {
                k2(C1709920uUN.LIZ(this.A), this.A.getRoleTag(), false);
            }
        }
    }

    public void s2(C1858880yMd c1858880yMd) {
        LifecycleOwner lifecycleOwner;
        int followerStatus;
        int followerStatus2;
        String str;
        String str2;
        if (c1858880yMd != null) {
            lifecycleOwner = c1858880yMd.LIZIZ;
        } else {
            lifecycleOwner = null;
        }
        int iLJJ = this.y.LJJ();
        boolean z = false;
        String str3 = "chat";
        String str4 = "office";
        int followStatus = -1;
        if (iLJJ != 0) {
            if (iLJJ != 1) {
                if (iLJJ != 20) {
                    if (iLJJ != 46) {
                        PlatformAbility.LIZIZ.getAwemeNotice().LJJI();
                        if (iLJJ > 1000) {
                            SessionPageEventUtils.LJII(this.y.LJIIIZ(), this.y.LJIILIIL(), this.B, this.y.LJJII(), this.y.LJJ(), this.y.LJIIZILJ(), new AObjectS326S0100000_36(this, 7), new AObjectS515S0100000_36(this, 9));
                        }
                    } else {
                        AbstractC1859050yMu abstractC1859050yMu = this.y;
                        if (abstractC1859050yMu instanceof IMConsultSession) {
                            IMConsultSession iMConsultSession = (IMConsultSession) abstractC1859050yMu;
                            C0FF8 c0ff8 = new C0FF8();
                            c0ff8.LIZ.LIZ = iMConsultSession.LJJLJLI();
                            String strLJJLJ = iMConsultSession.LJJLJ();
                            UserRequestParam userRequestParam = c0ff8.LIZ;
                            userRequestParam.LIZIZ = strLJJLJ;
                            userRequestParam.LJIIIIZZ = true;
                            UserRequestParam userRequestParam2 = c0ff8.LIZ;
                            userRequestParam2.LJ = "consult-fromUser";
                            IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam2, null);
                            this.x = iMConsultSession.LJJLJLI();
                            u2(iMConsultSession, iMUserLJIILJJIL, UserRequestParam.Scene.CACHE);
                        }
                    }
                    r2(new C1859600yNn((String) null, -1, this.B, (String) null, this.y.LJIIZILJ(), this.y.LJJII(), "other", false, false, (String) null, (String) null, 0, 0, (String) null, o2(), (Map<String, String>) null, (String) null), lifecycleOwner);
                    return;
                }
                AbstractC1859050yMu abstractC1859050yMu2 = this.y;
                if (!abstractC1859050yMu2.i) {
                    abstractC1859050yMu2.i = true;
                }
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.y.LJIIZILJ());
                if (ConversationExtKt.LLD(conversationLJII)) {
                    str2 = "fans_group";
                } else {
                    str2 = "group";
                }
                if (ConversationExtKt.LLIIZ(conversationLJII)) {
                    str2 = "nearby_group";
                }
                String strLJL = ConversationExtKt.LJL(conversationLJII);
                int i = this.B;
                String strLJIIZILJ = this.y.LJIIZILJ();
                int iP2 = p2();
                if (!TextUtils.isEmpty(strLJL)) {
                    str3 = "office";
                }
                r2(new C1859600yNn((String) null, -1, i, str2, strLJIIZILJ, iP2, str3, false, false, (String) null, (String) null, 0, 0, (String) null, o2(), (Map<String, String>) null, (String) null), lifecycleOwner);
                SessionPageEventUtils.LJIIZILJ(this.y.LJIIZILJ());
                return;
            }
            C1754790vek c1754790vek = (C1754790vek) this.y;
            Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(c1754790vek.LJIIZILJ());
            if (conversationLJII2 != null) {
                if (c1754790vek.LJJLJLI("SessionListViewHolder") != null) {
                    followerStatus2 = c1754790vek.LJJLJLI("SessionListViewHolder").getFollowerStatus();
                    followStatus = c1754790vek.LJJLJLI("SessionListViewHolder").getFollowStatus();
                } else {
                    followerStatus2 = -1;
                }
                String conversationId = conversationLJII2.getConversationId();
                String toUserId = ConversationExtKt.LJIL(conversationLJII2);
                String firstLabel = C1754790vek.LJLLL(c1754790vek.E);
                String secondLabel = C1754790vek.LJLLLL(c1754790vek);
                boolean zLIZ = C1727090uw4.LIZ(c1754790vek.LJLLLLLL());
                int iLJJII = c1754790vek.LJJII();
                ConcurrentHashMap<String, Boolean> concurrentHashMap = SessionPageEventUtils.LIZ;
                Intrinsics.checkNotNullParameter(toUserId, "toUserId");
                Intrinsics.checkNotNullParameter(firstLabel, "firstLabel");
                Intrinsics.checkNotNullParameter(secondLabel, "secondLabel");
                String strLIZ = SessionPageEventUtils.LIZ("stranger_chat_cell_show", conversationId);
                if (!SessionPageEventUtils.LIZIZ(strLIZ)) {
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("conversation_id", conversationId);
                    c1849320y7D.LJJIFFI("to_user_id", toUserId);
                    c1849320y7D.LJJIFFI("first_label", firstLabel);
                    c1849320y7D.LJJIFFI("second_label", secondLabel);
                    c1849320y7D.LJIL(zLIZ ? 1 : 0, "is_spam");
                    if (zLIZ) {
                        str = "trash_message";
                    } else {
                        str = "stranger_message";
                    }
                    c1849320y7D.LJJIFFI("stranger_type", str);
                    c1849320y7D.LJIL(followStatus, "relation_tag");
                    c1849320y7D.LJIL(iLJJII, "show_cnt");
                    c1849320y7D.LJIL(followerStatus2, "to_relation_tag");
                    C1866710yZG.LJFF("stranger_chat_cell_show", c1849320y7D.builder());
                    SessionPageEventUtils.LJIILLIIL(strLIZ);
                }
            }
            C1859080yMx c1859080yMx = this.l;
            String sessionID = c1754790vek.LJIIZILJ();
            c1859080yMx.getClass();
            Intrinsics.checkNotNullParameter(sessionID, "sessionID");
            Lazy lazy = B2CLibraConfigUtils.LIZ;
            if ((!Intrinsics.areEqual(((C1859190yN8) IMB2CDisableReachMsgHintSetting.LIZIZ.getValue()).LIZIZ(), Boolean.TRUE)) && C1859080yMx.LIZ(sessionID) < 2) {
                String strLJIIZILJ2 = c1754790vek.LJIIZILJ();
                String strLJLZ = c1754790vek.LJLZ();
                String strLIZ2 = SessionPageEventUtils.LIZ("interaction_label_show", strLJIIZILJ2);
                if (!SessionPageEventUtils.LIZIZ(strLIZ2)) {
                    C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D2.LJJIFFI("label_type", strLJLZ);
                    C1866710yZG.LJFF("interaction_label_show", c1849320y7D2.builder());
                    SessionPageEventUtils.LJIILLIIL(strLIZ2);
                    return;
                }
                return;
            }
            return;
        }
        if (!this.y.i) {
            new C1854550yFe();
            C1854550yFe.LJJJJIZL(this.y.LJJII(), "chat_notice_show");
            this.y.i = true;
        }
        long jLJJZZIII = ((ChatSession) this.y).LJJZZIII();
        IMUser iMUserLJJLJLI = ((ChatSession) this.y).LJJLJLI("SessionListViewHolder");
        if (iMUserLJJLJLI != null) {
            followStatus = iMUserLJJLJLI.getFollowStatus();
        }
        if (iMUserLJJLJLI != null) {
            followerStatus = iMUserLJJLJLI.getFollowerStatus();
            z = !TextUtils.isEmpty(iMUserLJJLJLI.getRoleTag());
        } else {
            followerStatus = 0;
        }
        Conversation conversationLJII3 = C1723450uqC.LIZ().LJII(this.y.LJIIZILJ());
        String strValueOf = String.valueOf(jLJJZZIII);
        int i2 = this.B;
        String strLJIIZILJ3 = this.y.LJIIZILJ();
        int iP22 = p2();
        if (!z) {
            str4 = "chat";
        }
        r2(new C1859600yNn(strValueOf, followStatus, i2, "private", strLJIIZILJ3, iP22, str4, ConversationExtKt.LLFF(conversationLJII3), false, String.valueOf(followerStatus), (String) null, 0, 0, (String) null, o2(), (Map<String, String>) null, (String) null), lifecycleOwner);
        C1704930uMK c1704930uMK = this.g;
        if (c1704930uMK == null || c1704930uMK.getVisibility() != 0) {
            return;
        }
        SessionPageEventUtils.LJIIJ(this.A.getUid());
    }

    public void j2(AbstractC1859050yMu abstractC1859050yMu, int i) {
        i2(i, abstractC1859050yMu);
    }

    public final void q2(int i, Object obj) {
        AbstractC1859050yMu abstractC1859050yMu = this.y;
        if (abstractC1859050yMu != null) {
            abstractC1859050yMu.LJJIL(obj);
        }
        ImFrescoHelper.LJIIJJI(this.b, this.y, i);
    }

    public void r2(C1859600yNn c1859600yNn, LifecycleOwner lifecycleOwner) {
        AbstractC1859050yMu abstractC1859050yMu = this.y;
        if (abstractC1859050yMu != null) {
            c1859600yNn.LJIIJJI = abstractC1859050yMu.LJIILIIL();
            c1859600yNn.LJIIL = this.y.LJIJJLI();
        }
        SessionPageEventUtils.LJ(c1859600yNn);
    }

    public void v2(AbstractC1859050yMu abstractC1859050yMu, AppCompatImageView appCompatImageView) {
        if (abstractC1859050yMu.LJIILL() > 0) {
            if (C1720520ulT.LIZJ) {
                C1511405p7.LIZ(R.drawable.im_bg_high_priority_cell_ripple_new_v1, this.a);
                return;
            } else {
                C1511405p7.LIZ(R.drawable.im_bg_high_priority_cell_ripple, this.a);
                return;
            }
        }
        C1511405p7.LIZIZ(this.a);
    }

    public final void w2(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("text:");
        sb.append(str);
        sb.append(" from:");
        sb.append(str2);
        IMLog.LIZ(StringBuilderCache.release(sb));
        AbstractC1859050yMu abstractC1859050yMu = this.y;
        if (abstractC1859050yMu != null) {
            abstractC1859050yMu.LJJIJL().LJIILIIL(str);
        }
        this.e.setText(str);
    }

    public static void z2(IMUser iMUser, String sessionId) {
        HandlerC1757670vjO handlerC1757670vjO;
        if (iMUser != null && TextUtils.isEmpty(iMUser.getSecUid())) {
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            List<String> list = C1856220yIL.LIZIZ;
            if (list != null && !((CopyOnWriteArrayList) list).contains(sessionId)) {
                List<String> list2 = C1856220yIL.LIZIZ;
                Intrinsics.checkNotNull(list2);
                if (((CopyOnWriteArrayList) list2).isEmpty() && (handlerC1757670vjO = C1856220yIL.LIZ) != null) {
                    handlerC1757670vjO.sendEmptyMessageDelayed(220, 5000L);
                }
                List<String> list3 = C1856220yIL.LIZIZ;
                Intrinsics.checkNotNull(list3);
                ((CopyOnWriteArrayList) list3).add(sessionId);
                List<String> list4 = C1856220yIL.LIZIZ;
                Intrinsics.checkNotNull(list4);
                if (((CopyOnWriteArrayList) list4).size() == 25) {
                    C1856220yIL.LIZ();
                }
            }
        }
    }

    public C1859020yMr(final View view, final C0B7U c0b7u) {
        C1718290uhs c1718290uhs;
        super(view);
        this.w = Boolean.FALSE;
        this.F = false;
        this.D = c0b7u;
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xvw);
        this.b = (AvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bed);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.weo);
        this.c = imageView;
        this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x_f_res_0x7f0a9eaf);
        this.e = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.user_name);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._30t_res_0x7f0ac296);
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lbt);
        this.g = new C1704930uMK((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lbw));
        this.j = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ldj);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wex);
        this.f = (ExTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lbx);
        ViewStub viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k_9_res_0x7f0a4c62);
        ViewStub viewStub3 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lbv);
        if (viewStub3 == null) {
            c1718290uhs = null;
        } else {
            c1718290uhs = new C1718290uhs(viewStub3, R.id.lbv);
        }
        this.k = c1718290uhs;
        this.l = new C1859080yMx((ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ldt));
        this.n = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_i_res_0x7f0a5f35);
        this.o = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_j_res_0x7f0a5f36);
        this.p = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k___res_0x7f0a4c65);
        this.r = new C1858990yMo(view, new InterfaceC1859010yMq() { // from class: X.0yN3
            @Override // X.InterfaceC1859010yMq
            public final void LIZ(int i, int i2, int i3, int i4, boolean z) {
                AbstractC1859050yMu abstractC1859050yMu = this.LIZ.y;
                if (abstractC1859050yMu != null) {
                    abstractC1859050yMu.LJJIJL().LIZ(i, i2, i3, i4);
                    if (!z) {
                        if (i4 > 0 && i2 == 0) {
                            RedPointReporter.a.LJIIIIZZ(this.LIZ.y, i4);
                        } else {
                            RedPointReporter.a.LJIIIIZZ(this.LIZ.y, 0);
                        }
                    }
                }
            }
        });
        this.s = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.im_fast_media_shoot_view_stub);
        this.f3828t = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.divider);
        this.u = new C1859060yMv(imageView, viewStub2, viewStub);
        this.f3827m = new C1859450yNY();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lbu);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
            this.f3827m.LIZ = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k_8_res_0x7f0a4c61);
            this.f3827m.LIZIZ = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k_a);
        } else {
            this.f3827m.LIZ = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k_8_res_0x7f0a4c61);
            this.f3827m.LIZIZ = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k_a);
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new View.OnTouchListener() { // from class: X.0yMh
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                C1859020yMr c1859020yMr = this.a;
                View view3 = view;
                AtomicBoolean atomicBoolean2 = atomicBoolean;
                c1859020yMr.getClass();
                if (motionEvent.getAction() == 0) {
                    int rawX = (int) motionEvent.getRawX();
                    int rawY = (int) motionEvent.getRawY();
                    ABImStrangerBlockOptimize.LIZ.getClass();
                    if (ABImStrangerBlockOptimize.LIZ()) {
                        int x = (int) motionEvent.getX();
                        int y = (int) motionEvent.getY();
                        C1866560yZ1.LIZ.getClass();
                        C1866560yZ1.LJ(x, y, view3);
                    }
                    C579300Mh3 c579300Mh3 = C579310Mh4.LIZJ;
                    AvatarImageView avatarImageView = c1859020yMr.b;
                    float x2 = motionEvent.getX();
                    float y2 = motionEvent.getY();
                    c579300Mh3.getClass();
                    atomicBoolean2.set(C579300Mh3.LIZIZ(avatarImageView, rawX, rawY, x2, y2, null));
                    return false;
                }
                return false;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new DebounceOnClickListener() { // from class: X.0yMg
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view2) {
                if (this.c.y != null && c0b7u != null) {
                    if (C1373505Ja.LIZIZ(view2, 300L)) {
                        IMLog.LIZJ("isDoubleClick session view ");
                        return;
                    }
                    try {
                        AbstractC1859050yMu abstractC1859050yMu = this.c.y;
                        if ((abstractC1859050yMu instanceof C1747190vSU) && ((C1747190vSU) abstractC1859050yMu).C) {
                            C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
                            String strLJIIZILJ = this.c.y.LJIIZILJ();
                            Keva keva = c1754050vdYLJ.LIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("key_airborne_hint_show_prefix_");
                            sb.append(strLJIIZILJ);
                            keva.storeLong(StringBuilderCache.release(sb), System.currentTimeMillis());
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("click v.getContext():");
                        sb2.append(view2.getContext());
                        IMLog.i("ViewPreloadBugFix", StringBuilderCache.release(sb2));
                        Activity topActivity = ActivityStack.getTopActivity();
                        if (atomicBoolean.get()) {
                            C0B7U c0b7u2 = c0b7u;
                            C1859020yMr c1859020yMr = this.c;
                            c0b7u2.LLILII(c1859020yMr.B, 2, topActivity, c1859020yMr.y);
                        } else {
                            C0B7U c0b7u3 = c0b7u;
                            C1859020yMr c1859020yMr2 = this.c;
                            c0b7u3.LLILII(c1859020yMr2.B, 1, topActivity, c1859020yMr2.y);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.str3.ses.SessionListViewHolder$2", "docl", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.catchException(e);
                    }
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, new View.OnLongClickListener() { // from class: X.0yMb
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                C1859020yMr c1859020yMr = this.a;
                C0B7U c0b7u2 = c0b7u;
                int i = c1859020yMr.B;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("long_click for pos:");
                sb.append(i);
                C1858930yMi.LIZIZ(StringBuilderCache.release(sb));
                if (c1859020yMr.y != null && c0b7u2 != null) {
                    try {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("longClick v.getContext():");
                        sb2.append(view2.getContext());
                        IMLog.i("ViewPreloadBugFix", StringBuilderCache.release(sb2));
                        c0b7u2.LLILII(i, 0, ActivityStack.getTopActivity(), c1859020yMr.y);
                        return true;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.mod.str3.ses.ses3", "lam3lis4", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.catchException(e);
                        return true;
                    }
                }
                return true;
            }
        });
        InterfaceC778660UZp interfaceC778660UZp = (InterfaceC778660UZp) RipsDslKt.getRipsService(this.itemView.getContext(), MultiTabPagerApi.class, RipsScene.SessionList);
        this.E = interfaceC778660UZp;
        if (interfaceC778660UZp == null) {
            this.E = new InterfaceC778660UZp() { // from class: X.0UZh
                public static final List<C776380UQv> b = new ArrayList();

                @Override // X.InterfaceC778660UZp
                public final List<C776380UQv> getAllPagesSource() {
                    return b;
                }

                static {
                    new LinkedHashSet();
                }

                @Override // X.InterfaceC778660UZp
                public final int getTag(int i) {
                    if (i >= 0) {
                        ArrayList arrayList = (ArrayList) b;
                        if (i < arrayList.size()) {
                            return ((C776380UQv) arrayList.get(i)).LIZ;
                        }
                        return -1;
                    }
                    return -1;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0439  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void i2(int r23, final X.AbstractC1859050yMu r24) {
        /*
            Method dump skipped, instructions count: 1539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1859020yMr.i2(int, X.0yMu):void");
    }

    public final void k2(int i, String str, boolean z) {
        if (z) {
            l2();
            return;
        }
        if (this.i == null) {
            return;
        }
        this.y.LJJIJL().LJIILJJIL(str);
        this.y.LJJIJL().LJIILL(Integer.valueOf(i));
        if (!TextUtils.isEmpty(str)) {
            this.i.setText(str);
            this.i.setEllipsize(null);
            this.i.setVisibility(0);
        } else {
            this.i.setVisibility(8);
        }
        if (this.h.getVisibility() != 0) {
            return;
        }
        l2();
    }

    public final void u2(IMConsultSession iMConsultSession, IMUser iMUser, UserRequestParam.Scene scene) {
        int i = C1858710yMM.LIZ;
        if (C1858710yMM.LIZJ(iMConsultSession.LJJLIL())) {
            if (iMUser != null) {
                q2(R.drawable.im_ic_img_signin_defaultavatar, C0FXC.LIZIZ(iMUser));
                w2(C1725970uuG.LIZ(Integer.valueOf(iMConsultSession.LJJLIL()), iMUser), "setConsultUserInfo1");
                return;
            }
            return;
        }
        if (C1858710yMM.LIZ(iMConsultSession.LJJLIL())) {
            if (iMUser == null) {
                return;
            }
            if (iMUser.getWebcastSpInfo() != null && iMUser.getWebcastSpInfo().isValid()) {
                q2(R.drawable.im_ic_img_signin_defaultavatar, iMUser.getWebcastSpInfo().getSpAvatar());
                w2(C1725970uuG.LIZ(Integer.valueOf(iMConsultSession.LJJLIL()), iMUser), "setConsultUserInfo2");
                return;
            }
            UserRequestParam.Scene scene2 = UserRequestParam.Scene.NET;
            if (scene2 == scene || UserRequestParam.Scene.CACHE_DB_NET == scene) {
                return;
            }
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = iMConsultSession.LJJLJLI();
            c0ff8.LIZ.LIZIZ = iMConsultSession.LJJLJ();
            c0ff8.LIZIZ(scene2);
            c0ff8.LIZ.LJIIIIZZ = true;
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "consult-fromUser";
            IMUserRepository.LJIILJJIL(userRequestParam, null);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("role=");
        sb.append(iMConsultSession.LJJLIL());
        sb.append(" is invalid");
        IMLog.LIZJ(StringBuilderCache.release(sb));
    }
}
