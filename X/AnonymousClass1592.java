package X;

import android.content.SharedPreferences;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.experiment.ABMessageTabUnreadOptExpr2;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1592, reason: invalid class name */
/* loaded from: classes37.dex */
public abstract class AnonymousClass1592 extends AbstractC1861480yQp implements InterfaceC1861720yRD, InterfaceC1857260yK1 {
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final BaseNotice f4162m;
    public String n;
    public String o;
    public boolean p;
    public int q;
    public int r;

    public abstract void LJIJJLI(EventMapBuilder eventMapBuilder);

    public abstract String LJJ();

    public abstract int LJJI(int i);

    public final void LJJIII() {
        TrackerAttributionWrapper.mobClickHelperOnEventV3("notification_notice", LJIL(this.q, LJJ(), "click").builder(), "com.ss.android.ugc.aweme.socialnotice.session.AbsInteractiveNoticeSessionInteract", "com.ss.android.ugc.aweme.socialnotice.session.AbsInteractiveNoticeSessionInteract", "logNoticeClick", "()V", "0");
        C205139158s.LIZIZ.LJIJJLI().LIZLLL(this.q, this.l);
    }

    public final int LJJIIJ() {
        this.q = LJJI(this.l);
        if (ABMessageTabUnreadOptExpr2.LIZ().LIZLLL()) {
            IMProxy.get().getMiscService().updateSessionCountRips(this.a, this.q, false, this.b, Integer.valueOf(this.l));
        }
        return this.q;
    }

    @Override // X.InterfaceC1861720yRD
    public void LIZJ(Function1<? super Boolean, C1860750yPe> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    @Override // X.InterfaceC1861720yRD
    public void LIZLLL(Function0<String> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final void LJIILLIIL(C1860220yOn mobContext) {
        Intrinsics.checkNotNullParameter(mobContext, "mobContext");
        int iLJJI = LJJI(this.l);
        this.q = iLJJI;
        mobContext.LIZJ.LIZIZ(new C1859600yNn((String) null, -1, this.g, (String) null, this.a, iLJJI, "notice", false, (String) null, (String) null, LJIIIZ(), mobContext.LIZLLL, mobContext.LJ, (String) null, (Map) null, (String) null, 116224));
        EventMapBuilder eventMapBuilderLJIL = LJIL(this.q, LJJ(), "show");
        InterfaceC1862070yRm interfaceC1862070yRm = mobContext.LIZJ;
        String str = this.a;
        Map<String, String> mapBuilder = eventMapBuilderLJIL.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        interfaceC1862070yRm.LIZJ(str, mapBuilder);
        C205139158s.LIZIZ.LJIJJLI().LIZLLL(this.q, this.l);
    }

    public final void LJJII(Map<String, String> param) {
        int iLIZLLL;
        Intrinsics.checkNotNullParameter(param, "param");
        AnonymousClass1591 anonymousClass1591 = this.j;
        if (anonymousClass1591 != null) {
            int i = this.g;
            UnreadState unreadStateLIZIZ = LJIIJ().LIZIZ();
            if (unreadStateLIZIZ != null) {
                iLIZLLL = unreadStateLIZIZ.LIZLLL();
            } else {
                iLIZLLL = 0;
            }
            anonymousClass1591.LIZJ(new C1859600yNn((String) null, -1, i, (String) null, (String) null, iLIZLLL, "notice", false, "0", (String) null, LJIIIZ(), 0, (String) null, (String) null, (Map) param, (String) null, 91264));
        }
    }

    public final String LJJIFFI(String str) {
        String strLJIJJ;
        String string;
        if (str != null) {
            int i = this.q;
            if (i == 0) {
                strLJIJJ = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f110fa4);
                Intrinsics.checkNotNull(strLJIJJ);
            } else if (i > 99) {
                strLJIJJ = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f110fa5);
                Intrinsics.checkNotNull(strLJIJJ);
            } else {
                strLJIJJ = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f110fa6, Integer.valueOf(this.q));
                Intrinsics.checkNotNull(strLJIJJ);
            }
            C1279720jIV.LIZ(String.valueOf(this.l), strLJIJJ);
        } else {
            BaseNotice baseNotice = this.f4162m;
            if (baseNotice == null) {
                strLJIJJ = "";
            } else {
                strLJIJJ = C205139158s.LIZIZ.LJIIJJI(this.l, baseNotice, AppContextManager.INSTANCE.getApplicationContext(), this.r).LIZ;
                if (strLJIJJ.length() > 0) {
                    C1279720jIV.LIZ(String.valueOf(this.l), strLJIJJ);
                }
            }
        }
        if (strLJIJJ.length() == 0) {
            String group = String.valueOf(this.l);
            SharedPreferences sharedPreferences = C1279720jIV.LIZ;
            Intrinsics.checkNotNullParameter(group, "group");
            SharedPreferences sharedPreferences2 = C1279720jIV.LIZ;
            if (sharedPreferences2 != null && (string = sharedPreferences2.getString(group, "")) != null && string.length() != 0) {
                strLJIJJ = string;
            }
        }
        if (strLJIJJ.length() == 0) {
            strLJIJJ = C205139158s.LIZIZ.LJIJJ();
        }
        C205139158s c205139158s = C205139158s.LIZIZ;
        c205139158s.LJIJJLI().LIZJ(this.l, this.q, strLJIJJ, c205139158s.LJIJJ());
        return strLJIJJ;
    }

    public final EventMapBuilder LJIL(int i, String str, String str2) {
        String str3;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (this.p) {
            str3 = "normal_dot";
        } else {
            str3 = "number_dot";
        }
        eventMapBuilderNewBuilder.appendParam("notice_type", str3);
        eventMapBuilderNewBuilder.appendParam("account_type", str);
        eventMapBuilderNewBuilder.appendParam("show_cnt", i);
        eventMapBuilderNewBuilder.appendParam("action_type", str2);
        eventMapBuilderNewBuilder.appendParam("enter_from", "message");
        BaseNotice baseNotice = this.f4162m;
        if (baseNotice != null) {
            C205139158s c205139158s = C205139158s.LIZIZ;
            if (Intrinsics.areEqual(c205139158s.LJJIII().LJII(baseNotice), "sf_redpacket") && Intrinsics.areEqual(str, "interaction")) {
                c205139158s.LJJIII().LIZJ();
                c205139158s.LJJIII().LIZIZ();
                eventMapBuilderNewBuilder.appendParam("params_for_activity", "ug_activity");
            }
        }
        LJIJJLI(eventMapBuilderNewBuilder);
        return eventMapBuilderNewBuilder;
    }

    public /* synthetic */ AnonymousClass1592(String str, long j, int i, int i2, BaseNotice baseNotice) {
        this(str, j, i, i2, baseNotice, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass1592(String id, long j, int i, int i2, BaseNotice baseNotice, String str) {
        super(id, 27, j, i);
        Intrinsics.checkNotNullParameter(id, "id");
        this.l = i2;
        this.f4162m = baseNotice;
        this.n = str;
        this.o = "";
        this.r = 8;
    }
}
