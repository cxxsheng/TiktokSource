package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS61S0100000_24;
import Y.AContinuationS677S0100000_29;
import Y.AObjectS142S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.api.SearchTextCopyApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchTextCopyItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0m1S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384470m1S {
    public static final /* synthetic */ int LJIIZILJ = 0;
    public ViewGroup LIZ;
    public final DmtTextView LIZIZ;
    public final DmtStatusView LIZJ;
    public final RecyclerView LIZLLL;
    public final View LJ;
    public final ViewGroup LJFF;
    public View LJI;
    public Aweme LJII;
    public String LJIIIIZZ;
    public LinkedHashMap<String, String> LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIL;
    public List<SearchTextCopyItem> LJIILIIL;
    public C1384500m1V LJIILL;
    public C1384490m1U LJIILLIIL;
    public boolean LJIIJJI = true;
    public final List<Integer> LJIILJJIL = new ArrayList();

    public final void LJFF() {
        DmtStatusView dmtStatusView = this.LIZJ;
        if (dmtStatusView != null) {
            dmtStatusView.showError();
        }
        ViewGroup viewGroup = this.LJFF;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        View view = this.LJ;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public final void LJI() {
        C08Z2 c08z2;
        RecyclerView.Adapter adapter;
        DmtStatusView dmtStatusView = this.LIZJ;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        ViewGroup viewGroup = this.LJFF;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        View view = this.LJ;
        if (view != null) {
            view.setVisibility(8);
        }
        RecyclerView recyclerView = this.LIZLLL;
        RecyclerView.Adapter adapter2 = null;
        if (recyclerView != null) {
            adapter2 = recyclerView.getAdapter();
        }
        if ((adapter2 instanceof C08Z2) && (c08z2 = (C08Z2) adapter2) != null) {
            c08z2.b = this.LJIILIIL;
            RecyclerView recyclerView2 = this.LIZLLL;
            if (recyclerView2 != null && (adapter = recyclerView2.getAdapter()) != null) {
                adapter.notifyDataSetChanged();
            }
        }
    }

    public final void LJ() {
        String aid;
        String str;
        DmtStatusView dmtStatusView = this.LIZJ;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
        ViewGroup viewGroup = this.LJFF;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        View view = this.LJ;
        if (view != null) {
            view.setVisibility(0);
        }
        SearchTextCopyApi.LIZ.getClass();
        SearchTextCopyApi value = SearchTextCopyApi.Companion.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        SearchTextCopyApi searchTextCopyApi = value;
        Aweme aweme = this.LJII;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (C21629519e6.LJJJIL(this.LJII)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        searchTextCopyApi.getTextList(aid, str).continueWith(new AContinuationS677S0100000_29(this, 0), Task.UI_THREAD_EXECUTOR);
    }

    public C1384470m1S() throws Throwable {
        DmtTextView dmtTextView;
        DmtStatusView dmtStatusView;
        RecyclerView recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup;
        FragmentActivity fragmentActivity;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        TextView textView;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        Activity currentActivity = appMonitor.getCurrentActivity();
        if (currentActivity != null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(currentActivity.getWindow());
            if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                this.LJIIJ = appMonitor.getCurrentActivity() instanceof AnonymousClass1463;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup2.getContext()), R.layout.__res_0x7f0d3131, viewGroup2, false);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) && (viewGroup3 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) != null) {
                    this.LIZ = viewGroup3;
                    viewGroup2.addView(viewGroup3);
                    this.LJIIL = true;
                }
            }
        }
        ViewGroup viewGroup4 = this.LIZ;
        if (viewGroup4 != null) {
            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.cpk);
        } else {
            dmtTextView = null;
        }
        this.LIZIZ = dmtTextView;
        ViewGroup viewGroup5 = this.LIZ;
        if (viewGroup5 != null) {
            dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.uje);
        } else {
            dmtStatusView = null;
        }
        this.LIZJ = dmtStatusView;
        ViewGroup viewGroup6 = this.LIZ;
        if (viewGroup6 != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.vqq);
        } else {
            recyclerView = null;
        }
        this.LIZLLL = recyclerView;
        ViewGroup viewGroup7 = this.LIZ;
        if (viewGroup7 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.px8);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup8 = this.LIZ;
        if (viewGroup8 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup8, R.id.koh);
        } else {
            viewGroup = null;
        }
        this.LJFF = viewGroup;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
            View viewInflate = LayoutInflater.from(dmtStatusView.getContext()).inflate(R.layout.__res_0x7f0d3134, (ViewGroup) null);
            Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.widget.TextView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS40S0100000_2(this, 1860));
            DmtStatusView.Builder builder = new DmtStatusView.Builder(dmtStatusView.getContext());
            builder.LJIIIZ(new DmtLoadingLayout(dmtStatusView.getContext()));
            builder.setErrorView(viewInflate);
            dmtStatusView.setBuilder(builder);
        }
        ViewGroup viewGroup9 = this.LIZ;
        if (viewGroup9 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup9, R.id.tv_tips)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tag");
            sb.append(' ');
            sb.append(textView.getContext().getString(R.string.__res_0x7f1179b9));
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
            Drawable drawable = ContextCompat.getDrawable(textView.getContext(), R.drawable.__res_0x7f0855f0);
            if (drawable != null) {
                int iDip2Px = (int) UIUtils.dip2Px(textView.getContext(), 16.0f);
                drawable.setBounds(0, 0, iDip2Px, iDip2Px);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new CenterImageSpan(drawable), 0, 3, 17);
                textView.setText(spannableString);
            }
        }
        if (currentActivity != null) {
            ViewGroup viewGroup10 = this.LIZ;
            if (viewGroup10 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup10, R.id.cpl)) != null) {
                C0YN2.LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 2, true, true, true, true);
            }
            if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
                ((C026R) ViewModelProviders.of(fragmentActivity).get(C026R.class)).a.observe(fragmentActivity, new AObjectS142S0100000_2(this, 68));
            }
            if (dmtTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS61S0100000_24(this, 78));
            }
        }
    }

    public final void LIZLLL() {
        Context context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJIIL = false;
        AnimatorSet animatorSet = new AnimatorSet();
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null && (context = viewGroup.getContext()) != null) {
            ViewGroup viewGroup2 = this.LIZ;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
            if (viewGroup2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.bx1);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            ViewGroup viewGroup3 = this.LIZ;
            if (viewGroup3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.content_layout);
            }
            int[] iArr = new int[2];
            View view = this.LJI;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "translationY", 0.0f, UIUtils.dip2Px(context, 40.0f));
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "alpha", 1.0f, 0.0f);
            if (this.LJIIJ) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "alpha", 1.0f, 0.0f).setDuration(200L), objectAnimatorOfFloat.setDuration(100L), objectAnimatorOfFloat2.setDuration(100L));
            } else if (this.LJIIJJI) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "x", 0.0f, iArr[0]).setDuration(200L), ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "y", 0.0f, iArr[1]).setDuration(200L), ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "alpha", 1.0f, 0.0f).setDuration(200L), objectAnimatorOfFloat.setDuration(100L), objectAnimatorOfFloat2.setDuration(100L));
            } else {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "alpha", 1.0f, 0.0f).setDuration(200L), objectAnimatorOfFloat.setDuration(100L), objectAnimatorOfFloat2.setDuration(100L));
            }
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0m1T
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LIZJ(false);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
                public final void onAnimationPause(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.LIZJ(false);
                }
            });
            animatorSet.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.graphics.Bitmap r11) {
        /*
            r10 = this;
            r5 = 2131100033(0x7f060181, float:1.7812436E38)
            r4 = 2131366069(0x7f0a10b5, float:1.8352021E38)
            if (r11 == 0) goto Lc0
            boolean r0 = r11.isRecycled()
            if (r0 != 0) goto Lc0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.LJII
            boolean r0 = X.C21629519e6.LJJJIL(r0)
            r7 = 0
            if (r0 != 0) goto L43
            int r1 = r11.getWidth()
            int r0 = r11.getHeight()
            if (r1 > r0) goto L43
        L21:
            boolean r0 = r11.isRecycled()
            if (r0 != 0) goto Laa
            r1 = 1103626240(0x41c80000, float:25.0)
            r0 = 1045220557(0x3e4ccccd, float:0.2)
            android.graphics.Bitmap r2 = X.C2293861Ejl.LJFF(r11, r0, r1)
            android.view.ViewGroup r1 = r10.LIZ
            if (r1 == 0) goto L42
            r0 = 2131364079(0x7f0a08ef, float:1.8347985E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            if (r0 == 0) goto L42
            r0.setImageBitmap(r2)
        L42:
            return
        L43:
            android.view.ViewGroup r9 = r10.LIZ
            if (r9 == 0) goto Laa
            android.content.Context r0 = r9.getContext()
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r2 = r0.widthPixels
            r6 = 0
            if (r2 <= 0) goto L64
            int r0 = r0.heightPixels
            float r1 = (float) r0
            r0 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 * r0
            float r0 = (float) r2
            float r1 = r1 / r0
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 > 0) goto L67
        L64:
            r1 = 1071877689(0x3fe38e39, float:1.7777778)
        L67:
            int r0 = r11.getWidth()
            float r0 = (float) r0
            float r0 = r0 * r1
            int r8 = (int) r0
            int r1 = r11.getWidth()
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r1, r8, r0)
            java.lang.String r0 = "createBitmap(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            android.graphics.Canvas r2 = new android.graphics.Canvas
            r2.<init>(r3)
            android.content.Context r1 = r9.getContext()
            r0 = 2131099772(0x7f06007c, float:1.7811907E38)
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r1, r0)
            r2.drawColor(r0)
            int r0 = r11.getHeight()
            int r8 = r8 - r0
            float r1 = (float) r8
            r0 = 1073741824(0x40000000, float:2.0)
            float r1 = r1 / r0
            r2.drawBitmap(r11, r6, r1, r7)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.LJII
            boolean r0 = X.C21629519e6.LJJJIL(r0)
            if (r0 != 0) goto La7
            r11.recycle()
        La7:
            r11 = r3
            goto L21
        Laa:
            android.view.ViewGroup r0 = r10.LIZ
            if (r0 == 0) goto Lbf
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r4)
            if (r1 == 0) goto Lbf
            android.content.Context r0 = r1.getContext()
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r0, r5)
            r1.setBackgroundColor(r0)
        Lbf:
            return
        Lc0:
            android.view.ViewGroup r0 = r10.LIZ
            if (r0 == 0) goto Ld5
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r4)
            if (r1 == 0) goto Ld5
            android.content.Context r0 = r1.getContext()
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(r0, r5)
            r1.setBackgroundColor(r0)
        Ld5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1384470m1S.LIZIZ(android.graphics.Bitmap):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(boolean z) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        ViewGroup viewGroup;
        if (z) {
            LIZLLL();
            return;
        }
        this.LJIIL = false;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != 0) {
            ViewGroup viewGroup2 = this.LIZ;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
            }
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(currentActivity.getWindow());
            if ((viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LIZ);
            }
            C1384490m1U c1384490m1U = this.LJIILLIIL;
            if (c1384490m1U != null && (currentActivity instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) currentActivity) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.removeObserver(c1384490m1U);
            }
            if (currentActivity instanceof FragmentActivity) {
                C026R c026r = (C026R) ViewModelProviders.of((FragmentActivity) currentActivity).get(C026R.class);
                c026r.a.setValue(Boolean.FALSE);
                c026r.a.removeObservers((LifecycleOwner) currentActivity);
            }
        }
        C1384500m1V c1384500m1V = this.LJIILL;
        if (c1384500m1V != null) {
            c1384500m1V.LIZ(false);
        }
        ((ArrayList) this.LJIILJJIL).clear();
        List<SearchTextCopyItem> list = this.LJIILIIL;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((SearchTextCopyItem) it.next()).LJ(false);
            }
        }
        this.LJIILIIL = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01cf  */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.0m1U, androidx.lifecycle.LifecycleObserver] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final X.C1384470m1S r15, android.view.View r16, com.ss.android.ugc.aweme.feed.model.Aweme r17, android.graphics.Bitmap r18, android.graphics.Bitmap r19, int r20) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1384470m1S.LIZ(X.0m1S, android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme, android.graphics.Bitmap, android.graphics.Bitmap, int):void");
    }
}
