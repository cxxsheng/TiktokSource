package X;

import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.LiveDynamicViewModel;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.11A8, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11A8 extends C10TV implements Observer<PandaEventViewModel.PageVisibleChangedEvent> {
    public View d;
    public TextView e;
    public TextView f;
    public DmtTextView g;
    public LiveDynamicViewModel h;
    public ViewGroup i;
    public ViewGroup j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final String f3976m = "PandaLiveDynamic";

    @Override // X.C10TV
    public final String LJJIJIL() {
        return this.f3976m;
    }

    @Override // X.C10TV
    public final View LJJJJZ() {
        return this.d;
    }

    @Override // X.C10TV
    public final void LJJIIZI() {
        this.g = null;
        LiveDynamicViewModel liveDynamicViewModel = this.h;
        if (liveDynamicViewModel != null) {
            FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
            Disposable disposable = liveDynamicViewModel.LIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            if (fragmentActivityLJJIJIIJI != null) {
                liveDynamicViewModel.LJFF.removeObservers(fragmentActivityLJJIJIIJI);
                liveDynamicViewModel.LJI.removeObservers(fragmentActivityLJJIJIIJI);
            }
        }
        this.h = null;
    }

    public final void LJJZ() {
        DmtTextView dmtTextView;
        TextPaint paint;
        DmtTextView dmtTextView2 = this.g;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(R.string.__res_0x7f116f63);
        }
        DmtTextView dmtTextView3 = this.g;
        if (dmtTextView3 != null && (paint = dmtTextView3.getPaint()) != null) {
            paint.setFakeBoldText(false);
        }
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI != null && (dmtTextView = this.g) != null) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLJJIJIIJI, R.color.__res_0x7f061608));
        }
    }

    public final void LJJZZIII() {
        DmtTextView dmtTextView;
        TextPaint paint;
        DmtTextView dmtTextView2 = this.g;
        if (dmtTextView2 != null) {
            dmtTextView2.setText(R.string.__res_0x7f116f64);
        }
        DmtTextView dmtTextView3 = this.g;
        if (dmtTextView3 != null && (paint = dmtTextView3.getPaint()) != null) {
            paint.setFakeBoldText(true);
        }
        FragmentActivity fragmentActivityLJJIJIIJI = LJJIJIIJI();
        if (fragmentActivityLJJIJIIJI != null && (dmtTextView = this.g) != null) {
            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLJJIJIIJI, R.color.white));
        }
    }

    @Override // X.C10TV
    public final void LJJJZ(User user) throws JSONException, NumberFormatException {
        Intrinsics.checkNotNullParameter(user, "user");
        LJJLJLI(user);
    }

    @Override // X.C10TV
    public final void LJJLI(User user) throws JSONException, NumberFormatException {
        Intrinsics.checkNotNullParameter(user, "user");
        LJJLJLI(user);
    }

    public final void LJJLJ(CardEntry cardEntry) {
        String str;
        Intrinsics.checkNotNullParameter(cardEntry, "cardEntry");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cardEntry.gotoUrl);
        sb.append("&enter_from_merge=");
        LiveDynamicViewModel liveDynamicViewModel = this.h;
        String str2 = null;
        if (liveDynamicViewModel != null) {
            str = liveDynamicViewModel.LJIIIIZZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("&enter_method=");
        LiveDynamicViewModel liveDynamicViewModel2 = this.h;
        if (liveDynamicViewModel2 != null) {
            str2 = liveDynamicViewModel2.LJIIJ;
        }
        sb.append(str2);
        SmartRouter.buildRoute(LJJIJIIJI(), StringBuilderCache.release(sb)).open();
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException, NumberFormatException {
        PandaEventViewModel.PageVisibleChangedEvent pageVisibleChangedEvent = (PandaEventViewModel.PageVisibleChangedEvent) obj;
        if (pageVisibleChangedEvent != null && pageVisibleChangedEvent.isVisible()) {
            this.k = true;
            if (this.l) {
                this.k = false;
                this.l = false;
                LiveDynamicViewModel liveDynamicViewModel = this.h;
                if (liveDynamicViewModel != null) {
                    liveDynamicViewModel.LIZJ();
                    return;
                }
                return;
            }
            return;
        }
        this.k = false;
        this.l = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLJLI(com.ss.android.ugc.aweme.profile.model.User r9) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11A8.LJJLJLI(com.ss.android.ugc.aweme.profile.model.User):void");
    }

    @Override // X.C10TV
    public final View LJJJJZI(ViewGroup viewGroup, FragmentActivity activity) {
        TextView textView;
        TextView textView2;
        DmtTextView dmtTextView;
        ViewGroup viewGroup2;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
            if (viewGroup != null) {
                viewGroup.addView(PandaViewUtils.LJII(activity, R.layout.__res_0x7f0d2bd9, LJJJLIIL()), layoutParams);
            }
            this.d = viewGroup;
            ViewGroup viewGroup3 = null;
            if (viewGroup != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.s1g);
            } else {
                textView = null;
            }
            this.e = textView;
            View view = this.d;
            if (view != null) {
                textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s1f);
            } else {
                textView2 = null;
            }
            this.f = textView2;
            View view2 = this.d;
            if (view2 != null) {
                dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.s1e);
            } else {
                dmtTextView = null;
            }
            this.g = dmtTextView;
            View view3 = this.d;
            if (view3 != null) {
                viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.s1c);
            } else {
                viewGroup2 = null;
            }
            this.i = viewGroup2;
            View view4 = this.d;
            if (view4 != null) {
                viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.s1d);
            }
            this.j = viewGroup3;
            LiveDynamicViewModel liveDynamicViewModel = new LiveDynamicViewModel();
            boolean z = liveDynamicViewModel.LJIILIIL;
            liveDynamicViewModel.LJIILIIL = z;
            if (z) {
                str = "personal_homepage";
            } else {
                str = "others_homepage";
            }
            liveDynamicViewModel.LJIIIIZZ = str;
            if (liveDynamicViewModel.LJIILIIL) {
                str2 = "personal_cover";
            } else {
                str2 = "others_cover";
            }
            liveDynamicViewModel.LJIIIZ = str2;
            if (liveDynamicViewModel.LJIILIIL) {
                str3 = "personal_cover_center";
            } else {
                str3 = "others_cover_center";
            }
            liveDynamicViewModel.LJIIJ = str3;
            this.h = liveDynamicViewModel;
            LJJLIIJ(this);
            return this.d;
        }
        "rootView not to be null!!".toString();
        throw new IllegalArgumentException("rootView not to be null!!");
    }
}
