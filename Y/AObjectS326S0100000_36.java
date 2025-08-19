package Y;

import X.AbstractC1859050yMu;
import X.C1754680veZ;
import X.C1832910xgk;
import X.C1832920xgl;
import X.C1832960xgp;
import X.C1835810xlQ;
import X.C1858790yMU;
import X.C1858820yMX;
import X.C1859020yMr;
import X.C1859070yMw;
import X.C1859170yN6;
import X.C397450FbQ;
import X.C559630LqQ;
import X.InterfaceC398820Fdd;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.consult.session.IMConsultSession;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreateEnterGroupLimitBlock;
import com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.IMEnterGroupDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupEnterLimitFragment;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupEntryLimitMultiSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.model.GroupSettingsMenuResponse;
import com.ss.android.ugc.aweme.im.service.model.MenuItem;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class AObjectS326S0100000_36 implements Function1 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            default:
                return null;
        }
    }

    public final void LIZ$0(List<IMConsultSession> sessionList) {
        Intrinsics.checkNotNullParameter(sessionList, "sessionList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadMore invoke: ");
        sb.append(((C1754680veZ) this.l0).mItems.size());
        sb.append(", ");
        sb.append(sessionList.size());
        IMLog.i(StringBuilderCache.release(sb));
        Collection<AbstractC1859050yMu> collection = ((C1754680veZ) this.l0).mItems;
        Intrinsics.checkNotNullExpressionValue(collection, "getData(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collection, 10));
        for (AbstractC1859050yMu abstractC1859050yMu : collection) {
            Intrinsics.checkNotNull(abstractC1859050yMu, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.consult.session.IMConsultSession");
            arrayList.add(abstractC1859050yMu);
        }
        List<IMConsultSession> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        List<IMConsultSession> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) mutableList);
        mutableList2.addAll(sessionList);
        ((C1754680veZ) this.l0).getClass();
        Collections.sort(mutableList2, C1858790yMU.a);
        ((C1754680veZ) this.l0).LLLLZLL(mutableList, mutableList2);
    }

    public static final /* bridge */ /* synthetic */ Object invoke$4(AObjectS326S0100000_36 aObjectS326S0100000_36, Object obj) {
        aObjectS326S0100000_36.LIZ$0((List) obj);
        return Unit.INSTANCE;
    }

    public AObjectS326S0100000_36(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$1(AObjectS326S0100000_36 aObjectS326S0100000_36, Object obj) {
        C1835810xlQ c1835810xlQ = (C1835810xlQ) obj;
        if (c1835810xlQ != null) {
            ((IMEnterGroupDialog) aObjectS326S0100000_36.l0).onStartChatFailed(c1835810xlQ);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS326S0100000_36 aObjectS326S0100000_36, Object p1) {
        Intrinsics.checkNotNullParameter(p1, "p1");
        return ((GroupEntryLimitMultiSelectFragment) aObjectS326S0100000_36.l0).selectMenuValue;
    }

    public static final Object invoke$5(AObjectS326S0100000_36 aObjectS326S0100000_36, Object obj) {
        ((C1858820yMX) aObjectS326S0100000_36.l0).a.LIZIZ((Map) obj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$7(AObjectS326S0100000_36 aObjectS326S0100000_36, Object obj) {
        ((C1859020yMr) aObjectS326S0100000_36.l0).y.LIZIZ((Map) obj);
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS326S0100000_36 aObjectS326S0100000_36, Object obj) {
        String menuKey = (String) obj;
        Intrinsics.checkNotNullParameter(menuKey, "menuKey");
        C1832920xgl c1832920xgl = ((GroupEnterLimitFragment) aObjectS326S0100000_36.l0).l;
        if (c1832920xgl != null) {
            return c1832920xgl.al1(menuKey);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashSet, java.util.LinkedHashSet] */
    public static final Object invoke$0(AObjectS326S0100000_36 aObjectS326S0100000_36, Object obj) {
        InterfaceC398820Fdd interfaceC398820Fdd;
        ?? EmptySet;
        GroupSettingsMenuResponse groupSettingsMenuResponse;
        String strLIZJ;
        String strLIZJ2;
        InterfaceC398820Fdd interfaceC398820Fdd2 = (InterfaceC398820Fdd) obj;
        LiveData liveData = ((PublicGroupCreateEnterGroupLimitBlock) aObjectS326S0100000_36.l0).C;
        boolean z = interfaceC398820Fdd2 instanceof GroupSettingsMenuResponse;
        if (z) {
            interfaceC398820Fdd = interfaceC398820Fdd2;
        } else {
            interfaceC398820Fdd = null;
        }
        liveData.setValue(interfaceC398820Fdd);
        LiveData liveData2 = ((PublicGroupCreateEnterGroupLimitBlock) aObjectS326S0100000_36.l0).B;
        if (z && (groupSettingsMenuResponse = (GroupSettingsMenuResponse) interfaceC398820Fdd2) != null) {
            EmptySet = new LinkedHashSet();
            List<C1832960xgp> menuList = groupSettingsMenuResponse.getMenuList();
            if (menuList != null) {
                for (C1832960xgp c1832960xgp : menuList) {
                    C397450FbQ c397450FbQLIZ = C1832910xgk.LIZ(c1832960xgp);
                    String strLJ = c1832960xgp.LJ();
                    if (c397450FbQLIZ != null) {
                        strLIZJ = c397450FbQLIZ.LIZJ();
                    } else {
                        strLIZJ = null;
                    }
                    if (strLJ != null && strLIZJ != null) {
                        EmptySet.add(new MenuItem(strLJ, strLIZJ));
                    }
                    List<C1832960xgp> listLIZJ = c1832960xgp.LIZJ();
                    if (listLIZJ != null) {
                        for (C1832960xgp c1832960xgp2 : listLIZJ) {
                            C397450FbQ c397450FbQLIZ2 = C1832910xgk.LIZ(c1832960xgp2);
                            String strLJ2 = c1832960xgp2.LJ();
                            if (c397450FbQLIZ2 != null) {
                                strLIZJ2 = c397450FbQLIZ2.LIZJ();
                            } else {
                                strLIZJ2 = null;
                            }
                            if (strLJ2 != null && strLIZJ2 != null) {
                                EmptySet.add(new MenuItem(strLJ2, strLIZJ2));
                            }
                        }
                    }
                }
            }
        } else {
            EmptySet = SetsKt__SetsKt.emptySet();
        }
        liveData2.setValue(EmptySet);
        return Unit.INSTANCE;
    }

    public static final Object invoke$6(AObjectS326S0100000_36 aObjectS326S0100000_36, Object obj) {
        C1859020yMr c1859020yMr = (C1859020yMr) aObjectS326S0100000_36.l0;
        C1859170yN6 c1859170yN6 = (C1859170yN6) obj;
        C1859070yMw c1859070yMwLJJIJL = c1859020yMr.y.LJJIJL();
        List<Integer> list = c1859170yN6.LIZ;
        c1859070yMwLJJIJL.LJIIL = list;
        if (list != null) {
            ArrayList arrayList = (ArrayList) list;
            if (!arrayList.isEmpty() && !arrayList.contains(7) && !arrayList.contains(8)) {
                try {
                    c1859020yMr.y.LJJIJL().LJIIJ(c1859170yN6.LIZIZ.toString());
                    ArrayList arrayList2 = (ArrayList) c1859170yN6.LIZ;
                    if (arrayList2.size() > 0) {
                        c1859020yMr.y.LJJIJL().LJIIJJI((Integer) arrayList2.get(arrayList2.size() - 1));
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.mod.str3.ses.ses3", "lam34seshin2", "java/lang/Throwable", ProfileManager.VERSION);
                    C559630LqQ.LJ(th);
                    IMLog.LIZJ("Throwable hint = " + ((Object) c1859170yN6.LIZIZ));
                }
            }
        }
        c1859020yMr.n.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1859020yMr.itemView.getContext(), R.color.__res_0x7f060f0d));
        c1859020yMr.n.setText(c1859170yN6.LIZIZ);
        return null;
    }
}
