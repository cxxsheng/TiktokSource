package com.bytedance.android.gamecp.business.gamedetail.component.scaffold;

import X.AbstractC19665611q7;
import X.C19619511ig;
import X.C19625611jf;
import X.C19660911pM;
import X.C19661111pO;
import X.C19663511pm;
import X.C19663611pn;
import X.C19664211pt;
import X.C19664911q0;
import X.C19674411rX;
import X.C835770Wjk;
import X.InterfaceC19618611iX;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.android.gamecp.base.gamedetail.ShowType;
import com.bytedance.android.gamecp.business.gamedetail.page.root.AudienceGameRootReduerKt;
import com.bytedance.android.gamecp.common.model.GameStageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.PureWidget;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class ScaffoldComponent extends GameDetailComponent<C19663611pn> {
    public final C19660911pM LJIIJ;

    public int LJI() {
        return 23;
    }

    public void LJII(PureWidget<C19663611pn> widget) {
        C19619511ig c19619511ig;
        ShowType showType;
        int i;
        int type;
        GameStageType gameStageType;
        C19661111pO c19661111pO;
        Intrinsics.checkNotNullParameter(widget, "widget");
        InterfaceC19618611iX interfaceC19618611iX = this.LJI;
        String str = null;
        if (interfaceC19618611iX instanceof C19619511ig) {
            c19619511ig = (C19619511ig) interfaceC19618611iX;
        } else {
            c19619511ig = null;
        }
        C19664911q0 c19664911q0 = this.LIZJ;
        if (c19664911q0 == null || (c19661111pO = c19664911q0.LJIIJ) == null || (showType = c19661111pO.LIZ) == null) {
            showType = ShowType.NORMAL;
        }
        C19674411rX<S> c19674411rXLIZ = C19625611jf.LIZ();
        Function2<C19664211pt, AbstractC19665611q7, C19664211pt> function2 = AudienceGameRootReduerKt.LIZ;
        if (c19619511ig != null) {
            str = c19619511ig.LJJ;
        }
        int i2 = 1;
        if (!Intrinsics.areEqual(str, ProfileManager.VERSION) && showType != ShowType.FLOAT && showType != ShowType.SPLIT_SCREEN) {
            i = 1;
        } else {
            i = 6;
        }
        if (!C835770Wjk.LIZ()) {
            i2 = 2;
        }
        if (c19619511ig != null && (gameStageType = c19619511ig.LJIJ) != null) {
            type = gameStageType.getType();
        } else {
            type = C19663511pm.LJIIIZ;
        }
        widget.Ig(c19674411rXLIZ, function2, new C19664211pt(new C19663511pm("tab_game_detail", type, i, i2, 216)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScaffoldComponent(C19660911pM componentFactory, String componentClass) {
        super(componentClass);
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
        Intrinsics.checkNotNullParameter(componentClass, "componentClass");
        this.LJIIJ = componentFactory;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0146 A[PHI: r17
      0x0146: PHI (r17v1 java.lang.Boolean) = (r17v0 java.lang.Boolean), (r17v3 java.lang.Boolean) binds: [B:82:0x0143, B:72:0x0113] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0156 A[PHI: r9
      0x0156: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v7 java.lang.String) binds: [B:90:0x0152, B:35:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x015b A[PHI: r9 r10
      0x015b: PHI (r9v2 java.lang.String) = (r9v1 java.lang.String), (r9v6 java.lang.String) binds: [B:93:0x0157, B:38:0x00aa] A[DONT_GENERATE, DONT_INLINE]
      0x015b: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v5 java.lang.String) binds: [B:93:0x0157, B:38:0x00aa] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0160 A[PHI: r9 r10 r11
      0x0160: PHI (r9v3 java.lang.String) = (r9v2 java.lang.String), (r9v5 java.lang.String), (r9v5 java.lang.String) binds: [B:96:0x015c, B:41:0x00b4, B:43:0x00ba] A[DONT_GENERATE, DONT_INLINE]
      0x0160: PHI (r10v2 java.lang.String) = (r10v1 java.lang.String), (r10v4 java.lang.String), (r10v4 java.lang.String) binds: [B:96:0x015c, B:41:0x00b4, B:43:0x00ba] A[DONT_GENERATE, DONT_INLINE]
      0x0160: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v3 java.lang.String), (r11v3 java.lang.String) binds: [B:96:0x015c, B:41:0x00b4, B:43:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.bytedance.ies.sve_core.PureWidget<X.C19663611pn> r22, org.json.JSONObject r23) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldComponent.LJFF(com.bytedance.ies.sve_core.PureWidget, org.json.JSONObject):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x012f  */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.List] */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC673990QPa LIZLLL(boolean r25, int r26, org.json.JSONObject r27) {
        /*
            Method dump skipped, instructions count: 672
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldComponent.LIZLLL(boolean, int, org.json.JSONObject):X.0QPa");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x008b A[PHI: r4
      0x008b: PHI (r4v15 X.11q3) = (r4v12 X.11q3), (r4v16 X.11q3) binds: [B:41:0x0089, B:39:0x0082] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008f A[PHI: r4
      0x008f: PHI (r4v14 X.11q3) = (r4v12 X.11q3), (r4v15 X.11q3) binds: [B:41:0x0089, B:43:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e6 A[PHI: r4
      0x00e6: PHI (r4v9 X.11q3) = (r4v5 X.11q3), (r4v10 X.11q3) binds: [B:66:0x00e4, B:64:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ea A[PHI: r4
      0x00ea: PHI (r4v8 X.11q3) = (r4v5 X.11q3), (r4v9 X.11q3) binds: [B:66:0x00e4, B:68:0x00e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x012e A[PHI: r8
      0x012e: PHI (r8v3 X.11q3) = (r8v0 X.11q3), (r8v4 X.11q3) binds: [B:80:0x012c, B:78:0x0125] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0132 A[PHI: r8
      0x0132: PHI (r8v2 X.11q3) = (r8v0 X.11q3), (r8v3 X.11q3) binds: [B:80:0x012c, B:82:0x0130] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.ies.sve_core.PureWidget<X.C19663611pn> LIZ(X.C19664911q0 r23, com.bytedance.ies.sve_list.SVEAdapter<com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps, ?> r24, androidx.fragment.app.FragmentManager r25, kotlin.jvm.functions.Function1<? super com.bytedance.ies.sve_core.PureWidget<X.C19663611pn>, kotlin.Unit> r26) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldComponent.LIZ(X.11q0, com.bytedance.ies.sve_list.SVEAdapter, androidx.fragment.app.FragmentManager, kotlin.jvm.functions.Function1):com.bytedance.ies.sve_core.PureWidget");
    }
}
