package X;

import android.content.Context;
import android.content.res.Resources;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cfr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class C2240481Cfr extends AbstractC2240451Cfo {
    public final C2240551Cfy LJII;

    @Override // X.AbstractC2240451Cfo, X.InterfaceC2240611Cg4
    public String LIZJ() {
        return "mute_strategy_for_aweme_notice";
    }

    @Override // X.AbstractC2240451Cfo
    public final InterfaceC2240471Cfq LJIIIZ() {
        return this.LJII;
    }

    @Override // X.AbstractC2240451Cfo
    public final void LJI() throws Throwable {
        LJIIL(false);
    }

    @Override // X.AbstractC2240451Cfo
    public boolean LJIIJ() {
        return C2240661Cg9.LJII(this.LIZLLL);
    }

    @Override // X.AbstractC2240451Cfo
    public int LJIIIIZZ() {
        BaseNotice baseNotice = this.LIZLLL;
        if (baseNotice == null || baseNotice.getType() != 518) {
            return 1;
        }
        return 5;
    }

    @Override // X.AbstractC2240451Cfo
    public final CharSequence[] LJII() throws Resources.NotFoundException {
        boolean z;
        int i;
        ArrayList arrayList = new ArrayList();
        boolean zLIZ = C2240661Cg9.LIZ(30, this.LIZLLL);
        BaseNotice baseNotice = this.LIZLLL;
        if (baseNotice != null && !baseNotice.isItemDisable()) {
            z = true;
        } else {
            z = false;
        }
        if (z && !zLIZ) {
            String string = this.LIZ.getResources().getString(R.string.__res_0x7f1160e4);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            arrayList.add(string);
        } else {
            BaseNotice baseNotice2 = this.LIZLLL;
            if (baseNotice2 != null && baseNotice2.isItemDisable() && !zLIZ) {
                String string2 = this.LIZ.getResources().getString(R.string.__res_0x7f110fad);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                arrayList.add(string2);
            }
        }
        Resources resources = this.LIZ.getResources();
        if (C2240661Cg9.LJIIIIZZ(this.LIZLLL)) {
            i = R.string.__res_0x7f112315;
        } else {
            i = R.string.__res_0x7f11230c;
        }
        String string3 = resources.getString(i);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        arrayList.add(string3);
        return (CharSequence[]) arrayList.toArray(new CharSequence[0]);
    }

    @Override // X.AbstractC2240451Cfo
    public void LJFF(Boolean bool) throws Throwable {
        LJIIL(true);
    }

    public void LJIIL(boolean z) throws Throwable {
        String awemeId;
        int iLJIIIIZZ = LJIIIIZZ();
        BaseNotice baseNotice = this.LIZLLL;
        if (baseNotice != null) {
            awemeId = baseNotice.getAwemeId();
        } else {
            awemeId = null;
        }
        Observable<C20461814vF> observableDispatchAction = C158T.b.dispatchAction(iLJIIIIZZ, GsonUtil.toJson(new C2122008Cx(awemeId, Boolean.valueOf(z))));
        Intrinsics.checkNotNull(observableDispatchAction);
        LJIIJJI(observableDispatchAction);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1Cfy] */
    public C2240481Cfr(final Context context, final C2241321ChD adapter) {
        super(context, adapter);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.LJII = new InterfaceC2240471Cfq() { // from class: X.1Cfy
            @Override // X.InterfaceC2240471Cfq
            public final void LIZ(Throwable th) {
                C819600Vyl.LIZ(context, th);
            }

            @Override // X.InterfaceC2240471Cfq
            public final void success(boolean z) {
                if (this.LJI) {
                    if (adapter.getData() != null && !z) {
                        Context context2 = context;
                        DmtToast.makeNegativeToast(context2, context2.getResources().getString(R.string.__res_0x7f110af6)).show();
                    } else {
                        CrashlyticsWrapper.log(4, "NotificationAdapter", "enableNoticeAnyMore: the success disable is error");
                        Context context3 = context;
                        DmtToast.makeNegativeToast(context3, context3.getResources().getString(R.string.__res_0x7f110af3)).show();
                        return;
                    }
                } else if (adapter.getData() == null || !z) {
                    CrashlyticsWrapper.log(4, "NotificationAdapter", "muteNoticeAnyMore: the success disable is error");
                    Context context4 = context;
                    DmtToast.makeNegativeToast(context4, context4.getResources().getString(R.string.__res_0x7f110af3)).show();
                    return;
                }
                C2240481Cfr c2240481Cfr = this;
                c2240481Cfr.LIZIZ(c2240481Cfr.LIZLLL, null, z);
            }
        };
    }

    public static void LJIILIIL(String str, BaseNotice baseNotice, boolean z) {
        Map<String, Object> map;
        if (str != null && Intrinsics.areEqual(str, baseNotice.getAwemeId())) {
            baseNotice.setItemDisable(z);
            if (baseNotice.disableInfo != null && (map = baseNotice.disableKeysMap) != null) {
                for (String str2 : map.keySet()) {
                    Map<String, Object> disableKeysMap = baseNotice.disableKeysMap;
                    Intrinsics.checkNotNullExpressionValue(disableKeysMap, "disableKeysMap");
                    disableKeysMap.put(str2, Integer.valueOf(z ? 1 : 0));
                    C2240441Cfn c2240441Cfn = baseNotice.disableInfo;
                    if (c2240441Cfn != null) {
                        c2240441Cfn.LJ(GsonUtil.toJson(baseNotice.disableKeysMap));
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC2240611Cg4
    public void LIZIZ(BaseNotice baseNotice, List list, boolean z) {
        String awemeId;
        if (baseNotice != null) {
            awemeId = baseNotice.getAwemeId();
        } else {
            awemeId = null;
        }
        Iterator<BaseNotice> it = this.LIZIZ.getData().iterator();
        while (it.hasNext()) {
            LJIILIIL(awemeId, it.next(), z);
        }
        Iterator<BaseNotice> it2 = this.LIZIZ.LIZLLL().iterator();
        while (it2.hasNext()) {
            LJIILIIL(awemeId, it2.next(), z);
        }
        this.LIZIZ.notifyDataSetChanged();
        this.LIZIZ.LJI(new C2236401CYh(baseNotice, null, z));
    }
}
