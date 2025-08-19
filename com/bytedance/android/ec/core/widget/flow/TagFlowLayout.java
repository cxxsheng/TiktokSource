package com.bytedance.android.ec.core.widget.flow;

import X.C0XNL;
import X.C614300NwP;
import X.InterfaceC614310NwQ;
import Y.ACListenerS5S0201000_7;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.flow.TagAdapter;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes7.dex */
public class TagFlowLayout extends FlowLayout implements TagAdapter.OnDataChangedListener {
    public InterfaceC614310NwQ mOnSelectListener;
    public OnTagClickListener mOnTagClickListener;
    public int mSelectedMax;
    public Set<Integer> mSelectedView;
    public TagAdapter mTagAdapter;

    /* loaded from: classes53.dex */
    public interface OnTagClickListener {
        boolean onTagClick(View view, int i, FlowLayout flowLayout);
    }

    public boolean com_bytedance_android_ec_core_widget_flow_TagFlowLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.android.ec.core.widget.flow.FlowLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_ec_core_widget_flow_TagFlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void setOnSelectListener(InterfaceC614310NwQ interfaceC614310NwQ) {
    }

    public TagAdapter getAdapter() {
        return this.mTagAdapter;
    }

    public Set<Integer> getSelectedList() {
        return new HashSet(this.mSelectedView);
    }

    @Override // com.bytedance.android.ec.core.widget.flow.TagAdapter.OnDataChangedListener
    public void onChanged() {
        this.mSelectedView.clear();
        changeAdapter();
    }

    private void changeAdapter() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        TagAdapter tagAdapter = this.mTagAdapter;
        HashSet<Integer> preCheckedList = tagAdapter.getPreCheckedList();
        for (int i = 0; i < tagAdapter.getCount(); i++) {
            View view = tagAdapter.getView(this, i, tagAdapter.getItem(i));
            C614300NwP c614300NwP = new C614300NwP(getContext());
            view.setDuplicateParentStateEnabled(true);
            if (view.getLayoutParams() != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c614300NwP, view.getLayoutParams());
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c614300NwP, new ViewGroup.MarginLayoutParams(-2, -2));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(-1, -1));
            c614300NwP.addView(view);
            addView(c614300NwP);
            if (preCheckedList.contains(Integer.valueOf(i))) {
                setChildChecked(i, c614300NwP);
            }
            if (this.mTagAdapter.setSelected(i, tagAdapter.getItem(i))) {
                setChildChecked(i, c614300NwP);
            }
            view.setClickable(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c614300NwP, new ACListenerS5S0201000_7(i, this, c614300NwP, 1));
        }
        this.mSelectedView.addAll(preCheckedList);
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("key_default", super.onSaveInstanceState());
        StringBuilder sb = new StringBuilder();
        if (this.mSelectedView.size() > 0) {
            Iterator<Integer> it = this.mSelectedView.iterator();
            while (it.hasNext()) {
                sb.append(it.next().intValue());
                sb.append("|");
            }
            sb.deleteCharAt(sb.length() - 1);
        }
        bundle.putString("key_choose_pos", sb.toString());
        return bundle;
    }

    public void setOnTagClickListener(OnTagClickListener onTagClickListener) {
        this.mOnTagClickListener = onTagClickListener;
    }

    public TagFlowLayout(Context context) {
        this(context, null);
    }

    public void setAdapter(TagAdapter tagAdapter) {
        this.mTagAdapter = tagAdapter;
        tagAdapter.setOnDataChangedListener(this);
        this.mSelectedView.clear();
        changeAdapter();
    }

    public void setMaxSelectCount(int i) {
        if (this.mSelectedView.size() > i) {
            this.mSelectedView.clear();
        }
        this.mSelectedMax = i;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) throws NumberFormatException {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            String string = bundle.getString("key_choose_pos");
            if (!TextUtils.isEmpty(string)) {
                for (String str : string.split("\\|")) {
                    int i = Integer.parseInt(str);
                    this.mSelectedView.add(Integer.valueOf(i));
                    C614300NwP c614300NwP = (C614300NwP) getChildAt(i);
                    if (c614300NwP != null) {
                        setChildChecked(i, c614300NwP);
                    }
                }
            }
            super.onRestoreInstanceState(bundle.getParcelable("key_default"));
            return;
        }
        super.onRestoreInstanceState(parcelable);
    }

    public TagFlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static int dip2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private void setChildChecked(int i, C614300NwP c614300NwP) {
        c614300NwP.setChecked(true);
        this.mTagAdapter.onSelected(i, c614300NwP.getTagView());
    }

    private void setChildUnChecked(int i, C614300NwP c614300NwP) {
        c614300NwP.setChecked(false);
        this.mTagAdapter.unSelected(i, c614300NwP.getTagView());
    }

    public static boolean com_bytedance_android_ec_core_widget_flow_TagFlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(TagFlowLayout tagFlowLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(tagFlowLayout.com_bytedance_android_ec_core_widget_flow_TagFlowLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, tagFlowLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.flo.TagFlowLayout", "com_bytedance_android_ec_core_widget_flow_TagFlowLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.ec.core.widget.flow.FlowLayout, android.view.View
    public void onMeasure(int i, int i2) {
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            C614300NwP c614300NwP = (C614300NwP) getChildAt(i3);
            if (c614300NwP.getVisibility() != 8 && c614300NwP.getTagView().getVisibility() == 8) {
                c614300NwP.setVisibility(8);
            }
        }
        super.onMeasure(i, i2);
    }

    public void doSelect(C614300NwP c614300NwP, int i) {
        if (!c614300NwP.a) {
            if (this.mSelectedMax == 1 && this.mSelectedView.size() == 1) {
                Integer next = this.mSelectedView.iterator().next();
                setChildUnChecked(next.intValue(), (C614300NwP) getChildAt(next.intValue()));
                setChildChecked(i, c614300NwP);
                this.mSelectedView.remove(next);
                this.mSelectedView.add(Integer.valueOf(i));
                return;
            }
            if (this.mSelectedMax > 0 && this.mSelectedView.size() >= this.mSelectedMax) {
                return;
            }
            setChildChecked(i, c614300NwP);
            this.mSelectedView.add(Integer.valueOf(i));
            return;
        }
        setChildUnChecked(i, c614300NwP);
        this.mSelectedView.remove(Integer.valueOf(i));
    }

    public TagFlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mSelectedView = new HashSet();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0408f1, R.attr.__res_0x7f040d5f, R.attr.__res_0x7f040d63, R.attr.__res_0x7f040d66, R.attr.__res_0x7f040d69});
        this.mSelectedMax = typedArrayObtainStyledAttributes.getInt(0, -1);
        typedArrayObtainStyledAttributes.recycle();
    }
}
