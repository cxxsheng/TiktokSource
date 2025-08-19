package com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.buybutton;

import X.C19629711kK;
import X.C19648511nM;
import X.C19664911q0;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;

/* loaded from: classes35.dex */
public final class NewBuyComponent extends GameDetailComponent<C19648511nM> {
    public NewBuyComponent() {
        super("buy_game_button_v4");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a8 A[PHI: r1
      0x00a8: PHI (r1v1 org.json.JSONObject) = (r1v0 org.json.JSONObject), (r1v4 org.json.JSONObject) binds: [B:47:0x00a5, B:33:0x007e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00af A[PHI: r6
      0x00af: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v10 java.lang.String) binds: [B:51:0x00ab, B:11:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b4 A[PHI: r6 r7
      0x00b4: PHI (r6v2 java.lang.String) = (r6v1 java.lang.String), (r6v9 java.lang.String) binds: [B:54:0x00b0, B:14:0x0029] A[DONT_GENERATE, DONT_INLINE]
      0x00b4: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v8 java.lang.String) binds: [B:54:0x00b0, B:14:0x0029] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b9 A[PHI: r6 r7 r8
      0x00b9: PHI (r6v3 java.lang.String) = (r6v2 java.lang.String), (r6v8 java.lang.String) binds: [B:57:0x00b5, B:17:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x00b9: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v7 java.lang.String) binds: [B:57:0x00b5, B:17:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x00b9: PHI (r8v1 java.lang.Integer) = (r8v0 java.lang.Integer), (r8v6 java.lang.Integer) binds: [B:57:0x00b5, B:17:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00bd A[PHI: r6 r7 r8 r9
      0x00bd: PHI (r6v4 java.lang.String) = (r6v3 java.lang.String), (r6v7 java.lang.String) binds: [B:60:0x00ba, B:20:0x0049] A[DONT_GENERATE, DONT_INLINE]
      0x00bd: PHI (r7v3 java.lang.String) = (r7v2 java.lang.String), (r7v6 java.lang.String) binds: [B:60:0x00ba, B:20:0x0049] A[DONT_GENERATE, DONT_INLINE]
      0x00bd: PHI (r8v2 java.lang.Integer) = (r8v1 java.lang.Integer), (r8v5 java.lang.Integer) binds: [B:60:0x00ba, B:20:0x0049] A[DONT_GENERATE, DONT_INLINE]
      0x00bd: PHI (r9v1 java.lang.Integer) = (r9v0 java.lang.Integer), (r9v4 java.lang.Integer) binds: [B:60:0x00ba, B:20:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC673990QPa LIZLLL(boolean r13, int r14, org.json.JSONObject r15) {
        /*
            r12 = this;
            X.11iX r4 = r12.LJII
            boolean r0 = r4 instanceof X.C19626811jr
            r11 = 0
            if (r0 == 0) goto Lc1
            X.11jr r4 = (X.C19626811jr) r4
        L9:
            java.lang.String r2 = "data"
            if (r15 == 0) goto Laa
            org.json.JSONObject r1 = r15.optJSONObject(r2)
            if (r1 == 0) goto Laa
            java.lang.String r0 = "prop_id"
            java.lang.String r6 = r1.optString(r0)
        L19:
            org.json.JSONObject r1 = r15.optJSONObject(r2)
            if (r1 == 0) goto Laf
            java.lang.String r0 = "btn_schema"
            java.lang.String r7 = r1.optString(r0)
        L25:
            org.json.JSONObject r1 = r15.optJSONObject(r2)
            if (r1 == 0) goto Lb4
            java.lang.String r0 = "goods_type"
            int r0 = r1.optInt(r0)
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
        L35:
            org.json.JSONObject r1 = r15.optJSONObject(r2)
            if (r1 == 0) goto Lb9
            java.lang.String r0 = "prop_type"
            int r0 = r1.optInt(r0)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
        L45:
            org.json.JSONObject r1 = r15.optJSONObject(r2)
            if (r1 == 0) goto Lbd
            java.lang.String r0 = "prop_company_type"
            int r0 = r1.optInt(r0)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r0)
        L55:
            org.json.JSONObject r1 = r15.optJSONObject(r2)
            if (r1 == 0) goto L60
            java.lang.String r0 = "prop_status"
            r1.optInt(r0)
        L60:
            com.bytedance.android.gamecp.base.gamedetail.UniversalBtnConfig r5 = new com.bytedance.android.gamecp.base.gamedetail.UniversalBtnConfig
            java.lang.String r3 = "default"
            if (r15 == 0) goto La4
            org.json.JSONObject r1 = r15.optJSONObject(r2)
            if (r1 == 0) goto La4
            java.lang.String r0 = "button_configs"
            org.json.JSONObject r0 = r1.optJSONObject(r0)
            if (r0 == 0) goto La4
            org.json.JSONObject r1 = r0.optJSONObject(r3)
        L78:
            java.lang.String r0 = "style"
            org.json.JSONObject r0 = r15.optJSONObject(r0)
            if (r0 == 0) goto La8
            org.json.JSONObject r0 = r0.optJSONObject(r3)
        L84:
            r5.<init>(r1, r0)
            if (r15 == 0) goto L95
            org.json.JSONObject r1 = r15.optJSONObject(r2)
            if (r1 == 0) goto L95
            java.lang.String r0 = "auto_action"
            java.lang.String r11 = r1.optString(r0)
        L95:
            X.11nM r2 = new X.11nM
            if (r15 == 0) goto La1
            java.lang.String r3 = X.C19643411mX.LIZIZ(r15)
        L9d:
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r2
        La1:
            java.lang.String r3 = ""
            goto L9d
        La4:
            r1 = r11
            if (r15 == 0) goto La8
            goto L78
        La8:
            r0 = r11
            goto L84
        Laa:
            r6 = r11
            if (r15 == 0) goto Laf
            goto L19
        Laf:
            r7 = r11
            if (r15 == 0) goto Lb4
            goto L25
        Lb4:
            r8 = r11
            if (r15 == 0) goto Lb9
            goto L35
        Lb9:
            r9 = r11
            if (r15 == 0) goto Lbd
            goto L45
        Lbd:
            r10 = r11
            if (r15 == 0) goto L60
            goto L55
        Lc1:
            r4 = r11
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.buybutton.NewBuyComponent.LIZLLL(boolean, int, org.json.JSONObject):X.0QPa");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19648511nM> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19648511nM>, Unit> function1) {
        C19629711kK c19629711kK;
        if (c19664911q0 == null || (c19629711kK = c19664911q0.LJIIIZ) == null) {
            c19629711kK = new C19629711kK(0);
        }
        return new NewBuyWidget(c19629711kK, new ALambdaS923S0100000_39(function1, (Function1<? super String, Unit>) 116));
    }
}
