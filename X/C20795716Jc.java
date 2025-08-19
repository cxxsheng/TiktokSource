package X;

import Y.ACListenerS2S1200000_4;
import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.bean.PoiCpsInfo;
import com.ss.android.ugc.aweme.poi.bean.SearchTab;
import com.ss.android.ugc.aweme.poi.model.LifeGovernNotice;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiListBanner;
import com.ss.android.ugc.aweme.poi.search.PoiListBannerView;
import com.ss.android.ugc.aweme.poi.search.searchbar.PoiSearchBarView;
import com.ss.android.ugc.aweme.poi.search.store.PoiPunishmentBannerView;
import com.ss.android.ugc.aweme.poi.search.utils.PoiSearchDialogParams;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16Jc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20795716Jc extends FrameLayout implements C16K1, C16JZ, InterfaceC20795916Je, InterfaceC20797816Jx, C08NB, InterfaceC20796216Jh {
    public final int a;
    public final C1EPU b;
    public final PoiSearchBarView c;
    public final FrameLayout d;
    public final PoiListBannerView e;
    public final PoiPunishmentBannerView f;
    public final SparseArray<C20796416Jj> g;
    public String h;
    public boolean i;
    public PoiSearchDialogParams j;
    public int k;
    public PoiStruct l;

    /* renamed from: m, reason: collision with root package name */
    public Activity f4278m;
    public boolean n;
    public InterfaceC20796216Jh o;

    @Override // X.C16K1
    public final void LIZIZ() {
    }

    @Override // X.C16K1
    public final void LIZJ(boolean z) {
    }

    public final int getPosition() {
        return this.a;
    }

    @Override // X.C16JZ
    public PoiStruct getSelectPoi() {
        return this.l;
    }

    @Override // X.C16JZ
    public final void LJI() {
        LIZLLL(true);
    }

    @Override // X.C16JZ
    public final void onPageDestroy() {
        this.b.getClass();
    }

    @Override // X.C16K1
    public final void LIZ() {
        this.h = this.c.getText();
        C20796416Jj c20796416Jj = this.g.get(this.k);
        if (c20796416Jj != null) {
            String str = this.h;
            C20796716Jm c20796716Jm = c20796416Jj.r;
            if (c20796716Jm != null) {
                c20796716Jm.LIZIZ(str);
            }
        }
    }

    @Override // X.InterfaceC20797816Jx
    public final void LJIIIZ() {
        Activity activity = this.f4278m;
        if (activity != null) {
            PoiSearchBarView poiSearchBarView = this.c;
            poiSearchBarView.getClass();
            C1220130hkO.LIZJ(activity, poiSearchBarView.e);
            poiSearchBarView.e.clearFocus();
        }
    }

    @Override // X.C16JZ
    public String getCurrentLogId() {
        C20796416Jj c20796416Jj = this.g.get(this.k);
        if (c20796416Jj != null) {
            return c20796416Jj.getLogId();
        }
        return null;
    }

    @Override // X.C16JZ
    public String getPoiSearchRegionType() {
        C20796416Jj c20796416Jj = this.g.get(this.k);
        if (c20796416Jj != null) {
            return c20796416Jj.getPoiSearchRegionType();
        }
        return null;
    }

    @Override // X.C16JZ
    public final void hideIme() {
        Activity activity = this.f4278m;
        if (activity != null) {
            PoiSearchBarView poiSearchBarView = this.c;
            poiSearchBarView.getClass();
            C1220130hkO.LIZJ(activity, poiSearchBarView.e);
            poiSearchBarView.e.clearFocus();
        }
    }

    @Override // X.C16JZ
    public final void onPageSelected() {
        if (this.i) {
            Editable text = this.c.e.getText();
            if (text != null) {
                text.clear();
            }
            LIZLLL(false);
            this.i = false;
        }
    }

    public void setActivity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f4278m = activity;
    }

    public final void setFmpEventListener(InterfaceC20796216Jh listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.o = listener;
    }

    @Override // X.C16K1
    public final void LJ(int i) {
        LIZLLL(!LJIILJJIL(i));
    }

    @Override // X.InterfaceC20796216Jh
    public final void LJFF(int i) {
        InterfaceC20796216Jh interfaceC20796216Jh = this.o;
        if (interfaceC20796216Jh != null && this.k == i) {
            interfaceC20796216Jh.LJFF(this.a);
        }
    }

    @Override // X.InterfaceC20795916Je
    public final void LJIIJ(String str) {
        if (str == null) {
            return;
        }
        this.c.setHint(str);
    }

    @Override // X.InterfaceC20796216Jh
    public final void LJIILL(int i) {
        InterfaceC20796216Jh interfaceC20796216Jh = this.o;
        if (interfaceC20796216Jh != null && this.k == i) {
            interfaceC20796216Jh.LJIILL(this.a);
        }
    }

    @Override // X.InterfaceC20796216Jh
    public final void LJIJ(int i) {
        InterfaceC20796216Jh interfaceC20796216Jh = this.o;
        if (interfaceC20796216Jh != null && this.k == i) {
            interfaceC20796216Jh.LJIJ(this.a);
        }
    }

    @Override // X.C16K1
    public final void LIZLLL(boolean z) {
        this.h = this.c.getText();
        C20796416Jj c20796416Jj = this.g.get(this.k);
        if (c20796416Jj != null) {
            c20796416Jj.LJ(this.h, z);
        }
    }

    @Override // X.InterfaceC20795916Je
    public final void LJII(List<Integer> scopes) {
        Intrinsics.checkNotNullParameter(scopes, "scopes");
        boolean z = true;
        if (scopes.size() <= 1) {
            z = false;
        }
        C0OEW c0oew = InterfaceC20795916Je.s1;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int i = this.k;
        c0oew.getClass();
        this.c.LIZIZ(C0OEW.LIZ(context, i, scopes), z);
    }

    @Override // X.InterfaceC20795916Je
    public final void LJIIL(PoiListBanner poiListBanner) {
        PoiSearchDialogParams poiSearchDialogParams;
        String creationId;
        if (!this.n && (poiSearchDialogParams = this.j) != null && poiSearchDialogParams.isFromPublishView() && poiListBanner != null) {
            PoiListBannerView poiListBannerView = this.e;
            SearchTab searchTab = SearchTab.Store;
            PoiSearchDialogParams poiSearchDialogParams2 = this.j;
            if (poiSearchDialogParams2 != null) {
                creationId = poiSearchDialogParams2.getCreationId();
            } else {
                creationId = null;
            }
            poiListBannerView.D1(poiListBanner, searchTab, creationId);
            this.e.setVisibility(0);
            this.n = true;
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.sea.sto.PoiStoreSearchLayoutContainerView", "com_ss_android_ugc_aweme_poi_search_store_PoiStoreSearchLayoutContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20795716Jc(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 1;
        this.b = new C1EPU(SearchTab.Store);
        this.g = new SparseArray<>();
        this.h = "";
        this.i = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d28bb, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t_d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t_g);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (PoiSearchBarView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t_e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (PoiListBannerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t_f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (PoiPunishmentBannerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }

    @Override // X.InterfaceC20795916Je
    public final void LJIILIIL(LifeGovernNotice lifeGovernNotice) {
        String creationId;
        if (lifeGovernNotice == null) {
            return;
        }
        PoiPunishmentBannerView poiPunishmentBannerView = this.f;
        SearchTab tab = SearchTab.Store;
        PoiSearchDialogParams poiSearchDialogParams = this.j;
        if (poiSearchDialogParams != null) {
            creationId = poiSearchDialogParams.getCreationId();
        } else {
            creationId = null;
        }
        poiPunishmentBannerView.getClass();
        Intrinsics.checkNotNullParameter(tab, "tab");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(poiPunishmentBannerView.b, new ACListenerS2S1200000_4(poiPunishmentBannerView, lifeGovernNotice, creationId, 6));
        DmtTextView dmtTextView = poiPunishmentBannerView.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(lifeGovernNotice.getPunishEndTime());
        sb.append("前发布的视频无佣金收益");
        dmtTextView.setText(StringBuilderCache.release(sb));
        this.f.setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILJJIL(int r6) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.poi.search.utils.PoiSearchDialogParams r4 = r5.j
            r3 = 0
            if (r4 == 0) goto L47
            r5.k = r6
            android.widget.FrameLayout r0 = r5.d
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(r0)
            android.util.SparseArray<X.16Jj> r0 = r5.g
            java.lang.Object r2 = r0.get(r6)
            X.16Jj r2 = (X.C20796416Jj) r2
            if (r2 != 0) goto L33
            if (r6 == 0) goto L48
            r1 = 2
            if (r6 != r1) goto L47
            X.16Jj r2 = new X.16Jj
            android.content.Context r0 = r5.getContext()
            r2.<init>(r0, r4, r1, r5)
        L24:
            r2.setHideImmListener(r5)
            r2.setOnItemClickListener(r5)
            android.util.SparseArray<X.16Jj> r0 = r5.g
            r0.put(r6, r2)
            r2.setFmpEventListener(r5)
            r3 = 1
        L33:
            android.widget.FrameLayout r0 = r5.d
            r0.addView(r2)
            X.1EPU r1 = r5.b
            r2.e = r1
            X.161S r0 = r2.c
            if (r0 == 0) goto L47
            r0.D = r1
            if (r1 == 0) goto L47
            r1.LIZIZ(r0)
        L47:
            return r3
        L48:
            X.16Jj r2 = new X.16Jj
            android.content.Context r0 = r5.getContext()
            r2.<init>(r0, r4, r3, r5)
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20795716Jc.LJIILJJIL(int):boolean");
    }

    @Override // X.C08NB
    public final void LJIIIIZZ(PoiStruct poiStruct) {
        boolean z;
        String str;
        PoiSearchDialogParams poiSearchDialogParams;
        PoiCpsInfo alreadySelectPoiCpsInfo;
        String creationId;
        this.l = poiStruct;
        if (poiStruct != null) {
            poiStruct.put("keyword", this.h);
            PoiSearchDialogParams poiSearchDialogParams2 = this.j;
            String alreadySelectPoiId = null;
            if (poiSearchDialogParams2 != null) {
                alreadySelectPoiId = poiSearchDialogParams2.getAlreadySelectPoiId();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(poiStruct.videoSpuLynxUrl);
            sb.append("&enter_from=poi_choose_list_page");
            String strRelease = StringBuilderCache.release(sb);
            PoiSearchDialogParams poiSearchDialogParams3 = this.j;
            if (poiSearchDialogParams3 != null && (creationId = poiSearchDialogParams3.getCreationId()) != null && C041T.LIZ(creationId)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("&creation_id=");
                sb2.append(creationId);
                strRelease = StringBuilderCache.release(sb2);
            }
            if (alreadySelectPoiId != null && Intrinsics.areEqual(alreadySelectPoiId, poiStruct.poiId) && (poiSearchDialogParams = this.j) != null && (alreadySelectPoiCpsInfo = poiSearchDialogParams.getAlreadySelectPoiCpsInfo()) != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append("&cps_info=");
                sb3.append(alreadySelectPoiCpsInfo.getValue());
                sb3.append("&poi_content_extra=");
                sb3.append(alreadySelectPoiCpsInfo.getPoiExtraContent());
                strRelease = StringBuilderCache.release(sb3);
            }
            String str2 = poiStruct.searchRightConf;
            if ((str2 == null || str2.length() == 0) && poiStruct.spuCount > 0) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strRelease);
                sb4.append("&abForRakeBack=");
                sb4.append(C161U.LIZ ? 1 : 0);
                strRelease = StringBuilderCache.release(sb4);
            }
            SmartRouter.buildRoute(getContext(), strRelease).open();
            String str3 = poiStruct.poiId;
            if (str3 == null) {
                str3 = "";
            }
            SearchTab searchTab = SearchTab.Store;
            if (poiStruct.spuCount > 0 && ((str = poiStruct.searchRightConf) == null || str.length() == 0)) {
                z = true;
            } else {
                z = false;
            }
            C16JS c16js = new C16JS(str3, searchTab, true, z, poiStruct.isCps, C041T.LIZ(poiStruct.searchRightConf));
            C1002310c54.LIZLLL(c16js.LIZ, c16js.toJson());
        }
    }

    @Override // X.C08NB
    public final void LJIIJJI(int i, PoiStruct poiStruct) throws JSONException {
        boolean z;
        String str;
        if (poiStruct == null) {
            return;
        }
        poiStruct.put("keyword", this.h);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("primary_recommend_product_type", 1);
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "toString(...)");
        SearchTab searchTab = SearchTab.Store;
        searchTab.getValue();
        EventBusWrapper.post(new C16JU(poiStruct));
        String str2 = poiStruct.poiId;
        if (str2 == null) {
            str2 = "";
        }
        if (poiStruct.spuCount > 0 && ((str = poiStruct.searchRightConf) == null || str.length() == 0)) {
            z = true;
        } else {
            z = false;
        }
        C16JS c16js = new C16JS(str2, searchTab, false, z, poiStruct.isCps, C041T.LIZ(poiStruct.searchRightConf));
        C1002310c54.LIZLLL(c16js.LIZ, c16js.toJson());
    }
}
