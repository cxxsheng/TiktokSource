package com.bytedance.android.gamecp.business.gamedetail.component.teamplayentrance;

import X.C19626811jr;
import X.C19642811mR;
import X.C19664911q0;
import X.InterfaceC19618611iX;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class TeamPlayEntranceLayerComponent extends GameDetailComponent<C19642811mR> {
    public TeamPlayEntranceLayerComponent() {
        super("team_play_entrance");
    }

    public static String LJI(String str, String str2) {
        String strOptString;
        if (str == null) {
            return null;
        }
        try {
            strOptString = new JSONObject(str).optString(str2);
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            try {
                Result.m1866constructorimpl(Unit.INSTANCE);
                return strOptString;
            } catch (Throwable th) {
                th = th;
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.tea2.tea3", "tra3ext4trapar", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return strOptString;
            }
        } catch (Throwable th2) {
            th = th2;
            strOptString = "";
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007c  */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC673990QPa LIZLLL(boolean r21, int r22, org.json.JSONObject r23) {
        /*
            r20 = this;
            r1 = r23
            if (r1 == 0) goto L87
            java.lang.String r7 = X.C19643411mX.LIZIZ(r1)
        L8:
            r5 = 0
            if (r1 == 0) goto L7e
            java.lang.String r0 = "data"
            org.json.JSONObject r2 = r1.optJSONObject(r0)
            if (r2 == 0) goto L7f
            java.lang.String r0 = "title"
            java.lang.String r8 = r2.optString(r0)
            java.lang.String r0 = "sub_title"
            java.lang.String r12 = r2.optString(r0)
            java.lang.String r0 = "icon"
            java.lang.String r10 = r2.optString(r0)
            java.lang.String r0 = "sub_icon"
            java.lang.String r11 = r2.optString(r0)
            java.lang.String r0 = "button_text"
            java.lang.String r13 = r2.optString(r0)
            java.lang.String r0 = "button_schema"
            java.lang.String r9 = r2.optString(r0)
            java.lang.String r0 = "extra"
            java.lang.String r1 = r2.optString(r0)
        L3d:
            r4 = 1
            if (r2 == 0) goto L7c
            java.lang.String r0 = "placeholder"
            boolean r0 = r2.optBoolean(r0)
            if (r0 != r4) goto L7c
            r3 = 1
        L49:
            r0 = r20
            X.11iX r2 = r0.LJI
            boolean r0 = r2 instanceof X.C19619511ig
            if (r0 == 0) goto L54
            r5 = r2
            X.11ig r5 = (X.C19619511ig) r5
        L54:
            X.11mR r6 = new X.11mR
            r14 = r3 ^ 1
            if (r5 == 0) goto L7a
            boolean r0 = r5.LIZJ()
            if (r0 != r4) goto L7a
            r15 = 1065353216(0x3f800000, float:1.0)
        L62:
            java.lang.String r0 = "if_need_apply"
            java.lang.String r16 = LJI(r1, r0)
            java.lang.String r0 = "team_condition"
            java.lang.String r17 = LJI(r1, r0)
            java.lang.String r0 = "btn_status"
            java.lang.String r18 = LJI(r1, r0)
            r19 = 0
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r6
        L7a:
            r15 = 0
            goto L62
        L7c:
            r3 = 0
            goto L49
        L7e:
            r2 = r5
        L7f:
            r8 = r5
            r12 = r5
            r10 = r5
            r11 = r5
            r13 = r5
            r9 = r5
            r1 = r5
            goto L3d
        L87:
            java.lang.String r7 = ""
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.teamplayentrance.TeamPlayEntranceLayerComponent.LIZLLL(boolean, int, org.json.JSONObject):X.0QPa");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19642811mR> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19642811mR>, Unit> function1) {
        C19626811jr c19626811jr;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        TeamPlayEntranceLayerWidget teamPlayEntranceLayerWidget = new TeamPlayEntranceLayerWidget(c19626811jr, AFLambdaS397S0000000_39.get$arr$(130));
        teamPlayEntranceLayerWidget.l = new ALambdaS512S0200000_39((Function1) function1, (Function1<? super PureWidget<C19642811mR>, Unit>) this, (TeamPlayEntranceLayerComponent) 92);
        return teamPlayEntranceLayerWidget;
    }
}
