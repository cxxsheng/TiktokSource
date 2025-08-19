package X;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletContextManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.popviewmanager.PopViewState;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.PoiPopupCouponConfig;
import com.ss.android.ugc.aweme.discover.model.SearchPopInfo;
import com.ss.android.ugc.aweme.framework.ITabFeed;
import com.ss.android.ugc.aweme.framework.pop.mix.GeneralSearchTrigger;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.mob.pop.SearchPopDismissEvent;
import com.ss.android.ugc.aweme.search.mob.pop.SearchPopShowEvent;
import com.ss.android.ugc.aweme.search.mob.pop.SearchPopShowFailedEvent;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16cO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20854516cO extends SimpleCustomPopViewTask {
    public final String a;
    public final Trigger b;
    public final Lazy c;
    public final Lazy d;
    public PoiPopupCouponConfig e;
    public final int f;
    public C16GU g;
    public String h;
    public int i;
    public final C20854616cP j;
    public final C20854716cQ k;
    public final C20854816cR l;

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    public final SearchPopInfo LJFF() {
        return (SearchPopInfo) this.c.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.16cP] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.16cQ] */
    public C20854516cO(GeneralSearchTrigger trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.a = "poi_pop_coupon";
        this.b = trigger;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 214));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(566));
        this.f = hashCode();
        this.j = new InterfaceC1508510pFW() { // from class: X.16cP
            @Override // X.InterfaceC1508510pFW
            public final void onLoadSuccess() {
            }

            @Override // X.InterfaceC1508510pFW
            public final boolean LIZ() {
                C20854516cO c20854516cO = this.LIZ;
                c20854516cO.i = 1;
                C16GU c16gu = c20854516cO.g;
                if (c16gu != null) {
                    String str = c20854516cO.h;
                    if (c16gu.b || !Intrinsics.areEqual(c16gu.a, str)) {
                        return false;
                    }
                }
                return true;
            }

            @Override // X.InterfaceC1508510pFW
            public final void onClose() {
                String popName;
                C20854516cO c20854516cO = this.LIZ;
                C856600XcF stateWrapper = c20854516cO.getStateWrapper();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("popName=");
                SearchPopInfo searchPopInfoLJFF = this.LIZ.LJFF();
                if (searchPopInfoLJFF != null) {
                    popName = searchPopInfoLJFF.getPopName();
                } else {
                    popName = null;
                }
                sb.append(popName);
                sb.append(": popupLife onClose");
                String strRelease = StringBuilderCache.release(sb);
                c20854516cO.i = 4;
                C1181120gjT.LIZ("SearchPopupManager_onDismissed", strRelease);
                stateWrapper.LIZIZ();
            }

            @Override // X.InterfaceC1508510pFW
            public final void onOpen() {
                String popName;
                C20854516cO c20854516cO = this.LIZ;
                C856600XcF stateWrapper = c20854516cO.getStateWrapper();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("popName=");
                SearchPopInfo searchPopInfoLJFF = this.LIZ.LJFF();
                String popName2 = null;
                if (searchPopInfoLJFF != null) {
                    popName = searchPopInfoLJFF.getPopName();
                } else {
                    popName = null;
                }
                sb.append(popName);
                sb.append(": popupLife onOpen");
                String strRelease = StringBuilderCache.release(sb);
                c20854516cO.i = 2;
                C1181120gjT.LIZ("SearchPopupManager_onShowed", strRelease);
                stateWrapper.LJ();
                SearchPopShowEvent searchPopShowEvent = new SearchPopShowEvent();
                String trigger2 = c20854516cO.b.getTag();
                Intrinsics.checkNotNullParameter(trigger2, "trigger");
                searchPopShowEvent.LJJI("trigger", trigger2);
                SearchPopInfo searchPopInfoLJFF2 = c20854516cO.LJFF();
                if (searchPopInfoLJFF2 != null) {
                    popName2 = searchPopInfoLJFF2.getPopName();
                }
                searchPopShowEvent.LJJI("pop_name", popName2);
                searchPopShowEvent.post();
            }

            @Override // X.InterfaceC1508510pFW
            public final void onFailed(String str) {
                String popName;
                C20854516cO c20854516cO = this.LIZ;
                C856600XcF stateWrapper = c20854516cO.getStateWrapper();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("popName=");
                SearchPopInfo searchPopInfoLJFF = this.LIZ.LJFF();
                if (searchPopInfoLJFF != null) {
                    popName = searchPopInfoLJFF.getPopName();
                } else {
                    popName = null;
                }
                sb.append(popName);
                sb.append(": popupLife onFailed, ");
                sb.append(str);
                c20854516cO.LJI(stateWrapper, StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1508510pFW
            public final void onLoadFailed(Throwable throwable) {
                String popName;
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                C20854516cO c20854516cO = this.LIZ;
                C856600XcF stateWrapper = c20854516cO.getStateWrapper();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("popName=");
                SearchPopInfo searchPopInfoLJFF = this.LIZ.LJFF();
                if (searchPopInfoLJFF != null) {
                    popName = searchPopInfoLJFF.getPopName();
                } else {
                    popName = null;
                }
                sb.append(popName);
                sb.append(": popupLife onLoadFailed, ");
                sb.append(throwable);
                c20854516cO.LJI(stateWrapper, StringBuilderCache.release(sb));
            }
        };
        this.k = new IBulletLifeCycle.Base() { // from class: X.16cQ
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLifeCycle
            public final void onBulletViewRelease() {
                String popName;
                C20854516cO c20854516cO = this.a;
                if (c20854516cO.i >= 1) {
                    return;
                }
                C856600XcF stateWrapper = c20854516cO.getStateWrapper();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("popName=");
                SearchPopInfo searchPopInfoLJFF = this.a.LJFF();
                if (searchPopInfoLJFF != null) {
                    popName = searchPopInfoLJFF.getPopName();
                } else {
                    popName = null;
                }
                sb.append(popName);
                sb.append(": bulletLifeCycle onBulletViewRelease");
                c20854516cO.LJI(stateWrapper, StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) {
                String popName;
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                C20854516cO c20854516cO = this.a;
                if (c20854516cO.i >= 1) {
                    return;
                }
                C856600XcF stateWrapper = c20854516cO.getStateWrapper();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("popName=");
                SearchPopInfo searchPopInfoLJFF = this.a.LJFF();
                if (searchPopInfoLJFF != null) {
                    popName = searchPopInfoLJFF.getPopName();
                } else {
                    popName = null;
                }
                sb.append(popName);
                sb.append(": bulletLifeCycle onLoadFail, ");
                sb.append(e);
                c20854516cO.LJI(stateWrapper, StringBuilderCache.release(sb));
            }
        };
        this.l = new C20854816cR(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0088  */
    @Override // X.InterfaceC1022400cbT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean canShowBySync(X.C112J r10) {
        /*
            r9 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            com.ss.android.ugc.aweme.discover.model.SearchPopInfo r0 = r9.LJFF()
            r8 = 0
            if (r0 != 0) goto Ld
            return r8
        Ld:
            com.ss.android.ugc.aweme.discover.model.SearchPopInfo r0 = r9.LJFF()
            r5 = 0
            if (r0 == 0) goto L7d
            java.util.Map r1 = r0.getExtra()
            if (r1 == 0) goto L7d
            java.lang.String r0 = "schema"
            java.lang.Object r7 = r1.get(r0)     // Catch: java.lang.Throwable -> L3e
            boolean r0 = r7 instanceof java.lang.String     // Catch: java.lang.Throwable -> L3e
            if (r0 == 0) goto L27
            java.lang.String r7 = (java.lang.String) r7     // Catch: java.lang.Throwable -> L3e
            goto L28
        L27:
            r7 = r5
        L28:
            java.lang.String r0 = "coupon_data"
            java.lang.Object r6 = r1.get(r0)     // Catch: java.lang.Throwable -> L42
            boolean r0 = r6 instanceof java.util.Map     // Catch: java.lang.Throwable -> L42
            if (r0 == 0) goto L35
            java.util.Map r6 = (java.util.Map) r6     // Catch: java.lang.Throwable -> L42
            goto L36
        L35:
            r6 = r5
        L36:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L3c
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L3c
            goto L56
        L3c:
            r4 = move-exception
            goto L44
        L3e:
            r4 = move-exception
            r6 = r5
            r7 = r5
            goto L44
        L42:
            r4 = move-exception
            r6 = r5
        L44:
            java.lang.String r3 = "c.s.a.u.aw.fra1.pop2.ta.poi115"
            java.lang.String r2 = "cansbsy"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L56:
            kotlin.Result r0 = kotlin.Result.m1865boximpl(r0)
            r1 = 1
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r0.m1875unboximpl()
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r0)
            if (r0 != r1) goto L7d
            if (r7 == 0) goto L7d
            int r0 = r7.length()
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.discover.model.PoiPopupCouponConfig r0 = new com.ss.android.ugc.aweme.discover.model.PoiPopupCouponConfig
            r0.<init>()
            r0.setSchema(r7)
            r0.setCouponData(r6)
            r9.e = r0
            return r1
        L7d:
            com.ss.android.ugc.aweme.search.mob.pop.SearchPopShowFailedEvent r2 = new com.ss.android.ugc.aweme.search.mob.pop.SearchPopShowFailedEvent
            r2.<init>()
            com.ss.android.ugc.aweme.discover.model.SearchPopInfo r0 = r9.LJFF()
            if (r0 == 0) goto L8c
            java.lang.String r5 = r0.getPopName()
        L8c:
            java.lang.String r0 = "pop_name"
            r2.LJJI(r0, r5)
            com.bytedance.ies.popviewmanager.Trigger r0 = r9.b
            java.lang.String r0 = r0.getTag()
            r2.LJJJJI(r0)
            java.lang.String r1 = "error_msg"
            java.lang.String r0 = "schema is empty"
            r2.LJJI(r1, r0)
            r2.post()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20854516cO.canShowBySync(X.112J):boolean");
    }

    public final void LJI(C856600XcF c856600XcF, String str) {
        String popName;
        this.i = 3;
        C1181120gjT.LIZ("SearchPopupManager_onFailed", str);
        c856600XcF.LIZJ();
        SearchPopShowFailedEvent searchPopShowFailedEvent = new SearchPopShowFailedEvent();
        SearchPopInfo searchPopInfoLJFF = LJFF();
        if (searchPopInfoLJFF != null) {
            popName = searchPopInfoLJFF.getPopName();
        } else {
            popName = null;
        }
        searchPopShowFailedEvent.LJJI("pop_name", popName);
        searchPopShowFailedEvent.LJJJJI(this.b.getTag());
        searchPopShowFailedEvent.LJJI("error_msg", str);
        searchPopShowFailedEvent.post();
    }

    @Override // X.AbstractC856610XcG
    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        PopViewState popViewState = PopViewState.ON_DISMISSED;
        if (toState == popViewState || toState == PopViewState.ON_FAILED || toState == PopViewState.ON_IGNORED) {
            C1508490pFU.LIZ.remove(Integer.valueOf(this.f));
        }
        String popName = null;
        if (toState == popViewState) {
            SearchPopDismissEvent searchPopDismissEvent = new SearchPopDismissEvent();
            SearchPopInfo searchPopInfoLJFF = LJFF();
            if (searchPopInfoLJFF != null) {
                popName = searchPopInfoLJFF.getPopName();
            }
            searchPopDismissEvent.LJJI("pop_name", popName);
            String trigger = this.b.getTag();
            Intrinsics.checkNotNullParameter(trigger, "trigger");
            searchPopDismissEvent.LJJI("trigger", trigger);
            searchPopDismissEvent.post();
            return;
        }
        if (toState != PopViewState.ON_IGNORED) {
            return;
        }
        SearchPopShowFailedEvent searchPopShowFailedEvent = new SearchPopShowFailedEvent();
        SearchPopInfo searchPopInfoLJFF2 = LJFF();
        if (searchPopInfoLJFF2 != null) {
            popName = searchPopInfoLJFF2.getPopName();
        }
        searchPopShowFailedEvent.LJJI("pop_name", popName);
        searchPopShowFailedEvent.LJJJJI(this.b.getTag());
        searchPopShowFailedEvent.LJJI("error_msg", "ignored");
        searchPopShowFailedEvent.post();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        String str;
        String str2;
        String reportUrl;
        BulletCardView bulletCardView;
        TabFeedModel tabFeedModelIg;
        String popName;
        String popName2;
        String popName3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        Fragment fragmentLJ = context.LJ();
        if (fragmentLJ == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("popName=");
            SearchPopInfo searchPopInfoLJFF = LJFF();
            if (searchPopInfoLJFF != null) {
                popName3 = searchPopInfoLJFF.getPopName();
            } else {
                popName3 = null;
            }
            sb.append(popName3);
            sb.append(": showPopView, fragment == null");
            LJI(wrapper, StringBuilderCache.release(sb));
            return;
        }
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("popName=");
            SearchPopInfo searchPopInfoLJFF2 = LJFF();
            if (searchPopInfoLJFF2 != null) {
                popName2 = searchPopInfoLJFF2.getPopName();
            } else {
                popName2 = null;
            }
            sb2.append(popName2);
            sb2.append(": showPopView, activity == null");
            LJI(wrapper, StringBuilderCache.release(sb2));
            return;
        }
        PoiPopupCouponConfig poiPopupCouponConfig = this.e;
        if (poiPopupCouponConfig == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("popName=");
            SearchPopInfo searchPopInfoLJFF3 = LJFF();
            if (searchPopInfoLJFF3 != null) {
                popName = searchPopInfoLJFF3.getPopName();
            } else {
                popName = null;
            }
            sb3.append(popName);
            sb3.append(": showPopView, poiPopupCouponConfig == null");
            LJI(wrapper, StringBuilderCache.release(sb3));
            return;
        }
        if ((fragmentLJ instanceof ITabFeed) && (tabFeedModelIg = ((ITabFeed) fragmentLJ).Ig()) != null) {
            str = tabFeedModelIg.tabType;
        } else {
            str = null;
        }
        this.h = str;
        C880420YYz c880420YYzLIZ = C880410YYy.LIZ(fragmentLJ);
        if (c880420YYzLIZ != null) {
            str2 = c880420YYzLIZ.a;
        } else {
            str2 = null;
        }
        int i = this.f;
        C20854616cP lifeEventCallback = this.j;
        Intrinsics.checkNotNullParameter(lifeEventCallback, "lifeEventCallback");
        C1508490pFU.LIZ.put(Integer.valueOf(i), new WeakReference<>(lifeEventCallback));
        C16GU c16gu = (C16GU) ViewModelProviders.of(fragmentActivityLIZJ).get(C16GU.class);
        this.g = c16gu;
        SearchPopInfo searchPopInfoLJFF4 = LJFF();
        if (searchPopInfoLJFF4 != null) {
            reportUrl = searchPopInfoLJFF4.getReportUrl();
        } else {
            reportUrl = null;
        }
        Integer numValueOf = Integer.valueOf(this.f);
        C20854716cQ c20854716cQ = this.k;
        C20854816cR c20854816cR = this.l;
        c16gu.getClass();
        String schema = poiPopupCouponConfig.getSchema();
        if (schema != null && schema.length() != 0) {
            Uri uri = Uri.parse(schema);
            Map<String, Object> couponData = poiPopupCouponConfig.getCouponData();
            if (couponData == null) {
                if (c20854816cR != null) {
                    c20854816cR.LIZ("couponConfig null");
                    return;
                }
                return;
            }
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("couponData", couponData), TuplesKt.to("logParams", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_id", str2), TuplesKt.to("entry_type", "2001"))), TuplesKt.to("report_url", reportUrl), TuplesKt.to("pop_id", numValueOf));
            if (str == null) {
                str = "default_type";
            }
            if (c16gu.b) {
                if (c20854816cR == null) {
                    return;
                }
                c20854816cR.LIZ("isInIntermediatePage = true");
                return;
            }
            if (!Intrinsics.areEqual(c16gu.a, str)) {
                if (c20854816cR == null) {
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("currentType[");
                sb4.append(c16gu.a);
                sb4.append("] != type[");
                sb4.append(str);
                sb4.append(']');
                c20854816cR.LIZ(StringBuilderCache.release(sb4));
                return;
            }
            Map<String, WeakReference<BulletCardView>> map = C16GU.c;
            Reference reference = (Reference) ((LinkedHashMap) map).get(str);
            if (reference == null || (bulletCardView = (BulletCardView) reference.get()) == null) {
                bulletCardView = new BulletCardView(fragmentActivityLIZJ, null, 0);
                map.put(str, new WeakReference<>(bulletCardView));
            }
            BulletContextManager companion = BulletContextManager.Companion.getInstance();
            String bid = bulletCardView.getBid();
            Intrinsics.checkNotNull(uri);
            BulletContext orCreateContext = companion.getOrCreateContext(bid, uri, null, false, null);
            orCreateContext.getContainerContext().setGlobalProps(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("couponModalNewUser", mapMutableMapOf)));
            bulletCardView.loadUri(uri, null, orCreateContext, null, c20854716cQ);
            return;
        }
        if (c20854816cR == null) {
            return;
        }
        c20854816cR.LIZ("schema empty");
    }
}
