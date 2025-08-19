package com.alibaba.gaiax.render.view;

import X.C2296541Eo5;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.context.GXTemplateContext;
import com.alibaba.gaiax.render.view.basic.GXIconFont;
import com.alibaba.gaiax.render.view.basic.GXShadowLayout;
import com.alibaba.gaiax.render.view.basic.GXText;
import com.alibaba.gaiax.render.view.container.GXContainerViewAdapter;
import com.alibaba.gaiax.template.GXGridConfig;
import com.alibaba.gaiax.template.GXLinearColor;
import com.alibaba.gaiax.template.GXStyle;
import com.alibaba.gaiax.template.GXStyleConvert;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class GXViewExtKt {
    public static final boolean isContainShadowLayout(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        if (childCount >= 0) {
            for (int i = 0; !(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i) instanceof GXShadowLayout); i++) {
                if (i != childCount) {
                }
            }
            return true;
        }
        return false;
    }

    public static final void resetPropAnimation(View resetPropAnimation) {
        Intrinsics.checkNotNullParameter(resetPropAnimation, "$this$resetPropAnimation");
        resetPropAnimation.setTranslationX(0.0f);
        resetPropAnimation.setTranslationY(0.0f);
        resetPropAnimation.setScaleX(1.0f);
        resetPropAnimation.setScaleY(1.0f);
        resetPropAnimation.setRotation(0.0f);
    }

    public static final void setSpanSizeLookup(View setSpanSizeLookup) {
        final int itemCount;
        Intrinsics.checkNotNullParameter(setSpanSizeLookup, "$this$setSpanSizeLookup");
        if (setSpanSizeLookup instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) setSpanSizeLookup;
            if (recyclerView.getLayoutManager() instanceof GridLayoutManager) {
                RecyclerView.Adapter adapter = recyclerView.getAdapter();
                if (adapter != null) {
                    itemCount = adapter.getItemCount();
                } else {
                    itemCount = 1;
                }
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (layoutManager != null) {
                    final int spanCount = ((GridLayoutManager) layoutManager).getSpanCount();
                    RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
                    if (layoutManager2 != null) {
                        ((GridLayoutManager) layoutManager2).setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: com.alibaba.gaiax.render.view.GXViewExtKt.setSpanSizeLookup.1
                            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                            public int getSpanSize(int i) {
                                if (itemCount - 1 != i) {
                                    return 1;
                                }
                                return spanCount;
                            }
                        });
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                }
                throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            }
        }
    }

    public static final void setDisplay(View setDisplay, Integer num) {
        Intrinsics.checkNotNullParameter(setDisplay, "$this$setDisplay");
        if (num != null) {
            setDisplay.setVisibility(num.intValue());
        }
    }

    public static final void setTextAlign(GXText setTextAlign, int i) {
        Intrinsics.checkNotNullParameter(setTextAlign, "$this$setTextAlign");
        setTextAlign.setGravity(i);
    }

    public static final void setTextFontFamily(GXText setTextFontFamily, Typeface typeface) {
        Intrinsics.checkNotNullParameter(setTextFontFamily, "$this$setTextFontFamily");
        setTextFontFamily.setTypeface(typeface);
    }

    public static final void overflowOnParents(View view, boolean z) {
        Object parent = view.getParent();
        if (parent != null) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).setClipChildren(z);
            }
            if ((parent instanceof View) && !(parent instanceof RecyclerView)) {
                overflowOnParents((View) parent, z);
            }
        }
    }

    public static final void setFontBackgroundImage(GXText setFontBackgroundImage, GXLinearColor gXLinearColor) {
        Intrinsics.checkNotNullParameter(setFontBackgroundImage, "$this$setFontBackgroundImage");
        if (gXLinearColor != null) {
            setFontBackgroundImage.setTextColor(ViewCompat.MEASURED_STATE_MASK);
            TextPaint paint = setFontBackgroundImage.getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "this.paint");
            paint.setShader(gXLinearColor.createShader(setFontBackgroundImage));
        }
    }

    public static final void setFontSize(GXText setFontSize, Float f) {
        Intrinsics.checkNotNullParameter(setFontSize, "$this$setFontSize");
        if (f != null && f.floatValue() >= 0) {
            setFontSize.setTextSize(0, f.floatValue());
        }
    }

    public static final void setFontTextDecoration(GXText setFontTextDecoration, Integer num) {
        Intrinsics.checkNotNullParameter(setFontTextDecoration, "$this$setFontTextDecoration");
        if (num != null) {
            TextPaint paint = setFontTextDecoration.getPaint();
            Intrinsics.checkNotNullExpressionValue(paint, "this.paint");
            paint.setFlags(num.intValue());
        }
    }

    public static final void setFontTextOverflow(GXText setFontTextOverflow, GXStyle style) {
        Intrinsics.checkNotNullParameter(setFontTextOverflow, "$this$setFontTextOverflow");
        Intrinsics.checkNotNullParameter(style, "style");
        if (style.getFontTextOverflow() == null) {
            setFontTextOverflow.setEllipsize(null);
        } else {
            setFontTextOverflow.setEllipsize(style.getFontTextOverflow());
        }
    }

    public static final void setOpacity(View setOpacity, Float f) {
        Intrinsics.checkNotNullParameter(setOpacity, "$this$setOpacity");
        if (f != null) {
            f.floatValue();
            setOpacity.setAlpha(f.floatValue());
        }
    }

    public static final void setScrollContainerPadding(View setScrollContainerPadding, Rect padding) {
        Intrinsics.checkNotNullParameter(setScrollContainerPadding, "$this$setScrollContainerPadding");
        Intrinsics.checkNotNullParameter(padding, "padding");
        if (setScrollContainerPadding instanceof RecyclerView) {
            setScrollContainerPadding.setPadding(padding.left, padding.top, padding.right, padding.bottom);
        }
    }

    public static final void setTextLineHeight(GXText setTextLineHeight, float f) {
        Intrinsics.checkNotNullParameter(setTextLineHeight, "$this$setTextLineHeight");
        int fontMetricsInt = setTextLineHeight.getPaint().getFontMetricsInt(null);
        if (((int) f) != fontMetricsInt) {
            setTextLineHeight.setLineSpacing(f - fontMetricsInt, 1.0f);
        }
    }

    public static final void setVerticalScrollContainerLineSpacing(View setVerticalScrollContainerLineSpacing, final int i) {
        Intrinsics.checkNotNullParameter(setVerticalScrollContainerLineSpacing, "$this$setVerticalScrollContainerLineSpacing");
        if (setVerticalScrollContainerLineSpacing instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) setVerticalScrollContainerLineSpacing;
            if (recyclerView.getItemDecorationCount() > 0) {
                return;
            }
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.alibaba.gaiax.render.view.GXViewExtKt$setVerticalScrollContainerLineSpacing$decoration$1
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    if (parent.getAdapter() != null) {
                        int childLayoutPosition = parent.getChildLayoutPosition(view);
                        RecyclerView.Adapter adapter = parent.getAdapter();
                        Intrinsics.checkNotNull(adapter);
                        Intrinsics.checkNotNullExpressionValue(adapter, "parent.adapter!!");
                        if (childLayoutPosition != adapter.getItemCount() - 1) {
                            outRect.bottom = i;
                        }
                    }
                }
            });
        }
    }

    public static final void setFontColor(GXText setFontColor, GXStyle style) {
        Intrinsics.checkNotNullParameter(setFontColor, "$this$setFontColor");
        Intrinsics.checkNotNullParameter(style, "style");
        if (style.getFontColor() != null) {
            setFontColor.setTextColor(style.getFontColor().value(setFontColor.getContext()));
        } else {
            setFontColor.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        }
    }

    public static final void setFontLines(GXText setFontLines, Integer num) {
        Intrinsics.checkNotNullParameter(setFontLines, "$this$setFontLines");
        if (num != null && num.intValue() != 1) {
            if (num.intValue() == 0) {
                setFontLines.setMaxLines(UserPublishActiveness.INVALID_VALUE);
                return;
            } else {
                setFontLines.setMaxLines(num.intValue());
                return;
            }
        }
        setFontLines.setMaxLines(1);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0038 A[PHI: r3
      0x0038: PHI (r3v1 int) = (r3v0 int), (r3v6 int) binds: [B:19:0x0035, B:8:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003c A[PHI: r2 r3
      0x003c: PHI (r2v1 int) = (r2v0 int), (r2v4 int) binds: [B:22:0x0039, B:11:0x0020] A[DONT_GENERATE, DONT_INLINE]
      0x003c: PHI (r3v2 int) = (r3v1 int), (r3v5 int) binds: [B:22:0x0039, B:11:0x0020] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void setFontPadding(com.alibaba.gaiax.render.view.basic.GXText r5, X.C2283341EIv<com.alibaba.gaiax.template.GXSize> r6) {
        /*
            java.lang.String r0 = "$this$setFontPadding"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r4 = 0
            if (r6 == 0) goto L34
            T r0 = r6.LIZ
            com.alibaba.gaiax.template.GXSize r0 = (com.alibaba.gaiax.template.GXSize) r0
            if (r0 == 0) goto L34
            int r3 = r0.getValueInt()
        L12:
            T r0 = r6.LIZJ
            com.alibaba.gaiax.template.GXSize r0 = (com.alibaba.gaiax.template.GXSize) r0
            if (r0 == 0) goto L38
            int r2 = r0.getValueInt()
        L1c:
            T r0 = r6.LIZIZ
            com.alibaba.gaiax.template.GXSize r0 = (com.alibaba.gaiax.template.GXSize) r0
            if (r0 == 0) goto L3c
            int r1 = r0.getValueInt()
        L26:
            T r0 = r6.LIZLLL
            com.alibaba.gaiax.template.GXSize r0 = (com.alibaba.gaiax.template.GXSize) r0
            if (r0 == 0) goto L30
            int r4 = r0.getValueInt()
        L30:
            r5.setPadding(r3, r2, r1, r4)
            return
        L34:
            r3 = 0
            if (r6 == 0) goto L38
            goto L12
        L38:
            r2 = 0
            if (r6 == 0) goto L3c
            goto L1c
        L3c:
            r1 = 0
            if (r6 == 0) goto L30
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.gaiax.render.view.GXViewExtKt.setFontPadding(com.alibaba.gaiax.render.view.basic.GXText, X.1EIv):void");
    }

    public static final void setFontTextAlign(GXText setFontTextAlign, GXStyle style) {
        Intrinsics.checkNotNullParameter(setFontTextAlign, "$this$setFontTextAlign");
        Intrinsics.checkNotNullParameter(style, "style");
        if (style.getFontTextAlign() != null) {
            setTextAlign(setFontTextAlign, style.getFontTextAlign().intValue() | 16);
        } else {
            setTextAlign(setFontTextAlign, 19);
        }
    }

    public static final void setHorizontalScrollContainerLineSpacing(View setHorizontalScrollContainerLineSpacing, final int i) {
        Intrinsics.checkNotNullParameter(setHorizontalScrollContainerLineSpacing, "$this$setHorizontalScrollContainerLineSpacing");
        if (setHorizontalScrollContainerLineSpacing instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) setHorizontalScrollContainerLineSpacing;
            if (recyclerView.getItemDecorationCount() > 0) {
                return;
            }
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.alibaba.gaiax.render.view.GXViewExtKt$setHorizontalScrollContainerLineSpacing$decoration$1
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    if (parent.getAdapter() != null) {
                        int childLayoutPosition = parent.getChildLayoutPosition(view);
                        RecyclerView.Adapter adapter = parent.getAdapter();
                        Intrinsics.checkNotNull(adapter);
                        Intrinsics.checkNotNullExpressionValue(adapter, "parent.adapter!!");
                        if (childLayoutPosition != adapter.getItemCount() - 1) {
                            outRect.right = i;
                        }
                    }
                }
            });
        }
    }

    public static final void setOverflow(final View setOverflow, Boolean bool) {
        final boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(setOverflow, "$this$setOverflow");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (setOverflow instanceof ViewGroup) {
            if (!zBooleanValue) {
                ((ViewGroup) setOverflow).setClipChildren(false);
                TimonTransmit.android_view_View_post(setOverflow, new Runnable() { // from class: com.alibaba.gaiax.render.view.GXViewExtKt.setOverflow.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ViewParent parent = setOverflow.getParent();
                        if (!(parent instanceof ViewGroup)) {
                            parent = null;
                        }
                        ViewGroup viewGroup = (ViewGroup) parent;
                        if (viewGroup != null) {
                            viewGroup.setClipChildren(zBooleanValue);
                        }
                        View view = setOverflow;
                        if ((view instanceof GXIRootView) && GXViewExtKt.isContainShadowLayout((ViewGroup) view)) {
                            GXViewExtKt.overflowOnParents(setOverflow, zBooleanValue);
                        }
                    }
                });
            } else {
                ((ViewGroup) setOverflow).setClipChildren(zBooleanValue);
            }
        }
    }

    public static final void setFontFamilyAndFontWeight(GXText setFontFamilyAndFontWeight, GXStyle style) {
        Intrinsics.checkNotNullParameter(setFontFamilyAndFontWeight, "$this$setFontFamilyAndFontWeight");
        Intrinsics.checkNotNullParameter(style, "style");
        if (style.getFontFamily() != null) {
            setFontFamilyAndFontWeight.setTypeface(style.getFontFamily());
        } else if (style.getFontWeight() != null) {
            setFontFamilyAndFontWeight.setTypeface(style.getFontWeight());
        } else {
            setFontFamilyAndFontWeight.setTypeface(null);
        }
        if (setFontFamilyAndFontWeight instanceof GXIconFont) {
            GXRegisterCenter.GXIExtensionCompatibility extensionCompatibility$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionCompatibility$GaiaX();
            if (extensionCompatibility$GaiaX != null && extensionCompatibility$GaiaX.isPreventIconFontTypefaceThrowException()) {
                setFontFamilyAndFontWeight.setTypeface(GXStyleConvert.Companion.getInstance().fontFamily("iconfont"));
            } else if (style.getFontFamily() != null) {
            } else {
                throw new IllegalArgumentException("GXIconFont view must have font family property");
            }
        }
    }

    public static final void setFontTextLineHeight(GXText setFontTextLineHeight, GXStyle style) {
        Intrinsics.checkNotNullParameter(setFontTextLineHeight, "$this$setFontTextLineHeight");
        Intrinsics.checkNotNullParameter(style, "style");
        if (style.getFontLineHeight() != null) {
            float valueFloat = style.getFontLineHeight().getValueFloat();
            GXRegisterCenter.GXIExtensionDynamicProperty extensionDynamicProperty$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionDynamicProperty$GaiaX();
            if (extensionDynamicProperty$GaiaX != null) {
                GXRegisterCenter.GXIExtensionDynamicProperty.GXParams gXParams = new GXRegisterCenter.GXIExtensionDynamicProperty.GXParams("line-height", Float.valueOf(valueFloat));
                gXParams.setCssStyle(style);
                Object objConvert = extensionDynamicProperty$GaiaX.convert(gXParams);
                if (objConvert != null) {
                    setTextLineHeight(setFontTextLineHeight, ((Float) objConvert).floatValue());
                    return;
                }
            }
            setTextLineHeight(setFontTextLineHeight, valueFloat);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void setBackgroundColorAndBackgroundImageWithRadius(android.view.View r6, com.alibaba.gaiax.template.GXStyle r7) {
        /*
            java.lang.String r0 = "$this$setBackgroundColorAndBackgroundImageWithRadius"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r5 = 0
            if (r7 == 0) goto L79
            com.alibaba.gaiax.template.GXLinearColor r0 = r7.getBackgroundImage()
            if (r0 == 0) goto L45
            boolean r0 = r6 instanceof com.alibaba.gaiax.render.view.basic.GXText
            if (r0 != 0) goto L1d
            com.alibaba.gaiax.template.GXLinearColor r0 = r7.getBackgroundImage()
            android.graphics.drawable.GradientDrawable r0 = r0.createDrawable()
            r6.setBackground(r0)
        L1d:
            android.graphics.drawable.Drawable r0 = r6.getBackground()
            boolean r0 = r0 instanceof com.alibaba.gaiax.render.view.drawable.GXColorGradientDrawable
            if (r0 != 0) goto L2d
            android.graphics.drawable.Drawable r0 = r6.getBackground()
            boolean r0 = r0 instanceof com.alibaba.gaiax.render.view.drawable.GXLinearColorGradientDrawable
            if (r0 == 0) goto L44
        L2d:
            android.graphics.drawable.Drawable r1 = r6.getBackground()
            if (r1 == 0) goto L7d
            android.graphics.drawable.GradientDrawable r1 = (android.graphics.drawable.GradientDrawable) r1
            if (r7 == 0) goto L41
            com.alibaba.gaiax.template.GXRoundedCorner r0 = r7.getBorderRadius()
            if (r0 == 0) goto L41
            float[] r5 = r0.getValue()
        L41:
            r1.setCornerRadii(r5)
        L44:
            return
        L45:
            if (r7 == 0) goto L79
            com.alibaba.gaiax.template.GXColor r0 = r7.getBackgroundColor()
            if (r0 == 0) goto L79
            com.alibaba.gaiax.render.view.drawable.GXColorGradientDrawable r4 = new com.alibaba.gaiax.render.view.drawable.GXColorGradientDrawable
            android.graphics.drawable.GradientDrawable$Orientation r3 = android.graphics.drawable.GradientDrawable.Orientation.LEFT_RIGHT
            r0 = 2
            int[] r2 = new int[r0]
            com.alibaba.gaiax.template.GXColor r1 = r7.getBackgroundColor()
            android.content.Context r0 = r6.getContext()
            int r1 = r1.value(r0)
            r0 = 0
            r2[r0] = r1
            com.alibaba.gaiax.template.GXColor r1 = r7.getBackgroundColor()
            android.content.Context r0 = r6.getContext()
            int r1 = r1.value(r0)
            r0 = 1
            r2[r0] = r1
            r4.<init>(r3, r2)
            r6.setBackground(r4)
            goto L1d
        L79:
            r6.setBackground(r5)
            goto L1d
        L7d:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.gaiax.render.view.GXViewExtKt.setBackgroundColorAndBackgroundImageWithRadius(android.view.View, com.alibaba.gaiax.template.GXStyle):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006d A[PHI: r3
      0x006d: PHI (r3v1 float[]) = (r3v0 float[]), (r3v14 float[]) binds: [B:31:0x006a, B:8:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071 A[PHI: r3 r7
      0x0071: PHI (r3v2 float[]) = (r3v1 float[]), (r3v13 float[]) binds: [B:34:0x006e, B:11:0x0024] A[DONT_GENERATE, DONT_INLINE]
      0x0071: PHI (r7v1 java.lang.Float) = (r7v0 java.lang.Float), (r7v4 java.lang.Float) binds: [B:34:0x006e, B:11:0x0024] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void setRoundCornerRadiusAndRoundCornerBorder(android.view.View r8, com.alibaba.gaiax.template.GXStyle r9) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.gaiax.render.view.GXViewExtKt.setRoundCornerRadiusAndRoundCornerBorder(android.view.View, com.alibaba.gaiax.template.GXStyle):void");
    }

    public static final void setScrollContainerDirection(View setScrollContainerDirection, int i, C2296541Eo5 c2296541Eo5) {
        boolean zIsNeedForceRefresh;
        float f;
        Intrinsics.checkNotNullParameter(setScrollContainerDirection, "$this$setScrollContainerDirection");
        if (setScrollContainerDirection instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) setScrollContainerDirection;
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (!(adapter instanceof GXContainerViewAdapter)) {
                adapter = null;
            }
            GXContainerViewAdapter gXContainerViewAdapter = (GXContainerViewAdapter) adapter;
            if (gXContainerViewAdapter != null) {
                if (c2296541Eo5 != null) {
                    f = c2296541Eo5.LIZJ;
                } else {
                    f = 0.0f;
                }
                zIsNeedForceRefresh = gXContainerViewAdapter.isNeedForceRefresh(f);
            } else {
                zIsNeedForceRefresh = false;
            }
            if (recyclerView.getLayoutManager() == null || zIsNeedForceRefresh) {
                recyclerView.setLayoutManager(null);
                recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), i, false));
            }
        }
    }

    public static final void setHidden(View setHidden, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(setHidden, "$this$setHidden");
        if (num != null) {
            if (num.intValue() == 0 && num2 != null && num2.intValue() == 4) {
                setHidden.setVisibility(num2.intValue());
                return;
            } else if (num.intValue() == 0 && num2 != null && num2.intValue() == 0) {
                setHidden.setVisibility(num2.intValue());
                return;
            } else {
                setHidden.setVisibility(num.intValue());
                return;
            }
        }
        if (num2 == null) {
            return;
        }
        setHidden.setVisibility(num2.intValue());
    }

    public static final void setHorizontalScrollContainerLineSpacing(View setHorizontalScrollContainerLineSpacing, final int i, final int i2, final int i3) {
        Intrinsics.checkNotNullParameter(setHorizontalScrollContainerLineSpacing, "$this$setHorizontalScrollContainerLineSpacing");
        if (setHorizontalScrollContainerLineSpacing instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) setHorizontalScrollContainerLineSpacing;
            if (recyclerView.getItemDecorationCount() > 0) {
                return;
            }
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.alibaba.gaiax.render.view.GXViewExtKt$setHorizontalScrollContainerLineSpacing$decoration$2
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    if (parent.getAdapter() != null) {
                        int childLayoutPosition = parent.getChildLayoutPosition(view);
                        if (childLayoutPosition == 0) {
                            outRect.left = i;
                            outRect.right = i3;
                            return;
                        }
                        RecyclerView.Adapter adapter = parent.getAdapter();
                        Intrinsics.checkNotNull(adapter);
                        Intrinsics.checkNotNullExpressionValue(adapter, "parent.adapter!!");
                        if (childLayoutPosition == adapter.getItemCount() - 1) {
                            outRect.right = i2;
                        } else {
                            outRect.right = i3;
                        }
                    }
                }
            });
        }
    }

    public static final void setGridContainerItemSpacingAndRowSpacing(View setGridContainerItemSpacingAndRowSpacing, final Rect padding, final int i, final int i2) {
        Intrinsics.checkNotNullParameter(setGridContainerItemSpacingAndRowSpacing, "$this$setGridContainerItemSpacingAndRowSpacing");
        Intrinsics.checkNotNullParameter(padding, "padding");
        if (setGridContainerItemSpacingAndRowSpacing instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) setGridContainerItemSpacingAndRowSpacing;
            if (recyclerView.getItemDecorationCount() > 0) {
                recyclerView.removeItemDecorationAt(0);
            }
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.alibaba.gaiax.render.view.GXViewExtKt$setGridContainerItemSpacingAndRowSpacing$decoration$1
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    int itemCount;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                    if (layoutManager != null) {
                        GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                        int childAdapterPosition = parent.getChildAdapterPosition(view);
                        RecyclerView.Adapter adapter = parent.getAdapter();
                        if (adapter != null) {
                            itemCount = adapter.getItemCount();
                        } else {
                            itemCount = 0;
                        }
                        int spanCount = gridLayoutManager.getSpanCount();
                        int orientation = gridLayoutManager.getOrientation();
                        int i3 = parent.getLayoutParams().height;
                        int i4 = view.getLayoutParams().height;
                        if (orientation == 1 && (itemCount * 1.0f) / spanCount <= 1 && i4 > 0 && i3 > 0) {
                            int i5 = (int) ((i3 - i4) / 2.0f);
                            Rect rect = padding;
                            setSingleGridOffset(i, new Rect(rect.left, i5, rect.right, i5), 1, spanCount, outRect, childAdapterPosition, itemCount);
                            return;
                        }
                        setGridOffset(i, i2, padding, orientation, spanCount, outRect, childAdapterPosition, itemCount);
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                }

                private final void setSingleGridOffset(float f, Rect rect, int i3, int i4, Rect rect2, int i5, int i6) {
                    float f2;
                    float f3;
                    float f4 = i4 - 1;
                    int i7 = rect.left;
                    int i8 = rect.right;
                    float f5 = ((f * f4) + (i7 + i8)) / i4;
                    int i9 = i5 % i4;
                    int i10 = rect.top;
                    float f6 = i10;
                    int i11 = rect.bottom;
                    float f7 = i11;
                    if (i7 == 0 && i8 == 0 && i10 == 0 && i11 == 0) {
                        f2 = (i9 * f5) / f4;
                    } else {
                        if (i4 == 1) {
                            f2 = i7;
                            f3 = i8;
                            rect2.left = (int) f2;
                            rect2.top = (int) f6;
                            rect2.right = (int) f3;
                            rect2.bottom = (int) f7;
                        }
                        f2 = ((i9 * ((f5 - i7) - i8)) / f4) + ((i7 + i8) / 2);
                    }
                    f3 = f5 - f2;
                    rect2.left = (int) f2;
                    rect2.top = (int) f6;
                    rect2.right = (int) f3;
                    rect2.bottom = (int) f7;
                }

                private final void setGridOffset(float f, float f2, Rect rect, int i3, int i4, Rect rect2, int i5, int i6) {
                    int i7;
                    float f3;
                    float f4;
                    float f5;
                    int i8;
                    float f6;
                    float f7 = 0.0f;
                    if (i3 == 1) {
                        float f8 = i4 - 1;
                        int i9 = rect.left;
                        int i10 = rect.right;
                        float f9 = ((f * f8) + (i9 + i10)) / i4;
                        int i11 = i5 % i4;
                        int i12 = i5 / i4;
                        if (i9 == 0 && i10 == 0 && rect.top == 0 && rect.bottom == 0) {
                            f7 = (i11 * f9) / f8;
                            f5 = f9 - f7;
                            if (i6 / i4 == i12) {
                                f4 = 0.0f;
                                f3 = 0.0f;
                            } else {
                                f4 = f2;
                                f3 = 0.0f;
                            }
                        } else {
                            if (i5 < i4) {
                                int i13 = rect.top;
                                if (i13 != 0) {
                                    f7 = i13;
                                }
                            } else if (i6 / i4 == i12 && (i8 = rect.bottom) != 0) {
                                f2 = i8;
                            }
                            if (i4 == 1) {
                                f6 = i9;
                                f5 = i10;
                            } else {
                                f6 = ((i11 * ((f9 - i9) - i10)) / f8) + ((i9 + i10) / 2);
                                f5 = f9 - f6;
                            }
                            f4 = f2;
                            f3 = f7;
                            f7 = f6;
                        }
                    } else {
                        float f10 = i4 - 1;
                        int i14 = rect.top;
                        int i15 = rect.bottom;
                        float f11 = ((f * f10) + (i14 + i15)) / i4;
                        int i16 = i5 % i4;
                        int i17 = i5 / i4;
                        int i18 = rect.left;
                        if (i18 == 0 && rect.right == 0 && i14 == 0 && i15 == 0) {
                            f3 = (i16 * f11) / f10;
                            f4 = f11 - f3;
                            f5 = i6 / i4 == i17 ? 0.0f : f2;
                        } else {
                            if (i5 < i4) {
                                if (i18 != 0) {
                                    f7 = i18;
                                }
                            } else if (i6 / i4 == i17 && (i7 = rect.right) != 0) {
                                f2 = i7;
                            }
                            f3 = ((i16 * ((f11 - i14) - i15)) / f10) + ((i14 + i15) / 2);
                            f4 = f11 - f3;
                            f5 = f2;
                        }
                    }
                    rect2.left = (int) f7;
                    rect2.top = (int) f3;
                    rect2.right = (int) f5;
                    rect2.bottom = (int) f4;
                }
            });
        }
    }

    public static final void setGridContainerDirection(final View setGridContainerDirection, GXTemplateContext context, GXGridConfig config, C2296541Eo5 c2296541Eo5) {
        boolean zIsNeedForceRefresh;
        float f;
        Intrinsics.checkNotNullParameter(setGridContainerDirection, "$this$setGridContainerDirection");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        final int direction = config.getDirection();
        final int iColumn = config.column(context);
        final boolean scrollEnable = config.getScrollEnable();
        if (setGridContainerDirection instanceof RecyclerView) {
            RecyclerView recyclerView = (RecyclerView) setGridContainerDirection;
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (!(adapter instanceof GXContainerViewAdapter)) {
                adapter = null;
            }
            GXContainerViewAdapter gXContainerViewAdapter = (GXContainerViewAdapter) adapter;
            if (gXContainerViewAdapter != null) {
                if (c2296541Eo5 != null) {
                    f = c2296541Eo5.LIZJ;
                } else {
                    f = 0.0f;
                }
                zIsNeedForceRefresh = gXContainerViewAdapter.isNeedForceRefresh(f);
            } else {
                zIsNeedForceRefresh = false;
            }
            if (recyclerView.getLayoutManager() != null && !zIsNeedForceRefresh) {
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (layoutManager != null) {
                    ((GridLayoutManager) layoutManager).setSpanCount(iColumn);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            }
            recyclerView.setLayoutManager(null);
            final Context context2 = recyclerView.getContext();
            final boolean z = false;
            recyclerView.setLayoutManager(new GridLayoutManager(context2, iColumn, direction, z) { // from class: com.alibaba.gaiax.render.view.GXViewExtKt$setGridContainerDirection$target$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public boolean canScrollHorizontally() {
                    return false;
                }

                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public boolean canScrollVertically() {
                    if (direction == 1 && scrollEnable) {
                        return true;
                    }
                    return false;
                }
            });
        }
    }
}
