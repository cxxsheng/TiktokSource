package com.bytedance.android.ec.store.product.widget;

import X.AbstractC23464091f;
import X.C0XNL;
import X.C357840Dtj;
import X.C606060Nj7;
import X.InterfaceC605660NiT;
import Y.ACListenerS8S0201000_14;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.text.TextUtilsCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.internal.FlowLayout;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public class ECTagFlowLayout extends FlowLayout {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public AbstractC23464091f<?> f;
    public final Set<Integer> g;
    public InterfaceC605660NiT h;
    public final List<List<View>> i;
    public final List<Integer> j;
    public final List<Integer> k;
    public List<View> l;

    public final AbstractC23464091f<?> getAdapter() {
        return this.f;
    }

    public final List<List<View>> getAllViews() {
        return this.i;
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_default", super.onSaveInstanceState());
        StringBuilder sb = new StringBuilder();
        if (((HashSet) this.g).size() > 0) {
            Iterator it = ((HashSet) this.g).iterator();
            while (it.hasNext()) {
                sb.append(((Number) it.next()).intValue());
                sb.append("|");
            }
            sb.deleteCharAt(sb.length() - 1);
        }
        bundle.putString("key_choose_pos", sb.toString());
        return bundle;
    }

    public final void setOnTagClickListener(InterfaceC605660NiT interfaceC605660NiT) {
        this.h = interfaceC605660NiT;
    }

    @Override // com.google.android.material.internal.FlowLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.sto.pro14.w.ECTagFlowLayout", "com_bytedance_android_ec_store_product_widget_ECTagFlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) throws NumberFormatException {
        List listSplit$default;
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            String string = bundle.getString("key_choose_pos");
            if (!TextUtils.isEmpty(string)) {
                if (string != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{"\\|"}, false, 0, 6, (Object) null)) != null) {
                    String[] strArr = (String[]) listSplit$default.toArray(new String[0]);
                    if (strArr != null) {
                        for (String str : strArr) {
                            int i = Integer.parseInt(str);
                            ((HashSet) this.g).add(Integer.valueOf(i));
                            View childAt = getChildAt(i);
                            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.bytedance.android.ec.store.product.widget.TagView");
                            C606060Nj7 c606060Nj7 = (C606060Nj7) childAt;
                            c606060Nj7.setChecked(true);
                            if (this.f != null) {
                                c606060Nj7.getTagView();
                            }
                        }
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            }
            super.onRestoreInstanceState(bundle.getParcelable("key_default"));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final <T> void setAdapter(AbstractC23464091f<T> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.f = adapter;
        ((HashSet) this.g).clear();
        AbstractC23464091f<?> abstractC23464091f = this.f;
        if (abstractC23464091f != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            HashSet<Integer> hashSet = abstractC23464091f.LIZIZ;
            int size = abstractC23464091f.LIZ.size();
            for (int i = 0; i < size; i++) {
                View viewLIZ = abstractC23464091f.LIZ(abstractC23464091f.LIZ.get(i));
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C606060Nj7 c606060Nj7 = new C606060Nj7(context);
                viewLIZ.setDuplicateParentStateEnabled(true);
                if (viewLIZ.getLayoutParams() != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c606060Nj7, viewLIZ.getLayoutParams());
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c606060Nj7, new ViewGroup.MarginLayoutParams(-2, -2));
                }
                c606060Nj7.addView(viewLIZ);
                addView(c606060Nj7);
                if (hashSet.contains(Integer.valueOf(i))) {
                    c606060Nj7.setChecked(true);
                    if (this.f != null) {
                        c606060Nj7.getTagView();
                    }
                }
                abstractC23464091f.LIZ.get(i);
                viewLIZ.setClickable(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c606060Nj7, new ACListenerS8S0201000_14(this, c606060Nj7, i, 0));
            }
            this.g.addAll(hashSet);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECTagFlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.google.android.material.internal.FlowLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        int childCount = getChildCount();
        int i4 = 0;
        while (true) {
            i3 = 8;
            if (i4 >= childCount) {
                break;
            }
            View childAt = getChildAt(i4);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.bytedance.android.ec.store.product.widget.TagView");
            C606060Nj7 c606060Nj7 = (C606060Nj7) childAt;
            if (c606060Nj7.getVisibility() != 8 && c606060Nj7.getTagView().getVisibility() == 8) {
                c606060Nj7.setVisibility(8);
            }
            i4++;
        }
        int i5 = 0;
        int i6 = 0;
        int iCoerceAtLeast = 0;
        int iCoerceAtLeast2 = 0;
        int i7 = 0;
        int i8 = 1;
        while (true) {
            if (i5 >= childCount) {
                break;
            }
            View childAt2 = getChildAt(i5);
            if (childAt2.getVisibility() == i3) {
                if (i5 == childCount - 1) {
                    iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(i6, iCoerceAtLeast2);
                    i7 += iCoerceAtLeast;
                }
            } else {
                measureChild(childAt2, i, i2);
                ViewGroup.LayoutParams layoutParams = childAt2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int measuredWidth = childAt2.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = childAt2.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                if (i6 + measuredWidth > (size - getPaddingLeft()) - getPaddingRight()) {
                    iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast2, i6);
                    int i9 = measuredWidth + this.c;
                    i7 += iCoerceAtLeast;
                    i8++;
                    int i10 = this.d;
                    if (1 <= i10 && i10 < i8) {
                        iCoerceAtLeast = measuredHeight;
                        break;
                    } else {
                        i6 = i9;
                        iCoerceAtLeast = measuredHeight;
                    }
                } else {
                    i6 += measuredWidth + this.c;
                    iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast, measuredHeight);
                }
                if (i5 == childCount - 1) {
                    iCoerceAtLeast2 = RangesKt___RangesKt.coerceAtLeast(i6, iCoerceAtLeast2);
                    i7 += iCoerceAtLeast;
                }
            }
            i5++;
            i3 = 8;
        }
        if (iCoerceAtLeast > 0) {
            i7 += ((i7 / iCoerceAtLeast) - 1) * this.b;
        }
        if (mode != 1073741824) {
            size = getPaddingRight() + iCoerceAtLeast2 + getPaddingLeft();
        }
        if (mode2 != 1073741824) {
            size2 = i7 + getPaddingTop() + getPaddingBottom();
        }
        setMeasuredDimension(size, size2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECTagFlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = 1;
        this.e = -1;
        this.g = new HashSet();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new ArrayList();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0408ef, R.attr.__res_0x7f040d5c, R.attr.__res_0x7f040d5d, R.attr.__res_0x7f040d60, R.attr.__res_0x7f040d61, R.attr.__res_0x7f040d64, R.attr.__res_0x7f040d67});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int i2 = typedArrayObtainStyledAttributes.getInt(2, -1);
        this.a = i2;
        this.c = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, C357840Dtj.LIZIZ(4));
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
        this.d = typedArrayObtainStyledAttributes.getInteger(4, 1);
        this.e = typedArrayObtainStyledAttributes.getInt(0, -1);
        if (TextUtilsCompat.getLayoutDirectionFromLocale(Locale.getDefault()) == 1) {
            this.a = i2 != -1 ? getLeft() : 1;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.google.android.material.internal.FlowLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        ((ArrayList) this.i).clear();
        ((ArrayList) this.j).clear();
        ((ArrayList) this.k).clear();
        this.l.clear();
        int width = getWidth();
        int childCount = getChildCount();
        int i6 = 1;
        int i7 = 1;
        int i8 = 0;
        int i9 = 0;
        int iCoerceAtLeast = 0;
        while (true) {
            i5 = 8;
            if (i8 >= childCount) {
                break;
            }
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                int measuredWidth = childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
                int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                if (measuredWidth + i9 > (width - getPaddingLeft()) - getPaddingRight()) {
                    i7++;
                    int i10 = this.d;
                    if (1 <= i10 && i10 < i7) {
                        break;
                    }
                    ((ArrayList) this.j).add(Integer.valueOf(iCoerceAtLeast));
                    ((ArrayList) this.i).add(this.l);
                    ((ArrayList) this.k).add(Integer.valueOf(i9));
                    this.l = new ArrayList();
                    iCoerceAtLeast = measuredHeight;
                    i9 = 0;
                }
                i9 += measuredWidth + this.c;
                iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iCoerceAtLeast, measuredHeight);
                List<View> list = this.l;
                Intrinsics.checkNotNull(childAt);
                list.add(childAt);
            }
            i8++;
        }
        ((ArrayList) this.j).add(Integer.valueOf(iCoerceAtLeast));
        ((ArrayList) this.k).add(Integer.valueOf(i9));
        ((ArrayList) this.i).add(this.l);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int size = ((ArrayList) this.i).size();
        int i11 = 0;
        while (i11 < size) {
            List<View> list2 = (List) ((ArrayList) this.i).get(i11);
            this.l = list2;
            int size2 = list2.size();
            int iIntValue = ((Number) ((ArrayList) this.j).get(i11)).intValue() + this.b;
            int iIntValue2 = ((Number) ((ArrayList) this.k).get(i11)).intValue();
            int i12 = this.a;
            if (i12 != -1) {
                if (i12 != 0) {
                    if (i12 == i6) {
                        paddingLeft = (width - (iIntValue2 + getPaddingLeft())) - getPaddingRight();
                        CollectionsKt___CollectionsJvmKt.reverse(this.l);
                    }
                } else {
                    paddingLeft = ((width - iIntValue2) / 2) + getPaddingLeft();
                }
            } else {
                paddingLeft = getPaddingLeft();
            }
            int i13 = 0;
            while (i13 < size2) {
                View view = this.l.get(i13);
                if (view.getVisibility() != i5) {
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                    int i14 = marginLayoutParams2.leftMargin + paddingLeft;
                    int i15 = marginLayoutParams2.topMargin + paddingTop;
                    view.layout(i14, i15, i14 + view.getMeasuredWidth(), view.getMeasuredHeight() + i15);
                    paddingLeft += view.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin + this.c;
                }
                i13++;
                i5 = 8;
            }
            paddingTop += iIntValue;
            i11++;
            i6 = 1;
        }
    }
}
