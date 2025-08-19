package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.ScrollNode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08cq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2199708cq extends View {
    public final TextPaint a;
    public List<ScrollNode> b;
    public InterfaceC2199808cr c;
    public int d;
    public final ArrayList<Float> e;
    public int f;

    public final void setCallback(InterfaceC2199808cr callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.c = callback;
    }

    public final void setSelectedIndex(int i) {
        this.d = i;
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2199708cq(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        TextPaint textPaint = new TextPaint(1);
        textPaint.setColor(0);
        textPaint.setTextSize(C357840Dtj.LIZ(15));
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setStyle(Paint.Style.STROKE);
        textPaint.setFakeBoldText(false);
        this.a = textPaint;
        this.e = new ArrayList<>(4);
        this.f = -1;
        setBackgroundColor(-1);
    }

    public final void setupNodes(List<ScrollNode> nodeList) {
        Intrinsics.checkNotNullParameter(nodeList, "nodeList");
        this.b = nodeList;
        this.e.clear();
        for (ScrollNode scrollNode : nodeList) {
            ArrayList<Float> arrayList = this.e;
            TextPaint textPaint = this.a;
            String name = scrollNode.getName();
            if (name == null) {
                name = "";
            }
            arrayList.add(Float.valueOf(textPaint.measureText(name)));
        }
        requestLayout();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int size;
        float fFloatValue;
        int i;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        List<ScrollNode> list = this.b;
        int i2 = 0;
        if (list != null && (size = list.size()) != 0) {
            this.a.setStyle(Paint.Style.FILL);
            float width = getWidth() / size;
            float height = (getHeight() / 2.0f) - ((this.a.descent() + this.a.ascent()) / 2.0f);
            List<ScrollNode> list2 = this.b;
            if (list2 != null) {
                for (Object obj : list2) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ScrollNode scrollNode = (ScrollNode) obj;
                    float f = (i2 * width) + (width / 2);
                    TextPaint textPaint = this.a;
                    if (this.d == i2) {
                        i = -15329245;
                    } else {
                        i = -2146035677;
                    }
                    textPaint.setColor(i);
                    String name = scrollNode.getName();
                    if (name == null) {
                        name = "";
                    }
                    canvas.drawText(name, f, height, this.a);
                    i2 = i3;
                }
            }
            float dpFloat = DimensUtilKt.getDpFloat(Float.valueOf(0.5f));
            float f2 = 2;
            float height2 = getHeight() - (dpFloat / f2);
            this.a.setColor(857085987);
            this.a.setStrokeWidth(dpFloat);
            canvas.drawLine(0.0f, height2, getWidth(), height2, this.a);
            float dpFloat2 = DimensUtilKt.getDpFloat(2);
            float height3 = getHeight() - (dpFloat2 / f2);
            int i4 = this.d;
            float f3 = (width / f2) + (i4 * width);
            Float f4 = (Float) CollectionsKt___CollectionsKt.getOrNull(this.e, i4);
            if (f4 != null) {
                fFloatValue = f4.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            float f5 = fFloatValue / f2;
            this.a.setColor(-15329245);
            this.a.setStrokeWidth(dpFloat2);
            canvas.drawLine(f3 - f5, height3, f3 + f5, height3, this.a);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Integer numValueOf;
        int size;
        int width;
        List<ScrollNode> list;
        ScrollNode scrollNode;
        int size2;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        int width2 = -1;
        if (numValueOf != null) {
            if (numValueOf.intValue() == 0) {
                float x = motionEvent.getX();
                List<ScrollNode> list2 = this.b;
                if (list2 != null && (size2 = list2.size()) != 0) {
                    width2 = (int) (x / (getWidth() / size2));
                }
                this.f = width2;
            } else if (numValueOf.intValue() == 1) {
                float x2 = motionEvent.getX();
                List<ScrollNode> list3 = this.b;
                if (list3 != null && (size = list3.size()) != 0 && (width = (int) (x2 / (getWidth() / size))) >= 0 && width == this.f && (list = this.b) != null && (scrollNode = (ScrollNode) CollectionsKt___CollectionsKt.getOrNull(list, width)) != null) {
                    setSelectedIndex(width);
                    InterfaceC2199808cr interfaceC2199808cr = this.c;
                    if (interfaceC2199808cr != null) {
                        interfaceC2199808cr.LIZ(width, scrollNode);
                    }
                }
            }
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.nav2.PdpTabLayout", "com_bytedance_android_shopping_anchorv4_nav_PdpTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
