package X;

import Y.ACallableS121S0200000_26;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchTransferCommunicationExperiment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gQ7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1169120gQ7 implements Observer<C1167880gO7> {
    public final BulletWrapperView a;
    public final FragmentActivity b;
    public final SearchIntermediateViewModel c;
    public final long d;
    public boolean e;
    public final List<InterfaceC1169330gQS> f;
    public boolean g;

    @Subscribe
    public final void onH5ComponentDidMount(C1169380gQX event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        NextLiveData<C1167880gO7> nextLiveData = SearchAdvanceNetRequestPresenter.LIZ;
        C1167880gO7 value = nextLiveData.getValue();
        if (value == null) {
            nextLiveData.observe(this.b, this);
        } else {
            onChanged(value);
        }
        C1167880gO7 value2 = C1167280gN9.LIZLLL.getValue();
        if (value2 == null) {
            C1167280gN9.LIZLLL.observe(this.b, this);
        } else {
            onChanged(value2);
        }
        Iterator it = ((ArrayList) this.f).iterator();
        while (it.hasNext()) {
            ((InterfaceC1169330gQS) it.next()).LIZ();
        }
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void onChanged(C1167880gO7 c1167880gO7) throws JSONException {
        BulletContainerView bulletContainerView;
        BulletContainerView bulletContainerView2;
        if (c1167880gO7 == null) {
            return;
        }
        try {
            SearchAdvanceNetRequestPresenter.ResultType resultType = c1167880gO7.LIZLLL;
            if (resultType == SearchAdvanceNetRequestPresenter.ResultType.GUESS_WORDS) {
                if ((!SearchTransferCommunicationExperiment.LIZ() || !this.e) && !C1168620gPJ.LIZ(this.b)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("code", c1167880gO7.LIZ);
                    jSONObject.put("response", c1167880gO7.LIZIZ);
                    C1168500gP7.LJ(jSONObject, C1168140gOX.LJIJI(this.b).a, c1167880gO7);
                    BulletWrapperView bulletWrapperView = this.a;
                    if (bulletWrapperView != null && (bulletContainerView2 = bulletWrapperView.getBulletContainerView()) != null) {
                        bulletContainerView2.onEvent(new C1169290gQO("postGuessSearchData", jSONObject));
                    }
                }
                Task.callInBackground(new ACallableS121S0200000_26(c1167880gO7, this, 3));
                return;
            }
            if (resultType == SearchAdvanceNetRequestPresenter.ResultType.HISTORY_WORD_WITH_LIVE) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("code", c1167880gO7.LIZ);
                jSONObject2.put("response", c1167880gO7.LIZIZ);
                BulletWrapperView bulletWrapperView2 = this.a;
                if (bulletWrapperView2 != null && (bulletContainerView = bulletWrapperView2.getBulletContainerView()) != null) {
                    bulletContainerView.onEvent(new C1169290gQO("postHistoryExtraInfo", jSONObject2));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea.j.sea151", "ocha1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x001c A[PHI: r1
      0x001c: PHI (r1v8 java.lang.String) = (r1v1 java.lang.String), (r1v9 java.lang.String) binds: [B:7:0x001a, B:5:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onComponentLoaded(X.C1169310gQQ r5) throws org.json.JSONException {
        /*
            r4 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            org.json.JSONObject r1 = r5.LIZ
            java.lang.String r0 = "data"
            org.json.JSONObject r3 = r1.optJSONObject(r0)
            java.lang.String r2 = ""
            if (r3 == 0) goto L19
            java.lang.String r0 = "containerID"
            java.lang.String r1 = r3.optString(r0)
            if (r1 != 0) goto L1c
        L19:
            r1 = r2
            if (r3 == 0) goto L25
        L1c:
            java.lang.String r0 = "compName"
            java.lang.String r0 = r3.optString(r0)
            if (r0 == 0) goto L25
            r2 = r0
        L25:
            com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView r0 = r4.a
            if (r0 == 0) goto Lc4
            com.bytedance.ies.bullet.ui.common.BulletContainerView r0 = r0.getBulletContainerView()
            if (r0 == 0) goto Lc4
            java.lang.String r0 = r0.getSessionId()
        L33:
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto Lc7
            int r1 = r2.hashCode()
            r0 = 910705936(0x36484510, float:2.9842522E-6)
            if (r1 == r0) goto La8
            r0 = 926934164(0x373fe494, float:1.1437707E-5)
            if (r1 == r0) goto L8a
            r0 = 1135889394(0x43b44bf2, float:360.59332)
            if (r1 != r0) goto L6a
            java.lang.String r0 = "poi_toast"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L6a
            r1 = 1
            r4.g = r1
            com.ss.android.ugc.aweme.helper.MiddlePageStatus r0 = X.C1178660gfV.LIZ
            androidx.fragment.app.FragmentActivity r0 = r4.b
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = X.C1168140gOX.LJIJJLI(r0)
            boolean r0 = X.C1178660gfV.LIZ(r0)
            if (r0 == 0) goto L82
            com.ss.android.ugc.aweme.helper.MiddlePageStatus r0 = com.ss.android.ugc.aweme.helper.MiddlePageStatus.COMPONENT_LOADED
            X.C1178660gfV.LIZJ(r0)
        L6a:
            java.util.List<X.0gQS> r0 = r4.f
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        L72:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lc7
            java.lang.Object r0 = r1.next()
            X.0gQS r0 = (X.InterfaceC1169330gQS) r0
            r0.LIZ()
            goto L72
        L82:
            java.lang.String r0 = X.C1169150gQA.LIZIZ
            if (r0 == 0) goto L6a
            X.C1169150gQA.LIZ(r0, r1)
            goto L6a
        L8a:
            java.lang.String r0 = "history"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<X.0gO7> r0 = X.C1167280gN9.LIZLLL
            java.lang.Object r0 = r0.getValue()
            X.0gO7 r0 = (X.C1167880gO7) r0
            if (r0 != 0) goto La4
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<X.0gO7> r1 = X.C1167280gN9.LIZLLL
            androidx.fragment.app.FragmentActivity r0 = r4.b
            r1.observe(r0, r4)
            goto L6a
        La4:
            r4.onChanged(r0)
            goto L6a
        La8:
            java.lang.String r0 = "guess_search"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<X.0gO7> r1 = com.ss.android.ugc.aweme.discover.presenter.SearchAdvanceNetRequestPresenter.LIZ
            java.lang.Object r0 = r1.getValue()
            X.0gO7 r0 = (X.C1167880gO7) r0
            if (r0 != 0) goto Lc0
            androidx.fragment.app.FragmentActivity r0 = r4.b
            r1.observe(r0, r4)
            goto L6a
        Lc0:
            r4.onChanged(r0)
            goto L6a
        Lc4:
            r0 = 0
            goto L33
        Lc7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1169120gQ7.onComponentLoaded(X.0gQQ):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPushPoiToastEvent(com.ss.android.ugc.aweme.search.event.PushSearchPoiToastEvent r8) throws org.json.JSONException {
        /*
            r7 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView r0 = r7.a
            r6 = 0
            if (r0 == 0) goto L3a
            com.bytedance.ies.bullet.ui.common.BulletContainerView r3 = r0.getBulletContainerView()
        Le:
            com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel r0 = r7.c
            if (r0 == 0) goto L38
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData r0 = r0.yl1()
            if (r0 == 0) goto L38
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L38
            int r0 = r0.intValue()
            r1 = 1
            if (r0 != r1) goto L38
        L27:
            androidx.fragment.app.FragmentActivity r0 = r7.b
            X.0gIs r0 = X.C1168140gOX.LJIJI(r0)
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r5 = r0.a
            if (r3 == 0) goto L86
            boolean r0 = r7.g
            if (r0 == 0) goto L86
            if (r1 == 0) goto L86
            goto L3c
        L38:
            r1 = 0
            goto L27
        L3a:
            r3 = r6
            goto Le
        L3c:
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L6a
            java.lang.String r0 = r8.LIZ     // Catch: java.lang.Exception -> L6a
            r1.<init>(r0)     // Catch: java.lang.Exception -> L6a
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r0 = "response"
            r2.put(r0, r1)
            boolean r1 = r8.LIZIZ
            java.lang.String r0 = "fromCache"
            r2.put(r0, r1)
            X.0gQO r1 = new X.0gQO
            java.lang.String r0 = "postPoiToastData"
            r1.<init>(r0, r2)
            r3.onEvent(r1)
            boolean r0 = X.C1178660gfV.LIZ(r5)
            if (r0 == 0) goto L67
            X.C1178660gfV.LIZJ = r6
            return
        L67:
            X.C1169150gQA.LIZIZ = r6
            return
        L6a:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.d.ui.sea.j.sea151"
            java.lang.String r2 = "opuspoitoae"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            boolean r0 = r8.LIZIZ
            if (r0 == 0) goto L82
            boolean r0 = X.C1178660gfV.LIZ(r5)
            if (r0 == 0) goto L83
            X.C1178660gfV.LIZJ = r6
        L82:
            return
        L83:
            X.C1169150gQA.LIZIZ = r6
            return
        L86:
            boolean r0 = X.C1178660gfV.LIZ(r5)
            if (r0 != 0) goto L91
            java.lang.String r0 = r8.LIZ
            X.C1169150gQA.LIZIZ(r0)
        L91:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1169120gQ7.onPushPoiToastEvent(com.ss.android.ugc.aweme.search.event.PushSearchPoiToastEvent):void");
    }

    public C1169120gQ7(BulletWrapperView bulletWrapperView, FragmentActivity owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.a = bulletWrapperView;
        this.b = owner;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.d = jCurrentTimeMillis;
        EventBusWrapper.register(this);
        ((ArrayList) C1169150gQA.LIZ).add(Long.valueOf(jCurrentTimeMillis));
        SearchIntermediateViewModel.Companion.getClass();
        this.c = SearchIntermediateViewModel.Companion.LIZIZ(owner);
        this.f = new ArrayList();
    }
}
