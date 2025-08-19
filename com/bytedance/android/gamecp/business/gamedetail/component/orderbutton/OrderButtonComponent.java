package com.bytedance.android.gamecp.business.gamedetail.component.orderbutton;

import X.C19626811jr;
import X.C19629711kK;
import X.C19638211lh;
import X.C19647411nB;
import X.C19664911q0;
import X.C19681511sg;
import X.C197290120v;
import X.InterfaceC19618611iX;
import android.content.Context;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.AudienceReserveSmallBtnConfig;
import com.bytedance.android.gamecp.base.gamedetail.AudienceReverseBtnConfig;
import com.bytedance.android.gamecp.base.gamedetail.AudienceReverseUnsupportBtnConfig;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class OrderButtonComponent extends GameDetailComponent<C19647411nB> {
    public OrderButtonComponent() {
        super("reserve_button");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final void LJFF(PureWidget<C19647411nB> pureWidget, JSONObject jSONObject) {
        String strOptString;
        int iOptInt;
        int iLongValue;
        C19626811jr c19626811jr;
        C19681511sg c19681511sgLJ;
        Long lLJI;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        if (jSONObject != null && (jSONObjectOptJSONObject3 = jSONObject.optJSONObject("style")) != null) {
            jSONObjectOptJSONObject3.optString("float_type");
        }
        if (pureWidget != null) {
            if (jSONObject == null || (jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data")) == null || (strOptString = jSONObjectOptJSONObject2.optString("name")) == null) {
                strOptString = "";
            }
            if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null) {
                iOptInt = jSONObjectOptJSONObject.optInt("gift_num");
            } else {
                iOptInt = 0;
            }
            Context context = pureWidget.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            InterfaceC19618611iX interfaceC19618611iX = this.LJII;
            if ((interfaceC19618611iX instanceof C19626811jr) && (c19626811jr = (C19626811jr) interfaceC19618611iX) != null && (c19681511sgLJ = c19626811jr.LJ()) != null && (lLJI = c19681511sgLJ.LJI()) != null) {
                iLongValue = (int) lLJI.longValue();
            } else {
                iLongValue = 0;
            }
            pureWidget.a1(new AudienceOrderEffect(strOptString, context, iOptInt, iLongValue, pureWidget.obtainStore()), AFLambdaS397S0000000_39.get$arr$(128));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0085 A[PHI: r12
      0x0085: PHI (r12v1 java.lang.String) = (r12v0 java.lang.String), (r12v7 java.lang.String) binds: [B:38:0x0082, B:15:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x008a A[PHI: r12 r16
      0x008a: PHI (r12v2 java.lang.String) = (r12v1 java.lang.String), (r12v6 java.lang.String) binds: [B:41:0x0087, B:18:0x003c] A[DONT_GENERATE, DONT_INLINE]
      0x008a: PHI (r16v1 java.lang.String) = (r16v0 java.lang.String), (r16v5 java.lang.String) binds: [B:41:0x0087, B:18:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008e A[PHI: r12 r13 r16
      0x008e: PHI (r12v3 java.lang.String) = (r12v2 java.lang.String), (r12v5 java.lang.String) binds: [B:44:0x008b, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x008e: PHI (r13v1 java.lang.Long) = (r13v0 java.lang.Long), (r13v3 java.lang.Long) binds: [B:44:0x008b, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x008e: PHI (r16v2 java.lang.String) = (r16v1 java.lang.String), (r16v4 java.lang.String) binds: [B:44:0x008b, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC673990QPa LIZLLL(boolean r19, int r20, org.json.JSONObject r21) {
        /*
            r18 = this;
            r2 = 1
            java.lang.String r8 = "data"
            r11 = 0
            r4 = r21
            if (r4 == 0) goto L90
            org.json.JSONObject r1 = r4.optJSONObject(r8)
            if (r1 == 0) goto L90
            java.lang.String r0 = "reserved_status"
            long r9 = r1.optLong(r0)
            r5 = 1
            int r0 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r0 != 0) goto L90
            r10 = 1
        L1b:
            java.lang.String r7 = "style"
            r3 = 0
            if (r4 == 0) goto L81
            org.json.JSONObject r1 = r4.optJSONObject(r7)
            if (r1 == 0) goto L81
            java.lang.String r0 = "float_type"
            java.lang.String r12 = r1.optString(r0)
        L2c:
            org.json.JSONObject r1 = r4.optJSONObject(r8)
            if (r1 == 0) goto L85
            java.lang.String r0 = "sub_title"
            java.lang.String r16 = r1.optString(r0)
        L38:
            org.json.JSONObject r6 = r4.optJSONObject(r8)
            if (r6 == 0) goto L8a
            java.lang.String r5 = "support_platforms"
            r0 = 0
            long r0 = r6.optLong(r5, r0)
            java.lang.Long r13 = java.lang.Long.valueOf(r0)
        L4a:
            org.json.JSONObject r1 = r4.optJSONObject(r7)
            if (r1 == 0) goto L8e
            java.lang.String r0 = "reserve_theme"
            int r15 = r1.optInt(r0, r11)
        L56:
            r0 = r18
            X.11iX r1 = r0.LJI
            boolean r0 = r1 instanceof X.C19619511ig
            if (r0 == 0) goto L61
            r3 = r1
            X.11ig r3 = (X.C19619511ig) r3
        L61:
            X.11nB r8 = new X.11nB
            if (r4 == 0) goto L7e
            java.lang.String r9 = X.C19643411mX.LIZIZ(r4)
        L69:
            if (r3 == 0) goto L7c
            boolean r0 = r3.LIZJ()
            if (r0 != r2) goto L7c
            r0 = 1065353216(0x3f800000, float:1.0)
        L73:
            java.lang.Float r17 = java.lang.Float.valueOf(r0)
            r14 = 1
            r8.<init>(r9, r10, r11, r12, r13, r14, r15, r16, r17)
            return r8
        L7c:
            r0 = 0
            goto L73
        L7e:
            java.lang.String r9 = ""
            goto L69
        L81:
            r12 = r3
            if (r4 == 0) goto L85
            goto L2c
        L85:
            r16 = r3
            if (r4 == 0) goto L8a
            goto L38
        L8a:
            r13 = r3
            if (r4 == 0) goto L8e
            goto L4a
        L8e:
            r15 = 0
            goto L56
        L90:
            r10 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.orderbutton.OrderButtonComponent.LIZLLL(boolean, int, org.json.JSONObject):X.0QPa");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19647411nB> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19647411nB>, Unit> function1) {
        C19626811jr c19626811jr;
        C197290120v c197290120v;
        boolean z;
        C19629711kK c19629711kK;
        boolean z2;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        if (c19664911q0 == null || (c197290120v = c19664911q0.LIZIZ) == null) {
            c197290120v = new C197290120v(null);
        }
        AudienceReverseUnsupportBtnConfig.BtnUIStyle btnUIStyle = new AudienceReverseUnsupportBtnConfig.BtnUIStyle(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
        AudienceReserveSmallBtnConfig.BtnUIStyle btnUIStyle2 = new AudienceReserveSmallBtnConfig.BtnUIStyle(null, null, null, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME, null);
        if (c19626811jr != null && c19626811jr.LJII()) {
            C19638211lh c19638211lhLIZJ = c19626811jr.LIZJ();
            if (c19638211lhLIZJ != null && c19638211lhLIZJ.LJIIIIZZ()) {
                c197290120v = new AudienceReverseBtnConfig.BtnUIStyleCorner8V3(null, null, null, 7, null);
                btnUIStyle = new AudienceReverseUnsupportBtnConfig.BtnUIStyleV3(null, null, null, null, null, 31, null);
                btnUIStyle2 = new AudienceReserveSmallBtnConfig.BtnUIStyleV3(null, null, null, 7, null);
            } else {
                c197290120v = new AudienceReverseBtnConfig.BtnUIStyleCorner8V2(null, null, null, 7, null);
                btnUIStyle = new AudienceReverseUnsupportBtnConfig.BtnUIStyleV2(null, null, null, null, null, 31, null);
                btnUIStyle2 = new AudienceReserveSmallBtnConfig.BtnUIStyleV2(null, null, null, 7, null);
            }
        }
        if (c19626811jr != null && c19626811jr.LJII()) {
            z = true;
        } else {
            z = false;
        }
        if (c19664911q0 == null || (c19629711kK = c19664911q0.LJIIIZ) == null) {
            c19629711kK = new C19629711kK(0);
        }
        if (c19626811jr != null && c19626811jr.LJII()) {
            z2 = true;
        } else {
            z2 = false;
        }
        return new GameOrderButtonItemWidget(c19626811jr, z, btnUIStyle, c197290120v, btnUIStyle2, c19629711kK, z2, new ALambdaS923S0100000_39(function1, (Function1<? super String, Unit>) 207));
    }
}
