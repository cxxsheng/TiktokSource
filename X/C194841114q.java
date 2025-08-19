package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.114q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194841114q implements InterfaceC19407610pb {
    public static final C194841114q a = new C194841114q();
    public static boolean b;

    @Override // X.InterfaceC19407610pb
    public final /* synthetic */ boolean LJIIIIZZ() {
        return false;
    }

    public final JSONObject LIZ(C19408410pj c19408410pj) {
        String str;
        CardEntry cardEntry;
        try {
            if (c19408410pj == null || (cardEntry = c19408410pj.LIZLLL) == null || (str = cardEntry.cardData) == null) {
                str = "";
            }
            return new JSONObject(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pr.off3", "gcard", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final String LIZIZ(C19408410pj c19408410pj) {
        String uid;
        User user;
        if (c19408410pj != null && (user = c19408410pj.LIZJ) != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        if (TextUtils.equals(uid, AccountProxyService.userService().getCurUserId())) {
            return "personal_homepage";
        }
        return "others_homepage";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.lang.Object] */
    public final void LIZLLL(C19408410pj c19408410pj) throws JSONException {
        Object obj;
        String str;
        Object obj2;
        Object obj3;
        User user;
        JSONObject jSONObjectLIZ;
        Map<String, Object> map;
        String str2 = "mcars";
        String strLIZIZ = LIZIZ(c19408410pj);
        String uid = null;
        if (c19408410pj != null && (map = c19408410pj.LJ) != null) {
            obj = map.get("PARAM_IS_NEW_PROFILE_STYLE");
        } else {
            obj = null;
        }
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            str = "new";
        } else {
            str = "old";
        }
        try {
            JSONObject jSONObjectLIZ2 = LIZ(c19408410pj);
            if (jSONObjectLIZ2 != null) {
                obj2 = jSONObjectLIZ2.get("poi_cnt");
            } else {
                obj2 = null;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pr.off3", "mcars", "java/lang/Exception", ProfileManager.VERSION);
            obj2 = 0;
        }
        try {
            jSONObjectLIZ = LIZ(c19408410pj);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.pr.off3", str2, "java/lang/Exception", ProfileManager.VERSION);
        }
        if (jSONObjectLIZ != null) {
            str2 = jSONObjectLIZ.get("distance");
            obj3 = str2;
        } else {
            obj3 = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", strLIZIZ);
        if (c19408410pj != null && (user = c19408410pj.LIZJ) != null) {
            uid = user.getUid();
        }
        eventMapBuilderNewBuilder.appendParam("merchant_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("action_type", "banner");
        eventMapBuilderNewBuilder.appendParam("page_type", str);
        eventMapBuilderNewBuilder.appendParam("poi_cnt", obj2);
        if (obj3 != null) {
            eventMapBuilderNewBuilder.appendParam("distance", obj3);
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ("life_merchant_more_store_entrance_show", mapBuilder);
    }

    @Override // X.InterfaceC19407610pb
    public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
        if (iProfileCardEntryView != null) {
            iProfileCardEntryView.LIZJ(c19408410pj);
        }
        return new InterfaceC19408910po() { // from class: X.114r
            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj2, CardReportEvent cardReportEvent) {
                return null;
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJ(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJI(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
            }

            @Override // X.InterfaceC19408910po
            public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj2) {
                iProfileCardEntryView2.LIZJ(c19408410pj2);
            }

            @Override // X.InterfaceC19408910po
            public final void LJII(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z) throws JSONException {
                if (z) {
                    C194841114q.a.LIZLLL(c19408410pj2);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:111:0x01b5  */
            /* JADX WARN: Removed duplicated region for block: B:116:0x01c3  */
            /* JADX WARN: Removed duplicated region for block: B:142:0x0243 A[Catch: Exception -> 0x0246, TRY_LEAVE, TryCatch #5 {Exception -> 0x0246, blocks: (B:140:0x0239, B:142:0x0243), top: B:168:0x0239 }] */
            /* JADX WARN: Removed duplicated region for block: B:145:0x024c  */
            /* JADX WARN: Removed duplicated region for block: B:148:0x0253  */
            /* JADX WARN: Removed duplicated region for block: B:154:0x0291  */
            /* JADX WARN: Removed duplicated region for block: B:157:0x029d  */
            /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
            /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r3v2 */
            /* JADX WARN: Type inference failed for: r3v22, types: [java.lang.Object] */
            @Override // X.InterfaceC19408910po
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LJFF(X.C19408410pj r26, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView r27, androidx.fragment.app.FragmentActivity r28) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 671
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C194842114r.LJFF(X.10pj, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView, androidx.fragment.app.FragmentActivity):boolean");
            }

            @Override // X.InterfaceC19408910po
            public final void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2, int i) throws JSONException {
                if (z2) {
                    if (z && !C194841114q.b) {
                        C194841114q.a.LIZLLL(c19408410pj2);
                        C194841114q.b = true;
                        return;
                    }
                    return;
                }
                C194841114q.b = false;
            }
        };
    }
}
