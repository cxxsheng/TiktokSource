package X;

import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.module.ScrollStatePresenter;
import com.ss.android.ugc.aweme.base.vm.SearchActivityListenViewChangeVm;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchMaskMobConfig;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.AutoPlayConfig;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchColumnDynamicAddViewExp;
import com.ss.android.ugc.aweme.search.components.media.SearchPlayer;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;

/* renamed from: X.0XlW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C862350XlW extends ScrollStateObserver {
    public final int[] j = new int[2];
    public final Rect k = new Rect();
    public final /* synthetic */ ScrollStatePresenter l;

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final String LJIIL() {
        Aweme aweme;
        SearchCardParams searchCardParams = this.l.h;
        if (searchCardParams != null) {
            aweme = searchCardParams.f8617m;
        } else {
            aweme = null;
        }
        return C0YYD.LIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final int LJIIJJI() {
        InterfaceC862100Xl7 interfaceC862100Xl7;
        SearchCardParams searchCardParams = this.l.h;
        if (searchCardParams != null && (interfaceC862100Xl7 = searchCardParams.a) != null) {
            return interfaceC862100Xl7.getDisplayPosition();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.u
    public final void LJ() {
        QLiveData<Unit> qLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onRollToHalfShow] name:");
        sb.append(LJIIL());
        C1181120gjT.LIZ("ScrollStatePresenter", StringBuilderCache.release(sb));
        C861490Xk8 c861490Xk8C0 = this.l.c0();
        if (c861490Xk8C0 != null && (qLiveData = c861490Xk8C0.i) != null) {
            qLiveData.setValue(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJ() {
        QLiveData<Unit> qLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onRollOutPlayRegion] name:");
        sb.append(LJIIL());
        C1181120gjT.LIZ("ScrollStatePresenter", StringBuilderCache.release(sb));
        C861490Xk8 c861490Xk8C0 = this.l.c0();
        if (c861490Xk8C0 != null && (qLiveData = c861490Xk8C0.h) != null) {
            qLiveData.setValue(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJI() {
        QLiveData<Unit> qLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onRollToDisappear] name:");
        sb.append(LJIIL());
        C1181120gjT.LIZ("ScrollStatePresenter", StringBuilderCache.release(sb));
        C861490Xk8 c861490Xk8C0 = this.l.c0();
        if (c861490Xk8C0 != null && (qLiveData = c861490Xk8C0.f) != null) {
            qLiveData.setValue(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJJ() {
        QLiveData<Unit> qLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onRollToDisplay] name:");
        sb.append(LJIIL());
        C1181120gjT.LIZ("ScrollStatePresenter", StringBuilderCache.release(sb));
        C861490Xk8 c861490Xk8C0 = this.l.c0();
        if (c861490Xk8C0 != null && (qLiveData = c861490Xk8C0.e) != null) {
            qLiveData.setValue(null);
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJIII() {
        String str;
        C863720Xnj c863720Xnj;
        AutoPlayConfig autoPlayConfigLIZ;
        C862390Xla c862390XlaV;
        ConcurrentHashMap<String, QLiveData<Boolean>> concurrentHashMap;
        QLiveData<Boolean> orDefault;
        SearchCardParams searchCardParams = this.l.h;
        if (searchCardParams != null) {
            C863720Xnj c863720Xnj2 = searchCardParams.V;
            if (c863720Xnj2 != null) {
                str = c863720Xnj2.LIZJ;
            } else {
                str = null;
            }
            if (searchCardParams != null && (c863720Xnj = searchCardParams.V) != null && (autoPlayConfigLIZ = c863720Xnj.LIZ()) != null && autoPlayConfigLIZ.needPartPlay() && (c862390XlaV = this.l.V()) != null && (concurrentHashMap = c862390XlaV.c) != null && (orDefault = concurrentHashMap.getOrDefault(str, C0Y5K.LIZ())) != null) {
                orDefault.postValue(Boolean.TRUE);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final boolean LJIIJ() {
        String str;
        C863720Xnj c863720Xnj;
        AutoPlayConfig autoPlayConfigLIZ;
        C862390Xla c862390XlaV;
        ConcurrentHashMap<String, QLiveData<Boolean>> concurrentHashMap;
        QLiveData<Boolean> qLiveData;
        Boolean value;
        C863720Xnj c863720Xnj2;
        SearchCardParams searchCardParams = this.l.h;
        if (searchCardParams != null && (c863720Xnj2 = searchCardParams.V) != null) {
            str = c863720Xnj2.LIZJ;
        } else {
            str = null;
        }
        if (searchCardParams == null || (c863720Xnj = searchCardParams.V) == null || (autoPlayConfigLIZ = c863720Xnj.LIZ()) == null || !autoPlayConfigLIZ.needPartPlay() || (c862390XlaV = this.l.V()) == null || (concurrentHashMap = c862390XlaV.c) == null || (qLiveData = concurrentHashMap.get(str)) == null || (value = qLiveData.getValue()) == null) {
            return true;
        }
        return value.booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final View LJIILIIL() {
        Object obj;
        View view;
        C863720Xnj c863720Xnj;
        View view2 = this.l.getView();
        SearchCardParams searchCardParams = this.l.h;
        if (searchCardParams != null && (c863720Xnj = searchCardParams.V) != null && c863720Xnj.LIZ() != null) {
            if (SearchColumnDynamicAddViewExp.LIZ()) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0fg_res_0x7f0aac40);
            }
            if (view2 instanceof KeepSurfaceTextureView) {
                view = view2;
            } else {
                view = null;
            }
            if (!(view instanceof View) || view == null) {
                if (view2 == 0) {
                    return null;
                }
                return (View) C0YN2.LIZIZ(view2, KeepSurfaceTextureView.class);
            }
        } else {
            if (view2 instanceof SearchPlayer) {
                obj = (SearchPlayer) view2;
            } else {
                obj = null;
            }
            if (!(obj instanceof View) || (view = (View) obj) == null) {
                if (view2 == 0) {
                    return null;
                }
                return C0YN2.LIZ(view2);
            }
        }
        return view;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJ() {
        QLiveData<Unit> qLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onScroll] name:");
        sb.append(LJIIL());
        C1181120gjT.LIZ("ScrollStatePresenter", StringBuilderCache.release(sb));
        C861490Xk8 c861490Xk8C0 = this.l.c0();
        if (c861490Xk8C0 != null && (qLiveData = c861490Xk8C0.g) != null) {
            qLiveData.setValue(null);
        }
        if (SearchMaskMobConfig.LJ()) {
            ((QLiveData) ((SearchActivityListenViewChangeVm) this.l.j.getValue()).a.getValue()).setValue(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c1  */
    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.Rect getLocation() {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.base.module.ScrollStatePresenter r0 = r8.l
            android.view.View r0 = r0.getView()
            boolean r0 = r0.isAttachedToWindow()
            r2 = 0
            if (r0 == 0) goto Ld3
            com.ss.android.ugc.aweme.base.module.ScrollStatePresenter r0 = r8.l
            android.view.View r0 = r0.getView()
            android.view.ViewParent r0 = r0.getParent()
            if (r0 == 0) goto Ld3
            boolean r0 = com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.SearchColumnDynamicAddViewExp.LIZ()
            r7 = 1
            if (r0 == 0) goto Lc1
            com.ss.android.ugc.aweme.base.module.ScrollStatePresenter r0 = r8.l
            com.ss.android.ugc.aweme.base.SearchCardParams r0 = r0.h
            r1 = 0
            if (r0 == 0) goto Lc1
            X.0Xnj r0 = r0.V
            if (r0 == 0) goto Lc1
            com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.AutoPlayConfig r0 = r0.LIZ()
            if (r0 == 0) goto Lc1
            com.ss.android.ugc.aweme.base.module.ScrollStatePresenter r0 = r8.l
            com.ss.android.ugc.aweme.base.SearchCardParams r0 = r0.h
            if (r0 == 0) goto L39
            java.lang.String r1 = r0.q
        L39:
            java.lang.String r0 = "dual"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lc1
            com.ss.android.ugc.aweme.base.module.ScrollStatePresenter r0 = r8.l
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r0.getQuery()
            r0 = 2131405888(0x7f0aac40, float:1.8432784E38)
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r1.find(r0)
            android.view.View r6 = r0.viewNullable()
        L52:
            if (r6 == 0) goto L9d
            int r0 = r6.getWidth()
            if (r0 != 0) goto La2
            int r0 = r6.getHeight()
            if (r0 != 0) goto La2
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.SearchAlbumStyleV2MobBugfix.LIZ()
            if (r0 == 0) goto La0
            boolean r0 = com.ss.android.ugc.aweme.discover.absettings.SearchAlbumStyleAB.LIZLLL()
            if (r0 == 0) goto La0
            com.ss.android.ugc.aweme.base.module.ScrollStatePresenter r0 = r8.l
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r0.getQuery()
            r0 = 2131379527(0x7f0a4547, float:1.8379317E38)
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r1.find(r0)
            android.view.View r6 = r0.viewNullable()
            if (r6 == 0) goto L9d
            int[] r0 = r8.j
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r6, r0)
            android.graphics.Rect r5 = r8.k
            int[] r0 = r8.j
            r4 = r0[r2]
            r3 = r0[r7]
            int r2 = r6.getWidth()
            int r2 = r2 + r4
            int[] r0 = r8.j
            r1 = r0[r7]
            int r0 = r6.getHeight()
            int r1 = r1 + r0
            r5.set(r4, r3, r2, r1)
        L9d:
            android.graphics.Rect r0 = r8.k
            return r0
        La0:
            if (r6 == 0) goto L9d
        La2:
            int[] r0 = r8.j
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r6, r0)
            android.graphics.Rect r5 = r8.k
            int[] r0 = r8.j
            r4 = r0[r2]
            r3 = r0[r7]
            int r2 = r6.getWidth()
            int r2 = r2 + r4
            int[] r0 = r8.j
            r1 = r0[r7]
            int r0 = r6.getHeight()
            int r1 = r1 + r0
            r5.set(r4, r3, r2, r1)
            goto L9d
        Lc1:
            com.ss.android.ugc.aweme.base.module.ScrollStatePresenter r0 = r8.l
            com.ss.android.ugc.aweme.kiwi.util.Query r1 = r0.getQuery()
            r0 = 2131405887(0x7f0aac3f, float:1.8432782E38)
            com.ss.android.ugc.aweme.kiwi.util.Query r0 = r1.find(r0)
            android.view.View r6 = r0.viewNullable()
            goto L52
        Ld3:
            android.graphics.Rect r0 = r8.k
            r0.set(r2, r2, r2, r2)
            goto L9d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C862350XlW.getLocation():android.graphics.Rect");
    }

    public C862350XlW(ScrollStatePresenter scrollStatePresenter) {
        this.l = scrollStatePresenter;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJJLI(int i) {
        QLiveData<Integer> qLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onRollToPlayRegion] scrollState:");
        sb.append(i);
        sb.append(" name:");
        sb.append(LJIIL());
        C1181120gjT.LIZ("ScrollStatePresenter", StringBuilderCache.release(sb));
        C861490Xk8 c861490Xk8C0 = this.l.c0();
        if (c861490Xk8C0 != null && (qLiveData = c861490Xk8C0.d) != null) {
            qLiveData.setValue(Integer.valueOf(i));
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJI(int i) {
        QLiveData<Integer> qLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onSurfaceAvailable] scrollState:");
        sb.append(i);
        sb.append(" name:");
        sb.append(LJIIL());
        C1181120gjT.LIZ("ScrollStatePresenter", StringBuilderCache.release(sb));
        C861490Xk8 c861490Xk8C0 = this.l.c0();
        if (c861490Xk8C0 != null && (qLiveData = c861490Xk8C0.c) != null) {
            qLiveData.setValue(Integer.valueOf(i));
        }
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJIIJ(int i) {
        QLiveData<Integer> qLiveData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setStatus] status:");
        sb.append(i);
        sb.append(" name:");
        sb.append(LJIIL());
        C1181120gjT.LIZ("ScrollStatePresenter", StringBuilderCache.release(sb));
        super.LJJIIJ(i);
        C861490Xk8 c861490Xk8C0 = this.l.c0();
        if (c861490Xk8C0 != null && (qLiveData = c861490Xk8C0.b) != null) {
            qLiveData.setValue(Integer.valueOf(i));
        }
    }
}
