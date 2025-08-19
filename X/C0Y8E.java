package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.JavaOnlyMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoHolder;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.xsearch.horizontal.SearchVideoHorizontalViewHolder;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Y8E, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y8E extends FrameLayout implements InterfaceC889180Ynh {
    public final SearchVideoHorizontalViewHolder a;
    public Disposable b;
    public boolean c;
    public boolean d;

    @Override // X.InterfaceC889180Ynh
    public final InterfaceC873680Y9b LJIIJ() {
        return this.a.s2();
    }

    public final JSONObject getCustomInfo() {
        return C2291071EfG.LIZIZ("search-horizontallist", null);
    }

    @Override // X.InterfaceC889180Ynh
    public final ScrollStateObserver n2() {
        return this.a.s2().n2();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Disposable disposable;
        super.onDetachedFromWindow();
        Disposable disposable2 = this.b;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.b) != null) {
            disposable.dispose();
        }
        this.d = false;
        this.c = false;
    }

    public final void LIZ(int i) {
        SearchVideoHorizontalViewHolder searchVideoHorizontalViewHolder = this.a;
        searchVideoHorizontalViewHolder.u2().l = i;
        searchVideoHorizontalViewHolder.LJJJIL().LJIIZILJ = i;
        C0Y8U c0y8uS2 = searchVideoHorizontalViewHolder.s2();
        Intrinsics.checkNotNull(c0y8uS2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoHolder");
        ((SearchMultiVideoHolder) c0y8uS2).setRank(i);
        this.d = true;
    }

    public final void setSessionIdFromLynx(int i) {
        SearchVideoHorizontalViewHolder searchVideoHorizontalViewHolder = this.a;
        searchVideoHorizontalViewHolder.o = i;
        if (searchVideoHorizontalViewHolder.n) {
            C873210Y7g c873210Y7gU2 = searchVideoHorizontalViewHolder.u2();
            c873210Y7gU2.f2536m = i;
            c873210Y7gU2.n.l = i;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Y8E(Context context) {
        InterfaceC872300Y3t interfaceC872300Y3t;
        a0 a0Var;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C0Y11 c0y11 = null;
        C0YSS c0yssLIZ = C1220080hkJ.LIZ(this);
        int i = SearchVideoHorizontalViewHolder.p;
        if (c0yssLIZ != null) {
            interfaceC872300Y3t = c0yssLIZ.LIZIZ;
            a0Var = c0yssLIZ.LIZ;
            c0y11 = c0yssLIZ.LIZJ;
        } else {
            interfaceC872300Y3t = null;
            a0Var = null;
        }
        SearchVideoHorizontalViewHolder searchVideoHorizontalViewHolder = new SearchVideoHorizontalViewHolder(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d3256, this), interfaceC872300Y3t, c0y11, a0Var);
        this.a = searchVideoHorizontalViewHolder;
        ItemMobParam.LJLIL.getClass();
        searchVideoHorizontalViewHolder.LJJII(new ItemMobParam());
        addView(searchVideoHorizontalViewHolder.itemView);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.hor1.SearchVideoHorizontalList", "com_ss_android_ugc_aweme_xsearch_horizontal_SearchVideoHorizontalList_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final JavaOnlyMap LIZIZ(JavaOnlyMap javaOnlyMap) {
        for (Map.Entry<String, Object> entry : javaOnlyMap.entrySet()) {
            if (entry.getValue() instanceof JavaOnlyMap) {
                Object value = entry.getValue();
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.lynx.react.bridge.JavaOnlyMap");
                JavaOnlyMap javaOnlyMap2 = (JavaOnlyMap) value;
                if (javaOnlyMap2.containsKey("__lynx_val__")) {
                    javaOnlyMap.put(entry.getKey(), javaOnlyMap2.get("__lynx_val__"));
                } else {
                    String key = entry.getKey();
                    LIZIZ(javaOnlyMap2);
                    javaOnlyMap.put(key, javaOnlyMap2);
                }
            } else {
                javaOnlyMap.put(entry.getKey(), entry.getValue());
            }
        }
        return javaOnlyMap;
    }
}
