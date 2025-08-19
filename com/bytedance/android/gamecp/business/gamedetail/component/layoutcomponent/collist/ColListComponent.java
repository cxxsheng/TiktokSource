package com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.collist;

import X.C19626811jr;
import X.C19656111oa;
import X.C19656211ob;
import X.C19656711og;
import X.C19660911pM;
import X.C19664911q0;
import X.InterfaceC19618611iX;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class ColListComponent extends GameDetailComponent<C19656111oa> {
    public final C19660911pM LJIIJ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final void LJFF(PureWidget<C19656111oa> pureWidget, JSONObject jSONObject) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ColListComponent(C19660911pM componentFactory) {
        super("col_list");
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
        this.LJIIJ = componentFactory;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ff  */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /* renamed from: LJI, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C19656111oa LIZLLL(boolean r19, int r20, org.json.JSONObject r21) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.component.layoutcomponent.collist.ColListComponent.LIZLLL(boolean, int, org.json.JSONObject):X.11oa");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19656111oa> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19656111oa>, Unit> function1) {
        C19626811jr c19626811jr;
        boolean z;
        C19656711og c19656711og;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        if (interfaceC19618611iX instanceof C19626811jr) {
            c19626811jr = (C19626811jr) interfaceC19618611iX;
        } else {
            c19626811jr = null;
        }
        if (c19664911q0 != null && (c19656711og = c19664911q0.LJ) != null) {
            z = c19656711og.LIZ;
        } else {
            z = false;
        }
        C19656211ob c19656211ob = new C19656211ob(z, null, 0, 6);
        if (c19626811jr != null) {
            c19626811jr.LJII();
        }
        return new ColListWidget(c19656211ob, c19626811jr, new ColListComponent$createWidget$1(this.LJIIJ), new ALambdaS512S0200000_39((Function1) function1, (Function1<? super PureWidget<C19656111oa>, Unit>) this, (ColListComponent) 58));
    }
}
