package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.partshow.mob.SearchPartShowCompleteShowMobEvent;
import com.ss.android.ugc.aweme.partshow.widget.AnimationType;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowLayout;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowScrollHelper;
import com.ss.android.ugc.aweme.search.activity.SearchPartShowResultActivity;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* renamed from: X.0geX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1178060geX extends AbstractC1178090gea implements InterfaceC1178200gel, Observer<Boolean> {
    public DelegateAnimatorListener _d_p;
    public final SearchEnterParam b;
    public SearchPartShowLayout c;

    @Override // X.InterfaceC1178200gel
    public final void onScroll(int i, int i2) {
    }

    @Override // X.InterfaceC1178200gel
    public final void onScrollEnd() {
    }

    @Override // X.InterfaceC1178200gel
    public final void onScrollStart() {
    }

    @Override // X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public final void onResume() {
        SearchPartShowResultActivity searchPartShowResultActivity;
        InterfaceC1178070geY interfaceC1178070geY;
        FragmentActivity fragmentActivity = this.a;
        if ((fragmentActivity instanceof SearchPartShowResultActivity) && (searchPartShowResultActivity = (SearchPartShowResultActivity) fragmentActivity) != null && (interfaceC1178070geY = searchPartShowResultActivity.R) != null) {
            interfaceC1178070geY.onResume();
        }
    }

    @Override // X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public final void onDestroy() {
        C1178010geS searchPartShowGestureHandleManager;
        SearchPartShowScrollHelper searchPartShowScrollHelper;
        SearchPartShowResultActivity searchPartShowResultActivity;
        InterfaceC1178070geY interfaceC1178070geY;
        FragmentActivity fragmentActivity = this.a;
        if ((fragmentActivity instanceof SearchPartShowResultActivity) && (searchPartShowResultActivity = (SearchPartShowResultActivity) fragmentActivity) != null && (interfaceC1178070geY = searchPartShowResultActivity.R) != null) {
            interfaceC1178070geY.onClose();
        }
        SearchPartShowLayout searchPartShowLayout = this.c;
        if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null && (searchPartShowScrollHelper = searchPartShowGestureHandleManager.LIZLLL) != null) {
            ((HashSet) searchPartShowScrollHelper.LJIIIIZZ).remove(this);
        }
    }

    @Override // X.InterfaceC1178200gel, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // X.InterfaceC1178200gel, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // X.InterfaceC1178200gel, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // X.InterfaceC1178200gel, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // X.InterfaceC1178200gel, android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        SearchPartShowResultActivity searchPartShowResultActivity;
        InterfaceC1178070geY interfaceC1178070geY;
        if (((Boolean) obj).booleanValue()) {
            FragmentActivity fragmentActivity = this.a;
            if ((fragmentActivity instanceof SearchPartShowResultActivity) && (searchPartShowResultActivity = (SearchPartShowResultActivity) fragmentActivity) != null && (interfaceC1178070geY = searchPartShowResultActivity.R) != null) {
                interfaceC1178070geY.LIZLLL();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0046 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // X.InterfaceC1176720gcN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r9) {
        /*
            r8 = this;
            androidx.fragment.app.FragmentActivity r1 = r8.a
            r0 = 2131400963(0x7f0a9903, float:1.8422795E38)
            android.view.View r0 = r1.findViewById(r0)
            com.ss.android.ugc.aweme.partshow.widget.SearchPartShowLayout r0 = (com.ss.android.ugc.aweme.partshow.widget.SearchPartShowLayout) r0
            r8.c = r0
            if (r0 == 0) goto L1e
            X.0geS r0 = r0.getSearchPartShowGestureHandleManager()
            if (r0 == 0) goto L1e
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r1 = r0.LIZJ
            if (r1 == 0) goto L1e
            androidx.fragment.app.FragmentActivity r0 = r8.a
            r1.observe(r0, r8)
        L1e:
            com.ss.android.ugc.aweme.partshow.widget.SearchPartShowLayout r0 = r8.c
            if (r0 == 0) goto L2f
            X.0geS r0 = r0.getSearchPartShowGestureHandleManager()
            if (r0 == 0) goto L2f
            com.ss.android.ugc.aweme.partshow.widget.SearchPartShowScrollHelper r0 = r0.LIZLLL
            if (r0 == 0) goto L2f
            r0.LIZLLL(r8)
        L2f:
            androidx.fragment.app.FragmentActivity r5 = r8.a
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.search.activity.SearchPartShowResultActivity
            r6 = 0
            if (r0 == 0) goto L43
            com.ss.android.ugc.aweme.search.activity.SearchPartShowResultActivity r5 = (com.ss.android.ugc.aweme.search.activity.SearchPartShowResultActivity) r5
            if (r5 == 0) goto L44
            org.json.JSONObject r7 = r5.S
        L3c:
            java.lang.String r4 = "c.s.a.u.aw.d.abs1.sea23"
            java.lang.String r3 = "1"
            if (r7 == 0) goto L55
            goto L46
        L43:
            r5 = r6
        L44:
            r7 = r6
            goto L3c
        L46:
            java.lang.String r0 = "life_half_enable_nearby_delegate"
            boolean r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getBoolean(r7, r0)     // Catch: org.json.JSONException -> L4d
            goto L56
        L4d:
            r2 = move-exception
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "enaneadel2"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r0, r1, r3)
        L55:
            r0 = 0
        L56:
            if (r5 == 0) goto L82
            if (r0 == 0) goto L79
            if (r7 == 0) goto L64
            java.lang.String r0 = "open_session_delegate_id"
            java.lang.String r2 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r7, r0)     // Catch: java.lang.Exception -> L71
            if (r2 != 0) goto L66
        L64:
            java.lang.String r2 = ""
        L66:
            X.0geZ r1 = r5.U
            if (r1 == 0) goto L79
            X.1IsM r0 = X.C2401111IsM.LIZIZ
            X.0geY r6 = r0.LJZL(r2, r1)
            goto L79
        L71:
            r2 = move-exception
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "gdel2id"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r4, r0, r1, r3)
        L79:
            r5.R = r6
            X.0geY r0 = r5.R
            if (r0 == 0) goto L82
            r0.onCreated()
        L82:
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r8.b
            r2 = 1
            if (r0 == 0) goto L9d
            int r0 = r0.getShowLifeFloatingBar()
            if (r0 != r2) goto L9d
            androidx.fragment.app.FragmentActivity r1 = r8.a
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.search.activity.SearchPartShowResultActivity
            if (r0 == 0) goto L9e
            com.ss.android.ugc.aweme.search.activity.SearchPartShowResultActivity r1 = (com.ss.android.ugc.aweme.search.activity.SearchPartShowResultActivity) r1
            if (r1 == 0) goto L9e
            boolean r0 = r1.L4()
            if (r0 != r2) goto L9e
        L9d:
            return
        L9e:
            X.0Yxj r1 = new X.0Yxj
            androidx.fragment.app.FragmentActivity r0 = r8.a
            r1.<init>(r0)
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1178060geX.onCreate(android.os.Bundle):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1178060geX(FragmentActivity activity, SearchEnterParam searchEnterParam) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(searchEnterParam, "searchEnterParam");
        this.b = searchEnterParam;
    }

    @Override // X.InterfaceC1178200gel
    public final void LJIILIIL(Animator animation, View view) {
        Object tag;
        JSONObject jSONObject;
        SearchPartShowResultActivity searchPartShowResultActivity;
        InterfaceC1178070geY interfaceC1178070geY;
        SearchPartShowResultActivity searchPartShowResultActivity2;
        InterfaceC1178070geY interfaceC1178070geY2;
        NearbyOpenSubPageStruct nearbyOpenSubPageStructLJ;
        SearchPartShowResultActivity searchPartShowResultActivity3;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Integer intOrNull = null;
        if (view != null) {
            tag = view.getTag(R.id.xdm);
        } else {
            tag = null;
        }
        if (tag == AnimationType.ANIMATION_PAGE_ENTER) {
            FragmentActivity fragmentActivity = this.a;
            if ((fragmentActivity instanceof SearchPartShowResultActivity) && (searchPartShowResultActivity3 = (SearchPartShowResultActivity) fragmentActivity) != null) {
                jSONObject = searchPartShowResultActivity3.S;
            } else {
                jSONObject = null;
            }
            SearchPartShowLayout searchPartShowLayout = this.c;
            if (searchPartShowLayout != null) {
                Float fLIZIZ = C1178020geT.LIZIZ(jSONObject);
                float translationY = 1 - (searchPartShowLayout.getTranslationY() / C1178210gem.LIZ(this.a));
                SearchPartShowCompleteShowMobEvent searchPartShowCompleteShowMobEvent = new SearchPartShowCompleteShowMobEvent();
                searchPartShowCompleteShowMobEvent.LJJI("param_height_ratio", String.valueOf(fLIZIZ));
                searchPartShowCompleteShowMobEvent.LJJI("real_height", String.valueOf(Float.valueOf(searchPartShowLayout.getTranslationY())));
                searchPartShowCompleteShowMobEvent.LJJI("real_height_ratio", String.valueOf(Float.valueOf(translationY)));
                String str = ProfileManager.VERSION;
                if (jSONObject != null) {
                    try {
                        String string = JSONObjectProtectorUtils.getString(jSONObject, "life_half_container_add_close_button");
                        if (string != null) {
                            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.abs1.sea23", "neeaclobutint3", "java/lang/Exception", ProfileManager.VERSION);
                        intOrNull = 0;
                    }
                }
                searchPartShowCompleteShowMobEvent.LJJI("ui_style", String.valueOf(intOrNull));
                searchPartShowCompleteShowMobEvent.LJJI("search_style", this.b.getSearchStyle());
                if (!Intrinsics.areEqual(fLIZIZ, Float.valueOf(translationY))) {
                    str = "0";
                }
                searchPartShowCompleteShowMobEvent.LJJI("is_height_ratio_equal", str);
                searchPartShowCompleteShowMobEvent.post();
            }
            FragmentActivity fragmentActivity2 = this.a;
            if ((fragmentActivity2 instanceof SearchPartShowResultActivity) && (searchPartShowResultActivity2 = (SearchPartShowResultActivity) fragmentActivity2) != null && (interfaceC1178070geY2 = searchPartShowResultActivity2.R) != null && (nearbyOpenSubPageStructLJ = interfaceC1178070geY2.LJ()) != null && nearbyOpenSubPageStructLJ.getNeedPreOpen()) {
                return;
            }
            FragmentActivity fragmentActivity3 = this.a;
            if (!(fragmentActivity3 instanceof SearchPartShowResultActivity) || (searchPartShowResultActivity = (SearchPartShowResultActivity) fragmentActivity3) == null || (interfaceC1178070geY = searchPartShowResultActivity.R) == null) {
                return;
            }
            interfaceC1178070geY.LJFF();
        }
    }
}
