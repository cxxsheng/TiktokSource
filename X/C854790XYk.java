package X;

import Y.AComparatorS73S0000000_20;
import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.login.loginguide.induce.AwemeLoginGuideServiceImpl;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.service.AwemeAccountStrategyService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.dot.DotAction;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotBusiness;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotManager;
import com.ss.android.ugc.aweme.profile.settings.ProfileDotPresenterFix;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.service.TabChangeServiceImpl;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XYk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854790XYk implements InterfaceC535510Ksc {
    public final String LIZ;
    public final ProfileDotBusiness LIZIZ;
    public final String LIZJ;
    public final List<C854790XYk> LIZLLL;
    public C853780XUn LJ;
    public final List<InterfaceC854850XYq> LJFF;
    public C854800XYl LJI;
    public final C854790XYk LJII;

    public final InterfaceC814180Vq1 LIZIZ() {
        ProfileDotBusiness business = this.LIZIZ;
        Intrinsics.checkNotNullParameter(business, "business");
        switch (C854820XYn.LIZ[business.ordinal()]) {
            case 1:
                RelationService.INSTANCE.recommendService().LJ();
                C813870VpW c813870VpW = new InterfaceC814180Vq1() { // from class: X.0VpW
                    @Override // X.InterfaceC814180Vq1
                    public final boolean LIZ(C853780XUn c853780XUn, String tag) {
                        FragmentActivity fragmentActivity;
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        if (Intrinsics.areEqual(tag, "my_tab")) {
                            Activity mainActivity = ActivityStack.getMainActivity();
                            String strSc = null;
                            if ((mainActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivity) != null) {
                                strSc = TabChangeServiceImpl.LIZJ().LIZ(fragmentActivity).sc();
                            }
                            return (TextUtils.equals(strSc, "USER") || ComplianceServiceProvider.businessService().isPersonalRecommendOn()) ? false : false;
                        }
                        return true;
                    }
                };
                Intrinsics.checkNotNull(c813870VpW, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.dot.IDotHelper");
                return c813870VpW;
            case 2:
                AwemeLoginGuideServiceImpl.LJ().LIZLLL();
                C0VWV c0vwv = new InterfaceC814180Vq1() { // from class: X.0VWV
                    @Override // X.InterfaceC814180Vq1
                    public final boolean LIZ(C853780XUn c853780XUn, String tag) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        Keva keva = C0VWC.LIZ;
                        if (!AccountProxyService.userService().isLogin()) {
                            AwemeAccountStrategyService.LIZ.getClass();
                            C0VWM c0vwmLIZJ = C0VW1.LIZ().LIZJ(C0VWC.LIZIZ);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("AccountLoginGuidePlatformization,mine_tab result is ");
                            sb.append(c0vwmLIZJ);
                            AccountLog.LIZIZ(StringBuilderCache.release(sb));
                            if (c0vwmLIZJ.LIZ) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                };
                Intrinsics.checkNotNull(c0vwv, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.dot.IDotHelper");
                return c0vwv;
            case 3:
            case 4:
            case 5:
            case 6:
                return C19282710Pe.LIZ;
            default:
                return new InterfaceC814180Vq1() { // from class: X.0XYp
                    @Override // X.InterfaceC814180Vq1
                    public final boolean LIZ(C853780XUn c853780XUn, String tag) {
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        return c853780XUn != null;
                    }
                };
        }
    }

    public final String LIZJ() {
        String strLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tag: ");
        sb.append(this.LIZ);
        sb.append(", \nbusiness: ");
        sb.append(this.LIZIZ);
        sb.append(", \ncomponentId: ");
        sb.append(this.LIZJ);
        sb.append(", \ndotInfo: ");
        sb.append(this.LJ);
        sb.append(", \nparent: ");
        C854790XYk c854790XYk = this.LJII;
        if (c854790XYk != null) {
            strLIZIZ = FunctoolsKt.LIZIZ(c854790XYk);
        } else {
            strLIZIZ = null;
        }
        sb.append(strLIZIZ);
        sb.append(", \nvisible status: ");
        Iterator it = ((ArrayList) this.LJFF).iterator();
        int i = 0;
        while (it.hasNext()) {
            InterfaceC854850XYq interfaceC854850XYq = (InterfaceC854850XYq) it.next();
            if (interfaceC854850XYq != null && interfaceC854850XYq.LJ()) {
                i++;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("callback num: ");
        sb2.append(((ArrayList) this.LJFF).size());
        sb2.append(", visible callback: ");
        sb2.append(i);
        sb.append(StringBuilderCache.release(sb2));
        return StringBuilderCache.release(sb);
    }

    public final void LJFF(C853780XUn c853780XUn) {
        DotAction dotAction;
        if (LIZ(c853780XUn)) {
            dotAction = DotAction.Show;
        } else {
            dotAction = DotAction.Hide;
        }
        C0XTT c0xtt = new C0XTT(dotAction, c853780XUn, this.LIZIZ, this.LIZJ);
        Iterator it = ((ArrayList) this.LJFF).iterator();
        while (it.hasNext()) {
            InterfaceC854850XYq interfaceC854850XYq = (InterfaceC854850XYq) it.next();
            if (interfaceC854850XYq != null) {
                interfaceC854850XYq.LIZJ(c0xtt);
            }
        }
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("result: ");
        sb.append(c0xtt);
        sb.append(", status: ");
        sb.append(LIZJ());
        C853800XUp.LIZIZ(str, StringBuilderCache.release(sb));
    }

    public final boolean LIZ(C853780XUn c853780XUn) {
        if (c853780XUn == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("数据为空，红点不可展示 tag: ");
            sb.append(this.LIZ);
            sb.append(", business: ");
            sb.append(this.LIZIZ);
            C853800XUp.LIZIZ("DotNode-canShowDot", StringBuilderCache.release(sb));
            return false;
        }
        if (!C098S.LIZIZ(Boolean.valueOf(LIZIZ().LIZ(c853780XUn, this.LIZ)))) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("helper条件不满足，红点不可展示 helper为空: ");
            sb2.append(LIZIZ());
            sb2.append(", tag: ");
            sb2.append(this.LIZ);
            sb2.append(", business: ");
            sb2.append(this.LIZIZ);
            C853800XUp.LIZIZ("DotNode-canShowDot", StringBuilderCache.release(sb2));
            return false;
        }
        if (!c853780XUn.LIZ()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("红点数据不满足展示条件 tag: ");
            sb3.append(this.LIZ);
            sb3.append(", business: ");
            sb3.append(this.LIZIZ);
            sb3.append(", dotData: ");
            sb3.append(c853780XUn);
            C853800XUp.LIZIZ("DotNode-canShowDot", StringBuilderCache.release(sb3));
            return false;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("红点展示 tag: ");
        sb4.append(this.LIZ);
        sb4.append(", business: ");
        sb4.append(this.LIZIZ);
        sb4.append(", dotData:");
        sb4.append(c853780XUn);
        C853800XUp.LIZIZ("DotNode-canShowDot", StringBuilderCache.release(sb4));
        return true;
    }

    @Override // X.InterfaceC535510Ksc
    public final void LIZLLL(C853780XUn c853780XUn, String tag, boolean z) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (Intrinsics.areEqual(c853780XUn, this.LJ)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("红点数据与当前一致，不触发更新 curTag: ");
            sb.append(this.LIZ);
            sb.append(", tag: ");
            sb.append(tag);
            sb.append(", dotData: ");
            sb.append(c853780XUn);
            sb.append(", business: ");
            sb.append(this.LIZIZ);
            C853800XUp.LIZIZ("DotNode-updateDotData", StringBuilderCache.release(sb));
            return;
        }
        LJ(c853780XUn, tag, z);
    }

    public final void LJ(C853780XUn c853780XUn, String str, boolean z) {
        C854790XYk c854790XYk;
        Object next;
        String str2;
        Integer numValueOf;
        if (str.length() == 0) {
            str = this.LIZ;
        }
        this.LJ = c853780XUn;
        C854800XYl c854800XYl = this.LJI;
        if (c854800XYl != null) {
            ProfileDotBusiness business = this.LIZIZ;
            Intrinsics.checkNotNullParameter(business, "business");
            if (c853780XUn == null || (((Boolean) ProfileDotPresenterFix.LIZ.getValue()).booleanValue() && !c853780XUn.LIZ())) {
                Iterator it = ((LinkedHashMap) c854800XYl.LIZ).values().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        C854790XYk c854790XYk2 = (C854790XYk) next;
                        if (c854790XYk2 != null && c854790XYk2.LIZIZ == business) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C854790XYk c854790XYk3 = (C854790XYk) next;
                if (c854790XYk3 != null) {
                    c854790XYk3.LJFF(c854790XYk3.LJ);
                }
                ((ArrayList) c854800XYl.LIZIZ).remove(c854790XYk3);
            }
            ArrayList arrayList = new ArrayList();
            int iIntValue = UserPublishActiveness.INVALID_VALUE;
            for (C854790XYk c854790XYk4 : CollectionsKt___CollectionsKt.sortedWith(((LinkedHashMap) c854800XYl.LIZ).values(), new AComparatorS73S0000000_20(5))) {
                if (c854790XYk4 != null) {
                    ProfileDotBusiness[] profileDotBusinessArrValues = ProfileDotBusiness.values();
                    int length = profileDotBusinessArrValues.length;
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            break;
                        }
                        ProfileDotBusiness profileDotBusiness = profileDotBusinessArrValues[i];
                        if (profileDotBusiness == c854790XYk4.LIZIZ) {
                            if (profileDotBusiness != null && (numValueOf = Integer.valueOf(profileDotBusiness.getPriority())) != null) {
                                if (C098S.LIZIZ(Boolean.valueOf(c854790XYk4.LIZ(c854790XYk4.LJ))) && numValueOf.intValue() <= iIntValue) {
                                    arrayList.add(c854790XYk4);
                                    iIntValue = numValueOf.intValue();
                                }
                            }
                        } else {
                            i++;
                        }
                    }
                    String tag = FunctoolsKt.LIZIZ(c854800XYl);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("priority not exist. business: ");
                    sb.append(c854790XYk4.LIZIZ);
                    sb.append(" tag: ");
                    sb.append(c854790XYk4.LIZ);
                    String msg = StringBuilderCache.release(sb);
                    Intrinsics.checkNotNullParameter(tag, "tag");
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (C018Q.LIZ) {
                        ALog.e(C853800XUp.LIZ(tag), msg);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                c854800XYl.LIZ(c854800XYl.LIZIZ, null);
            } else if (arrayList.size() == 1) {
                c854800XYl.LIZ(arrayList, null);
            } else {
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    C853780XUn c853780XUn2 = ((C854790XYk) next2).LJ;
                    if (c853780XUn2 != null) {
                        str2 = c853780XUn2.LIZ;
                    } else {
                        str2 = null;
                    }
                    if (Intrinsics.areEqual(str2, "number")) {
                        arrayList2.add(next2);
                    }
                }
                Iterator it3 = arrayList2.iterator();
                int i2 = 0;
                while (it3.hasNext()) {
                    C853780XUn c853780XUn3 = ((C854790XYk) it3.next()).LJ;
                    Intrinsics.checkNotNull(c853780XUn3);
                    i2 += c853780XUn3.LIZIZ;
                }
                c854800XYl.LIZ(arrayList2, new C853780XUn("number", i2, null, null, null, 60));
            }
        } else if (true ^ ((ArrayList) this.LJFF).isEmpty()) {
            LJFF(this.LJ);
        }
        if (z && (c854790XYk = this.LJII) != null) {
            c854790XYk.LIZLLL(c853780XUn, str, true);
        }
    }

    public C854790XYk(String tag, ProfileDotBusiness business, String componentId, List<C854790XYk> subNodes) {
        String business2;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(business, "business");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(subNodes, "subNodes");
        this.LIZ = tag;
        this.LIZIZ = business;
        this.LIZJ = componentId;
        this.LIZLLL = subNodes;
        this.LJFF = new ArrayList();
        for (C854790XYk c854790XYk : subNodes) {
            if (c854790XYk != null) {
                c854790XYk.LJII = this;
            }
        }
        ProfileDotManager.a.getClass();
        Map<String, C854790XYk> map = ProfileDotManager.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        ProfileDotBusiness profileDotBusiness = this.LIZIZ;
        if (profileDotBusiness != null) {
            business2 = profileDotBusiness.getBusiness();
        } else {
            business2 = null;
        }
        sb.append(business2);
        map.put(StringBuilderCache.release(sb), this);
        C854800XYl c854800XYl = (C854800XYl) ((LinkedHashMap) ProfileDotManager.b).get(this.LIZ);
        if (c854800XYl != null) {
            c854800XYl.LIZ.put(this.LIZIZ, this);
            this.LJI = c854800XYl;
        }
    }
}
