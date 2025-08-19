package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.DragEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextConfig;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextLayoutConfig;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0T1r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744360T1r extends LinearLayout {
    public List<C0T1W> a;
    public boolean b;
    public int c;
    public int d;
    public boolean e;
    public String f;
    public boolean g;
    public int h;
    public InnerEffectTextLayoutConfig i;
    public final ViewOnFocusChangeListenerC744420T1x j;
    public final Drawable k;
    public float l;

    public final List<C0T1W> getEditTextList() {
        return this.a;
    }

    public final boolean getEditable() {
        return this.b;
    }

    public final String getHintString() {
        return this.f;
    }

    public final InnerEffectTextLayoutConfig getInnerLayoutConfig() {
        return this.i;
    }

    public final boolean getLoadBitmapSync() {
        return this.e;
    }

    public final int getMaxTextWidth() {
        return this.c;
    }

    public final int getMaxViewWidth() {
        return this.d;
    }

    public final boolean getShowHint() {
        return this.g;
    }

    public final AppCompatEditText getFocusableEditText() {
        Object next;
        Iterator<T> it = this.a.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C0T1W) next).LIZ.hasFocus()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C0T1W c0t1w = (C0T1W) next;
        if (c0t1w == null) {
            return null;
        }
        return c0t1w.LIZ;
    }

    public final void setShowHint(boolean z) {
        this.g = z;
    }

    public final void setEditTextList(List<C0T1W> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.a = list;
    }

    public final void setHintString(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f = str;
    }

    @Override // android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        if (dragEvent != null && dragEvent.getAction() == 2) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.view.View
    public void setRotation(float f) {
        if (this.i != null) {
            super.setRotation(f + this.l);
        } else {
            super.setRotation(f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0T1x] */
    public C744360T1r(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
        this.b = true;
        this.c = -1;
        this.d = -1;
        this.f = " ";
        this.j = new View.OnFocusChangeListener() { // from class: X.0T1x
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                if ((view instanceof EditText) && this.a.getEditable()) {
                    if (z) {
                        ((TextView) view).setHint(" ");
                        return;
                    }
                    EditText editText = (EditText) view;
                    Editable text = editText.getText();
                    if (text != null && text.length() != 0) {
                        editText.setHint(" ");
                    } else {
                        editText.setHint(this.a.getHintString());
                    }
                }
            }
        };
        this.k = getContext().getResources().getDrawable(R.drawable.__res_0x7f081c92);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.ef.EffectTextLinearLayout", "com_ss_android_ugc_aweme_editSticker_text_effect_EffectTextLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setEditable(boolean z) {
        if (this.b != z) {
            this.b = z;
            Iterator<T> it = this.a.iterator();
            while (it.hasNext()) {
                C811990VmU.LIZIZ(((C0T1W) it.next()).LIZ, this.b);
            }
        }
    }

    public final void setLoadBitmapSync(boolean z) {
        if (this.e != z) {
            this.e = z;
            Iterator<T> it = this.a.iterator();
            while (it.hasNext()) {
                ((C0T1W) it.next()).LIZ.setLoadBitmapSync(this.e);
            }
        }
    }

    public final void setMaxTextWidth(int i) {
        if (this.c != i) {
            this.c = i;
            Iterator<T> it = this.a.iterator();
            while (it.hasNext()) {
                ((C0T1W) it.next()).LIZ.setMaxWidth(this.c);
            }
        }
    }

    public final void setMaxViewWidth(int i) {
        if (this.d != i) {
            this.d = i;
            Iterator<T> it = this.a.iterator();
            while (it.hasNext()) {
                ((C0T1W) it.next()).LIZ.setMaxViewWidth(this.d);
            }
        }
    }

    public final void setInnerLayoutConfig(InnerEffectTextLayoutConfig innerEffectTextLayoutConfig) {
        if (!Intrinsics.areEqual(this.i, innerEffectTextLayoutConfig)) {
            this.i = innerEffectTextLayoutConfig;
            setOrientation(1);
            this.l = 0.0f;
            setRotation(0.0f);
            setPadding(0, 0, 0, 0);
            InnerEffectTextLayoutConfig innerEffectTextLayoutConfig2 = this.i;
            if (innerEffectTextLayoutConfig2 != null) {
                setOrientation(innerEffectTextLayoutConfig2.getOrientation());
                this.l = innerEffectTextLayoutConfig2.getRotation();
                setRotation(0.0f);
                setPadding(innerEffectTextLayoutConfig2.getPaddingStart(), innerEffectTextLayoutConfig2.getPaddingTop(), innerEffectTextLayoutConfig2.getPaddingEnd(), innerEffectTextLayoutConfig2.getPaddingBottom());
                List<InnerEffectTextConfig> textConfigs = innerEffectTextLayoutConfig2.getTextConfigs();
                if (textConfigs.size() < this.a.size()) {
                    int size = this.a.size() - 1;
                    int size2 = textConfigs.size();
                    if (size2 <= size) {
                        while (true) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.a.get(size).LIZ);
                            this.a.remove(size);
                            if (size == size2) {
                                break;
                            } else {
                                size--;
                            }
                        }
                    }
                } else if (textConfigs.size() > this.a.size()) {
                    int size3 = textConfigs.size();
                    for (int size4 = this.a.size(); size4 < size3; size4++) {
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C1761060vor c1761060vor = new C1761060vor(context, null);
                        c1761060vor.setMaxWidth(this.c);
                        c1761060vor.setMaxViewWidth(this.d);
                        c1761060vor.setLoadBitmapSync(this.e);
                        addView(c1761060vor);
                        c1761060vor.setOnFocusChangeListener(this.j);
                        this.a.add(new C0T1W(c1761060vor));
                    }
                }
                int size5 = textConfigs.size();
                for (int i = 0; i < size5; i++) {
                    InnerEffectTextConfig innerEffectTextConfig = textConfigs.get(i);
                    this.a.get(i).getClass();
                    C1761060vor c1761060vor2 = this.a.get(i).LIZ;
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.leftMargin = innerEffectTextConfig.getMarginStart();
                    layoutParams.rightMargin = innerEffectTextConfig.getMarginEnd();
                    layoutParams.topMargin = innerEffectTextConfig.getMarginTop();
                    layoutParams.bottomMargin = innerEffectTextConfig.getMarginBottom();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1761060vor2, layoutParams);
                    c1761060vor2.setInnerTextConfig(innerEffectTextConfig);
                    c1761060vor2.setBackground(null);
                    C811990VmU.LIZIZ(c1761060vor2, this.b);
                }
                return;
            }
            return;
        }
        invalidate();
    }

    public final void setText(List<C0T26> textList) {
        Object next;
        int length;
        boolean z;
        C0T26 c0t26;
        Intrinsics.checkNotNullParameter(textList, "textList");
        Iterator<T> it = textList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((C0T26) next).LIZLLL) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        z = false;
        boolean z2 = false;
        if (next != null) {
            this.h = textList.indexOf(next);
        } else if (!textList.isEmpty()) {
            int size = textList.size();
            int i = this.h;
            if (size > i) {
                textList.get(i).LIZLLL = true;
            } else {
                textList.get(0).LIZLLL = true;
            }
        }
        if (textList.size() > this.a.size()) {
            int size2 = this.a.size() - 1;
            for (int i2 = 0; i2 < size2; i2++) {
                LIZ(this.a.get(i2).LIZ, this, textList.get(i2));
            }
            ArrayList arrayList = new ArrayList();
            int size3 = textList.size();
            for (int size4 = this.a.size() - 1; size4 < size3; size4++) {
                arrayList.add(textList.get(size4));
            }
            if (arrayList.isEmpty()) {
                c0t26 = new C0T26((String) null, 0, false, 15);
            } else {
                StringBuilder sb = new StringBuilder("");
                if (arrayList.size() == 1) {
                    sb.append(((C0T26) arrayList.get(0)).LIZ);
                    length = ((C0T26) arrayList.get(0)).LIZIZ;
                } else {
                    Iterator it2 = arrayList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        C0T26 c0t262 = (C0T26) next2;
                        if (!c0t262.LIZJ && StringsKt__StringsKt.trim((CharSequence) c0t262.LIZ).toString().length() > 0) {
                            if (next2 != null) {
                                ArrayList arrayList2 = new ArrayList();
                                Iterator it3 = arrayList.iterator();
                                while (it3.hasNext()) {
                                    Object next3 = it3.next();
                                    C0T26 c0t263 = (C0T26) next3;
                                    if (!c0t263.LIZJ && StringsKt__StringsKt.trim((CharSequence) c0t263.LIZ).toString().length() > 0) {
                                        arrayList2.add(next3);
                                    }
                                }
                                if (arrayList2.size() == 1) {
                                    sb.append(((C0T26) arrayList2.get(0)).LIZ);
                                    length = ((C0T26) arrayList2.get(0)).LIZIZ;
                                } else {
                                    int size5 = arrayList2.size() - 1;
                                    length = 0;
                                    for (int i3 = 0; i3 < size5; i3++) {
                                        if (((C0T26) arrayList2.get(i3)).LIZLLL) {
                                            length = sb.toString().length() + ((C0T26) arrayList2.get(i3)).LIZIZ;
                                        }
                                        sb.append(((C0T26) arrayList2.get(i3)).LIZ);
                                        sb.append("\n");
                                    }
                                    if (((C0T26) arrayList2.get(arrayList2.size() - 1)).LIZLLL) {
                                        length = sb.toString().length() + ((C0T26) arrayList2.get(arrayList2.size() - 1)).LIZIZ;
                                    }
                                    sb.append(((C0T26) arrayList2.get(arrayList2.size() - 1)).LIZ);
                                }
                            }
                        }
                    }
                    sb.append(((C0T26) arrayList.get(0)).LIZ);
                    length = ((C0T26) arrayList.get(0)).LIZIZ;
                }
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Iterator it4 = arrayList.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    Object next4 = it4.next();
                    if (!((C0T26) next4).LIZJ) {
                        if (next4 != null) {
                            z = false;
                        }
                    }
                }
                z = true;
                Iterator it5 = arrayList.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Object next5 = it5.next();
                    if (((C0T26) next5).LIZLLL) {
                        if (next5 != null) {
                            z2 = true;
                        }
                    }
                }
                c0t26 = new C0T26(string, length, z, z2);
            }
            List<C0T1W> list = this.a;
            LIZ(list.get(list.size() - 1).LIZ, this, c0t26);
            return;
        }
        if (textList.size() < this.a.size()) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(textList);
            int size6 = this.a.size();
            for (int size7 = textList.size(); size7 < size6; size7++) {
                arrayList3.add(new C0T26((String) null, 0, false, 15));
            }
            int size8 = arrayList3.size();
            for (int i4 = 0; i4 < size8; i4++) {
                LIZ(this.a.get(i4).LIZ, this, (C0T26) arrayList3.get(i4));
            }
            return;
        }
        int size9 = textList.size();
        for (int i5 = 0; i5 < size9; i5++) {
            LIZ(this.a.get(i5).LIZ, this, textList.get(i5));
        }
    }

    public static final void LIZ(C1761060vor c1761060vor, C744360T1r c744360T1r, C0T26 c0t26) {
        String str;
        Editable text;
        c1761060vor.setText(c0t26.LIZ);
        if (c0t26.LIZLLL) {
            c1761060vor.setSelection(Math.min(String.valueOf(c1761060vor.getText()).length(), c0t26.LIZIZ));
            c1761060vor.setFocusable(true);
            c1761060vor.setFocusableInTouchMode(true);
            c1761060vor.requestFocus();
            c1761060vor.setCursorVisible(true);
        } else {
            if (c744360T1r.g && ((text = c1761060vor.getText()) == null || text.length() == 0)) {
                str = c744360T1r.f;
            } else {
                str = " ";
            }
            c1761060vor.setHint(str);
        }
        c1761060vor.setTextColor(c0t26.LIZJ);
    }
}
