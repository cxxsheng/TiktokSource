package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.amap.api.maps2d.AMap;
import com.amap.api.maps2d.model.LatLng;
import com.amap.api.maps2d.model.Marker;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.service.plug.map.model.BdpCubicBezierInterpolator;
import com.bytedance.bdp.service.plug.map.model.BdpCustomInfoWindowOptions;
import com.bytedance.bdp.service.plug.map.model.BdpInfoWindowOptions;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0wvZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1803660wvZ implements AMap.InfoWindowAdapter, AMap.OnMarkerClickListener, AMap.OnMapClickListener {
    public final Map<Marker, View> a = new HashMap();
    public final Map<Marker, BdpInfoWindowOptions> b = new HashMap();
    public final Map<Marker, BdpCustomInfoWindowOptions> c = new HashMap();
    public final Map<Marker, AnimatorSet[]> d = new HashMap();
    public final Context e;
    public Marker f;

    @Override // com.amap.api.maps2d.AMap.InfoWindowAdapter
    public final View getInfoContents(Marker marker) {
        return null;
    }

    @Override // com.amap.api.maps2d.AMap.InfoWindowAdapter
    public final View getInfoWindow(Marker marker) {
        View view = (View) ((HashMap) this.a).get(marker);
        if (view == null) {
            LIZ(marker, new BdpInfoWindowOptions(null));
            return (View) ((HashMap) this.a).get(marker);
        }
        return view;
    }

    public C1803660wvZ(Context context) {
        this.e = context;
    }

    @Override // com.amap.api.maps2d.AMap.OnMapClickListener
    public final void onMapClick(LatLng latLng) {
        Marker marker = this.f;
        if (marker != null) {
            if (marker.isInfoWindowShown()) {
                AnimatorSet animatorSet = ((AnimatorSet[]) ((HashMap) this.d).get(this.f))[1];
                animatorSet.removeAllListeners();
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0wve
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        this.a.f.hideInfoWindow();
                    }
                });
                animatorSet.start();
            }
            BdpCustomInfoWindowOptions bdpCustomInfoWindowOptions = (BdpCustomInfoWindowOptions) ((HashMap) this.c).get(this.f);
            if (bdpCustomInfoWindowOptions != null) {
                bdpCustomInfoWindowOptions.isDisplaying = false;
            }
        }
    }

    @Override // com.amap.api.maps2d.AMap.OnMarkerClickListener
    public final boolean onMarkerClick(final Marker marker) {
        AnimatorSet animatorSet;
        BdpCustomInfoWindowOptions bdpCustomInfoWindowOptions = (BdpCustomInfoWindowOptions) ((HashMap) this.c).get(marker);
        if (bdpCustomInfoWindowOptions != null) {
            bdpCustomInfoWindowOptions.isDisplaying = !bdpCustomInfoWindowOptions.isDisplaying;
        }
        for (BdpCustomInfoWindowOptions bdpCustomInfoWindowOptions2 : ((HashMap) this.c).values()) {
            if (bdpCustomInfoWindowOptions2 != null && !bdpCustomInfoWindowOptions2.equals(bdpCustomInfoWindowOptions)) {
                bdpCustomInfoWindowOptions2.isDisplaying = false;
            }
        }
        Object obj = ((HashMap) this.a).get(marker);
        final BdpInfoWindowOptions bdpInfoWindowOptions = (BdpInfoWindowOptions) ((HashMap) this.b).get(marker);
        if (obj == null || (TextUtils.isEmpty(bdpInfoWindowOptions.getContent()) && TextUtils.isEmpty(bdpInfoWindowOptions.title))) {
            return true;
        }
        final AnimatorSet animatorSet2 = ((AnimatorSet[]) ((HashMap) this.d).get(marker))[0];
        AnimatorSet animatorSet3 = ((AnimatorSet[]) ((HashMap) this.d).get(marker))[1];
        Marker marker2 = this.f;
        if (marker2 != null) {
            animatorSet = ((AnimatorSet[]) ((HashMap) this.d).get(marker2))[1];
        } else {
            animatorSet = null;
        }
        if (marker.isInfoWindowShown()) {
            animatorSet3.removeAllListeners();
            TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.0wvd
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    marker.hideInfoWindow();
                    this.b.f = marker;
                }
            });
            animatorSet3.start();
            return true;
        }
        Marker marker3 = this.f;
        if (marker3 != null && marker3.isInfoWindowShown()) {
            animatorSet.removeAllListeners();
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0wvb
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    if (!TextUtils.isEmpty(bdpInfoWindowOptions.getContent())) {
                        marker.showInfoWindow();
                        animatorSet2.start();
                    }
                    this.d.f.hideInfoWindow();
                    this.d.f = marker;
                }
            });
            animatorSet.start();
            return true;
        }
        marker.showInfoWindow();
        animatorSet2.start();
        this.f = marker;
        return true;
    }

    public final void LIZ(Marker marker, BdpInfoWindowOptions bdpInfoWindowOptions) {
        int color;
        BdpInfoWindowOptions bdpInfoWindowOptions2 = bdpInfoWindowOptions;
        if (bdpInfoWindowOptions2 == null) {
            bdpInfoWindowOptions2 = new BdpInfoWindowOptions(null);
        }
        FrameLayout frameLayout = new FrameLayout(this.e);
        int iRound = Math.round(UIUtils.dip2Px(this.e, (float) bdpInfoWindowOptions2.getAnchorX()));
        int iRound2 = Math.round(UIUtils.dip2Px(this.e, (float) bdpInfoWindowOptions2.getAnchorY()));
        frameLayout.setBackgroundColor(0);
        frameLayout.setClickable(false);
        TextView textView = new TextView(this.e);
        String content = bdpInfoWindowOptions2.getContent();
        String title = marker.getTitle();
        bdpInfoWindowOptions2.title = title;
        float fontSize = (float) bdpInfoWindowOptions2.getFontSize();
        if (fontSize < 0.0f) {
            fontSize = 12.0f;
        }
        if ((!TextUtils.isEmpty(content) || !TextUtils.isEmpty(title)) && fontSize != 0.0f) {
            if (!TextUtils.isEmpty(content)) {
                textView.setText(content);
            } else {
                textView.setMaxWidth((int) UIUtils.dip2Px(this.e, 164.0f));
                textView.setText(title);
            }
            textView.setTextSize(fontSize);
            textView.setTextColor(UIUtils.parseColor(UIUtils.rgbaToFullARGBStr(bdpInfoWindowOptions2.getColor(), "#222222"), "#222222"));
            float fDip2Px = UIUtils.dip2Px(this.e, (float) bdpInfoWindowOptions2.getBorderRadius());
            final float fDip2Px2 = UIUtils.dip2Px(this.e, 5.0f);
            final float fDip2Px3 = UIUtils.dip2Px(this.e, 12.0f);
            String bgColor = bdpInfoWindowOptions2.getBgColor();
            C1803690wvc c1803690wvc = new C1803690wvc(fDip2Px2, fDip2Px3) { // from class: X.0wva
                public final float LJFF;
                public final float LJI;

                @Override // android.graphics.drawable.Drawable
                public final void draw(Canvas canvas) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    this.LIZ.setColor(this.LIZLLL);
                    this.LIZ.setStyle(Paint.Style.FILL);
                    RectF rectF = new RectF(getBounds());
                    float f = this.LIZJ;
                    float f2 = 2;
                    float f3 = f / f2;
                    rectF.bottom = (rectF.bottom - this.LJFF) - f;
                    rectF.top += f3;
                    rectF.left += f3;
                    rectF.right -= f3;
                    float f4 = this.LIZIZ;
                    canvas.drawRoundRect(rectF, f4, f4, this.LIZ);
                    Path path = new Path();
                    float f5 = 1;
                    path.moveTo(((rectF.right + rectF.left) - this.LJI) / f2, rectF.bottom - f5);
                    path.lineTo((rectF.right + rectF.left) / f2, (rectF.bottom + this.LJFF) - f5);
                    path.lineTo(((rectF.right + rectF.left) + this.LJI) / f2, rectF.bottom - f5);
                    path.close();
                    canvas.drawPath(path, this.LIZ);
                    if (this.LIZJ != 0.0f) {
                        this.LIZ.setStyle(Paint.Style.STROKE);
                        this.LIZ.setColor(this.LJ);
                        this.LIZ.setStrokeWidth(this.LIZJ);
                        Paint paint = new Paint(1);
                        paint.setColor(this.LIZLLL);
                        paint.setStyle(Paint.Style.STROKE);
                        paint.setStrokeWidth(this.LIZJ + f5);
                        float f6 = this.LIZIZ;
                        canvas.drawRoundRect(rectF, f6, f6, this.LIZ);
                        float f7 = rectF.left;
                        float f8 = this.LIZIZ;
                        float f9 = rectF.bottom;
                        canvas.drawLine(f7 + f8, f9, rectF.right - f8, f9, paint);
                        Path path2 = new Path();
                        path2.moveTo(rectF.left + this.LIZIZ, rectF.bottom);
                        path2.lineTo(((rectF.right + rectF.left) - this.LJI) / f2, rectF.bottom);
                        path2.lineTo((rectF.right + rectF.left) / f2, rectF.bottom + this.LJFF);
                        path2.lineTo(((rectF.right + rectF.left) + this.LJI) / f2, rectF.bottom);
                        path2.lineTo(rectF.right - this.LIZIZ, rectF.bottom);
                        canvas.drawPath(path2, this.LIZ);
                    }
                }

                {
                    this.LJFF = fDip2Px2;
                    this.LJI = fDip2Px3;
                }
            };
            if (c1803690wvc.LIZIZ != fDip2Px) {
                c1803690wvc.LIZIZ = fDip2Px;
                c1803690wvc.invalidateSelf();
            }
            if (bgColor != null && c1803690wvc.LIZLLL != (color = UIUtils.parseColor(UIUtils.rgbaToFullARGBStr(bgColor, "#FFFFFFFF"), "#FFFFFFFF"))) {
                c1803690wvc.LIZLLL = color;
                c1803690wvc.invalidateSelf();
            }
            int iDip2Px = (int) UIUtils.dip2Px(this.e, (float) bdpInfoWindowOptions2.getPadding());
            if (bdpInfoWindowOptions2.getBorderWidth() != 0.0d) {
                float fDip2Px4 = UIUtils.dip2Px(this.e, (float) bdpInfoWindowOptions2.getBorderWidth());
                iDip2Px = (int) (iDip2Px + (fDip2Px4 / 2.0f));
                int color2 = UIUtils.parseColor(UIUtils.rgbaToFullARGBStr(bdpInfoWindowOptions2.getBorderColor(), "#000000"), "#000000");
                if (c1803690wvc.LIZJ != fDip2Px4) {
                    c1803690wvc.LIZJ = fDip2Px4;
                    c1803690wvc.invalidateSelf();
                }
                if (c1803690wvc.LJ != color2) {
                    c1803690wvc.LJ = color2;
                    c1803690wvc.invalidateSelf();
                }
            }
            textView.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
            textView.setGravity(bdpInfoWindowOptions2.getTextAlign().getGravity());
            textView.setBackground(c1803690wvc);
            textView.setPadding(iDip2Px, iDip2Px, iDip2Px, (int) (iDip2Px + fDip2Px2));
            textView.setEllipsize(TextUtils.TruncateAt.END);
            frameLayout.addView(textView);
            ((ViewGroup.MarginLayoutParams) textView.getLayoutParams()).setMargins(Math.max(iRound, 0), Math.max(iRound2, 0), Math.abs(Math.min(iRound, 0)), Math.abs(Math.min(iRound2, 0)));
        }
        ((HashMap) this.a).put(marker, frameLayout);
        ((HashMap) this.b).put(marker, bdpInfoWindowOptions2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setInterpolator(new BdpCubicBezierInterpolator(0.39d, 0.57d, 0.56d, 1.0d));
        animatorSetArr[0].play(ObjectAnimator.ofFloat(frameLayout, "translationY", 0.0f, -10.0f).setDuration(150L)).with(ObjectAnimator.ofFloat(frameLayout, "alpha", 0.0f, 1.0f).setDuration(150L));
        ObjectAnimator duration = ObjectAnimator.ofFloat(frameLayout, "alpha", 1.0f, 0.0f).setDuration(300L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        AnimatorSet[] animatorSetArr = {animatorSet, animatorSet2};
        animatorSet2.setInterpolator(new BdpCubicBezierInterpolator(0.39d, 0.57d, 0.56d, 1.0d));
        animatorSetArr[1].play(duration);
        ((HashMap) this.d).put(marker, animatorSetArr);
    }
}
