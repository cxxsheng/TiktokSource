package X;

import Y.AObjectS519S0100000_41;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Message;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.experiment.AbTestNoticeClassification;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.BaseSessionListLogic;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.notice.NoticeServiceServiceImpl;
import com.ss.android.ugc.aweme.notice.api.INoticeService;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import com.ss.android.ugc.aweme.socialnotice.ISocialNoticeService;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.MultiNoticeResponse;
import com.ss.android.ugc.aweme.socialnotice.constant.NoticeSmartPreloadTriggerSource;
import com.ss.android.ugc.aweme.socialnotice.expriment.HighFansOtherTabOpt;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeSmartPreloadExp;
import com.ss.android.ugc.aweme.socialnotice.group.InteractiveGroupValueManager;
import com.ss.android.ugc.aweme.socialnotice.group.InteractiveGroupValueStore;
import com.ss.android.ugc.aweme.socialnotice.impl.SocialNoticeServiceImpl;
import com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams;
import com.ss.android.ugc.aweme.socialnotice.settings.NoticeRetryCountSettings;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.158c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205123158c implements C157D {
    public static final C205123158c LIZ = new C205123158c();
    public static final int LIZIZ = AnonymousClass0356.LIZ;
    public static final int LIZJ = 106;
    public static final int LIZLLL = 105;
    public static final int LJ = 104;
    public static final int LJFF = 86;
    public static final int LJI = 84;
    public static final int LJII = 1000;
    public static final int LJIIIIZZ = 9901;

    @Override // X.C157D
    public final void LIZLLL() {
    }

    @Override // X.C157D
    public final void LJJI() {
    }

    @Override // X.C157D
    public final void LJJII() {
    }

    @Override // X.C157D
    public final void LJJIIZ() {
    }

    @Override // X.C157D
    public final void LJJIJIIJIL() {
    }

    @Override // X.C157D
    public final void LJJIL() {
    }

    @Override // X.C157D
    public final void LJJJ() {
    }

    @Override // X.C157D
    public final void LJJJIL() {
    }

    @Override // X.C157D
    public final void LJJJJI() {
    }

    @Override // X.C157D
    public final void LJJJJIZL() {
    }

    @Override // X.C157D
    public final void LJJJJZI() {
    }

    @Override // X.C157D
    public final void LJJLI() {
    }

    @Override // X.C157D
    public final void LJJLIIIIJ() {
    }

    @Override // X.C157D
    public final void LJJLIIIJILLIZJL() {
    }

    @Override // X.C157D
    public final void LJJLIIIJJI() {
    }

    @Override // X.C157D
    public final void LJJLIIIJLJLI() {
    }

    @Override // X.C157D
    public final void LJJZ() {
    }

    @Override // X.C157D
    public final void LJJZZIII() {
    }

    @Override // X.C157D
    public final void LJLJJL() {
    }

    @Override // X.C157D
    public final void LJLJJLL() {
    }

    @Override // X.C157D
    public final void LJLL() {
    }

    @Override // X.C157D
    public final int LJJIII() {
        return LIZJ;
    }

    @Override // X.C157D
    public final void LJJIIZI() {
        Lazy lazy = NoticeConstantsHelper.LIZ;
    }

    @Override // X.C157D
    public final int LJJIJL() {
        return LJ;
    }

    @Override // X.C157D
    public final int LJJJJJ() {
        return LIZLLL;
    }

    @Override // X.C157D
    public final int LJJJLIIL() {
        return LJIIIIZZ;
    }

    @Override // X.C157D
    public final int LJJJLZIJ() {
        return LJI;
    }

    @Override // X.C157D
    public final int LJJLIIIJLLLLLLLZ() {
        return LIZIZ;
    }

    @Override // X.C157D
    public final int LJLJLJ() {
        return LJII;
    }

    @Override // X.C157D
    public final int LJLLJ() {
        return LJFF;
    }

    @Override // X.C157D
    public final void LIZ() {
        C205139158s.LIZIZ.LIZ();
    }

    @Override // X.C157D
    public final Set<Integer> LJIJ() {
        return C205139158s.LIZIZ.LJIJ();
    }

    @Override // X.C157D
    public final boolean LJJIIJ() {
        return NoticeSmartPreloadExp.LIZ();
    }

    @Override // X.C157D
    public final int LJJIIJZLJL() {
        return NoticeConstantsHelper.LJII();
    }

    @Override // X.C157D
    public final int LJJJI() {
        return NoticeConstantsHelper.LJIIJJI();
    }

    @Override // X.C157D
    public final boolean LJJJJLL() {
        return C205133158m.LIZ();
    }

    @Override // X.C157D
    public final int LJJJJZ() {
        return NoticeConstantsHelper.LJIIIIZZ();
    }

    @Override // X.C157D
    public final int LJJJLL() {
        return NoticeConstantsHelper.LJI();
    }

    @Override // X.C157D
    public final int LJJJZ() {
        return NoticeConstantsHelper.LIZIZ();
    }

    @Override // X.C157D
    public final int LJJL() {
        return NoticeConstantsHelper.LJ();
    }

    @Override // X.C157D
    public final boolean LJL() {
        return C205160159n.LIZIZ();
    }

    @Override // X.C157D
    public final List<Integer> LJLI() {
        return NoticeConstantsHelper.LIZLLL();
    }

    @Override // X.C157D
    public final List<Integer> LJLJI() {
        return InteractiveGroupValueManager.LIZ();
    }

    @Override // X.C157D
    public final boolean LJLJLLL() {
        return C205160159n.LIZLLL();
    }

    @Override // X.C157D
    public final List<Integer> LJLLL() {
        return NoticeConstantsHelper.LIZJ();
    }

    @Override // X.C157D
    public final boolean LIZIZ() {
        return C205139158s.LIZIZ.LIZIZ().LIZIZ();
    }

    @Override // X.C157D
    public final void LJIIIZ() {
        C205139158s.LIZIZ.LJI().LJIIIZ();
    }

    @Override // X.C157D
    public final boolean LJIJJ() {
        return C205139158s.LIZIZ.LIZIZ().LJIJJ();
    }

    @Override // X.C157D
    public final int LJIJJLI() {
        return SocialNoticeServiceImpl.LJJIJLIJ().LJIIIIZZ().LJIJJLI();
    }

    @Override // X.C157D
    public final int LJJLJLI() {
        Lazy lazy = NoticeRetryCountSettings.LIZ;
        return ((Number) NoticeRetryCountSettings.LIZ.getValue()).intValue();
    }

    @Override // X.C157D
    public final int LJLLLL() {
        return C205139158s.LIZIZ.LJIIIIZZ().LIZIZ();
    }

    @Override // X.C157D
    public final C1866960yZf LJIILLIIL() {
        INoticeMobParams iNoticeMobParamsLJIILLIIL = C205139158s.LIZIZ.LJIILLIIL();
        Intrinsics.checkNotNullParameter(iNoticeMobParamsLJIILLIIL, "<this>");
        return new C1866960yZf(iNoticeMobParamsLJIILLIIL);
    }

    @Override // X.C157D
    public final void clear() {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferences = C1279720jIV.LIZ;
        if (sharedPreferences != null) {
            editorEdit = sharedPreferences.edit();
            if (editorEdit != null) {
                editorEdit.clear();
            }
        } else {
            editorEdit = null;
        }
        SharedPrefsEditorCompat.apply(editorEdit);
    }

    @Override // X.C157D
    public final C205126158f getNewsPresenter() {
        InterfaceC205127158g newsPresenter = NoticeManager.LJ().getNewsPresenter();
        if (newsPresenter != null) {
            return new C205126158f(newsPresenter);
        }
        return null;
    }

    @Override // X.C157D
    public final List LJJIZ() {
        Lazy lazy = NoticeConstantsHelper.LIZ;
        ArrayList arrayList = new ArrayList();
        if (HighFansOtherTabOpt.LIZ()) {
            arrayList.add(Integer.valueOf(NoticeConstantsHelper.LJIIIZ()));
            return arrayList;
        }
        arrayList.add(Integer.valueOf(NoticeConstantsHelper.LJIIJ()));
        arrayList.add(Integer.valueOf(NoticeConstantsHelper.LJIIJJI()));
        return arrayList;
    }

    @Override // X.C157D
    public final void LJJLIIIJL() {
        TraceLog traceLog = new TraceLog(System.currentTimeMillis());
        traceLog.LIZIZ("SocialNoticeAbilityImpl_b2cChangeMode", true);
        INoticeService iNoticeServiceLJJIJLIJ = NoticeServiceServiceImpl.LJJIJLIJ();
        ISocialNoticeService iSocialNoticeServiceLJJIJLIJ = SocialNoticeServiceImpl.LJJIJLIJ();
        if (EnterpriseModeManager.LIZJ()) {
            EnterpriseModeManager.LJIIJ(false, true);
            if (EnterpriseModeManager.LIZIZ() != 0) {
                BaseSessionListLogic.Companion companion = BaseSessionListLogic.Companion;
                String strLJJIII = iNoticeServiceLJJIJLIJ.LJJIII(90);
                companion.getClass();
                BaseSessionListLogic.Companion.LJ(strLJJIII, traceLog);
                BaseSessionListLogic.Companion.LJ(iNoticeServiceLJJIJLIJ.LJJIII(AnonymousClass0356.LIZ), traceLog);
            }
            if (C205160159n.LIZLLL()) {
                BaseSessionListLogic.Companion companion2 = BaseSessionListLogic.Companion;
                String strLJJIII2 = iNoticeServiceLJJIJLIJ.LJJIII(iSocialNoticeServiceLJJIJLIJ.LJIIIIZZ().LIZ());
                companion2.getClass();
                BaseSessionListLogic.Companion.LJ(strLJJIII2, traceLog);
                BaseSessionListLogic.Companion.LJ(iNoticeServiceLJJIJLIJ.LJJIII(iSocialNoticeServiceLJJIJLIJ.LJIIIIZZ().LIZJ()), traceLog);
                return;
            }
            return;
        }
        EnterpriseModeManager.LJIIJ(true, true);
        if (!C205160159n.LIZLLL()) {
            BaseSessionListLogic.Companion companion3 = BaseSessionListLogic.Companion;
            String strLJJIII3 = iNoticeServiceLJJIJLIJ.LJJIII(iSocialNoticeServiceLJJIJLIJ.LJIIIIZZ().LJIJJLI());
            companion3.getClass();
            BaseSessionListLogic.Companion.LJ(strLJJIII3, traceLog);
        }
        if (EnterpriseModeManager.LIZIZ() == 0) {
            return;
        }
        BaseSessionListLogic.Companion companion4 = BaseSessionListLogic.Companion;
        String strLJJIII4 = iNoticeServiceLJJIJLIJ.LJJIII(AnonymousClass0356.LIZ);
        companion4.getClass();
        BaseSessionListLogic.Companion.LJ(strLJJIII4, traceLog);
    }

    @Override // X.C157D
    public final HashMap<Integer, Integer> LJJLIIJ() {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(3, Integer.valueOf(NoticeConstantsHelper.LJII()));
        map.put(Integer.valueOf(NoticeConstantsHelper.LJIIIIZZ()), Integer.valueOf(NoticeConstantsHelper.LJII()));
        map.put(2, Integer.valueOf(NoticeConstantsHelper.LJII()));
        map.put(Integer.valueOf(NoticeConstantsHelper.LJFF()), Integer.valueOf(NoticeConstantsHelper.LJII()));
        map.put(Integer.valueOf(NoticeConstantsHelper.LJ()), Integer.valueOf(NoticeConstantsHelper.LJII()));
        map.put(Integer.valueOf(NoticeConstantsHelper.LJII()), Integer.valueOf(NoticeConstantsHelper.LJII()));
        map.put(Integer.valueOf(NoticeConstantsHelper.LJI()), Integer.valueOf(NoticeConstantsHelper.LJI()));
        if (C205133158m.LIZ()) {
            map.put(Integer.valueOf(NoticeConstantsHelper.LIZIZ()), Integer.valueOf(NoticeConstantsHelper.LIZIZ()));
        }
        return map;
    }

    @Override // X.C157D
    public final boolean LJJIJIIJI(AbstractC1867550yac abstractC1867550yac) {
        return abstractC1867550yac instanceof AbstractC205131158k;
    }

    @Override // X.C157D
    public final boolean LJJJJLI(InterfaceC1862270yS6 interfaceC1862270yS6) {
        return interfaceC1862270yS6 instanceof AnonymousClass1592;
    }

    @Override // X.C157D
    public final String LIZJ(int i) {
        return C205139158s.LIZIZ.LIZJ(i);
    }

    @Override // X.C157D
    public final String LJFF(String str) {
        return C205139158s.LIZIZ.LJFF(str);
    }

    @Override // X.C157D
    public final void LJII(InterfaceC20462214vJ interfaceC20462214vJ) {
        C205139158s.LIZIZ.LJII(interfaceC20462214vJ);
    }

    @Override // X.C157D
    public final void LJIIJ(MultiNoticeResponse multiNoticeResponse) {
        C205139158s.LIZIZ.LJIIJ(multiNoticeResponse);
    }

    @Override // X.C157D
    public final boolean LJIIZILJ(int i) {
        return C205139158s.LIZIZ.LJIIZILJ(i);
    }

    @Override // X.C157D
    public final Long LJJJJJL(BaseNotice baseNotice) {
        return C205136158p.LIZIZ(baseNotice);
    }

    @Override // X.C157D
    public final Integer LJJLIIIJJIZ(int i) {
        return InteractiveGroupValueManager.LIZJ(i);
    }

    @Override // X.C157D
    public final void LJIIIIZZ(Integer num) {
        C205139158s.LIZIZ.LJIJJLI().LJIIIIZZ(num);
    }

    @Override // X.C157D
    public final boolean LJIIL(String str) {
        return C205139158s.LIZIZ.LIZIZ().LJIIL(str);
    }

    @Override // X.C157D
    public final void LJIL(String str) {
        C205139158s.LIZIZ.LJIJJLI().LJIL(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C157D
    public final int LJJIFFI(AbstractC1867550yac session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return ((AbstractC1859580yNl) session).LJJJJZI();
    }

    @Override // X.C157D
    public final int LJJLIIIJ(InterfaceC1862270yS6 session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return ((AnonymousClass1592) session).l;
    }

    @Override // X.C157D
    public final boolean LJJLIL(int i) {
        InteractiveGroupValueStore.LIZ.getClass();
        return InteractiveGroupValueStore.LIZIZ(i);
    }

    @Override // X.C157D
    public final C2241801Chz LJJLL(C2241781Chx c2241781Chx) {
        if (!(c2241781Chx instanceof InterfaceC2241791Chy) || c2241781Chx == null) {
            return null;
        }
        return new C2241801Chz(c2241781Chx);
    }

    @Override // X.C157D
    public final void onSuccess(int i) {
        String strLIZIZ = C110Z.LIZIZ(i);
        if (strLIZIZ != null) {
            C1289380jY5.LJI("message", strLIZIZ, null);
        }
    }

    @Override // X.C157D
    public final String LJJIJ(InterfaceC1857400yKF session) {
        Intrinsics.checkNotNullParameter(session, "session");
        return C205139158s.LIZIZ.LJJIII().LJFF((AbstractC1859050yMu) session);
    }

    @Override // X.C157D
    public final void LJJIJIL(InterfaceC1863870yUg interfaceC1863870yUg) {
        C205139158s c205139158s = C205139158s.LIZIZ;
        Intrinsics.checkNotNullParameter(interfaceC1863870yUg, "<this>");
        Object objLIZ = interfaceC1863870yUg.LIZ();
        Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.socialnotice.listener.INoticeMobParams");
        c205139158s.LJJIJL(64, "click_bell", "message", null, null, (INoticeMobParams) objLIZ, null);
    }

    @Override // X.C157D
    public final Pair LJLILLLLZI(AbstractC1861480yQp abstractC1861480yQp) {
        long j;
        int i;
        AnonymousClass1592 anonymousClass1592 = (AnonymousClass1592) abstractC1861480yQp;
        if (anonymousClass1592 != null) {
            j = anonymousClass1592.h;
        } else {
            j = 0;
        }
        Long lValueOf = Long.valueOf(j);
        if (anonymousClass1592 != null) {
            i = anonymousClass1592.q;
        } else {
            i = 0;
        }
        return new Pair(lValueOf, Integer.valueOf(i));
    }

    @Override // X.C157D
    public final C20461114v8 LJJZZI(InterfaceC1862270yS6 session) {
        String nid;
        Intrinsics.checkNotNullParameter(session, "session");
        AnonymousClass1592 anonymousClass1592 = (AnonymousClass1592) session;
        int i = anonymousClass1592.l;
        BaseNotice baseNotice = anonymousClass1592.f4162m;
        Long lValueOf = null;
        if (baseNotice != null) {
            nid = baseNotice.getNid();
        } else {
            nid = null;
        }
        BaseNotice baseNotice2 = anonymousClass1592.f4162m;
        if (baseNotice2 != null) {
            lValueOf = Long.valueOf(baseNotice2.getCreateTime());
        }
        return new C20461114v8(i, nid, lValueOf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C157D
    public final C20461114v8 LJLLI(AbstractC1867550yac session) {
        String nid;
        Intrinsics.checkNotNullParameter(session, "session");
        AbstractC205131158k abstractC205131158k = (AbstractC205131158k) session;
        int iLJJJJZI = abstractC205131158k.LJJJJZI();
        BaseNotice baseNoticeLJJLI = abstractC205131158k.LJJLI();
        Long lValueOf = null;
        if (baseNoticeLJJLI != null) {
            nid = baseNoticeLJJLI.getNid();
        } else {
            nid = null;
        }
        BaseNotice baseNoticeLJJLI2 = abstractC205131158k.LJJLI();
        if (baseNoticeLJJLI2 != null) {
            lValueOf = Long.valueOf(baseNoticeLJJLI2.getCreateTime());
        }
        return new C20461114v8(iLJJJJZI, nid, lValueOf);
    }

    @Override // X.C157D
    public final boolean LJLLILLLL(AbstractC1859570yNk abstractNoticeSession) {
        Intrinsics.checkNotNullParameter(abstractNoticeSession, "abstractNoticeSession");
        if (abstractNoticeSession.LJJJJZ() != null) {
            Integer numLJJJJZ = abstractNoticeSession.LJJJJZ();
            int i = AnonymousClass0356.LIZ;
            if (numLJJJJZ != null && numLJJJJZ.intValue() == i && AbTestNoticeClassification.LIZJ) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C157D
    public final void LJIILL(Message message, NoticeList noticeList) {
        C205139158s.LIZIZ.LJIILL(message, noticeList);
    }

    @Override // X.C157D
    public final void LJJLJ(int i, int i2) {
        C110Z.LIZ(i, i2, false);
    }

    @Override // X.C157D
    public final void LJIIJJI(Context context, String enterFrom) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C0FVR.LIZIZ.LJIIJJI(context, enterFrom);
    }

    @Override // X.C157D
    public final void LJIILJJIL(int i, int i2) {
        String strLIZIZ = C110Z.LIZIZ(i);
        if (strLIZIZ != null) {
            C1289380jY5.LIZIZ(i2, "message", strLIZIZ, null);
        }
    }

    @Override // X.C157D
    public final void LJIJI(int i, int i2) {
        C205139158s.LIZIZ.LJIJJLI().LJIJI(i, i2);
    }

    @Override // X.C157D
    public final void LJJJJL(int i, int i2) throws JSONException {
        String strLIZIZ = C110Z.LIZIZ(i);
        if (strLIZIZ != null) {
            C1289380jY5.LJFF(i2, "message", strLIZIZ, null);
        }
    }

    @Override // X.C157D
    public final void LJLIIL(List list, AObjectS519S0100000_41 onUpdated) {
        Intrinsics.checkNotNullParameter(onUpdated, "onUpdated");
        InteractiveGroupValueManager.LIZLLL(list, onUpdated);
    }

    @Override // X.C157D
    public final boolean removeReadAwemeId(int i, String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        return C205139158s.LIZIZ.removeReadAwemeId(i, awemeId);
    }

    @Override // X.C157D
    public final void setCouldReduceUnreadDotCountAwemeIds(int i, Set<String> awemeIds) {
        Intrinsics.checkNotNullParameter(awemeIds, "awemeIds");
        C205139158s.LIZIZ.setCouldReduceUnreadDotCountAwemeIds(i, CollectionsKt___CollectionsKt.toMutableSet(awemeIds));
    }

    @Override // X.C157D
    public final C159O LJ(Context context, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Lazy lazy = NoticeManager.LIZ;
        C159P c159pLJLIIIL = PlatformAbility.LIZIZ.getSocialNotice().LJLIIIL(context, lifecycleOwner);
        if (c159pLJLIIIL != null) {
            return new C159O(c159pLJLIIIL);
        }
        return null;
    }

    @Override // X.C157D
    public final void LJJ(AbstractC1861480yQp abstractC1861480yQp, AObjectS519S0100000_41 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (abstractC1861480yQp instanceof AnonymousClass1592) {
            AnonymousClass1592 anonymousClass1592 = (AnonymousClass1592) abstractC1861480yQp;
            if (!StringUtils.isEmpty(anonymousClass1592.n)) {
                anonymousClass1592.n = null;
                action.invoke();
            }
        }
    }

    @Override // X.C157D
    public final void LJJJJ(AbstractC1861480yQp abstractC1861480yQp, AObjectS519S0100000_41 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (abstractC1861480yQp instanceof AnonymousClass1592) {
            AnonymousClass1592 anonymousClass1592 = (AnonymousClass1592) abstractC1861480yQp;
            if (anonymousClass1592.q != anonymousClass1592.LJJIIJ()) {
                action.invoke();
            }
        }
    }

    @Override // X.C157D
    public final C159P LJLIIIL(Context context, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        return SocialNoticeServiceImpl.LJJIJLIJ().LJ(context, lifecycleOwner);
    }

    @Override // X.C157D
    public final boolean LJLJL(AbstractC1861480yQp abstractC1861480yQp, AObjectS519S0100000_41 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (!(abstractC1861480yQp instanceof AnonymousClass1592)) {
            return false;
        }
        ((AnonymousClass1592) abstractC1861480yQp).q = 0;
        action.invoke();
        return true;
    }

    @Override // X.C157D
    public final void LJLIL(int i, BaseNotice notice) {
        Intrinsics.checkNotNullParameter(notice, "notice");
        if (NoticeSmartPreloadExp.LIZ() && i == NoticeConstantsHelper.LJII()) {
            InterfaceC205114157t interfaceC205114157tLJI = C205139158s.LIZIZ.LJI();
            interfaceC205114157tLJI.LIZ(notice, Integer.valueOf(i));
            interfaceC205114157tLJI.LIZIZ(NoticeSmartPreloadTriggerSource.SOURCE_RECEIVE_NEW_IN_MESSAGE.getSource(), notice, Integer.valueOf(i), "homepage_notification");
        }
    }

    @Override // X.C157D
    public final void LJJIJLIJ(String sessionId, String name) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(name, "name");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clicked session. sessionId=");
        sb.append(sessionId);
        sb.append(", name=");
        sb.append(name);
        IMLog.i(StringBuilderCache.release(sb));
        int iLJJIIZ = C158Z.LIZIZ.LJJIIZ(sessionId) + 1000;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("fromWhere=");
        sb2.append(iLJJIIZ);
        IMLog.i(StringBuilderCache.release(sb2));
        C16ET c16etLIZ = C1726060uuP.LIZ("//notification", "search_history_notice");
        c16etLIZ.LIZJ.putExtra("from_where", iLJJIIZ);
        c16etLIZ.LIZJ.putExtra("notice_name", name);
        c16etLIZ.LIZJ.putExtra("unRead_message_count", 0);
        c16etLIZ.LJFF = "smart_router";
        c16etLIZ.LIZIZ();
    }

    @Override // X.C157D
    public final void LJLJJI(boolean z, MultiNoticeResponse multiNoticeResponse, List<? extends C205079156k> list) {
        C205139158s.LIZIZ.LJIJJLI().LJFF(z, list);
    }

    @Override // X.C157D
    public final void LJI(Integer num, String str, int i, int i2, Integer num2) {
        C205139158s.LIZIZ.LJIJJLI().LJI(num, str, i, i2, num2);
    }

    @Override // X.C157D
    public final void LJIILIIL(Context context, int i, int i2, String str, Intent extraIntent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extraIntent, "extraIntent");
        C205139158s.LIZIZ.LJIILIIL(context, i, i2, str, extraIntent);
    }
}
