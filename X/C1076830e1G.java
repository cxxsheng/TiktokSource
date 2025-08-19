package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.misc.LRUCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.comment.model.RelatedSearchViewStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchCommentRsFixSettings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.SuggestOneWord;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* renamed from: X.0e1G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1076830e1G {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final ViewGroup root, final DuxImageView duxImageView, final View view, final Aweme aweme, final RelatedSearchViewStruct relatedSearchViewStruct, final VideoCommentPageParam videoCommentPageParam, final int i) {
        String str;
        SuggestOneWord suggestOneWord;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(videoCommentPageParam, "videoCommentPageParam");
        final String eventType = videoCommentPageParam.getEventType();
        if (eventType == null) {
            eventType = "";
        }
        List<SuggestOneWord> listLJIILLIIL = relatedSearchViewStruct.LJIILLIIL();
        if (listLJIILLIIL != null && (suggestOneWord = listLJIILLIIL.get(i)) != null) {
            str = suggestOneWord.word;
        } else {
            str = null;
        }
        relatedSearchViewStruct.LJJI(str);
        if (str != null && str.length() != 0) {
            float fCoerceIn = RangesKt___RangesKt.coerceIn(Math.max(view.getHeight(), 0), 0, Math.max(view.getHeight(), 0)) * 0.65f;
            if (((Boolean) SearchCommentRsFixSettings.LIZ.getValue()).booleanValue() && (view.getWidth() <= 0 || view.getHeight() <= 0)) {
                EnsureManager.ensureNotReachHere("comment rs width and height must be > 0");
                return;
            }
            final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            view.draw(new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
            duxImageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            duxImageView.getLayoutParams().width = view.getWidth();
            duxImageView.getLayoutParams().height = view.getHeight();
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(duxImageView, "translationY", 0.0f, (-1.0f) * fCoerceIn);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.setInterpolator(new InterpolatorC699100RNp(0.32d, 0.0d, 0.67d, 0.0d));
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(duxImageView, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat2.setDuration(300L);
            objectAnimatorOfFloat2.setInterpolator(new InterpolatorC699100RNp(0.65d, 0.0d, 0.35d, 1.0d));
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat3.setDuration(400L);
            objectAnimatorOfFloat3.setInterpolator(new InterpolatorC699100RNp(0.65d, 0.0d, 0.35d, 1.0d));
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "translationY", fCoerceIn * 1.0f, 0.0f);
            objectAnimatorOfFloat4.setDuration(300L);
            objectAnimatorOfFloat4.setInterpolator(new InterpolatorC699100RNp(0.32d, 0.0d, 0.67d, 0.0d));
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            final String str2 = str;
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0e1J
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    String aid;
                    C1076870e1K c1076870e1K;
                    duxImageView.setVisibility(0);
                    relatedSearchViewStruct.LJJIIJZLJL(i);
                    LRUCache<String, RelatedSearchViewStruct> lRUCache = C968260bC9.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    Aweme aweme2 = aweme;
                    View view2 = null;
                    if (aweme2 != null) {
                        aid = aweme2.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    sb.append('_');
                    sb.append(eventType);
                    lRUCache.put(StringBuilderCache.release(sb), relatedSearchViewStruct);
                    View view3 = view;
                    if ((view3 instanceof C1076870e1K) && (c1076870e1K = (C1076870e1K) view3) != null) {
                        String str3 = str2;
                        c1076870e1K.e = str3;
                        if (str3 != null) {
                            if (c1076870e1K.h && Intrinsics.areEqual(c1076870e1K.g, MiPushMessage.KEY_CONTENT)) {
                                C835720Wjf.LIZ.getClass();
                                c1076870e1K.setText(C835720Wjf.LIZIZ(18, str3));
                            } else {
                                c1076870e1K.setText(str3);
                            }
                            if (Intrinsics.areEqual(c1076870e1K.g, MiPushMessage.KEY_CONTENT)) {
                                c1076870e1K.setContentDescription(str3);
                            }
                        }
                        c1076870e1K.LJIJJ(true);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("doRelatedWordMultiAim: ");
                    View view4 = view;
                    if (view4 instanceof C1076870e1K) {
                        view2 = view4;
                    }
                    sb2.append(view2);
                    sb2.append(", content: ");
                    sb2.append(str2);
                    sb2.append(", pos: ");
                    sb2.append(i);
                    StringBuilderCache.release(sb2);
                }
            });
            final String str3 = eventType;
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.0e1C
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    String strLJFF;
                    duxImageView.setVisibility(4);
                    duxImageView.setTranslationY(0.0f);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                    RelatedSearchViewStruct relatedSearchViewStruct2 = relatedSearchViewStruct;
                    if (relatedSearchViewStruct2 != null) {
                        Aweme aweme2 = aweme;
                        String str4 = str3;
                        int iLJIL = relatedSearchViewStruct2.LJIL();
                        C1076740e17 c1076740e17 = C1076740e17.LIZ;
                        String strLJII = relatedSearchViewStruct2.LJII();
                        c1076740e17.getClass();
                        HashMap mapLIZLLL = C1076740e17.LIZLLL(strLJII);
                        C1076760e19.LIZJ(mapLIZLLL, relatedSearchViewStruct2);
                        C1076760e19.LJFF(aweme, mapLIZLLL);
                        C1076760e19.LIZLLL(str3, mapLIZLLL);
                        C1076760e19.LJ(videoCommentPageParam, aweme, mapLIZLLL);
                        C1076760e19.LIZ(root, relatedSearchViewStruct2.LIZIZ(), mapLIZLLL);
                        C21578819Qh c21578819QhLJFF = C1076740e17.LJFF(relatedSearchViewStruct2.LJII());
                        String strLIZLLL = null;
                        if (c21578819QhLJFF != null) {
                            strLJFF = c21578819QhLJFF.LJFF();
                        } else {
                            strLJFF = null;
                        }
                        C1076760e19.LIZIZ(strLJFF, mapLIZLLL);
                        C21578819Qh c21578819QhLJFF2 = C1076740e17.LJFF(relatedSearchViewStruct2.LJII());
                        if (c21578819QhLJFF2 != null) {
                            strLIZLLL = c21578819QhLJFF2.LIZLLL();
                        }
                        C1076760e19.LJI(strLIZLLL, mapLIZLLL);
                        C1076810e1E.LJI(aweme2, relatedSearchViewStruct2, str4, iLJIL, mapLIZLLL, root);
                    }
                }
            });
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new Animator.AnimatorListener() { // from class: X.04EC
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    duxImageView.setVisibility(4);
                    duxImageView.setTranslationY(0.0f);
                    view.setTranslationY(0.0f);
                    view.setAlpha(1.0f);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.recycle();
                }
            });
            animatorSet.start();
        }
    }
}
