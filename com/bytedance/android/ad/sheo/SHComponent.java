package com.bytedance.android.ad.sheo;

import X.C345870DaQ;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sheo.SHComponent;
import com.bytedance.android.ad.sheo.animation.SHAnimation;
import com.bytedance.android.ad.sheo.animation.SHAnimationUtil;
import com.bytedance.android.ad.sheo.components.GradientInfo;
import com.bytedance.android.ad.sheo.p003native.SheoNative;
import com.bytedance.android.ad.sheo.utils.SHUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS131S0201000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes40.dex */
public abstract class SHComponent<T extends View> {
    public static final Companion Companion = new Companion();
    public boolean[] booleanProperties;
    public final SHEngine engine;
    public float[] floatProperties;
    public GradientInfo gradientInfo;
    public int height;
    public int[] intProperties;
    public List<SHComponent<View>> mChildren;
    public final Context mContext;
    public T mView;
    public String nodeId;
    public SheoNative sheoNative;
    public String[] stringProperties;
    public int type;
    public int width;
    public int x;
    public int y;

    public static final class Companion {
    }

    public abstract T createView();

    public boolean interceptClickEvent() {
        return false;
    }

    public void onViewCreated(T view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public void renderSelf() {
    }

    public final boolean[] getBooleanProperties() {
        return this.booleanProperties;
    }

    public final List<SHComponent<View>> getChildren() {
        return this.mChildren;
    }

    public final SHEngine getEngine() {
        return this.engine;
    }

    public final float[] getFloatProperties() {
        return this.floatProperties;
    }

    public final GradientInfo getGradientInfo() {
        return this.gradientInfo;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int[] getIntProperties() {
        return this.intProperties;
    }

    public final List<SHComponent<View>> getMChildren() {
        return this.mChildren;
    }

    public final Context getMContext() {
        return this.mContext;
    }

    public final String getNodeId() {
        return this.nodeId;
    }

    public final SheoNative getSheoNative() {
        return this.sheoNative;
    }

    public final String[] getStringProperties() {
        return this.stringProperties;
    }

    public final int getType() {
        return this.type;
    }

    public final int getWidth() {
        return this.width;
    }

    public final int getX() {
        return this.x;
    }

    public final int getY() {
        return this.y;
    }

    public final T getView() {
        return (T) getMView();
    }

    private final void renderBackground() {
        setBackground(SHUtils.INSTANCE.parseColor(this.stringProperties[1], 0));
    }

    public float[] getContentSize() {
        return new float[]{0.0f, 0.0f};
    }

    public final T getMView() {
        T t2 = this.mView;
        if (t2 != null) {
            return t2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mView");
        return null;
    }

    public final void markDirty() {
        SheoNative sheoNative = this.sheoNative;
        if (sheoNative != null) {
            sheoNative.markDirty(sheoNative.getId(), this.nodeId);
        }
    }

    public final void render() {
        renderBackground();
        renderCommon();
        setClickListener();
        renderSelf();
        renderAnimation();
    }

    public void onPause() {
        Iterator<T> it = this.mChildren.iterator();
        while (it.hasNext()) {
            ((SHComponent) it.next()).onPause();
        }
    }

    public void onResume() {
        Iterator<T> it = this.mChildren.iterator();
        while (it.hasNext()) {
            ((SHComponent) it.next()).onResume();
        }
    }

    public void onStart() {
        Iterator<T> it = this.mChildren.iterator();
        while (it.hasNext()) {
            ((SHComponent) it.next()).onStart();
        }
    }

    public void onStop() {
        Iterator<T> it = this.mChildren.iterator();
        while (it.hasNext()) {
            ((SHComponent) it.next()).onStop();
        }
    }

    public void release() {
        this.sheoNative = null;
        Iterator<T> it = this.mChildren.iterator();
        while (it.hasNext()) {
            ((SHComponent) it.next()).release();
        }
        this.mChildren.clear();
    }

    private final void setClickListener() {
        if (this.stringProperties.length != 0 && !interceptClickEvent() && this.stringProperties[7].length() > 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMView(), new View.OnClickListener() { // from class: X.18m7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SHComponent.setClickListener$lambda$10(this.a, view);
                }
            });
        }
    }

    public final void parseLayoutProps() {
        this.x = (int) SHUtils.dp2Px(this.mContext, this.floatProperties[2]);
        this.y = (int) SHUtils.dp2Px(this.mContext, this.floatProperties[3]);
        this.width = (int) SHUtils.dp2Px(this.mContext, this.floatProperties[0]);
        this.height = (int) SHUtils.dp2Px(this.mContext, this.floatProperties[1]);
    }

    private final void renderAnimation() {
        String str = this.stringProperties[22];
        if (str.length() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (str.length() > 0) {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Object animation = GsonProtectorUtils.fromJson(C345870DaQ.LIZIZ.LIZ, jSONArray.optString(i), (Class<Object>) SHAnimation.class);
                Intrinsics.checkNotNullExpressionValue(animation, "animation");
                arrayList.add(animation);
            }
        }
        SHAnimationUtil.INSTANCE.playLoopAnimations(getMView(), arrayList);
    }

    private final void renderCommon() {
        View mView = getMView();
        float[] fArr = this.floatProperties;
        mView.setPadding((int) fArr[4], (int) fArr[5], (int) fArr[6], (int) fArr[7]);
        getMView().setAlpha(this.floatProperties[8]);
        getMView().setRotationX(this.floatProperties[13]);
        getMView().setRotationY(this.floatProperties[14]);
        getMView().setRotation(this.floatProperties[15]);
        getMView().setScaleX(this.floatProperties[9]);
        getMView().setScaleY(this.floatProperties[10]);
        float[] fArr2 = this.floatProperties;
        float f = fArr2[11];
        float f2 = fArr2[12];
        if (f == 0.5f && f2 == 0.5f) {
            return;
        }
        getMView().setPivotX(f * this.width);
        getMView().setPivotY(f2 * this.height);
    }

    public final void setGradientInfo(GradientInfo gradientInfo) {
        this.gradientInfo = gradientInfo;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setSheoNative(SheoNative sheoNative) {
        this.sheoNative = sheoNative;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setX(int i) {
        this.x = i;
    }

    public final void setY(int i) {
        this.y = i;
    }

    public final void setBooleanProperties(boolean[] zArr) {
        Intrinsics.checkNotNullParameter(zArr, "<set-?>");
        this.booleanProperties = zArr;
    }

    public final void setFloatProperties(float[] fArr) {
        Intrinsics.checkNotNullParameter(fArr, "<set-?>");
        this.floatProperties = fArr;
    }

    public final void setIntProperties(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "<set-?>");
        this.intProperties = iArr;
    }

    public final void setMChildren(List<SHComponent<View>> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.mChildren = list;
    }

    public final void setMView(T t2) {
        Intrinsics.checkNotNullParameter(t2, "<set-?>");
        this.mView = t2;
    }

    public final void setNodeId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nodeId = str;
    }

    public final void setStringProperties(String[] strArr) {
        Intrinsics.checkNotNullParameter(strArr, "<set-?>");
        this.stringProperties = strArr;
    }

    public void addChild(SHComponent<View> child) {
        Intrinsics.checkNotNullParameter(child, "child");
        View mView = getMView();
        Intrinsics.checkNotNull(mView, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) mView).addView(child.getMView());
        this.mChildren.add(child);
    }

    public final void init(SheoNative sheoNative) {
        Intrinsics.checkNotNullParameter(sheoNative, "sheoNative");
        this.sheoNative = sheoNative;
        setMView(createView());
        onViewCreated(getMView());
    }

    private final Object getPropertyValue(int i) {
        if (i < 100) {
            return Float.valueOf(this.floatProperties[i]);
        }
        if (i < 200) {
            return Integer.valueOf(this.intProperties[i - 100]);
        }
        return this.stringProperties[i - CameraPositionSearchWaitTime.DEFAULT];
    }

    public final void removeChildAt(int i) {
        Map<String, SHComponent<?>> componentGlobalMap;
        SheoNative sheoNative = this.sheoNative;
        if (sheoNative != null && (componentGlobalMap = sheoNative.getComponentGlobalMap()) != null) {
            componentGlobalMap.remove(this.mChildren.get(i).nodeId);
        }
        View mView = getMView();
        Intrinsics.checkNotNull(mView, "null cannot be cast to non-null type android.view.ViewGroup");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt((ViewGroup) mView, i);
        this.mChildren.remove(i).release();
    }

    private final void getGradientDrawable(GradientDrawable gradientDrawable) {
        GradientInfo gradientInfo = this.gradientInfo;
        if (gradientInfo != null) {
            String[] colors = gradientInfo.getColors();
            ArrayList arrayList = new ArrayList();
            for (String str : colors) {
                if (str.length() > 0) {
                    arrayList.add(str);
                }
            }
            int size = arrayList.size();
            int[] iArr = new int[size];
            float[] fArr = new float[size];
            for (int i = 0; i < size; i++) {
                iArr[i] = SHUtils.INSTANCE.parseColor(gradientInfo.getColors()[i], 0);
                fArr[i] = gradientInfo.getLocations()[i];
            }
            gradientDrawable.setGradientType(0);
            gradientDrawable.setOrientation(SHUtils.INSTANCE.getGradientOrientation(gradientInfo.getAngle()));
            if (Build.VERSION.SDK_INT >= 29) {
                gradientDrawable.setColors(iArr, fArr);
            } else {
                gradientDrawable.setColors(iArr);
            }
        }
    }

    public void applyLayout(SHComponent<?> component) {
        Intrinsics.checkNotNullParameter(component, "component");
        View view = component.getView();
        view.measure(View.MeasureSpec.makeMeasureSpec(component.width, 1073741824), View.MeasureSpec.makeMeasureSpec(component.height, 1073741824));
        int i = component.x;
        int i2 = component.y;
        view.layout(i, i2, component.width + i, component.height + i2);
        if (!component.getChildren().isEmpty()) {
            int size = component.getChildren().size();
            for (int i3 = 0; i3 < size; i3++) {
                applyLayout(component.getChildren().get(i3));
            }
        }
    }

    public final void removeChildren(int i) {
        Map<String, SHComponent<?>> componentGlobalMap;
        if (i >= 0) {
            return;
        }
        int size = this.mChildren.size();
        int i2 = -i;
        for (int i3 = 0; i3 < i2; i3++) {
            SheoNative sheoNative = this.sheoNative;
            if (sheoNative != null && (componentGlobalMap = sheoNative.getComponentGlobalMap()) != null) {
                componentGlobalMap.remove(this.mChildren.get((size - i3) - 1).nodeId);
            }
            View mView = getMView();
            Intrinsics.checkNotNull(mView, "null cannot be cast to non-null type android.view.ViewGroup");
            int i4 = (size - i3) - 1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt((ViewGroup) mView, i4);
            this.mChildren.remove(i4).release();
        }
    }

    public final void setBackground(int i) {
        boolean z;
        float[] fArr = this.floatProperties;
        float f = fArr[20];
        float f2 = fArr[16];
        float f3 = fArr[17];
        float f4 = fArr[18];
        float f5 = fArr[19];
        if (f == 0.0f && f2 == 0.0f && f3 == 0.0f && f4 == 0.0f && f5 == 0.0f && this.gradientInfo == null) {
            if (i != 0) {
                getMView().setBackgroundColor(i);
                return;
            }
            return;
        }
        Drawable background = getMView().getBackground();
        if (background == null) {
            background = new GradientDrawable();
        }
        View mView = getMView();
        GradientDrawable gradientDrawable = (GradientDrawable) background;
        gradientDrawable.setShape(0);
        if (this.gradientInfo != null) {
            getGradientDrawable(gradientDrawable);
        } else {
            gradientDrawable.setColor(i);
        }
        if (f == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            gradientDrawable.setStroke((int) SHUtils.dp2Px(this.mContext, f), SHUtils.INSTANCE.parseColor(this.stringProperties[2], -1));
        }
        if (f2 != 0.0f || f3 != 0.0f || f4 != 0.0f || f5 != 0.0f) {
            float fDp2Px = SHUtils.dp2Px(this.mContext, f2);
            float fDp2Px2 = SHUtils.dp2Px(this.mContext, f3);
            float fDp2Px3 = SHUtils.dp2Px(this.mContext, f4);
            float fDp2Px4 = SHUtils.dp2Px(this.mContext, f5);
            gradientDrawable.setCornerRadii(new float[]{fDp2Px, fDp2Px, fDp2Px2, fDp2Px2, fDp2Px3, fDp2Px3, fDp2Px4, fDp2Px4});
        }
        mView.setBackground(gradientDrawable);
    }

    public static final void setClickListener$lambda$10(SHComponent this$0, View view) {
        SheoNative sheoNative;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.stringProperties.length != 0 && (sheoNative = this$0.sheoNative) != null) {
            sheoNative.sendClickEvent(sheoNative.getId(), this$0.nodeId);
        }
    }

    public SHComponent(Context mContext, SHEngine engine) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(engine, "engine");
        this.mContext = mContext;
        this.engine = engine;
        this.nodeId = "";
        this.mChildren = new ArrayList();
        this.floatProperties = new float[0];
        this.intProperties = new int[0];
        this.stringProperties = new String[]{""};
        this.booleanProperties = new boolean[0];
    }

    public final void addChildAt(int i, SHComponent<View> child) {
        Map<String, SHComponent<?>> componentGlobalMap;
        Intrinsics.checkNotNullParameter(child, "child");
        SheoNative sheoNative = this.sheoNative;
        if (sheoNative != null && (componentGlobalMap = sheoNative.getComponentGlobalMap()) != null) {
            componentGlobalMap.put(child.nodeId, child);
        }
        View mView = getMView();
        Intrinsics.checkNotNull(mView, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) mView).addView(child.getMView(), i);
        this.mChildren.add(i, child);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void savePropertyValue(int i, Object obj) {
        if (obj instanceof Float) {
            this.floatProperties[i] = ((Number) obj).floatValue();
        } else if (obj instanceof Integer) {
            this.intProperties[i - 100] = ((Number) obj).intValue();
        } else if (obj instanceof Boolean) {
            this.booleanProperties[i - 300] = ((Boolean) obj).booleanValue();
        } else {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            this.stringProperties[i - 200] = obj;
        }
        if (i != 0 && i != 1 && i != 2 && i != 3) {
            return;
        }
        parseLayoutProps();
    }

    private final Object transformValueType(int i, Object obj) {
        int iIntValue;
        float fIntValue;
        if (i < 100) {
            if (obj instanceof Float) {
                fIntValue = ((Number) obj).floatValue();
            } else if (obj instanceof Integer) {
                fIntValue = ((Number) obj).intValue();
            } else {
                throw new IllegalArgumentException("value must be Int or Float");
            }
            return Float.valueOf(fIntValue);
        }
        if (i < 200) {
            if (obj instanceof Float) {
                iIntValue = (int) ((Number) obj).floatValue();
            } else if (obj instanceof Integer) {
                iIntValue = ((Number) obj).intValue();
            } else {
                throw new IllegalArgumentException("value must be Int or Float");
            }
            return Integer.valueOf(iIntValue);
        }
        if (i < 300) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            return obj;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        return obj;
    }

    private final void updateRender(int i, Object obj) {
        if (i != 20 && i != 201 && i != 202) {
            switch (i) {
                case 0:
                case 1:
                case 2:
                case 3:
                    getMView().requestLayout();
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                    View mView = getMView();
                    float[] fArr = this.floatProperties;
                    mView.setPadding((int) fArr[4], (int) fArr[5], (int) fArr[6], (int) fArr[7]);
                    break;
                case 8:
                    View mView2 = getMView();
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
                    mView2.setAlpha(((Float) obj).floatValue());
                    break;
                case 9:
                    View mView3 = getMView();
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
                    mView3.setScaleX(((Float) obj).floatValue());
                    break;
                case 10:
                    View mView4 = getMView();
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
                    mView4.setScaleY(((Float) obj).floatValue());
                    break;
                case 11:
                case 12:
                    float[] fArr2 = this.floatProperties;
                    float f = fArr2[11];
                    float f2 = fArr2[12];
                    getMView().setPivotX(f * this.width);
                    getMView().setPivotY(f2 * this.height);
                    break;
                case 13:
                    View mView5 = getMView();
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
                    mView5.setRotationX(((Float) obj).floatValue());
                    break;
                case 14:
                    View mView6 = getMView();
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
                    mView6.setRotationY(((Float) obj).floatValue());
                    break;
                case 15:
                    View mView7 = getMView();
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
                    mView7.setRotation(((Float) obj).floatValue());
                    break;
                case 16:
                    break;
                default:
                    renderSelf();
                    break;
            }
            return;
        }
        renderBackground();
    }

    public final void updateProperty(int i, Object value, boolean z) {
        Intrinsics.checkNotNullParameter(value, "value");
        Object objTransformValueType = transformValueType(i, value);
        savePropertyValue(i, objTransformValueType);
        if (z) {
            updateRender(i, objTransformValueType);
        }
    }

    public void playTransitionAnimation(int i, int i2, Object to, int i3, int i4) {
        Intrinsics.checkNotNullParameter(to, "to");
        SHAnimationUtil.INSTANCE.playTransitionAnimation(i, getMView(), i2, getPropertyValue(i), to, i3, i4, new ALambdaS131S0201000_44(i, (int) to, (Object) this, 0));
    }

    public static /* synthetic */ void updateProperty$default(SHComponent sHComponent, int i, Object obj, boolean z, int i2, Object obj2) {
        if (obj2 == null) {
            if ((i2 & 4) != 0) {
                z = true;
            }
            sHComponent.updateProperty(i, obj, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateProperty");
    }
}
