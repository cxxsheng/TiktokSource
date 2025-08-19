package X;

import Y.AObjectS159S0100000_21;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.presenter.AiOriginalCmtBtnPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.presenter.AiOriginalCollectPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.presenter.AiOriginalDiggPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.presenter.AiOriginalSharePresenter;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z9T, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z9T extends BaseModule implements InterfaceC899320Z9r {
    public final C0Z9X d;
    public final Aweme e;
    public final List<C0Z9U> f;
    public AiOriginalDiggPresenter g;
    public ConstraintLayout h;
    public ConstraintLayout i;
    public int[] j;
    public C0ZHW k;
    public InterfaceC891850Ys0<C898510Z6o> l;

    /* renamed from: m, reason: collision with root package name */
    public C0Z4H<C898510Z6o> f2652m;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
    }

    @Override // X.InterfaceC899320Z9r
    public final ConstraintLayout LLJLLL() {
        ConstraintLayout constraintLayout = this.h;
        if (constraintLayout != null) {
            return (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.syk);
        }
        return null;
    }

    public C0Z9T(C0Z9X c0z9x) {
        Aweme aweme;
        this.d = c0z9x;
        if (c0z9x != null) {
            aweme = c0z9x.LIZ;
        } else {
            aweme = null;
        }
        this.e = aweme;
        this.f = new ArrayList();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        ConstraintLayout constraintLayout = null;
        View viewInflate = LayoutInflater.from(moduleContext.LIZ).inflate(R.layout.__res_0x7f0d2ee0, (ViewGroup) null);
        if (viewInflate instanceof ConstraintLayout) {
            constraintLayout = (ConstraintLayout) viewInflate;
        }
        this.h = constraintLayout;
    }

    /* JADX WARN: Type inference failed for: r0v26, types: [X.0Z6W] */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        final InterfaceC898280Z5r interfaceC898280Z5r;
        Object next;
        Object next2;
        Object next3;
        Object objA0;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            interfaceC898280Z5r = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof C0ZHW)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0ZHW)) {
            next = null;
        }
        this.k = (C0ZHW) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof InterfaceC891850Ys0)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof InterfaceC891850Ys0)) {
            next2 = null;
        }
        this.l = (InterfaceC891850Ys0) next2;
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 instanceof C0Z4H) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (!(next3 instanceof C0Z4H)) {
            next3 = null;
        }
        this.f2652m = (C0Z4H) next3;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = this.l;
        if (interfaceC891850Ys0 != null) {
            objA0 = interfaceC891850Ys0.a0();
        } else {
            objA0 = null;
        }
        if (objA0 instanceof InterfaceC898280Z5r) {
            interfaceC898280Z5r = (InterfaceC898280Z5r) objA0;
        }
        if (((ArrayList) this.f).isEmpty()) {
            List<C0Z9U> list = this.f;
            C0Z9X c0z9x = this.d;
            String str6 = "";
            if (c0z9x == null || (str = c0z9x.LIZJ) == null) {
                str = "";
            }
            ArrayList arrayList = (ArrayList) list;
            arrayList.add(new C1068210dnM(str));
            C0Z9X c0z9x2 = this.d;
            if (c0z9x2 == null || (str2 = c0z9x2.LIZJ) == null) {
                str2 = "";
            }
            AiOriginalDiggPresenter aiOriginalDiggPresenter = new AiOriginalDiggPresenter(str2);
            this.g = aiOriginalDiggPresenter;
            arrayList.add(aiOriginalDiggPresenter);
            C0Z9X c0z9x3 = this.d;
            if (c0z9x3 == null || (str3 = c0z9x3.LIZJ) == null) {
                str3 = "";
            }
            arrayList.add(new AiOriginalCmtBtnPresenter(str3, new InterfaceC1068550dnu() { // from class: X.0Z6W
                @Override // X.InterfaceC1068550dnu
                public final void LIZ() {
                    FeedStructModel feedStructModel;
                    FeedModel data;
                    List<FeedStructModel> flatList;
                    Object next4;
                    Integer type;
                    InterfaceC898280Z5r interfaceC898280Z5r2 = interfaceC898280Z5r;
                    if (interfaceC898280Z5r2 != null && (data = interfaceC898280Z5r2.getData()) != null && (flatList = data.getFlatList()) != null) {
                        Iterator<T> it4 = flatList.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                next4 = it4.next();
                                BusinessDataItem businessDataItem = ((FeedStructModel) next4).getBusinessDataItem();
                                if (businessDataItem != null && (type = businessDataItem.getType()) != null && type.intValue() == 700000) {
                                    break;
                                }
                            } else {
                                next4 = null;
                                break;
                            }
                        }
                        feedStructModel = (FeedStructModel) next4;
                    } else {
                        feedStructModel = null;
                    }
                    if (feedStructModel != null) {
                        C1200500hEj.LIZIZ("SearchAiContentBottomBarModule", "尝试滑动到评论区标题对应的node");
                        interfaceC898280Z5r.O(feedStructModel, null);
                    } else {
                        C1200500hEj.LJ("SearchAiContentBottomBarModule", "滑动的过程中，没有找到预期的node", null);
                    }
                }
            }));
            C0Z9X c0z9x4 = this.d;
            if (c0z9x4 == null || (str4 = c0z9x4.LIZJ) == null) {
                str4 = "";
            }
            arrayList.add(new AiOriginalCollectPresenter(str4));
            C0Z9X c0z9x5 = this.d;
            if (c0z9x5 != null && (str5 = c0z9x5.LIZJ) != null) {
                str6 = str5;
            }
            arrayList.add(new AiOriginalSharePresenter(str6));
        }
        C0Z4H<C898510Z6o> c0z4h = this.f2652m;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 324));
        }
    }

    @Override // X.InterfaceC899320Z9r
    public final void y0(boolean z, boolean z2) {
        AiOriginalDiggPresenter aiOriginalDiggPresenter = this.g;
        if (aiOriginalDiggPresenter != null) {
            aiOriginalDiggPresenter.LIZJ(true, true);
        }
    }

    @Override // X.InterfaceC899320Z9r
    public final boolean LJJIFFI(float f, float f2) {
        ConstraintLayout constraintLayout = this.i;
        if (constraintLayout == null) {
            return false;
        }
        if (this.j == null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(constraintLayout, iArr);
            this.j = iArr;
        }
        int[] iArr2 = this.j;
        if (iArr2 == null) {
            return false;
        }
        int i = iArr2[0];
        int i2 = iArr2[1];
        if (f < i || f > i + constraintLayout.getWidth() || f2 < i2 || f2 > i2 + constraintLayout.getHeight()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        if (B0() == null) {
            return;
        }
        boolean zLIZLLL = C1190750gz0.LIZLLL();
        ConstraintLayout constraintLayout = this.h;
        if (constraintLayout != null) {
            ConstraintLayout constraintLayout2 = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.syk);
            if (constraintLayout2 != null) {
                this.i = constraintLayout2;
                if (zLIZLLL) {
                    C0ZHL c0zhlB0 = B0();
                    Intrinsics.checkNotNull(c0zhlB0);
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0zhlB0.LIZ, R.color.__res_0x7f060004);
                } else {
                    C0ZHL c0zhlB02 = B0();
                    Intrinsics.checkNotNull(c0zhlB02);
                    iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0zhlB02.LIZ, R.color.BGPrimary);
                }
                constraintLayout2.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            }
            C0ZHW c0zhw = this.k;
            if (c0zhw != null) {
                c0zhw.I0(constraintLayout);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        boolean zPush = SceneContextTracker.push(this, "onCreateView", "business");
        super.onCreateView(inflater, viewGroup, bundle);
        SceneContextTracker.pop(zPush);
        if (B0() != null) {
            Iterator it = ((ArrayList) this.f).iterator();
            while (it.hasNext()) {
                C0Z9U c0z9u = (C0Z9U) it.next();
                C0ZHL c0zhlB0 = B0();
                Intrinsics.checkNotNull(c0zhlB0);
                c0z9u.LIZ(c0zhlB0, this.e, this.h);
            }
        }
    }
}
