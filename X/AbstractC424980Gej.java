package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC424980Gej<CATEGORY, DATA> {
    public final TabLayout LIZ;
    public InterfaceC1354420lEz<CATEGORY, DATA> LIZIZ;
    public final List<Pair<CATEGORY, List<DATA>>> LIZJ;
    public int LIZLLL;
    public final PublishSubject LJ;
    public CompositeDisposable LJFF;

    public AbstractC424980Gej(TabLayout tabLayout) {
        Intrinsics.checkNotNullParameter(tabLayout, "tabLayout");
        this.LIZ = tabLayout;
        this.LIZJ = new ArrayList();
        this.LIZLLL = -1;
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJ = publishSubjectCreate;
        tabLayout.setVisibility(8);
        tabLayout.setTabMargin(0);
    }

    public final void LIZ(CATEGORY category, boolean z) {
        int i;
        AnonymousClass0416 anonymousClass0416;
        View view;
        AnonymousClass0416 anonymousClass04162;
        Pair pair;
        List list;
        Object objFirstOrNull;
        InterfaceC1354420lEz<CATEGORY, DATA> interfaceC1354420lEz;
        if (category != null) {
            Iterator it = ((ArrayList) this.LIZJ).iterator();
            i = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(((Pair) it.next()).getFirst(), category)) {
                    break;
                } else {
                    i++;
                }
            }
            i = -1;
        } else {
            i = -1;
        }
        if (z && i >= 0 && (pair = (Pair) CollectionsKt___CollectionsKt.getOrNull(this.LIZJ, i)) != null && (list = (List) pair.getSecond()) != null && (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) list)) != null && (interfaceC1354420lEz = this.LIZIZ) != null) {
            interfaceC1354420lEz.LIZ(i, objFirstOrNull);
        }
        int i2 = this.LIZLLL;
        View view2 = null;
        if (i2 != i && i2 >= 0) {
            this.LIZ.getTabAt(i2);
            C1374850llw tabAt = this.LIZ.getTabAt(this.LIZLLL);
            if (tabAt != null) {
                view = tabAt.LJ;
            } else {
                view = null;
            }
            if ((view instanceof AnonymousClass0416) && (anonymousClass04162 = (AnonymousClass0416) view) != null) {
                anonymousClass04162.getContentView().setBackground(null);
                anonymousClass04162.getIconImgView().setAlpha(0.5f);
                anonymousClass04162.getTextView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(anonymousClass04162.getContext().getResources(), R.color.__res_0x7f0623c9));
            }
        }
        if (i >= 0 && this.LIZLLL != i) {
            C1374850llw tabAt2 = this.LIZ.getTabAt(i);
            if (tabAt2 != null) {
                view2 = tabAt2.LJ;
            }
            if ((view2 instanceof AnonymousClass0416) && (anonymousClass0416 = (AnonymousClass0416) view2) != null) {
                anonymousClass0416.getContentView().setBackground(anonymousClass0416.getContext().getResources().getDrawable(R.drawable.__res_0x7f080bb9));
                anonymousClass0416.getIconImgView().setAlpha(1.0f);
                anonymousClass0416.getTextView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(anonymousClass0416.getContext().getResources(), R.color.__res_0x7f0623c8));
            }
            this.LIZ.smoothSelectTab(tabAt2, true);
        }
        this.LIZLLL = i;
    }
}
