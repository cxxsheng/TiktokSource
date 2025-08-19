package X;

import Y.AObjectS159S0100000_21;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.vm.SearchUpdateDynamicTabViewModel;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZCw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C900150ZCw extends BaseModule {
    public C0Z4H<C898510Z6o> d;
    public AbstractC887860YlZ<Object> e;
    public C1164630gIs f;
    public SearchUpdateDynamicTabViewModel g;
    public C1178160geh h;
    public SuggestViewModel i;
    public C0ZDW j;
    public C900140ZCv k;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public void LLLLLLLZIL(C0ZHL moduleContext) {
        C0Z4H<C898510Z6o> c0z4h;
        ?? next;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        this.f = (C1164630gIs) ViewModelProviders.of(moduleContext.LIZJ).get(C1164630gIs.class);
        C874120YAt c874120YAt = moduleContext.LIZLLL;
        AbstractC887860YlZ<Object> abstractC887860YlZ = null;
        if (c874120YAt != null) {
            Iterator it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    if (next2 == null || (next2 instanceof C0Z4H)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (!(next2 instanceof C0Z4H)) {
                next2 = null;
            }
            c0z4h = (C0Z4H) next2;
        } else {
            c0z4h = null;
        }
        this.d = c0z4h;
        C874120YAt c874120YAt2 = moduleContext.LIZLLL;
        if (c874120YAt2 != null) {
            Iterator it2 = c874120YAt2.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (next == 0 || (next instanceof AbstractC887860YlZ)) {
                        break;
                    }
                } else {
                    next = 0;
                    break;
                }
            }
            if (next instanceof AbstractC887860YlZ) {
                abstractC887860YlZ = next;
            }
            abstractC887860YlZ = abstractC887860YlZ;
        }
        this.e = abstractC887860YlZ;
        C0Z4H<C898510Z6o> c0z4h2 = this.d;
        if (c0z4h2 != null) {
            c0z4h2.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 280));
        }
        C0Z4H<C898510Z6o> c0z4h3 = this.d;
        if (c0z4h3 != null) {
            c0z4h3.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 281));
        }
        if (C898990Z8k.LIZ) {
            this.g = (SearchUpdateDynamicTabViewModel) ViewModelProviders.of(moduleContext.LIZJ).get(SearchUpdateDynamicTabViewModel.class);
        }
        this.h = (C1178160geh) ViewModelProviders.of(moduleContext.LIZJ).get(C1178160geh.class);
        this.i = (SuggestViewModel) ViewModelProviders.of(moduleContext.LIZJ).get(SuggestViewModel.class);
        this.j = (C0ZDW) ViewModelProviders.of(moduleContext.LIZJ).get(C0ZDW.class);
        this.k = new C900140ZCv(moduleContext.LIZ, this.f, this.h, this.g, this.i, this.j, C880720Ya3.LIZ(moduleContext.LIZJ));
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void I0(X.C898510Z6o r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 739
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C900150ZCw.I0(X.0Z6o, boolean):void");
    }
}
