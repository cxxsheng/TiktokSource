package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.dito.utils.DitoStyleParser;
import com.bytedance.locallife.dito.utils.LinearOrientation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS145S1100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.0zhL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1910160zhL {
    public static final <T> boolean LJ(BaseDitoModel<T> baseDitoModel) {
        if (baseDitoModel != null) {
            return Intrinsics.areEqual(baseDitoModel.LJ("create_from_default_view"), Boolean.TRUE);
        }
        return false;
    }

    public static final JSONObject LJI(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        try {
            Dito dito = Dito.LIZ;
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(C1912680zlP.LIZJ(), obj);
            Intrinsics.checkNotNullExpressionValue(jSONObjectAnyToJSONObject, "{\n        FastJSONObject…to.getGson(), this)\n    }");
            return jSONObjectAnyToJSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.dit.ut.dit14", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static final Drawable LIZIZ(Context context, String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return C835750Wji.LIZ(new ALambdaS145S1100000_20(str, context, 3));
    }

    public static final String LIZ(Context context, List list) {
        if (list.isEmpty()) {
            return null;
        }
        if (list.size() >= 2 && context != null) {
            boolean z = C1910470zhq.LIZ;
            if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
                return (String) list.get(1);
            }
        }
        return (String) list.get(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Drawable LIZJ(Context context, String str, Map map) {
        Intrinsics.checkNotNullParameter(context, "context");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        DitoStyleParser.LJI(str, context, map, new Function4<LinearOrientation, int[], float[], float[], Unit>() { // from class: com.bytedance.locallife.dito.utils.DitoExtKt$convertGradientDrawable$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            /* JADX WARN: Type inference failed for: r1v0, types: [T, X.0zTH] */
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LinearOrientation linearOrientation, int[] iArr, float[] fArr, float[] fArr2) {
                LinearOrientation linearOrientation2 = linearOrientation;
                int[] iArr2 = iArr;
                float[] fArr3 = fArr;
                float[] fArr4 = fArr2;
                if (iArr2 != null) {
                    objectRef.element = new Drawable(linearOrientation2, iArr2, fArr3, DitoStyleParser.LIZIZ(fArr3, fArr4)) { // from class: X.0zTH
                        public final LinearOrientation LIZ;
                        public final int[] LIZIZ;
                        public final float[] LIZJ;
                        public final float[] LIZLLL;
                        public final Paint LJ;

                        @Override // android.graphics.drawable.Drawable
                        public final int getOpacity() {
                            return -3;
                        }

                        @Override // android.graphics.drawable.Drawable
                        public final void setAlpha(int i) {
                            this.LJ.setAlpha(i);
                            invalidateSelf();
                        }

                        @Override // android.graphics.drawable.Drawable
                        public final void setColorFilter(ColorFilter colorFilter) {
                            this.LJ.setColorFilter(colorFilter);
                            invalidateSelf();
                        }

                        @Override // android.graphics.drawable.Drawable
                        public final void draw(Canvas canvas) {
                            Intrinsics.checkNotNullParameter(canvas, "canvas");
                            if (getBounds().width() != 0 && getBounds().height() != 0) {
                                LinearOrientation linearOrientation3 = this.LIZ;
                                Rect bounds = getBounds();
                                Intrinsics.checkNotNullExpressionValue(bounds, "bounds");
                                LinearGradient linearGradientLIZLLL = DitoStyleParser.LIZLLL(bounds, linearOrientation3, this.LIZJ, this.LIZLLL, this.LIZIZ);
                                if (linearGradientLIZLLL != null) {
                                    this.LJ.setShader(linearGradientLIZLLL);
                                }
                                canvas.drawRect(getBounds(), this.LJ);
                            }
                        }

                        {
                            Intrinsics.checkNotNullParameter(iArr2, "mGradientColors");
                            this.LIZ = linearOrientation2;
                            this.LIZIZ = iArr2;
                            this.LIZJ = fArr3;
                            this.LIZLLL = fArr;
                            this.LJ = new Paint(1);
                        }
                    };
                }
                return Unit.INSTANCE;
            }
        });
        return (Drawable) objectRef.element;
    }

    public static final String LIZLLL(Context context, String str, Map map) {
        List list;
        String strLIZ;
        if (map != null && (list = (List) map.get(str)) != null && (strLIZ = LIZ(context, list)) != null) {
            return strLIZ;
        }
        return str;
    }

    public static final void LJFF(C1910780ziL c1910780ziL, String errMsg, String str) {
        Intrinsics.checkNotNullParameter(c1910780ziL, "<this>");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        c1910780ziL.LIZIZ = errMsg;
        c1910780ziL.LIZJ = null;
        c1910780ziL.LIZLLL = str;
    }
}
