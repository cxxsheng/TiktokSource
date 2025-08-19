package X;

import Y.AObjectS12S0000000_2;
import Y.AObjectS18S0000000_9;
import Y.AObjectS46S0000000_43;
import Y.AObjectS521S0100000_43;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.link.model.ILinkRecord;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.178h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210224178h extends RecyclerView.ViewHolder implements InterfaceC21063717Oe {
    public final AbstractC210214177x a;
    public final InterfaceC210069172i b;
    public final InterfaceC20867816eX c;
    public int d;
    public final C17G4 e;
    public C178V f;
    public CompositeDisposable g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final int f4406m;
    public final int n;
    public final Lazy o;
    public TextView p;
    public int q;
    public String r;
    public ILinkRecord s;

    /* renamed from: t, reason: collision with root package name */
    public final HashMap<String, String> f4407t;

    @Override // X.InterfaceC21063717Oe
    public final String LJIILLIIL() {
        String string;
        String string2;
        IBaseUser user;
        String idString;
        Long endTime;
        Long startTime;
        ILinkRecord iLinkRecord = this.s;
        String str = "";
        if (iLinkRecord == null || (startTime = iLinkRecord.getStartTime()) == null || (string = startTime.toString()) == null) {
            string = "";
        }
        ILinkRecord iLinkRecord2 = this.s;
        if (iLinkRecord2 == null || (endTime = iLinkRecord2.getEndTime()) == null || (string2 = endTime.toString()) == null) {
            string2 = "";
        }
        ILinkRecord iLinkRecord3 = this.s;
        if (iLinkRecord3 != null && (user = iLinkRecord3.getUser()) != null && (idString = user.getIdString()) != null) {
            str = idString;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(':');
        sb.append(string);
        sb.append('-');
        sb.append(string2);
        return StringBuilderCache.release(sb);
    }

    public final Triple<String, Integer, Integer> h2(int i) {
        if (i != 1) {
            if (i != 2) {
                return new Triple<>("", Integer.valueOf(this.l), Integer.valueOf(this.k * 2));
            }
            return new Triple<>("好友", Integer.valueOf(this.f4406m), Integer.valueOf(this.k * 3));
        }
        return new Triple<>("已关注", Integer.valueOf(this.l), Integer.valueOf(this.k * 2));
    }

    @Override // X.InterfaceC21063717Oe
    public final void LJIJI(String panelType) {
        String strLJFF;
        String strLIZLLL;
        String strLJIIZILJ;
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        String str = this.r;
        if (str == null) {
            str = "link_banner";
        }
        this.f4407t.put("enter_from", panelType);
        this.f4407t.put("source", str);
        this.f4407t.put("invitee_list", "link_history");
        HashMap<String, String> map = this.f4407t;
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        String strLIZIZ = "";
        if (c20900016jjLJJJJZI == null) {
            strLJFF = "";
        } else {
            strLJFF = c20900016jjLJJJJZI.LJFF();
        }
        map.put("invite_mode", strLJFF);
        HashMap<String, String> map2 = this.f4407t;
        C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI2 == null) {
            strLIZLLL = "";
        } else {
            strLIZLLL = c20900016jjLJJJJZI2.LIZLLL();
        }
        map2.put("battle_mode", strLIZLLL);
        HashMap<String, String> map3 = this.f4407t;
        C20900016jj c20900016jjLJJJJZI3 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI3 == null) {
            strLJIIZILJ = "";
        } else {
            strLJIIZILJ = c20900016jjLJJJJZI3.LJIIZILJ();
        }
        map3.put("room_status", strLJIIZILJ);
        HashMap<String, String> map4 = this.f4407t;
        C20900016jj c20900016jjLJJJJZI4 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI4 != null) {
            strLIZIZ = c20900016jjLJJJJZI4.LIZIZ();
        }
        map4.put("connection_sub_type", strLIZIZ);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(this.f4407t);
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

    public final void i2(TextView textView, Triple<String, Integer, Integer> triple) {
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
    public C210224178h(View view, InterfaceC20867816eX listener, AbstractC210214177x abstractC210214177x) {
        C17G4 roomContext;
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = abstractC210214177x;
        this.b = C20901916k2.LJJIZ();
        this.c = listener;
        this.d = 8;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null) {
            roomContext = interfaceC1487320ohL.getRoomContext();
        } else {
            roomContext = null;
        }
        this.e = roomContext;
        this.h = LazyKt__LazyJVMKt.lazy(new AObjectS12S0000000_2(8));
        this.i = LazyKt__LazyJVMKt.lazy(new AObjectS18S0000000_9(3));
        this.j = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(269));
        this.k = C1621630sBy.LIZJ(4.0f);
        this.l = C1621630sBy.LIZJ(39.0f);
        this.f4406m = C1621630sBy.LIZJ(32.0f);
        this.n = C1621630sBy.LIZJ(16.0f);
        this.o = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, NitaOptAB.OPEN_ALL));
        this.f4407t = new HashMap<>();
    }
}
