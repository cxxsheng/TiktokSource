package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.commentv3.data.SliceHeight;
import com.bytedance.android.shopping.commentv3.view.CommentSliceView$onFilterCardHeightChanged$2;
import com.bytedance.android.shopping.commentv3.view.CommentSliceView$setCardStyle$1;
import com.bytedance.android.shopping.commentv3.view.CommentSliceView$setCardStyle$2;
import com.bytedance.android.shopping.commentv3.view.CommentSliceView$setCardStyle$3;
import com.bytedance.android.shopping.commentv3.view.CommentSliceView$setCardStyle$5;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15SV, reason: invalid class name */
/* loaded from: classes38.dex */
public class C15SV extends AnonymousClass0499 {
    public SlcTemplateViewInfo f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15SV(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int LIZJ(int i) {
        SlcTemplateContext templateContext;
        SlcTemplateViewInfo slcTemplateViewInfo = this.f;
        if (slcTemplateViewInfo != null && (templateContext = slcTemplateViewInfo.getTemplateContext()) != null) {
            return SlcDimensExtensionsKt.slcDp(Integer.valueOf(i), templateContext.getTemplateDisplayMetrics());
        }
        return C357840Dtj.LIZIZ(Integer.valueOf(i));
    }

    @Override // X.AnonymousClass0499, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.commentv3.v.CommentSliceView", "com_bytedance_android_shopping_commentv3_view_CommentSliceView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15SV(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LIZ(int i, int i2, Map map) {
        Integer numValueOf;
        if (map != null) {
            numValueOf = Integer.valueOf(C621002Np.LIZIZ(map, "height", 0));
        } else {
            numValueOf = null;
        }
        int height = SliceHeight.MATCH_PARENT.getHeight();
        if (numValueOf != null && numValueOf.intValue() == height) {
            int i3 = i2 - i;
            if (i3 > 0) {
                C791680Uup.LIZ(this, i3, AFLambdaS353S0000000_1.get$arr$(21));
            } else {
                C791680Uup.LIZ(this, numValueOf.intValue(), new CommentSliceView$onFilterCardHeightChanged$2(this));
            }
        }
    }

    public final void LIZIZ(int i, int i2, Map map) {
        Object obj;
        Object obj2;
        Object obj3;
        int iLIZIZ;
        String str;
        float fFloatValue;
        float fFloatValue2;
        float fFloatValue3;
        Object obj4 = null;
        if (map != null) {
            obj = map.get("margin");
        } else {
            obj = null;
        }
        C791680Uup.LIZIZ(this, obj, new CommentSliceView$setCardStyle$1(this));
        if (map != null) {
            obj2 = map.get("padding");
        } else {
            obj2 = null;
        }
        C791680Uup.LIZJ(this, obj2, new CommentSliceView$setCardStyle$2(this));
        if (map != null) {
            obj3 = map.get("radius");
        } else {
            obj3 = null;
        }
        CommentSliceView$setCardStyle$3 commentSliceView$setCardStyle$3 = new CommentSliceView$setCardStyle$3(this);
        Intrinsics.checkNotNullParameter(this, "<this>");
        float fFloatValue4 = 0.0f;
        if (obj3 != null && (obj3 instanceof List)) {
            List<Integer> listLJFF = C621002Np.LJFF((List) obj3);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJFF, 10));
            Iterator it = ((ArrayList) listLJFF).iterator();
            while (it.hasNext()) {
                arrayList.add(Float.valueOf(((Number) commentSliceView$setCardStyle$3.invoke(Integer.valueOf(((Number) it.next()).intValue()))).intValue()));
            }
            int size = arrayList.size();
            if (size != 1) {
                if (size != 4) {
                    this.b = 0.0f;
                    this.c = 0.0f;
                    this.d = 0.0f;
                    this.e = 0.0f;
                    invalidate();
                } else {
                    Float f = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
                    if (f != null) {
                        fFloatValue = f.floatValue();
                    } else {
                        fFloatValue = 0.0f;
                    }
                    Float f2 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 1);
                    if (f2 != null) {
                        fFloatValue2 = f2.floatValue();
                    } else {
                        fFloatValue2 = 0.0f;
                    }
                    Float f3 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 2);
                    if (f3 != null) {
                        fFloatValue3 = f3.floatValue();
                    } else {
                        fFloatValue3 = 0.0f;
                    }
                    Float f4 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 3);
                    if (f4 != null) {
                        fFloatValue4 = f4.floatValue();
                    }
                    this.b = fFloatValue;
                    this.c = fFloatValue2;
                    this.d = fFloatValue3;
                    this.e = fFloatValue4;
                    invalidate();
                }
            } else {
                Float f5 = (Float) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
                if (f5 != null) {
                    fFloatValue4 = f5.floatValue();
                }
                this.b = fFloatValue4;
                this.c = fFloatValue4;
                this.d = fFloatValue4;
                this.e = fFloatValue4;
                invalidate();
            }
        } else {
            this.b = 0.0f;
            this.c = 0.0f;
            this.d = 0.0f;
            this.e = 0.0f;
            invalidate();
        }
        if (map != null) {
            iLIZIZ = C621002Np.LIZIZ(map, "height", 0);
        } else {
            iLIZIZ = 0;
        }
        int i3 = i2 - i;
        if (iLIZIZ == SliceHeight.MATCH_PARENT.getHeight() && i3 > 0) {
            C791680Uup.LIZ(this, i3, AFLambdaS353S0000000_1.get$arr$(22));
        } else {
            C791680Uup.LIZ(this, iLIZIZ, new CommentSliceView$setCardStyle$5(this));
        }
        if (map != null) {
            obj4 = map.get("bg_color");
        }
        if ((obj4 instanceof String) && (str = (String) obj4) != null && str.length() != 0) {
            setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        } else {
            setBackgroundColor(0);
        }
    }
}
