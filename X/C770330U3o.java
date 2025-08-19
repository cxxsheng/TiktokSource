package X;

import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Canvas;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.TextView;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U3o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C770330U3o extends ItemTouchHelper.Callback {
    public View LIZJ;
    public C770410U3w LJ;
    public boolean LJFF;
    public int LJI;
    public final C0U45 LJIIIZ;
    public final /* synthetic */ Context LJIIJ;
    public final /* synthetic */ ImagePublishBigCoverContainer LJIIJJI;
    public final int[] LIZLLL = new int[2];
    public final int LJII = 1;
    public final int LJIIIIZZ = 2;

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean isItemViewSwipeEnabled() {
        return false;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSwiped(RecyclerView.ViewHolder viewHolder, int i) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
    }

    public final void LIZ(View view) {
        RecyclerView recyclerView = this.LJIIJJI.h;
        View view2 = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("imageRecyclerView");
            recyclerView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(recyclerView, this.LIZLLL);
        View view3 = this.LIZJ;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fakeItemView");
            view3 = null;
        }
        view3.setX(view.getX() + this.LIZLLL[0]);
        View view4 = this.LIZJ;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fakeItemView");
        } else {
            view2 = view4;
        }
        view2.setY((view.getY() + this.LIZLLL[1]) - C706770RhA.LJIILIIL(C2268221DjV.LIZIZ()));
    }

    public C770330U3o(Context context, ImagePublishBigCoverContainer imagePublishBigCoverContainer) {
        this.LJIIJ = context;
        this.LJIIJJI = imagePublishBigCoverContainer;
        this.LJIIIZ = new C0U45(imagePublishBigCoverContainer);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final int getMovementFlags(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        return ItemTouchHelper.Callback.makeMovementFlags(51, 0);
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void clearView(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        super.clearView(recyclerView, viewHolder);
        if (viewHolder instanceof C770410U3w) {
            View itemView = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            itemView.setVisibility(0);
            ViewGroup viewGroup = this.LJIIJJI.d;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fakeItemContainer");
                viewGroup = null;
            }
            View view = this.LIZJ;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fakeItemView");
                view = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            ViewGroup viewGroup2 = this.LJIIJJI.d;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fakeItemContainer");
                viewGroup2 = null;
            }
            viewGroup2.setVisibility(8);
            InterfaceC770260U3h interfaceC770260U3h = this.LJIIJJI.e;
            if (interfaceC770260U3h != null) {
                interfaceC770260U3h.onHide();
            }
            if (this.LJI == this.LJII) {
                ViewPager2 viewPager2 = this.LJIIJJI.i;
                if (viewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("imageViewPager");
                    viewPager2 = null;
                }
                viewPager2.setCurrentItem(viewHolder.getAdapterPosition(), false);
                C770340U3p c770340U3p = this.LJIIJJI.b;
                c770340U3p.getClass();
                Integer num = c770340U3p.a;
                if (num != null) {
                    int iIntValue = num.intValue();
                    c770340U3p.a = null;
                    int adapterPosition = viewHolder.getAdapterPosition();
                    C0TJO onItemSwapListener = c770340U3p.b.getOnItemSwapListener();
                    if (onItemSwapListener != null) {
                        onItemSwapListener.LIZ(iIntValue, adapterPosition);
                    }
                }
                notifyItemChanged(0);
                notifyItemChanged(viewHolder.getAdapterPosition());
            }
        }
        this.LJI = 0;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onSelectedChanged(RecyclerView.ViewHolder viewHolder, int i) throws Throwable {
        View view = null;
        if ((viewHolder instanceof C770410U3w) && i == 2) {
            this.LJIIJJI.setDragging(true);
            C770410U3w c770410U3w = (C770410U3w) viewHolder;
            this.LJ = c770410U3w;
            this.LJFF = false;
            this.LJI = 0;
            if (!this.LJIIJJI.getDisableDelete()) {
                C0U45 c0u45 = this.LJIIIZ;
                ImagePublishBigCoverContainer imagePublishBigCoverContainer = c0u45.LIZ;
                imagePublishBigCoverContainer.n = false;
                View view2 = imagePublishBigCoverContainer.f;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deleteZone");
                    view2 = null;
                }
                view2.setVisibility(0);
                View view3 = c0u45.LIZ.f;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deleteZone");
                    view3 = null;
                }
                SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.s1__res_0x7f0a7d5f);
                View view4 = c0u45.LIZ.f;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deleteZone");
                    view4 = null;
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.s2a);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0833df);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
                if (textView != null) {
                    textView.setText(c0u45.LIZ.getResources().getText(R.string.__res_0x7f114dd2));
                }
            }
            SimpleDraweeView simpleDraweeView = c770410U3w.a;
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.LJIIJ);
            ViewGroup viewGroup = this.LJIIJJI.d;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fakeItemContainer");
                viewGroup = null;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d0334, viewGroup, false);
            SimpleDraweeView simpleDraweeView2 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lim);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView2, simpleDraweeView.getLayoutParams());
            Object tag = simpleDraweeView.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type kotlin.String");
            Uri uriFromFile = Uri.fromFile(new File((String) tag));
            int i2 = this.LJIIJJI.a;
            AVFrescoHelper.bindImage(simpleDraweeView2, uriFromFile, i2, i2);
            ViewGroup viewGroup2 = this.LJIIJJI.d;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fakeItemContainer");
                viewGroup2 = null;
            }
            viewGroup2.setVisibility(0);
            InterfaceC770260U3h interfaceC770260U3h = this.LJIIJJI.e;
            if (interfaceC770260U3h != null) {
                interfaceC770260U3h.onShow();
            }
            if (this.LIZJ != null) {
                ViewGroup viewGroup3 = this.LJIIJJI.d;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fakeItemContainer");
                    viewGroup3 = null;
                }
                View view5 = this.LIZJ;
                if (view5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fakeItemView");
                    view5 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup3, view5);
            }
            ViewGroup viewGroup4 = this.LJIIJJI.d;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fakeItemContainer");
                viewGroup4 = null;
            }
            viewGroup4.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            View itemView = c770410U3w.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            LIZ(itemView);
            View itemView2 = c770410U3w.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
            itemView2.setVisibility(4);
            View view6 = this.LIZJ;
            if (view6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fakeItemView");
                view6 = null;
            }
            view6.animate().scaleX(1.2f).scaleY(1.2f).setDuration(200L).start();
            C770340U3p c770340U3p = this.LJIIJJI.b;
            c770340U3p.getClass();
            c770340U3p.a = Integer.valueOf(c770410U3w.getAdapterPosition());
            InterfaceC770280U3j onDragStartListener = this.LJIIJJI.getOnDragStartListener();
            if (onDragStartListener != null) {
                onDragStartListener.LIZ(c770410U3w.getAdapterPosition());
                return;
            }
            return;
        }
        if (i != 0) {
            return;
        }
        this.LJIIJJI.setDragging(false);
        final C770410U3w c770410U3w2 = this.LJ;
        if (c770410U3w2 == null) {
            return;
        }
        ImagePublishBigCoverContainer imagePublishBigCoverContainer2 = this.LJIIJJI;
        Context context = this.LJIIJ;
        this.LJ = null;
        ImagePublishBigCoverContainer imagePublishBigCoverContainer3 = this.LJIIIZ.LIZ;
        imagePublishBigCoverContainer3.n = false;
        View view7 = imagePublishBigCoverContainer3.f;
        if (view7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deleteZone");
            view7 = null;
        }
        view7.setVisibility(8);
        if (this.LJFF && ((ArrayList) imagePublishBigCoverContainer2.j).size() > imagePublishBigCoverContainer2.o) {
            this.LJI = this.LJIIIIZZ;
            View view8 = this.LIZJ;
            if (view8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fakeItemView");
            } else {
                view = view8;
            }
            ViewPropertyAnimator duration = view.animate().scaleX(0.6f).scaleY(0.6f).alpha(0.0f).setDuration(200L);
            final ImagePublishBigCoverContainer imagePublishBigCoverContainer4 = this.LJIIJJI;
            duration.setListener(new AnimatorListenerAdapter() { // from class: X.0U3q
                public DelegateAnimatorListener _d_p;

                /* JADX WARN: Removed duplicated region for block: B:33:0x00b0  */
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onAnimationEnd(android.animation.Animator r8) {
                    /*
                        r7 = this;
                        java.lang.String r0 = "animation"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                        X.0U3o r0 = r7.a
                        X.0U45 r6 = r0.LJIIIZ
                        X.0U3w r3 = r2
                        r6.getClass()
                        java.lang.String r0 = "viewHolder"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                        com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer r0 = r6.LIZ
                        X.0U3k r1 = r0.getOnItemDeletedListener()
                        r2 = 0
                        if (r1 == 0) goto Lb0
                        int r0 = r3.getLayoutPosition()
                        boolean r1 = r1.LIZIZ(r0)
                        r0 = 1
                        if (r1 != r0) goto Lb0
                    L27:
                        r5 = 0
                        if (r0 != 0) goto L93
                        int r4 = r3.getLayoutPosition()
                        com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer r0 = r6.LIZ
                        java.util.List<X.0TVc> r0 = r0.j
                        java.util.ArrayList r0 = (java.util.ArrayList) r0
                        r0.remove(r4)
                        com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer r0 = r6.LIZ
                        X.0U3p r0 = r0.b
                        r0.notifyItemRemoved(r4)
                        com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer r0 = r6.LIZ
                        X.0U46 r0 = r0.c
                        r0.notifyItemRemoved(r4)
                        if (r4 != 0) goto L4e
                        com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer r0 = r6.LIZ
                        X.0U46 r0 = r0.c
                        r0.notifyItemChanged(r2)
                    L4e:
                        com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer r0 = r6.LIZ
                        r0.n = r2
                        android.view.View r1 = r0.f
                        if (r1 != 0) goto L5c
                        java.lang.String r0 = "deleteZone"
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                        r1 = r5
                    L5c:
                        r0 = 8
                        r1.setVisibility(r0)
                        com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer r0 = r6.LIZ
                        int r0 = r0.getCurrentItem()
                        java.lang.String r3 = "imageViewPager"
                        if (r4 != r0) goto L7f
                        com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer r0 = r6.LIZ
                        androidx.viewpager2.widget.ViewPager2 r2 = r0.i
                        if (r2 != 0) goto L75
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
                        r2 = r5
                    L75:
                        X.0U3z r1 = new X.0U3z
                        com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer r0 = r6.LIZ
                        r1.<init>()
                        t.TimonTransmit.android_view_View_post(r2, r1)
                    L7f:
                        com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer r0 = r6.LIZ
                        androidx.viewpager2.widget.ViewPager2 r2 = r0.i
                        if (r2 != 0) goto L89
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r3)
                        r2 = r5
                    L89:
                        X.0U43 r1 = new X.0U43
                        com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer r0 = r6.LIZ
                        r1.<init>()
                        t.TimonTransmit.android_view_View_post(r2, r1)
                    L93:
                        com.ss.android.ugc.aweme.shortvideo.ui.images.thumbs.ImagePublishBigCoverContainer r0 = r3
                        android.view.ViewGroup r1 = r0.d
                        if (r1 != 0) goto L9f
                        java.lang.String r0 = "fakeItemContainer"
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                        r1 = r5
                    L9f:
                        X.0U3o r0 = r7.a
                        android.view.View r0 = r0.LIZJ
                        if (r0 != 0) goto Lae
                        java.lang.String r0 = "fakeItemView"
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                    Laa:
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(r1, r5)
                        return
                    Lae:
                        r5 = r0
                        goto Laa
                    Lb0:
                        r0 = 0
                        goto L27
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C770350U3q.onAnimationEnd(android.animation.Animator):void");
                }
            }).start();
            return;
        }
        if (this.LJFF) {
            CreativeStyleToastFactory.LIZLLL(context, context.getString(R.string.__res_0x7f114dd1, Integer.valueOf(imagePublishBigCoverContainer2.o)), CreativeStyleToastFactory.ToastScene.PUBLISH);
        }
        this.LJI = this.LJII;
        View view9 = this.LIZJ;
        if (view9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fakeItemView");
        } else {
            view = view9;
        }
        view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(200L).start();
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final boolean onMove(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder target) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        Intrinsics.checkNotNullParameter(target, "target");
        int adapterPosition = viewHolder.getAdapterPosition();
        int adapterPosition2 = target.getAdapterPosition();
        ((ArrayList) this.LJIIJJI.j).add(adapterPosition2, ((ArrayList) this.LJIIJJI.j).remove(adapterPosition));
        this.LJIIJJI.b.notifyItemMoved(adapterPosition, adapterPosition2);
        notifyItemMoved(adapterPosition, adapterPosition2);
        C0TJO onItemSwapListener = this.LJIIJJI.getOnItemSwapListener();
        if (onItemSwapListener != null) {
            onItemSwapListener.LIZIZ(adapterPosition, adapterPosition2);
        }
        this.LJIIJJI.I1();
        return true;
    }

    @Override // androidx.recyclerview.widget.ItemTouchHelper.Callback
    public final void onChildDraw(Canvas c, RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder, float f, float f2, int i, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        super.onChildDraw(c, recyclerView, viewHolder, f, f2, i, z);
        if (z || this.LJI == this.LJII) {
            View itemView = viewHolder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            LIZ(itemView);
            if (z && !this.LJIIJJI.getDisableDelete()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewHolder.itemView, this.LIZLLL);
                float measuredWidth = this.LIZLLL[0] + (viewHolder.itemView.getMeasuredWidth() / 2.0f);
                float measuredHeight = this.LIZLLL[1] + (viewHolder.itemView.getMeasuredHeight() / 2.0f);
                View view = this.LJIIJJI.f;
                View view2 = null;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deleteZone");
                    view = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, this.LIZLLL);
                int[] iArr = this.LIZLLL;
                int i2 = iArr[0];
                int i3 = iArr[1];
                View view3 = this.LJIIJJI.f;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deleteZone");
                    view3 = null;
                }
                int measuredWidth2 = view3.getMeasuredWidth() + i2;
                View view4 = this.LJIIJJI.f;
                if (view4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deleteZone");
                    view4 = null;
                }
                int measuredHeight2 = view4.getMeasuredHeight() + i3;
                if (measuredHeight >= i3 && measuredHeight <= measuredHeight2 && measuredWidth >= i2 && measuredWidth <= measuredWidth2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    if (!this.LJFF) {
                        this.LJFF = true;
                        C0U45 c0u45 = this.LJIIIZ;
                        ImagePublishBigCoverContainer imagePublishBigCoverContainer = c0u45.LIZ;
                        if (!imagePublishBigCoverContainer.n) {
                            imagePublishBigCoverContainer.n = true;
                            imagePublishBigCoverContainer.I1();
                            View view5 = c0u45.LIZ.f;
                            if (view5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("deleteZone");
                                view5 = null;
                            }
                            view5.setBackgroundResource(R.color.__res_0x7f061657);
                            View view6 = c0u45.LIZ.f;
                            if (view6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("deleteZone");
                                view6 = null;
                            }
                            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.s1__res_0x7f0a7d5f);
                            View view7 = c0u45.LIZ.f;
                            if (view7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("deleteZone");
                            } else {
                                view2 = view7;
                            }
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.s2a);
                            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0833e0);
                            lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
                            lightenImageRequestBuilderLoad.into(smartImageView);
                            lightenImageRequestBuilderLoad.display();
                            if (textView != null) {
                                textView.setText(c0u45.LIZ.getResources().getText(R.string.__res_0x7f114dd3));
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!this.LJFF) {
                    return;
                }
                this.LJFF = false;
                C0U45 c0u452 = this.LJIIIZ;
                ImagePublishBigCoverContainer imagePublishBigCoverContainer2 = c0u452.LIZ;
                imagePublishBigCoverContainer2.n = false;
                View view8 = imagePublishBigCoverContainer2.f;
                if (view8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deleteZone");
                    view8 = null;
                }
                view8.setBackgroundResource(R.color.__res_0x7f061658);
                View view9 = c0u452.LIZ.f;
                if (view9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deleteZone");
                    view9 = null;
                }
                SmartImageView smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view9, R.id.s1__res_0x7f0a7d5f);
                View view10 = c0u452.LIZ.f;
                if (view10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("deleteZone");
                } else {
                    view2 = view10;
                }
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.s2a);
                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(R.drawable.__res_0x7f0833df);
                lightenImageRequestBuilderLoad2.actualImageScaleType(ScaleType.CENTER_CROP);
                lightenImageRequestBuilderLoad2.into(smartImageView2);
                lightenImageRequestBuilderLoad2.display();
                if (textView2 == null) {
                    return;
                }
                textView2.setText(c0u452.LIZ.getResources().getText(R.string.__res_0x7f114dd2));
            }
        }
    }
}
