package Y;

import X.C966020b8X;
import X.InterfaceC21088717Xu;
import com.bytedance.android.live.profit.scoreboard.ScoreboardInvitationHandler;
import com.bytedance.android.livesdk.calendar.CalendarManager;
import com.bytedance.android.livesdk.message.model.IGameEntranceInfo;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import java.util.concurrent.Callable;

/* loaded from: classes39.dex */
public class ACallableS136S0200000_43 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS136S0200000_43 aCallableS136S0200000_43) {
        return ((CalendarManager) aCallableS136S0200000_43.l0).LIZ((ICalendarManager.EventParams) aCallableS136S0200000_43.l1);
    }

    public static final Object call$2(ACallableS136S0200000_43 aCallableS136S0200000_43) {
        return ((CalendarManager) aCallableS136S0200000_43.l0).LIZ((ICalendarManager.EventParams) aCallableS136S0200000_43.l1);
    }

    public static final Object call$0(ACallableS136S0200000_43 aCallableS136S0200000_43) {
        IGameEntranceInfo iGameEntranceInfo = (IGameEntranceInfo) aCallableS136S0200000_43.l0;
        C966020b8X c966020b8X = new C966020b8X((int) iGameEntranceInfo.getInteractType(), iGameEntranceInfo.getTitle(), iGameEntranceInfo.getDesc(), iGameEntranceInfo.getIcon(), iGameEntranceInfo.getExtra());
        ScoreboardInvitationHandler scoreboardInvitationHandler = (ScoreboardInvitationHandler) aCallableS136S0200000_43.l1;
        InterfaceC21088717Xu interfaceC21088717Xu = scoreboardInvitationHandler.c;
        return interfaceC21088717Xu.v81(scoreboardInvitationHandler.a.getContext(), scoreboardInvitationHandler.a.getDataCenter(), interfaceC21088717Xu.ZV(c966020b8X));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$3(Y.ACallableS136S0200000_43 r6) throws org.json.JSONException {
        /*
            java.lang.Object r0 = r6.l0
            X.17OG r0 = (X.C17OG) r0
            java.lang.Object r4 = r6.l1
            X.17QE r4 = (X.C17QE) r4
            r0.getClass()
            X.067i r2 = X.InterfaceC15980067j.LJJLIL
            r2.getClass()
            X.07bQ r1 = X.C15979067i.LIZ()
            java.lang.Class<X.0sjM> r0 = X.InterfaceC1642330sjM.class
            X.0frc r0 = X.C1486800ogV.LJ(r1, r0)
            X.0sjM r0 = (X.InterfaceC1642330sjM) r0
            r3 = 0
            if (r0 == 0) goto Ldf
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r6 = r0.k6()
        L23:
            r2.getClass()
            X.07bQ r1 = X.C15979067i.LIZ()
            java.lang.Class<X.0sjM> r0 = X.InterfaceC1642330sjM.class
            X.0frc r0 = X.C1486800ogV.LJ(r1, r0)
            X.0sjM r0 = (X.InterfaceC1642330sjM) r0
            if (r0 == 0) goto Ldc
            com.bytedance.android.live.base.model.user.IBaseUser r5 = r0.m51()
        L38:
            r4.getClass()
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            long r0 = r4.LIZIZ
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "balance"
            X.C946760adT.LIZIZ(r2, r0, r1)
            X.17jn r0 = r4.LIZ
            long r0 = r0.LIZLLL
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "charge_gap"
            X.C946760adT.LIZIZ(r2, r0, r1)
            X.17jn r0 = r4.LIZ
            java.lang.String r1 = r0.LIZIZ
            java.lang.String r0 = "charge_reason"
            X.C946760adT.LIZIZ(r2, r0, r1)
            X.17jn r0 = r4.LIZ
            java.lang.String r1 = r0.LJIILIIL
            java.lang.String r0 = "session_id"
            X.C946760adT.LIZIZ(r2, r0, r1)
            org.json.JSONArray r1 = new org.json.JSONArray
            java.util.List<java.lang.Long> r0 = r4.LIZJ
            r1.<init>(r0)
            java.lang.String r0 = "diamond_list"
            X.C946760adT.LIZIZ(r2, r0, r1)
            boolean r0 = r4.LIZLLL
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.lang.String r0 = "is_cached_diamond_list"
            X.C946760adT.LIZIZ(r2, r0, r1)
            if (r6 == 0) goto Lda
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r6.getOwner()
            if (r0 == 0) goto Lda
            boolean r1 = r0.isFollowing()
            r0 = 1
            if (r1 != r0) goto Lda
        L90:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.lang.String r0 = "is_fans"
            X.C460901k4.LIZ(r2, r0, r1)
            if (r5 == 0) goto Ld8
            int r0 = r5.getAgeRange()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        La3:
            java.lang.String r0 = "age_range"
            X.C460901k4.LIZ(r2, r0, r1)
            if (r5 == 0) goto Ld6
            int r0 = r5.getGender()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        Lb2:
            java.lang.String r0 = "gender"
            X.C460901k4.LIZ(r2, r0, r1)
            java.lang.String r1 = "device_type"
            java.lang.String r0 = android.os.Build.MODEL
            X.C460901k4.LIZ(r2, r1, r0)
            if (r5 == 0) goto Lc4
            java.lang.String r3 = r5.getCity()
        Lc4:
            java.lang.String r0 = "city"
            X.C460901k4.LIZ(r2, r0, r3)
            java.lang.String r0 = "city_level"
            java.lang.String r1 = ""
            X.C460901k4.LIZ(r2, r0, r1)
            java.lang.String r0 = "edu_level"
            X.C460901k4.LIZ(r2, r0, r1)
            return r2
        Ld6:
            r1 = r3
            goto Lb2
        Ld8:
            r1 = r3
            goto La3
        Lda:
            r0 = 0
            goto L90
        Ldc:
            r5 = r3
            goto L38
        Ldf:
            r6 = r3
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS136S0200000_43.call$3(Y.ACallableS136S0200000_43):java.lang.Object");
    }

    public ACallableS136S0200000_43(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
