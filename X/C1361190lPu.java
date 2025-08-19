package X;

import Y.AUListenerS213S0100000_29;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0lPu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1361190lPu implements Observer<Boolean> {
    public final LifecycleOwner a;
    public final C0R3E b;
    public final Function0<LiveData<Boolean>> c;
    public final Function1<TabLayout, C1374850llw> d;
    public TabLayout e;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        final C1374850llw c1374850llwInvoke;
        Boolean bool = (Boolean) obj;
        TabLayout tabLayout = this.e;
        if (tabLayout != null && bool != null && bool.booleanValue() && (c1374850llwInvoke = this.d.invoke(tabLayout)) != null && c1374850llwInvoke != tabLayout.getCurSelectedTab()) {
            if (this.b.getStickerFirst(true)) {
                C1361210lPw.LIZ(c1374850llwInvoke, true);
                this.b.setStickerFirst(false);
            }
            View view = c1374850llwInvoke.LJ;
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.ss.android.ugc.tools.view.style.StyleTabItemView");
            final C1369710lde c1369710lde = (C1369710lde) view;
            if (!c1374850llwInvoke.LIZ()) {
                TimonTransmit.android_view_View_post(c1374850llwInvoke.LJII, new Runnable() { // from class: X.0lUF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1369710lde c1369710lde2 = c1369710lde;
                        int selectColor = c1369710lde2.getSelectColor();
                        c1369710lde2.b.setTextColor(selectColor);
                        c1369710lde2.a.setImageAlpha(Color.alpha(selectColor));
                    }
                });
                TimonTransmit.android_view_View_postDelayed(c1374850llwInvoke.LJII, new Runnable() { // from class: X.0lPv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!c1374850llwInvoke.LIZ()) {
                            C2235331CUe c2235331CUe = c1374850llwInvoke.LJII;
                            final C1369710lde c1369710lde2 = c1369710lde;
                            TimonTransmit.android_view_View_post(c2235331CUe, new Runnable() { // from class: X.0lUG
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C1369710lde c1369710lde3 = c1369710lde2;
                                    int unSelectColor = c1369710lde3.getUnSelectColor();
                                    c1369710lde3.b.setTextColor(unSelectColor);
                                    c1369710lde3.a.setImageAlpha(Color.alpha(unSelectColor));
                                }
                            });
                        }
                    }
                }, 250L);
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, -tabLayout.getContext().getResources().getDimension(R.dimen.__res_0x7f070281));
            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
            valueAnimatorOfFloat.setTarget(c1374850llwInvoke.LJII);
            valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS213S0100000_29(c1374850llwInvoke, 104));
            valueAnimatorOfFloat.setDuration(150L);
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f);
            Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat2, "ofFloat(...)");
            valueAnimatorOfFloat2.setTarget(c1374850llwInvoke.LJII);
            valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS213S0100000_29(c1374850llwInvoke, 105));
            valueAnimatorOfFloat2.setDuration(150L);
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(valueAnimatorOfFloat).before(valueAnimatorOfFloat2);
            animatorSet.start();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1361190lPu(LifecycleOwner lifecycleOwner, C0R3E stickerPreferences, Function0<? extends LiveData<Boolean>> changeFavoriteUIEventProvider, Function1<? super TabLayout, C1374850llw> favoriteTabProvider) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerPreferences, "stickerPreferences");
        Intrinsics.checkNotNullParameter(changeFavoriteUIEventProvider, "changeFavoriteUIEventProvider");
        Intrinsics.checkNotNullParameter(favoriteTabProvider, "favoriteTabProvider");
        this.a = lifecycleOwner;
        this.b = stickerPreferences;
        this.c = changeFavoriteUIEventProvider;
        this.d = favoriteTabProvider;
    }
}
