package X;

import Y.AObjectS12S0000000_2;
import Y.AObjectS18S0000000_9;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import Y.AObjectS521S0100000_43;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.link.model.IBaseUserInfo;
import com.bytedance.android.livesdk.link.model.IBattleRecord;
import com.bytedance.android.livesdk.link.model.IBattleUserInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.178d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210220178d extends RecyclerView.ViewHolder implements InterfaceC21063717Oe {
    public final AbstractC210237178u a;
    public final InterfaceC210069172i b;
    public C210232178p c;
    public final InterfaceC20867616eV d;
    public int e;
    public final C17G4 f;
    public C179U g;
    public CompositeDisposable h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f4402m;
    public final int n;
    public final Lazy o;
    public TextView p;
    public int q;
    public String r;
    public IBattleRecord s;

    /* renamed from: t, reason: collision with root package name */
    public final HashMap<String, String> f4403t;
    public HSImageView u;
    public View v;
    public View w;
    public TextView x;
    public final AObjectS332S0100000_43 y;

    /* JADX WARN: Removed duplicated region for block: B:103:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x048f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i2(int r25, java.lang.String r26, int r27, com.bytedance.android.livesdk.link.model.IBattleRecord r28, int r29, java.lang.Integer r30, java.lang.String r31, X.C210232178p r32) {
        /*
            Method dump skipped, instructions count: 2316
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C210220178d.i2(int, java.lang.String, int, com.bytedance.android.livesdk.link.model.IBattleRecord, int, java.lang.Integer, java.lang.String, X.178p):void");
    }

    @Override // X.InterfaceC21063717Oe
    public final String LJIILLIIL() {
        String string;
        IBattleUserInfo battleUserInfo;
        IBaseUserInfo userInfo;
        String userId;
        IBattleRecord iBattleRecord = this.s;
        String str = "";
        if (iBattleRecord == null || (string = Long.valueOf(iBattleRecord.getBattleStartTime()).toString()) == null) {
            string = "";
        }
        IBattleRecord iBattleRecord2 = this.s;
        if (iBattleRecord2 != null && (battleUserInfo = iBattleRecord2.getBattleUserInfo()) != null && (userInfo = battleUserInfo.getUserInfo()) != null && (userId = userInfo.getUserId()) != null) {
            str = userId;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(':');
        sb.append(string);
        return StringBuilderCache.release(sb);
    }

    public final Triple<String, Integer, Integer> h2(int i) {
        if (i != 1) {
            if (i != 2) {
                return new Triple<>("", Integer.valueOf(this.f4402m), Integer.valueOf(this.l * 2));
            }
            return new Triple<>("好友", Integer.valueOf(this.f4402m), Integer.valueOf(this.l * 3));
        }
        return new Triple<>("", Integer.valueOf(this.f4402m), Integer.valueOf(this.l * 2));
    }

    @Override // X.InterfaceC21063717Oe
    public final void LJIJI(String panelType) {
        String strLJFF;
        String strLIZLLL;
        String strLJIIZILJ;
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        String str = this.r;
        if (str == null) {
            str = "pk_banner";
        }
        this.f4403t.put("enter_from", panelType);
        this.f4403t.put("source", str);
        this.f4403t.put("invitee_list", "history");
        HashMap<String, String> map = this.f4403t;
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        String strLIZIZ = "";
        if (c20900016jjLJJJJZI == null) {
            strLJFF = "";
        } else {
            strLJFF = c20900016jjLJJJJZI.LJFF();
        }
        map.put("invite_mode", strLJFF);
        HashMap<String, String> map2 = this.f4403t;
        C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI2 == null) {
            strLIZLLL = "";
        } else {
            strLIZLLL = c20900016jjLJJJJZI2.LIZLLL();
        }
        map2.put("battle_mode", strLIZLLL);
        HashMap<String, String> map3 = this.f4403t;
        C20900016jj c20900016jjLJJJJZI3 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI3 == null) {
            strLJIIZILJ = "";
        } else {
            strLJIIZILJ = c20900016jjLJJJJZI3.LJIIZILJ();
        }
        map3.put("room_status", strLJIIZILJ);
        HashMap<String, String> map4 = this.f4403t;
        C20900016jj c20900016jjLJJJJZI4 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI4 != null) {
            strLIZIZ = c20900016jjLJJJJZI4.LIZIZ();
        }
        map4.put("connection_sub_type", strLIZIZ);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(this.f4403t);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connectioninvite_anchoricon_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void j2(TextView textView, Triple<String, Integer, Integer> triple) {
        if (textView != null) {
            String first = triple.getFirst();
            int i = 0;
            if (first == null || first.length() == 0) {
                i = 4;
            }
            textView.setVisibility(i);
            textView.setText(triple.getFirst());
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.width = triple.getSecond().intValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C210220178d(View view, InterfaceC20867616eV listener, AbstractC210237178u abstractC210237178u) {
        C17G4 roomContext;
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = abstractC210237178u;
        this.b = C20901916k2.LJJIZ();
        this.d = listener;
        this.e = 8;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null) {
            roomContext = interfaceC1487320ohL.getRoomContext();
        } else {
            roomContext = null;
        }
        this.f = roomContext;
        this.i = LazyKt__LazyJVMKt.lazy(new AObjectS12S0000000_2(9));
        this.j = LazyKt__LazyJVMKt.lazy(new AObjectS18S0000000_9(4));
        this.k = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(270));
        this.l = C1621630sBy.LIZJ(4.0f);
        C1621630sBy.LIZJ(39.0f);
        this.f4402m = C1621630sBy.LIZJ(32.0f);
        this.n = C1621630sBy.LIZJ(16.0f);
        this.o = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 128));
        this.f4403t = new HashMap<>();
        this.y = new AObjectS332S0100000_43(this, 50);
    }
}
