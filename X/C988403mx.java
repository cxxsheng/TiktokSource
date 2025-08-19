package X;

import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceUser;
import com.ss.android.ugc.aweme.face2face.v2.BaseF2FUserViewHolder;
import com.ss.android.ugc.aweme.face2face.v2.F2FFragmentV2;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.03mx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C988403mx extends PagerAdapter implements ListUpdateCallback, ViewPager.OnPageChangeListener {
    public final LifecycleOwner a;
    public final String b;
    public final Map<String, BaseF2FUserViewHolder> c;
    public List<? extends Face2FaceUser> d;
    public final Set<String> e;
    public int f;
    public int g;
    public int h;

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onInserted(int i, int i2) {
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onMoved(int i, int i2) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.d.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object obj) {
        String uid;
        Intrinsics.checkNotNullParameter(obj, "obj");
        Iterator<? extends Face2FaceUser> it = this.d.iterator();
        int i = 0;
        while (it.hasNext()) {
            User user = it.next().user;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            if (Intrinsics.areEqual(uid, obj)) {
                if (i >= 0) {
                    return i;
                }
                return -2;
            }
            i++;
        }
        return -2;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        for (Map.Entry entry : ((LinkedHashMap) this.c).entrySet()) {
            entry.getKey();
            ((BaseF2FUserViewHolder) entry.getValue()).onPageSelected(i);
        }
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(View view, Object obj) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(obj, "obj");
        return Intrinsics.areEqual(view.getTag(), obj);
    }

    public C988403mx(F2FFragmentV2 lifecycleOwner, String str) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = lifecycleOwner;
        this.b = str;
        this.c = new LinkedHashMap();
        this.d = CollectionsKt__CollectionsKt.emptyList();
        this.e = new LinkedHashSet();
        this.f = -1;
        this.g = -1;
        this.h = -1;
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onRemoved(int i, int i2) {
        User user;
        String uid;
        RecyclerView.ViewHolder viewHolder;
        final View view;
        Iterator<Integer> it = RangesKt___RangesKt.until(i, i2 + i).iterator();
        while (it.hasNext()) {
            Face2FaceUser face2FaceUser = (Face2FaceUser) CollectionsKt___CollectionsKt.getOrNull(this.d, ((IntIterator) it).nextInt());
            if (face2FaceUser != null && (user = face2FaceUser.user) != null && (uid = user.getUid()) != null && (viewHolder = (RecyclerView.ViewHolder) ((LinkedHashMap) this.c).get(uid)) != null && (view = viewHolder.itemView) != null) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view, 120));
                valueAnimatorOfFloat.setDuration(250L);
                valueAnimatorOfFloat.setInterpolator(new C1383480lzr());
                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.03my
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        view.setAlpha(1.0f);
                    }
                });
                valueAnimatorOfFloat.start();
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x014a A[PHI: r11
      0x014a: PHI (r11v3 boolean) = (r11v0 boolean), (r11v4 boolean), (r11v4 boolean) binds: [B:45:0x0146, B:33:0x00cb, B:32:0x00c9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014c  */
    @Override // androidx.viewpager.widget.PagerAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object instantiateItem(android.view.ViewGroup r14, int r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C988403mx.instantiateItem(android.view.ViewGroup, int):java.lang.Object");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(ViewGroup container, int i, Object obj) {
        View view;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(obj, "obj");
        TypeIntrinsics.asMutableCollection(this.e).remove(obj);
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) ((LinkedHashMap) this.c).get(obj);
        if (viewHolder != null && (view = viewHolder.itemView) != null && Intrinsics.areEqual(view.getParent(), container)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(container, view);
        }
    }

    @Override // androidx.recyclerview.widget.ListUpdateCallback
    public final void onChanged(int i, int i2, Object obj) {
        Iterator it = ((LinkedHashMap) this.c).values().iterator();
        while (it.hasNext()) {
            Function1<List<? extends Face2FaceUser>, Unit> function1I2 = ((BaseF2FUserViewHolder) it.next()).i2();
            if (function1I2 != null) {
                function1I2.invoke(this.d);
            }
        }
    }
}
